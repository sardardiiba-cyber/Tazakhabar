# ماتریس قابلیت‌ها و نقشهٔ شواهد APK مرجع

این سند قابلیت‌های قابل مشاهده در تحلیل ایستای APK را از قابلیت‌هایی که هنوز فقط فرضیه‌اند جدا می‌کند. «شواهد DEX» یعنی نام کلاس/مدل/رشته در بسته دیده شده؛ این موضوع به‌تنهایی اجرای موفق قابلیت را اثبات نمی‌کند.

## درجه‌بندی
- **قوی (ایستایی):** چند مدل/عملیات مرتبط یا موجودیت‌های پایگاه داده دیده شده‌اند.
- **متوسط (ایستایی):** نام مدل یا رشتهٔ مرتبط دیده شده، اما مسیر کامل روشن نیست.
- **ضعیف/نامعلوم:** نشانهٔ محدود؛ نیازمند مشاهدهٔ برنامه است.
- **تأییدنشدهٔ اجرایی:** هیچ موردی در این سند به‌معنی آزمون runtime نیست.

## ماتریس

| حوزه | شواهد نام‌گذاری‌شده در APK | برآورد اطمینان ایستا | موارد باز |
|---|---|---:|---|
| فید و خبرها | PostsResponse, PostResponse, PostDetailsResponse, SearchPostBody | قوی | ترتیب فید، pagination، فیلترها و طراحی واقعی |
| دسته‌ها و کاشی‌ها | TileResponse, TileSubCatResponse, TileSortResponse؛ TileEntity, TilePriorityEntity, TileSubCatEntity | قوی | ترتیب/ویرایش دسته‌ها و تعاملات UI |
| جزئیات و رسانهٔ خبر | PostGalleryResponse, PostMediaAlbumResponse, PostBannerResponse, PostCarouselResponse, PostCarouselsResponse | قوی | نوع رسانه، ترتیب گالری و autoplay |
| دیدگاه و پاسخ | PostCommentResponse, AddPostCommentResponse, PostCommentReplyResponse, ProfilePostCommentResponse | قوی | ورود اجباری، moderation و گزارش runtime |
| نظرسنجی/پرسش | PostPollResponse, PostQuestionResponse, PostOptionResponse | متوسط | نحوهٔ نمایش و ثبت رأی |
| پسندیدن و نشان‌کردن | SyncLikeResponse, SyncBookmarkResponse, PostBookmarkBody؛ IsLikedPostEntity, IsBookmarkedPostEntity | قوی | همگام‌سازی آنلاین/آفلاین و conflict |
| پروفایل | ProfileResponse, ProfileSummaryResponse, EditProfileBody, ProfileLevelResponse؛ ProfileEntity | قوی | فیلدها، تصویر و سطوح دسترسی |
| ورود و توکن | SendOtpBody/Response, VerifyOtpResponse, RefreshTokenResponse | قوی | endpoint، محدودیت نرخ و جریان امن احراز هویت |
| چت | ChatResponse, ChatMessageResponse, CreateChatBody, SendChatMessageBody, MuteChatBody, LeaveChatBody, BlockChatUserBody, UnBlockChatUserBody؛ موجودیت‌های Chat | قوی | realtime transport، UI و سیاست نگهداری پیام |
| آب‌وهوا | WeatherResponse, WeatherCityResponse, WeatherDailyForecastResponse, WeatherHourlyForecastResponse؛ موجودیت‌های شهر/پیش‌بینی | قوی | منبع داده، مکان‌یابی و refresh |
| اعلان و تنظیمات | SendFcmTokenBody, ProfileNotificationResponse, NotifyTopicResponse, GlobalConfigResponse | متوسط تا قوی | کانال‌ها، opt-in و رفتار اعلان |
| به‌روزرسانی | ChangeLogResponse, UpdateResponse, UpdatesResponse | متوسط | اجبار/اختیار به‌روزرسانی و مقصد دانلود |
| تبلیغات/بنر | PostAdResponse, PostAdsResponse, PopupAdResponse, PopupAdsResponse | قوی | جایگاه، frequency cap و SDKهای فعال |
| پخش و دانلود رسانه | Media3/ExoPlayer، MusicPlayerService، DownloadManager/DownloadService و عملیات add/pause/resume/remove | قوی برای وجود زیرساخت | فرمت‌ها، صفحهٔ پلیر، مقصد فایل و دانلود واقعی |
| cache محلی | Room و موجودیت‌های خبر/پروفایل/چت/آب‌وهوا/کاشی | قوی برای وجود مدل‌های محلی | سیاست cache، مهاجرت و رفتار offline |

## نقشهٔ صفحه‌ها (فرضیهٔ قابل آزمون)
1. خانه/فید خبرها
2. دسته‌ها و زیر‌دسته‌ها
3. جست‌وجو
4. جزئیات خبر (گالری، رسانه، نظرسنجی، دیدگاه‌ها)
5. نشان‌شده‌ها
6. پروفایل و ویرایش پروفایل
7. ورود با OTP
8. گفت‌وگوها، صفحهٔ پیام و تنظیمات/مسدودسازی
9. آب‌وهوا، انتخاب شهر و پیش‌بینی
10. تنظیمات اعلان و موضوعات دنبال‌شده
11. پخش‌کننده و مدیریت دانلود

این فهرست، نقشهٔ دامنه‌ای برای برنامه‌ریزی بازسازی است؛ ترتیب منوها و وجود یک صفحهٔ مستقل برای هر مورد هنوز با مشاهدهٔ UI مرجع تأیید نشده است.

## قواعد بازسازی
- قابلیت‌های بالا پیش از بررسی UI حذف نشوند؛ اما قابلیت‌های تأییدنشده به‌صورت قطعی/فعال نمایش داده نشوند.
- API و دامنهٔ سرور از روی نام مدل حدس زده نشود.
- هیچ توکن، کلید، شناسهٔ خصوصی یا اطلاعات حساب از APK بازاستفاده نشود.
- هر صفحه پیش از ادعای تطابق بصری باید با تصویر مرجع و viewport ثبت‌شده مقایسه شود.
