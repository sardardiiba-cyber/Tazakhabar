# گزارش مهندسی معکوس APK — نسخهٔ پایه

## 1. محدوده و روش
فایل مرجع `base.apk` با اندازهٔ 10,772,842 بایت در دسترس است. این گزارش بر مبنای بررسی ایستای بسته، فهرست فایل‌ها، کتابخانه‌های همراه، نام‌فضاها و رشته‌های قابل مشاهده تهیه شده است. این مرحله به‌تنهایی جایگزین اجرای برنامه، تحلیل ترافیک مجاز یا بررسی همهٔ مسیرهای رابط نیست.

SHA-256 ثبت‌شده برای فایل مرجع: `0849ecd7056159256de932bcd5c7a69ae4b4412115e7dfd0a80668767441eeea`

شناسهٔ بستهٔ شناسایی‌شده: `com.khorasannews.latestnews`

## 2. فناوری‌های مشاهده‌شده
- Kotlin و Jetpack Compose
- AndroidX Media3 / ExoPlayer
- Room و DataStore
- Firebase Cloud Messaging و Crashlytics
- Glide
- SDKهای تبلیغاتی از جمله Adivery
- فونت Vazir-Regular در assets
- فایل‌های DEX: `classes.dex` و `classes2.dex`
- کتابخانه‌های native برای arm64-v8a، armeabi-v7a، x86 و x86_64

نسخهٔ Android Gradle Plugin درج‌شده در metadata بسته: 8.12.1. این مورد نسخهٔ دقیق Kotlin یا Gradle Wrapper پروژهٔ اصلی را اثبات نمی‌کند.

## 3. قابلیت‌های قابل استنباط

| حوزه | شواهد ایستا | اطمینان فعلی | اقدام لازم |
|---|---|---:|---|
| اخبار و فهرست مطالب | نام‌فضاها و رشته‌های مرتبط با خبر/مطالب | متوسط | مشاهدهٔ صفحه و جریان بارگیری |
| دسته‌بندی | نمادها و رشته‌های دسته/خانه | متوسط | ثبت ترتیب و رفتار دسته‌ها |
| جزئیات خبر | نمادها و رشته‌های post/detail | متوسط | بررسی اجزای صفحه |
| جست‌وجو | رشته‌ها و نمادهای جست‌وجو | متوسط | آزمون جست‌وجوی واقعی |
| پسندیدن، دیدگاه، گزارش و نشان‌کردن | رشته‌ها/نمادهای مرتبط | متوسط | بررسی نیاز به ورود و پاسخ سرور |
| پروفایل و اعلان‌ها | کلاس‌ها/رشته‌های کاربری و اعلان | متوسط | بررسی مسیرها و مجوزها |
| ورود و OTP پیامکی | نشانه‌های login و OTP | متوسط | بررسی امن و بدون ارسال پیامک واقعی |
| گفت‌وگو و مسدودسازی | نام‌فضاها و رشته‌های chat | متوسط | بررسی نقش‌ها و جریان پیام |
| آب‌وهوا و پیش‌بینی ساعتی | نام‌فضاها و رشته‌های weather | متوسط | شناسایی منبع و نمایش |
| پخش رسانه و پس‌زمینه | وابستگی Media3/ExoPlayer | متوسط | شناسایی نوع رسانه و کنترل‌ها |
| دانلود و آفلاین | نشانه‌های پراکندهٔ دانلود | پایین | اثبات از طریق اجرای برنامه |
| اعلان پوش | Firebase Messaging | متوسط | بررسی ثبت توکن و کانال‌ها |

**تذکر:** وجود کتابخانه یا رشته به معنی فعال‌بودن قابلیت در نسخهٔ اجرایی نیست.

## 4. معماری قابل استنباط
ساختار بازسازی به‌صورت ماژولار پیشنهاد می‌شود:
- `core`: اجزای مشترک، طراحی، شبکه و پایگاه داده
- `data`: مدل‌های انتقال داده، repositoryها و منابع داده
- `domain`: مدل‌ها و موارد کاربرد مستقل از UI
- `feature`: صفحه‌ها و جریان‌های کاربری مانند home، post، profile، weather، chat و authentication

این ساختار پیشنهاد بازسازی است و ادعا نمی‌کند ساختار دقیق سورس اصلی همین بوده است.

## 5. مواردی که هنوز اثبات نشده‌اند
- ترتیب دقیق صفحه‌ها، منوها، تب‌ها و تعاملات
- رنگ‌ها، فاصله‌ها، آیکون‌ها، تصاویر و انیمیشن‌های دقیق
- APIها، دامنه‌ها، مدل پاسخ و روش احراز هویت
- رفتار دقیق OTP، پیام‌رسانی، دانلود و حالت آفلاین
- مجوزها، deep linkها و سرویس‌های پس‌زمینه
- جزئیات نسخه و پیکربندی همهٔ SDKها

