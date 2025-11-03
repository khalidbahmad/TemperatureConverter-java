public class TemperatureConversion {

    // 🔹 Convertir depuis Celsius
    public static void fromCelsius(double value) {
        double fahrenheit = (value * 9 / 5) + 32;
        double kelvin = value + 273.15;

        System.out.printf("%.2f°C est égal à :%n", value);
        System.out.printf("%.2f°F%n", fahrenheit);
        System.out.printf("%.2fK%n", kelvin);
    }

    // 🔹 Convertir depuis Fahrenheit
    public static void fromFahrenheit(double value) {
        double celsius = (value - 32) * 5 / 9;
        double kelvin = celsius + 273.15;

        System.out.printf("%.2f°F est égal à :%n", value);
        System.out.printf("%.2f°C%n", celsius);
        System.out.printf("%.2fK%n", kelvin);
    }

    // 🔹 Convertir depuis Kelvin
    public static void fromKelvin(double value) {
        double celsius = value - 273.15;
        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.printf("%.2fK est égal à :%n", value);
        System.out.printf("%.2f°C%n", celsius);
        System.out.printf("%.2f°F%n", fahrenheit);
    }

    // 🔹 Méthode principale de conversion
    public static void convert(double value, String unit) {
        switch (unit.toUpperCase()) {
            case "C":
                fromCelsius(value);
                break;
            case "F":
                fromFahrenheit(value);
                break;
            case "K":
                fromKelvin(value);
                break;
            default:
                System.out.println("Erreur : unité non valide. Utilisez C, F ou K.");
        }
    }
}
