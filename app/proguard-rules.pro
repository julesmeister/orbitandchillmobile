-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

-keep class com.julesmeister.orbitandchill.data.** { *; }
-keep class com.julesmeister.orbitandchill.auth.** { *; }
-keep class com.julesmeister.orbitandchill.service.AstroCalculationService { *; }
-keep class com.julesmeister.orbitandchill.service.ChartRenderingService { *; }
-keep class com.julesmeister.orbitandchill.service.BiWheelChartService { *; }

-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}

-keep class io.github.cosinekitty.astronomy.** { *; }

-keep class com.google.gson.** { *; }
-keepclassmembers,allowobfuscation class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }
-dontwarn okhttp3.**

-keep class com.itextpdf.** { *; }
-dontwarn com.itextpdf.**
-dontwarn org.slf4j.**
-dontwarn org.bouncycastle.**
-dontwarn org.spongycastle.**

-keep class org.maplibre.** { *; }
-dontwarn org.maplibre.**

-keep class com.google.android.gms.** { *; }
-keep class com.google.android.libraries.places.** { *; }
-dontwarn com.google.android.gms.**

-keep class androidx.glance.** { *; }
-keep class androidx.work.** { *; }

-keep class com.android.billingclient.** { *; }
-dontwarn com.android.billingclient.**

-keep class dev.turingcomplete.** { *; }
