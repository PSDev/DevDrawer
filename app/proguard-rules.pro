# Rules for R8 on top of proguard-android-optimize.txt. The libraries bring their own rules, so only what is specific to
# this app belongs here. Every rule that keeps something also lowers the obfuscation that Google Play measures.
# Neither the unit tests nor the build notice a missing rule: try the release build on a device after changing them.

# Readable stack traces: Crashlytics translates them with the mapping file that the release build uploads.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Annotation that Play's review library refers to but does not ship; nothing reads it at runtime.
-dontwarn com.google.android.gms.common.annotation.NoNullnessRewrite

# Glance creates the widget's actions (the reload button) by reflection, but its own rule keeps only the class.
-keepclassmembers class * implements androidx.glance.appwidget.action.ActionCallback {
    <init>();
}

# Names that are stored on the device; without these rules R8 may pick others in each build.
# Glance stores the widget's class name to find the placed widgets again.
-keepnames class * extends androidx.glance.appwidget.GlanceAppWidget
# The saved back stack names the routes. A precaution, in case Android restores it after an update.
-keepnames class * implements androidx.navigation3.runtime.NavKey
