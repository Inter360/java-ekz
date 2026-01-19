package java_ekz;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // 1. Створюємо метеостанцію
        WeatherStation station = new WeatherStation();

        // 2. Створюємо клієнтів і підписуємо їх
        Observer client1 = new PhoneClient("Android");
        Observer client2 = new PhoneClient("iPhone");

        station.attach(client1);
        station.attach(client2);

        // 3. Перший запит (Кеш пустий -> йде запит до "супутника")
        station.refreshWeather();

        // 4. Другий запит майже одразу (Дані візьмуться з КЕШУ Proxy)
        System.out.println("\n(Спроба оновлення через 2 секунди...)");
        Thread.sleep(2000);
        station.refreshWeather(); // Тут спрацює кеш

        // 5. Третій запит пізніше (Кеш застарів -> знову запит до "супутника")
        System.out.println("\n(Чекаємо 6 секунд, щоб кеш застарів...)");
        Thread.sleep(6000);
        station.refreshWeather(); // Тут кеш оновиться
    }
}