## 6. محدودیت‌ها و ملاحظات
این بازسازی مستقل است. کد اختصاصی، اسرار، کلیدهای API، توکن‌ها یا داده‌های خصوصی از APK استخراج و بازاستفاده نمی‌شوند. سرویس‌های سمت سرور فقط از طریق رابط‌های مجاز و در صورت دسترسی قانونی به مشخصات آن‌ها جایگزین می‌شوند.

## 8. یافته‌های تکمیلی از رشته‌ها و ساختار DEX
در بررسی عمیق‌تر رشته‌های دو فایل DEX، نام مدل‌ها و پیام‌های خطای مرتبط با عملیات زیر دیده شد. این شواهد از شناسایی API client و مدل‌های داده پشتیبانی می‌کنند، اما مسیر HTTP دقیق و ترتیب اجرای درخواست‌ها را ثابت نمی‌کنند.

### عملیات شبکه‌ای که نام آن‌ها دیده شده
- خبرها: دریافت فهرست، دریافت جزئیات، جست‌وجو، تبلیغات/بنر/کاروسل مرتبط با پست
- دیدگاه‌ها: دریافت دیدگاه‌ها، افزودن دیدگاه، پاسخ دیدگاه و گزارش دیدگاه
- نشان‌کردن: دریافت فهرست مطالب نشان‌شده و افزودن/حذف نشان
- حساب: دریافت پروفایل، خلاصهٔ پروفایل، ویرایش پروفایل و تصویر پروفایل
- احراز هویت: ارسال OTP، تأیید OTP و ارسال FCM token
- گفت‌وگو: دریافت فهرست گفت‌وگوها، پیام‌ها، تنظیمات، ایجاد/ترک/بی‌صداکردن گفت‌وگو، مسدود/رفع‌مسدودی کاربر و ارسال پیام
- آب‌وهوا: دریافت وضعیت، پیش‌بینی روزانه و ساعتی و خبرهای آب‌وهوایی
- پیکربندی: دریافت تنظیمات عمومی، اعلان‌های پروفایل، changelog و اطلاعات به‌روزرسانی

### مدل‌های دادهٔ قابل مشاهده
نام مدل‌هایی مانند `PostsResponse`، `PostDetailsResponse`، `PostCommentResponse`، `BookmarkedPostsResponse`، `ProfileResponse`، `ProfileSummaryResponse`، `SendOtpBody`، `VerifyOtpResponse`، `ChatMessageResponse`، `WeatherResponse`، `WeatherDailyForecastResponse` و `WeatherHourlyForecastResponse` در DEX دیده می‌شود.

### میزبان‌های وب مشاهده‌شده
- `akharinkhabar.ir` به‌عنوان دامنهٔ وب‌سایت مرتبط با برنامه در رشته‌های DEX دیده می‌شود.
- زیر‌دامنه‌های `gamification.akharinkhabar.ir` و `sport.akharinkhabar.ir` نیز در رشته‌ها دیده شده‌اند.
- وجود این رشته‌ها به‌تنهایی ثابت نمی‌کند که همهٔ APIهای برنامه روی این میزبان‌ها هستند یا در حال حاضر در دسترس‌اند.
- رشته‌های مربوط به سرویس‌های تبلیغاتی، تحلیل خطا و Firebase نیز در بسته وجود دارند؛ آن‌ها جزو قابلیت‌های محتوایی اصلی بازسازی محسوب نمی‌شوند.

### دانلود رسانه
در DEX نمادهای Media3 DownloadManager/DownloadService، عملیات افزودن/توقف/ادامه/حذف دانلود و ساختار ذخیرهٔ وضعیت دانلود دیده می‌شود. همچنین سرویس `MusicPlayerService` و مدل‌های مربوط به پخش رسانه شناسایی شده‌اند. این شواهد نسبت به مرحلهٔ قبلی، وجود زیرساخت دانلود رسانه را با اطمینان بیشتری پشتیبانی می‌کنند؛ با این حال، نوع دقیق فایل‌های قابل دانلود و مسیر UI هنوز نیازمند مشاهده است.

### منابع بسته
فهرست ZIP شامل 920 فایل XML، 413 فایل PNG، 16 فایل WebP، چهار فایل TTF و یک فایل MP3 در مسیرهای منابع/دارایی‌هاست. این آمار شمارش فایل‌های بسته است و به‌تنهایی مشخص نمی‌کند کدام تصویر یا صدا متعلق به UI اصلی است؛ بسیاری از منابع می‌توانند متعلق به کتابخانه‌های ثالث باشند.

