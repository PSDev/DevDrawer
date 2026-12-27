# R8 rules for release builds, added to proguard-android-optimize.txt and the rules that the libraries bring along.
# Neither the build nor the unit tests notice a missing rule: try the release build on a device after changing them.

# Readable line numbers in Crashlytics; the mapping file restores the names.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

###############################################################################################
# Class names that are stored outside the app's code and read back by name, also after an app update. R8 may pick
# other names in each build, so these have to stay the same.

# Glance stores which GlanceAppWidget belongs to which receiver, and placed widgets hold the names of their actions
# (Glance's own rule keeps the action's class, but not the constructor that it calls by reflection).
-keepnames class * extends androidx.glance.appwidget.GlanceAppWidget
-keep class * implements androidx.glance.appwidget.action.ActionCallback { <init>(); }

# Navigation 3 saves the back stack with the class names of the routes.
-keepnames class * implements androidx.navigation3.runtime.NavKey

###############################################################################################
# An annotation that Play's review-ktx refers to but doesn't ship; nothing reads it at runtime.
-dontwarn com.google.android.gms.common.annotation.NoNullnessRewrite
