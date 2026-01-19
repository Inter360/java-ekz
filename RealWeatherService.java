package java_ekz;

class RealWeatherService implements WeatherService {
    @Override
    public String getWeatherRequest() {
        // Імітація затримки мережі
        try {
            System.out.println("   --> 📡 З'єднання з метеосупутником... (Завантаження даних)");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // Генеруємо випадкову температуру для прикладу
        int temp = (int) (Math.random() * 30);
        return "Сонячно, " + temp + "°C";
    }
}