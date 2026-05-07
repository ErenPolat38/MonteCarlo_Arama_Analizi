import java.util.Random;

public class MonteCarloAnalysis {
    // Öğrenci numarası Seed olarak kullanılıyor (Sonu 18)
    private static final long STUDENT_SEED = 24000018L;
    private static final int DATA_SIZE = 1000000; // 10^6 Veri Hacmi
    private static final int SPECIAL_COUNT = 1000; // Veri setindeki özel eleman adedi
    private static final int K_ITERATIONS = 2000; // Sınırlı iterasyon sayısı (k)
    private static final int RUN_COUNT = 100; // İstenen çalışma sayısı

    public static void main(String[] args) {
        Random random = new Random(STUDENT_SEED);
        int[] data = new int[DATA_SIZE];
        int targetValue = 73; // Aranacak özel koşul/eleman

        // 1. Dizi üretimi ve özel elemanların yerleştirilmesi
        for (int i = 0; i < DATA_SIZE; i++) {
            data[i] = random.nextInt(10000) + 100;
        }

        for (int i = 0; i < SPECIAL_COUNT; i++) {
            int randomIndex = random.nextInt(DATA_SIZE);
            data[randomIndex] = targetValue;
        }

        // 2. Teorik Hesabın Ekrana Yazdırılması
        double p = (double) SPECIAL_COUNT / DATA_SIZE;
        double theoreticalErrorRate = Math.pow(1 - p, K_ITERATIONS);

        System.out.println("=== TEORİK HESAPLAMALAR ===");
        System.out.printf("P(error) Teorik Hata Olasılığı: %.4f\n\n", theoreticalErrorRate);

        // 3. 100 Kez Çalıştırma, Zaman ve Hata Takibi
        int errorCount = 0;
        long[] executionTimes = new long[RUN_COUNT];
        long totalTime = 0;

        for (int i = 0; i < RUN_COUNT; i++) {
            long startTime = System.nanoTime();

            // Monte Carlo Arama Fonksiyonu Çağrısı
            boolean isFound = runMonteCarlo(data, targetValue, K_ITERATIONS, random);

            long endTime = System.nanoTime();
            long duration = endTime - startTime;

            executionTimes[i] = duration;
            totalTime += duration;

            if (!isFound) {
                errorCount++;
            }
        }

        // 4. Analiz ve Sonuçların Çıkarılması
        double empiricalErrorRate = (double) errorCount / RUN_COUNT;
        double meanTime = (double) totalTime / RUN_COUNT;

        // Standart Sapma Hesabı
        double varianceSum = 0;
        for (long time : executionTimes) {
            varianceSum += Math.pow(time - meanTime, 2);
        }
        double stdDeviation = Math.sqrt(varianceSum / RUN_COUNT);

        System.out.println("=== DENEYSEL SONUÇLAR (100 Çalıştırma) ===");
        System.out.printf("Gerçekleşen Hata Oranı: %.4f\n", empiricalErrorRate);
        System.out.printf("Ortalama Çalışma Süresi: %.2f nanosaniye\n", meanTime);
        System.out.printf("Zaman Standart Sapması: %.2f nanosaniye\n", stdDeviation);
    }

    /**
     * Sınırlı iterasyonda olasılıksal sonuç döndüren Monte Carlo fonksiyonu
     */
    public static boolean runMonteCarlo(int[] array, int target, int k, Random random) {
        for (int i = 0; i < k; i++) {
            int randIndex = random.nextInt(array.length);
            if (array[randIndex] == target) {
                return true; // Başarı: Eleman k adım bitmeden bulundu
            }
        }
        return false; // Hata: k iterasyonda elemana rastlanmadı
    }
}