## 9. مواردی که همچنان به بررسی ابزارمحور نیاز دارند
- بازخوانی کامل AndroidManifest باینری برای استخراج مجوزها، activity/service/receiver/providerها و intent-filterها
- نگاشت resource IDها به نام‌ها و متن‌های واقعی با ابزار سازگار با Android resources
- مشاهدهٔ صفحه‌های واقعی برنامه و ثبت جریان ناوبری
- تعیین قراردادهای API فقط از طریق مستندات مجاز یا اجرای مشاهده‌ای کنترل‌شده؛ از بازاستفادهٔ توکن‌ها/کلیدهای خصوصی داخل بسته خودداری شود
- آزمون واقعی دانلود، پخش پس‌زمینه، OTP و گفت‌وگو در محیط مجاز و بدون ارسال ناخواسته پیام

## 10. گام‌های بعدی
1. استخراج دقیق manifest، مجوزها، activityها و منابع متنی/تصویری.
2. ثبت نقشهٔ صفحه‌ها و حالت‌های تعاملی با مشاهدهٔ برنامهٔ مرجع.
3. تکمیل مدل دامنه و قراردادهای repository.
4. پیاده‌سازی تدریجی صفحه‌ها و اتصال منابع دادهٔ جایگزین.
5. ساخت APK و اجرای آزمون‌های نصب، پیمایش، پایداری و آفلاین.


## 11. رمزگشایی AndroidManifest.xml

Manifest باینری با parser سازگار با ساختار AXML خوانده شد. این بخش اکنون شواهد مستقیم‌تری از اجزای اعلام‌شدهٔ برنامه ارائه می‌کند.

### مشخصات نسخه
- package: `com.khorasannews.latestnews`
- versionName: `10.4.1`
- versionCode: `40500615`
- minSdkVersion: `23`
- targetSdkVersion: `36`
- compileSdkVersion: `36`

### اجزای اصلی برنامه
- Application class: `com.khorasannews.latestnews.LatestNewsApplication`
- Launcher Activity: `com.khorasannews.latestnews.ui.MainActivity`
- Activity اصلی در حالت portrait ثبت شده است.
- برای MainActivity فیلترهای `MAIN/LAUNCHER` و `VIEW` تعریف شده‌اند.
- deep linkهای وب با schemeهای HTTP و HTTPS و hostهای `akharinkhabar.ir` و `www.akharinkhasbar.ir` در Manifest ثبت شده‌اند. توجه: مقدار دوم دقیقاً به همین شکل در APK وجود دارد و ممکن است اشتباه تایپی باشد؛ نباید بدون آزمون آن را اصلاح‌شده فرض کرد.
- FileProvider با authority برابر `com.khorasannews.latestnews.provider` ثبت شده است.

### سرویس‌ها و گیرنده‌های مهم
- `com.khorasannews.latestnews.notification.FirebaseService` برای پیام‌های Firebase.
- `com.khorasannews.core.music.player.service.MusicPlayerService` با foregroundServiceType رسانه و action مربوط به Media3 SessionService.
- `com.khorasannews.core.otp.listener.OtpListenerReceiver` برای SMS Retriever.
- اجزای دیگر Firebase، WorkManager، Room و SDKهای ثالث نیز در Manifest ثبت شده‌اند.

### مجوزهای مشاهده‌شده
`INTERNET`, `POST_NOTIFICATIONS`, `READ_PHONE_STATE`, `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_MEDIA_PLAYBACK`, `ACCESS_NETWORK_STATE`, `WAKE_LOCK`, `ACCESS_WIFI_STATE`, `CHANGE_WIFI_STATE`, `RECEIVE_BOOT_COMPLETED` و چند مجوز مرتبط با Google Play Services/تبلیغات/Firebase.

وجود مجوز در Manifest الزاماً به معنی درخواست runtime یا استفادهٔ قطعی در همهٔ دستگاه‌ها نیست. همچنین مجوزهایی مانند `READ_PHONE_STATE` باید در بازسازی مستقل از نظر ضرورت و حداقل‌سازی دوباره ارزیابی شوند.

### تنظیمات امنیتی قابل توجه
- `allowBackup=false`
- `usesCleartextTraffic=true`
- networkSecurityConfig به یک resource اشاره می‌کند که هنوز decode نشده است.
- `MainActivity` و چند سرویس/گیرنده exported هستند؛ امنیت مسیرهای ورودی و کنترل مجوزها باید در مرحلهٔ پیاده‌سازی مستقل بررسی شود.

