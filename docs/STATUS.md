# وضعیت پروژه Tazakhabar

## شاخه و مخزن
- مخزن: `sardardiiba-cyber/Tazakhabar`
- شاخهٔ کاری: `reconstruction`
- شاخهٔ `main` دست‌نخورده باقی می‌ماند.

## مرحلهٔ تحلیل APK
- [x] شناسایی package/version/SDK از Manifest
- [x] رمزگشایی Manifest باینری و ثبت Activity، Service، Receiver، Provider، intent-filter و مجوزها
- [x] استخراج مدل‌های شبکه و موجودیت‌های محلی از رشته‌های DEX
- [x] بررسی بصری 189 منبع تصویری با ابعاد قابل توجه
- [x] ثبت محدودیت‌های شواهد ایستا و نقشهٔ قابلیت‌ها
- [ ] decode کامل `resources.arsc` و نگاشت resource ID به نام/متن
- [ ] مشاهدهٔ runtime و ثبت نقشهٔ واقعی صفحه‌ها
- [ ] استخراج دقیق endpointها از مستندات مجاز یا مشاهدهٔ کنترل‌شده

## یافتهٔ جدید این نوبت
- نام مدل‌های تکمیلی خبر، گالری، carousel، نظرسنجی، چت، OTP، تنظیمات و آب‌وهوا استخراج شد.
- موجودیت‌های Room مرتبط با چت، نشان‌کردن، پسندیدن، پروفایل، کاشی‌ها و پیش‌بینی آب‌وهوا مشاهده شدند.
- ماتریس قابلیت‌ها در `docs/FEATURE_MATRIX.md` ثبت شد.
- ابزارهای `adb`, `emulator`, `aapt`, `aapt2`, `apkanalyzer`, `apktool` و Gradle محلی در محیط حاضر نبودند؛ دریافت ابزار از شبکه نیز به‌دلیل خطای DNS ممکن نشد. پس decode منابع و runtime test در این محیط انجام نشده است.

## برنامهٔ مستقل
- [x] اسکلت Kotlin + Jetpack Compose
- [x] CI برای ساخت Debug APK
- [x] اجرای موفق CI شمارهٔ `52024613232`
- [ ] Gradle Wrapper و build کاملاً self-contained
- [ ] پیاده‌سازی صفحه‌های واقعی بر اساس شواهد بصری
- [ ] unit/UI tests و lint
- [ ] نصب و آزمون روی دستگاه واقعی
- [ ] مقایسهٔ بصری با APK مرجع

## آخرین APK آزمایشی شناخته‌شده
- مسیر محلی نشست قبلی: `/mnt/data/Tazakhabar-debug.apk`
- SHA-256: `3940a220978b7de51ff6f2fb110da5a49879aeb69e8aee21b485c00cefb4212e`
- این فایل build اسکلت اولیه است، نه بازسازی کامل و نه نسخهٔ آزمون‌شده روی گوشی.

## اسناد
- `docs/REVERSE_ENGINEERING.md`
- `docs/FEATURE_MATRIX.md`
- `docs/ARCHITECTURE.md`
- `docs/TEST_PLAN.md`
