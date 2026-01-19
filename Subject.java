package java_ekz;

interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers();
}