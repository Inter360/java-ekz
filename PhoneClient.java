package java_ekz;

class PhoneClient implements Observer {
    private String name;

    public PhoneClient(String name) {
        this.name = name;
    }

    @Override
    public void update(String weatherData) {
        System.out.println("📱 [Клієнт " + name + "] Отримав оновлення: " + weatherData);
    }
}