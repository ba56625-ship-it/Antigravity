-keepattributes JavascriptInterface
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}
-keep class com.cafeteria.shiftcalculator.MainActivity$AndroidBridge { *; }
