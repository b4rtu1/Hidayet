# Hidayet

Sakin ve duyarlı bir İslami günlük kullanım arayüzü. Kur’an metni ve Diyanet Türkçe meali AlQuran Cloud API’den; namaz vakitleri AlAdhan API’den yüklenir. Uygulama kutsal metni yerel dosyada kopyalamaz veya yeniden oluşturmaz.

## Açma

`index.html` dosyasını açın. Konum ve cihaz pusulası özellikleri için HTTPS veya `localhost` üzerinden servis edin. Tarayıcı konum izni istediğinde onay vermeniz gerekir.

## Veri kaynakları

- Arapça Kur’an metni: `quran-uthmani` edition.
- Türkçe meal: `tr.diyanet` edition.
- Sesli tilavet: Mescid-i Haram İmamları'nın önceden kaydedilmiş ayet MP3’leri AlQuran Cloud CDN üzerinden oynatılır; uygulama ses üretmez.
- Tefsir: API kataloğunda Türkçe edition varsa sure ekranında gösterilir; bulunamazsa uygulama bunu açıkça belirtir.
- Namaz vakitleri: AlAdhan API, Diyanet Türkiye yöntemi (method 13).
- Kıble açısı: konum koordinatlarından Kâbe koordinatlarına doğru hesaplanır.

API verilerinin sunulabilirliği ve lisans koşulları ilgili servislerin şartlarına bağlıdır. Namaz vakitlerini yerel dini otoritenizin takvimiyle karşılaştırın.

## Windows başlatıcısı

`Hidayet.exe`, yanındaki `index.html` dosyasını varsayılan tarayıcıda açar. Çalışması için `Hidayet.exe` dosyasını `index.html` ile aynı klasörde tutun. Masaüstü kısayolu bu başlatıcıya yönelir.

## iPhone’da kullanma

Uygulama PWA olarak ana ekrana eklenmeye hazırdır. iPhone’da siteyi Safari ile HTTPS adresinden açıp Paylaş → Ana Ekrana Ekle adımlarını izleyin. Kıble pusulası için konum ve hareket/yön sensörü izinlerini verin. `file://` adresiyle veya yalnızca masaüstü klasöründen iPhone’da kullanılamaz; herkese açık HTTPS yayın adresi gerekir.

Service worker uygulamanın arayüz dosyalarını çevrimdışı saklar. Ayet, vakit ve ses verileri internet bağlantısı gerektirir.

### GitHub Pages yayını

Projeyi bir GitHub deposuna gönderin. `.github/workflows/pages.yml` her push işleminde statik siteyi GitHub Pages’e yayınlar. Depoda **Settings → Pages → Build and deployment → Source → GitHub Actions** seçin. Actions çalışması tamamlanınca depo sayfasında verilen HTTPS adresini iPhone Safari’de açıp **Paylaş → Ana Ekrana Ekle** seçin.
