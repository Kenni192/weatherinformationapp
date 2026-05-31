package app;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;

public class WeatherApp extends Application {

    private final WeatherService weatherService = new WeatherService();
    private final ObservableList<String> historyItems = FXCollections.observableArrayList();
    private final ObservableList<String> forecastItems = FXCollections.observableArrayList();

    private TextField cityField;
    private ComboBox<String> unitBox;
    private Label cityLabel, tempLabel, humidityLabel, windLabel, conditionLabel, statusLabel;
    private ImageView iconView;
    private ListView<String> historyList;
    private ListView<String> forecastList;
    private BorderPane root;

    @Override
    public void start(Stage stage) {
        root = new BorderPane();
        root.setPadding(new Insets(15));

        Label title = new Label("Weather Information App");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        cityField = new TextField();
        cityField.setPromptText("Enter city name");

        unitBox = new ComboBox<>();
        unitBox.getItems().addAll("metric", "imperial");
        unitBox.setValue("metric");

        Button searchButton = new Button("Search");
        searchButton.setOnAction(e -> fetchWeather());

        HBox searchBar = new HBox(10, cityField, unitBox, searchButton);
        searchBar.setAlignment(Pos.CENTER_LEFT);

        VBox topBox = new VBox(10, title, searchBar);
        topBox.setPadding(new Insets(10));
        root.setTop(topBox);

        cityLabel = new Label("City: -");
        tempLabel = new Label("Temperature: -");
        humidityLabel = new Label("Humidity: -");
        windLabel = new Label("Wind Speed: -");
        conditionLabel = new Label("Condition: -");
        statusLabel = new Label("Status: Ready");

        iconView = new ImageView();
        iconView.setFitWidth(120);
        iconView.setFitHeight(120);
        iconView.setPreserveRatio(true);

        VBox currentBox = new VBox(10, cityLabel, tempLabel, humidityLabel, windLabel, conditionLabel, statusLabel, iconView);
        currentBox.setPadding(new Insets(10));
        currentBox.setStyle("-fx-border-color: lightgray; -fx-border-radius: 8; -fx-padding: 12;");

        forecastList = new ListView<>(forecastItems);
        forecastList.setPrefHeight(180);

        historyList = new ListView<>(historyItems);
        historyList.setPrefHeight(180);

        VBox leftCenter = new VBox(10, currentBox, new Label("Forecast"), forecastList);
        leftCenter.setPadding(new Insets(10));

        VBox rightCenter = new VBox(10, new Label("Search History"), historyList);
        rightCenter.setPadding(new Insets(10));

        HBox center = new HBox(20, leftCenter, rightCenter);
        root.setCenter(center);

        loadHistory();

        Scene scene = new Scene(root, 1000, 700);
        stage.setTitle("Weather Information App");
        stage.setScene(scene);
        stage.show();
    }

    private void fetchWeather() {
        String city = cityField.getText().trim();
        if (city.isEmpty()) {
            showError("Please enter a city name.");
            return;
        }

        String units = unitBox.getValue();
        statusLabel.setText("Status: Fetching weather...");

        new Thread(() -> {
            try {
                WeatherData data = weatherService.getCurrentWeather(city, units);
                List<ForecastItem> forecast = weatherService.getForecast(city, units);

                Platform.runLater(() -> updateUI(data, forecast, city));
            } catch (Exception ex) {
                Platform.runLater(() -> {
                    statusLabel.setText("Status: Error");
                    showError("Unable to fetch weather: " + ex.getMessage());
                });
            }
        }).start();
    }

    private void updateUI(WeatherData data, List<ForecastItem> forecast, String city) {
        String tempUnit = unitBox.getValue().equals("metric") ? "°C" : "°F";
        String windUnit = unitBox.getValue().equals("metric") ? "m/s" : "mph";

        cityLabel.setText("City: " + data.getCityName());
        tempLabel.setText("Temperature: " + round(data.getTemperature()) + tempUnit);
        humidityLabel.setText("Humidity: " + data.getHumidity() + "%");
        windLabel.setText("Wind Speed: " + round(data.getWindSpeed()) + " " + windUnit);
        conditionLabel.setText("Condition: " + capitalize(data.getCondition()));
        statusLabel.setText("Status: Data loaded successfully.");

        iconView.setImage(new Image(WeatherIconUtil.iconUrl(data.getIconCode())));

        forecastItems.clear();
        for (ForecastItem f : forecast) {
            forecastItems.add(f.toString());
        }

        HistoryManager.saveSearch(city);
        loadHistory();

        root.setStyle(WeatherIconUtil.backgroundStyle(data.getSunrise(), data.getSunset()));
    }

    private void loadHistory() {
        historyItems.setAll(HistoryManager.loadHistory());
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Weather App Error");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private String capitalize(String text) {
        if (text == null || text.isEmpty()) return text;
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }

    private double round(double value) {
        return Math.round(value * 10.0) / 10.0;
    }

    public static void main(String[] args) {
        launch(args);
    }
}