package Day_2;

public class Thermostat_mode_selector {
    public static void main(String[] args) {
        char season = 'S';
        int temperature = 26;
        String mode;

        if (season == 'S') {
            if (temperature > 28) {
                mode = "High Cool";
            } else if (temperature >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }
            System.out.println("Season: Summer | Temp: " + temperature + " C -> Mode: " + mode);
        } else if (season == 'W') {
            if (temperature < 16) {
                mode = "High Heat";
            } else if (temperature <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }
            System.out.println("Season: Winter | Temp: " + temperature + " C -> Mode: " + mode);
        } else {
            System.out.println("Invalid Season");
        }
    }
}