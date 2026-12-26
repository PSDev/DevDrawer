package de.psdev.devdrawer

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * Keeps `specs/` and the tests together: a renamed or deleted test must not leave a requirement pointing nowhere.
 * Whether the specs are right is not checked here.
 */
class SpecsTest {

    private class Requirement(val file: String, section: String) {
        val title = section.lineSequence().first()
        val number = title.substringBefore(' ')
        val lines = section.substringBefore("\n## ").lines().drop(1)
        val tests = lines.mapNotNull { line ->
            TEST_LINE.matchEntire(line)?.destructured?.let { (testClass, name) -> "$testClass › $name" }
        }
    }

    private val files = SPECS_DIR.listFiles { file -> file.extension == "md" }.orEmpty().sortedBy { it.name }
    private val index = files.single { it.name == "README.md" }
    private val requirements = (files - index).flatMap { file ->
        file.readText().split("\n### ").drop(1).map { Requirement(file.name, it) }
    }

    @Test
    fun `given the spec files, when reading the index, then it lists each one with the prefix of its numbers`() {
        // Given
        val prefixes = requirements.map { it.file to it.number.substringBefore('-') }.toSet()

        // When
        val listed = INDEX_ENTRY.findAll(index.readText()).map { it.groupValues[1] to it.groupValues[2] }.toList()

        // Then
        assertEquals((files - index).map { it.name }, listed.map { it.first }.sorted())
        assertEquals(prefixes, listed.toSet())
    }

    @Test
    fun `given the requirements, when reading their numbers, then each has one of its own`() {
        // Given
        assertTrue("No requirements found", requirements.isNotEmpty())

        // When
        val withoutNumber = requirements.filterNot { TITLE.matches(it.title) }.map { "${it.file}: ${it.title}" }
        val usedTwice = requirements.groupBy { it.number }.filterValues { it.size > 1 }.keys

        // Then
        assertNone("Without a number", withoutNumber)
        assertNone("Used twice", usedTwice)
    }

    @Test
    fun `given the requirements, when reading how they are checked, then each names a test or a manual check`() {
        // Given / When
        val unchecked = requirements
            .filter { it.tests.isEmpty() && it.lines.none { line -> line.startsWith("- By hand: ") } }
            .map { it.number }
        val unreadable = requirements.flatMap { it.lines }.filter { it.startsWith("- Test:") && !TEST_LINE.matches(it) }

        // Then
        assertNone("Neither a test nor a manual check", unchecked)
        assertNone("Not in the form of specs/README.md", unreadable)
    }

    @Test
    fun `given the tests named in the specs, when looking for them, then all of them exist`() {
        // Given
        val existing = TESTS_DIR.walk().filter { it.name.endsWith("Test.kt") }.flatMap { file ->
            TEST_NAME.findAll(file.readText()).map { "${file.nameWithoutExtension} › ${it.groupValues[1]}" }
        }.toSet()

        // When
        val missing = requirements.flatMap { requirement ->
            requirement.tests.filterNot { it in existing }.map { "${requirement.number}: $it" }
        }

        // Then
        assertNone("Named in a spec, but there is no such test", missing)
    }

    private fun assertNone(message: String, found: Collection<String>) = assertEquals(message, "", found.joinToString("\n"))

    private companion object {
        // Unit tests run with the module directory as the working directory.
        val SPECS_DIR = File("../specs")
        val TESTS_DIR = File("src/test/java")

        val INDEX_ENTRY = Regex("""\[[a-z-]+\.md]\(([a-z-]+\.md)\) \(`([A-Z]{3})`\)""")
        val TITLE = Regex("""[A-Z]{3}-\d+ .+""")
        val TEST_LINE = Regex("""- Test: `(\w+)` › `([^`]+)`""")
        val TEST_NAME = Regex("""@Test\s+fun `([^`]+)`""")
    }
}
