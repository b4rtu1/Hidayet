# Hidayet — Google Play hazırlık notları

## Paket

- Application ID: `com.hidayet.app`
- Sürüm: `1.0.0` (`versionCode 1`)
- Minimum Android: 7.0 / API 24
- Hedef API: 36
- Yüklenecek dosya: `app/build/outputs/bundle/release/app-release.aab`
- İmzalama: Play App Signing için yeni `hidayet-upload` upload key. Anahtar ve parolası `upload-key.jks` ile `upload-key-credentials.txt` dosyalarında; ikisi de `.gitignore` içinde.
- Reklam: Google’ın resmi test App ID’si ve banner ID’si. Kapalı test için uygundur; canlı reklam geliri sağlamaz.

## Önerilen mağaza metni

**Uygulama adı**

Hidayet

**Kısa açıklama**

Kur’an-ı Kerim, kıble pusulası ve konumuna göre namaz vakitleri.

**Tam açıklama**

Hidayet, günlük ibadetlerin için Kur’an-ı Kerim, kıble pusulası ve namaz vakitlerini bir araya getirir.

• Kur’an-ı Kerim: Arapça metin ve Türkçe meal.
• Kıble pusulası: cihazının yön sensörüyle kıble yönünü bul.
• Namaz vakitleri: bulunduğun konuma göre günlük vakitleri görüntüle.
• Tilavet: ayet ses kayıtlarını dinle.

Konum, konum tabanlı namaz vakitlerini almak ve kıble yönünü hesaplamak istediğinde kullanılır. Kur’an verisi, namaz vakitleri ve ses kayıtları internet bağlantısı gerektirir.

## Play Console’da tamamlanacaklar

1. Geliştirici hesabını oluştur ve Google’ın kimlik/iletişim doğrulamasını tamamla.
2. Yeni uygulama aç, Play App Signing’i etkinleştir ve imzalı AAB’yi yükle.
3. Gizlilik politikası URL’si: `https://b4rtu1.github.io/Hidayet/privacy-policy.html` (GitHub Pages’te HTTP 200 ile erişilebilir).
4. Mağaza görselleri ekle: hazır simge `store-assets/store-icon.png`, hazır feature graphic `store-assets/feature-graphic.png` ve 2–8 gerçek telefon ekran görüntüsü.
5. İçerik derecelendirmesi, hedef kitle, reklam içerdiği ve Data safety beyanlarını doldur. Hedef kitleyi uygulamanın gerçekten hedeflediği yaşlara göre seç.

Data safety formunda AdMob SDK’sının verilerini de beyan et. GMA Next-Gen SDK dokümanında otomatik toplanıp paylaşılan gruplar yaklaşık konum, uygulama etkileşimleri, tanılama bilgileri ve cihaz/hesap kimlikleridir; amaçlar reklam, analiz ve sahteciliği önlemedir. Uygulama ayrıca isteğe bağlı konum bilgisini namaz vakitleri için AlAdhan’a gönderir. Son beyanı Play Console’daki form ve [Google’ın güncel SDK açıklaması](https://developers.google.com/admob/android/next-gen/privacy/play-data-disclosure) ile karşılaştır.

## Yayın engeli

Play Console hesabı henüz yok. Yeni bir kişisel geliştirici hesabı açılırsa Google, üretim erişimi başvurusundan önce en az 12 testçinin kapalı teste kesintisiz 14 gün katılmasını şart koşuyor. Bu yüzden yeni kişisel hesapla bu gece herkese açık üretim yayını mümkün değil; hesap açıldıktan sonra iç/kapalı test başlatılabilir. Organizasyon hesabında bu kişisel hesap testi şartı aynı şekilde uygulanmıyor, ancak hesap doğrulaması ve Play incelemesi yine gerekiyor.
