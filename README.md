# حاسبة الشيفتات (Shift Calculator Mobile App)

تطبيق أندرويد أصلي (`com.cafeteria.shiftcalculator`) يغلف حاسبة الشيفتات للكافتيريات (`LG` - `G` - `M` - `4th floor`) للعمل **بدون إنترنت بالكامل** مع الأيقونة المخصصة ودعم النسخ المباشر والمشاركة عبر واتساب.

## المميزات
- **أيقونة مخصصة متكاملة** (Adaptive Icon + Legacy Icons لجميع كثافات الشاشات `mdpi` إلى `xxxhdpi`).
- **عمل كامل بدون إنترنت**: خط Cairo (`woff2`) وملفات Tailwind CSS مجمّعة محلياً داخل التطبيق.
- **حفظ تلقائي مستمر**: حفظ البيانات محلياً عبر `WebViewAssetLoader` + `DOM Storage`.
- **نسخ ومشاركة أصلية للأندرويد**: جسر `AndroidBridge` للنسخ الفوري إلى الحافظة وفتح واتساب مباشرة (مع قائمة المشاركة كبديل إذا لم يكن واتساب مثبتاً).
- **دعم حواف الشاشة ولوحة المفاتيح**: معالجة `WindowInsets` متوافقة مع Android 7 حتى Android 15+.
- **نسخة ويب PWA إضافية**: متوفرة في مجلد [`web/`](web/index.html) للتثبيت على iPhone عبر Safari («إضافة إلى الشاشة الرئيسية»).

## البناء والاختبار
```bash
./gradlew testDebugUnitTest assembleDebug assembleRelease
```
