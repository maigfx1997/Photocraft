# تجهيز PhotoCraft لنظام Android 9+

هذا مجلد تغليف Android أولي لمشروع PhotoCraft الأصلي. الحد الأدنى المحدد هو Android 9 / API 28.

## مهم
- التطبيق يستخدم نسخة PhotoCraft WebAssembly المعبأة داخل APK؛ لا يحتاج اتصالاً بالإنترنت عند التشغيل بعد البناء.
- هذا ليس APK جاهزاً بعد. يجب أولاً بناء نسخة الويب من مصدر PhotoCraft، ثم تضمين ملفاتها في `app/src/main/assets/www`.
- لم يتم اختبار توافق واجهة PhotoCraft أو أداء محرر الصور على أجهزة Android. المشروع الأصلي يعلن دعم الويب والمتصفحات الحديثة، وليس تطبيق Android أصلياً.

## بناء APK
1. انسخ هذا المجلد إلى جذر مستودع PhotoCraft وسمّه `android`.
2. ادفع المستودع إلى GitHub.
3. من تبويب Actions شغّل workflow باسم **Build PhotoCraft APK**.
4. نزّل artifact باسم `PhotoCraft-Android9-debug-apk` ثم استخرج `app-debug.apk`.

يمكن أيضاً تنفيذ خطوات workflow محلياً على جهاز مجهز بـ Rust وAndroid/Gradle.

## ملاحظات فنية
- يستخدم WebViewAssetLoader لتقديم الملفات المضمّنة من أصل محلي آمن.
- لا توجد صلاحية INTERNET في AndroidManifest، ولا يطلب التطبيق اتصالاً بالشبكة.
- minSdk = 28 (Android 9).
- بعض عمليات فتح/حفظ الملفات أو ميزات اللمس والقلم قد تحتاج تكييفاً إضافياً لتجربة هاتف مكتملة.
