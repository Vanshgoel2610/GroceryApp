// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
}

extra.apply {
    set("activityVersion", "1.9.0")
    set("appCompatVersion", "1.7.0")
    set("constraintLayoutVersion", "2.1.4")
    set("coreTestingVersion", "2.2.0")
    set("coroutines", "1.8.1")
    set("lifecycleVersion", "2.8.0")
    set("materialVersion", "1.12.0")
    set("roomVersion", "2.6.1")

    set("junitVersion", "4.13.2")
    set("espressoVersion", "3.5.1")
    set("androidxJunitVersion", "1.1.5")
}