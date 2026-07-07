# UI ve API Test Otomasyonu Projesi

## Proje Amacı
Bu depo, i2i Academy müfredatı kapsamında tamamlanan kapsamlı bir test otomasyonu ödevinin kaynak kodlarını içermektedir. Projenin temel amacı; Web UI otomasyonu, API testleri ve stres testleri alanındaki yetkinliği gösteren pratik bir test altyapısı (framework) oluşturmaktır.

## Proje Kapsamı
Proje üç ana otomatik test modülüne ayrılmıştır:

1. **Web UI Otomasyonu:** Örnek bir e-ticaret uygulamasının güvenli giriş (login) akışını otomatize etmek, element bulucuları (locator) doğrulamak ve kullanıcı arayüzü etkileşimlerini yönetmek için Selenium WebDriver kullanılmıştır.
2. **API Otomasyonu:** `GET` ve `POST` HTTP isteklerini yürütmek ve doğrulamak için REST Assured kullanılmış; sunucu yanıt durum kodları (200 OK, 201 Created) ve JSON veri (payload) yapıları başarılı bir şekilde test edilmiştir.
3. **Performans ve Stres Testi:** Bir Nginx sunucusu sahte (dummy) hedef uç nokta olarak yapılandırılmış ve sunucunun yoğun yük altındaki davranışını gözlemlemek amacıyla yüksek eşzamanlı kullanıcı (thread) sayısına sahip bir Apache JMeter Test Planı uygulanmıştır.

## Kullanılan Teknolojiler (Tech Stack)
* **Programlama Dili:** Java 17
* **Proje Yönetim Aracı:** Maven
* **UI Test Aracı:** Selenium WebDriver (v4.20.0+)
* **API Test Aracı:** REST Assured
* **Test Çalıştırıcı (Runner):** JUnit 5
* **Performans Testi:** Apache JMeter, Nginx (Dockerized)

## Not
Ödev yönergeleri gereğince, bu depo yalnızca temiz kod (clean code) prensiplerini ve test yapılandırmalarını sergilemek üzere tasarlanmıştır. Test yürütme çıktıları, JMeter grafikleri ve dökümantasyon ekran görüntüleri kurum içi değerlendirme sistemi üzerinden ayrıca teslim edilmiş olup bu depoda yer almamaktadır.
