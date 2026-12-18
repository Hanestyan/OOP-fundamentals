public class KonversiSuhu {
    private double celcius;
    public KonversiSuhu(double celcius) {
        this.celcius = celcius;
    }
    public double toFahrenheit() {
        return (celcius * 9.0 / 5.0) + 32;
    }
    public double getCelcius() {
        return celcius;
    }
    public void setCelcius(double celcius) {
        this.celcius = celcius;
    }
}

public class TesKonversi {
    public static void main(String[] args) {
        KonversiSuhu suhu = new KonversiSuhu(100.0);
        System.out.println("Suhu Celcius    : " + suhu.getCelcius() + "°C");
        System.out.println("Suhu Fahrenheit: " + suhu.toFahrenheit() + "°F");
} }