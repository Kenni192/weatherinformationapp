package app;

public class ForecastItem {
    private String dateTime;
    private double temperature;
    private String condition;
    private String iconCode;

    public ForecastItem(String dateTime, double temperature, String condition, String iconCode) {
        this.dateTime = dateTime;
        this.temperature = temperature;
        this.condition = condition;
        this.iconCode = iconCode;
    }

    public String getDateTime() { return dateTime; }
    public double getTemperature() { return temperature; }
    public String getCondition() { return condition; }
    public String getIconCode() { return iconCode; }

    @Override
    public String toString() {
        return dateTime + " | " + temperature + "° | " + condition;
    }
}