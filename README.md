# Monte Carlo Algoritması ile Büyük Veri Kümesinde Olasılıksal Arama Analizi

Bu proje, Kırklareli Üniversitesi Yazılım Mühendisliği Bölümü kapsamında, büyük veri setleri içerisinde "özel" bir elemanın tespit edilmesinde kullanılan **Monte Carlo** randomize algoritma yaklaşımının deneysel olarak ispatlanması amacıyla geliştirilmiştir.

## 📌 Proje Özeti
Proje, 1.000.000 ($10^6$) elemanlı rastgele üretilmiş bir dizi içerisinde, belirli bir hedef değerin (özel eleman) olasılıksal olarak bulunmasını simüle eder. Öğrenci numarasına göre belirlenen kriterler doğrultusunda **Monte Carlo Yaklaşımı** kullanılmış ve algoritmanın hata payı ile zaman karmaşıklığı analiz edilmiştir.

## 🛠 Teknik Parametreler
- **Algoritma Tipi:** Monte Carlo (Sınırlı iterasyonda olasılıksal sonuç)
- **Veri Hacmi ($n$):** 1.000.000
- **Seed Değeri:** 24000018 (Öğrenci numarası baz alınmıştır)
- **Hedef İterasyon ($k$):** 2000
- **Çalıştırma Sayısı:** 100 (İstatistiksel doğrulama için)

## 📊 Teorik Hesaplamalar
Monte Carlo algoritması, sınırlı iterasyon sonunda hedefi bulamazsa "hata" yapar. Teorik hata olasılığı şu formülle hesaplanır:

$$P(\text{error}) = (1 - p)^k$$

*Burada:*
- **$p$:** Hedef elemanın dizide bulunma olasılığı ($1.000 / 1.000.000 = 0.001$)
- **$k$:** İterasyon sayısı ($2000$)
- **Teorik Hata Oranı:** ~%13.5 (0.1352)

## 🚀 Analiz Sonuçları
Algoritma 100 kez ardışık olarak çalıştırılmış ve elde edilen veriler teorik hesaplamalarla karşılaştırılmıştır:
- **Deneysel Hata Oranı:** Algoritmanın 100 denemede hedefi bulamadığı durumların oranı.
- **Zaman Analizi:** Rastgeleliğin çalışma süresi üzerindeki etkisi ve standart sapma değerleri nanosaniye cinsinden hesaplanmıştır.

## 💻 Kurulum ve Çalıştırma
Projeyi yerel makinenizde çalıştırmak için:

1. Depoyu klonlayın:
   ```bash
   git clone [https://github.com/kullaniciadi/MonteCarlo-BigData-Search.git](https://github.com/kullaniciadi/MonteCarlo-BigData-Search.git)

