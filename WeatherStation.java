package java_ekz;

import java.util.ArrayList;
import java.util.List;

class WeatherStation implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private WeatherService weatherService; // Використовуємо інтерфейс сервісу
    private String currentWeather;

    public WeatherStation() {
        // Тут ми підключаємо саме Проксі, а не реальний сервіс напряму
        this.weatherService = new WeatherProxy();
    }

    // Метод для примусового оновлення даних станцією
    public void refreshWeather() {
        System.out.println("\n--- Станція запитує дані про погоду ---");
        // Звертаємось до сервісу (тут спрацює логіка Проксі)
        String newData = weatherService.getWeatherRequest();

        // Якщо дані змінились (або просто прийшли нові), сповіщаємо клієнтів
        if (!newData.equals(currentWeather)) {
            currentWeather = newData;
            notifyObservers();
        } else {
            System.out.println("Дані не змінились, сповіщення не потрібне.");
        }
    }

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(currentWeather);
        }
    }
}