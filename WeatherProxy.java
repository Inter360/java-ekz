package java_ekz;

class WeatherProxy implements WeatherService {
    private RealWeatherService realService;
    private String cachedData;
    private long lastFetchTime;

    // Час життя кешу (наприклад, 5000 мс = 5 секунд)
    private static final long CACHE_DURATION = 5000;

    @Override
    public String getWeatherRequest() {
        long currentTime = System.currentTimeMillis();

        if (realService == null) {
            realService = new RealWeatherService();
        }

        // Перевірка: чи є кеш і чи він актуальний
        if (cachedData != null && (currentTime - lastFetchTime < CACHE_DURATION)) {
            System.out.println("   --> 💾 Повернення даних з кешу (економія ресурсів).");
            return cachedData;
        } else {
            // Кеш застарів або відсутній — звертаємось до реального джерела
            cachedData = realService.getWeatherRequest();
            lastFetchTime = currentTime;
            return cachedData;
        }
    }
}