## 12. بازبینی منابع تصویری

از میان منابع تصویری با ابعاد قابل‌توجه، 189 تصویر غیر-nine-patch در contact sheet بررسی بصری شدند. مجموعه شامل آیکون‌های پخش/توقف/بعدی/قبلی، کنترل‌های رسانه، چند آیکون عمومی و تکرارهایی از نشان/لوگوی تصویری برنامه است. به‌دلیل نام‌گذاری مبهم فایل‌ها و نبود نگاشت resource ID به نام resource، هنوز نمی‌توان همهٔ تصاویر را به صفحه یا قابلیت مشخصی نسبت داد. تصاویر کتابخانه‌های ثالث نیز در همین مجموعه وجود دارند.

## 13. وضعیت ابزارهای decode منابع

تلاش برای نصب Androguard در محیط تحلیل به‌دلیل نبود دسترسی شبکهٔ بستهٔ پایتون ناموفق بود. بنابراین Manifest با parser اختصاصی AXML خوانده شد، اما `resources.arsc` هنوز به‌طور کامل decode نشده است. متن‌های رابط، نام resourceها و mapping شناسه‌های آیکون به صفحه‌ها همچنان باز هستند.

## 14. وضعیت CI و علت شکست اولیه

GitHub Actions فعال است و دو اجرای اولیهٔ workflow ثبت شده‌اند. هر دو پیش از اجرای Gradle در مرحلهٔ `android-actions/setup-android` شکست خورده‌اند. لاگ اجرای دوم نشان می‌دهد action تلاش کرده بستهٔ قدیمی SDK با نام `tools` را نصب کند، اما SDK Manager پاسخ `Failed to find package 'tools'` داده است. بنابراین این شکست هنوز نتیجهٔ compile یا خطای Kotlin نیست و هیچ APKای تولید نشده است. Workflow برای حذف درخواست بستهٔ منسوخ اصلاح می‌شود و سپس باید اجرای تازه بررسی شود.

## 15. ماتریس تکمیلی قابلیت‌ها و داده‌های محلی

استخراج نام‌های کامل فضای نام اختصاصی `com.khorasannews` از رشته‌های DEX، علاوه بر مدل‌های شبکه، موجودیت‌های Room را نیز آشکار کرد. مواردی مانند `ChatEntity`، `ChatMessageEntity`، `BlockedChatUserEntity`، `IsBookmarkedPostEntity`، `IsLikedPostEntity`، `ProfileEntity`، `WeatherCityEntity`، `WeatherDailyForecastEntity`، `WeatherHourlyForecastEntity` و `TileEntity` در بسته دیده شدند. این موضوع وجود مدل‌های دادهٔ محلی برای چند دامنه را پشتیبانی می‌کند، اما سیاست cache و رفتار offline را ثابت نمی‌کند.

مدل‌های دیگری که در استخراج تکمیلی دیده شدند:
- کاشی/دسته: `TileResponse`, `TileSortResponse`, `TileSubCatResponse`
- رسانهٔ خبر: `PostGalleryResponse`, `PostMediaAlbumResponse`, `PostBannerResponse`, `PostCarouselResponse`, `PostCarouselsResponse`
- تعامل خبر: `PostPollResponse`, `PostQuestionResponse`, `PostOptionResponse`, `SyncLikeResponse`, `SyncBookmarkResponse`
- چت: `ChatResponse`, `MuteChatBody`, `LeaveChatBody`, `CreateChatBody`, `BlockChatUserBody`, `UnBlockChatUserBody`, `SendChatMessageBody`
- احراز هویت: `RefreshTokenResponse`, `SendOtpResponse`
- تنظیمات: `NotifyTopicResponse`, `PopupAdsResponse`, `GlobalConfigResponse`, `ProfileLevelResponse`

ماتریس تفصیلی و درجهٔ اطمینان در فایل `docs/FEATURE_MATRIX.md` ثبت شده است.

## 16. محدودیت ابزار و وضعیت رمزگشایی منابع
در محیط فعلی `adb`، `emulator`، `aapt`، `aapt2`، `apkanalyzer`، `apktool` و Gradle محلی یافت نشدند. بسته‌های Python متداول تحلیل APK نیز نصب نیستند. دسترسی شبکهٔ محیط کانتینر برای دریافت ابزار از GitHub برقرار نشد (حل نام دامنه ناموفق بود). بنابراین در این نوبت `resources.arsc` رمزگشایی نشده و نصب/اجرای APK مرجع هم ممکن نشد. این محدودیت به‌عنوان کار باز ثبت می‌شود، نه نتیجهٔ منفی دربارهٔ محتوای APK.
