# Weather Information App

## Overview
This JavaFX application fetches real-time weather information from the OpenWeatherMap API. It displays current weather, forecast data, icons, history, unit conversion, and dynamic backgrounds.

## Features
- Current weather by city name.
- Temperature, humidity, wind speed, and condition display.
- Weather icons.
- Short forecast list.
- Unit switching: metric/imperial.
- Search history with timestamps.
- Error handling for invalid cities and failed requests.
- Day/night background changes.

## Requirements
- Java 17 or newer.
- JavaFX SDK.
- Gson library.
- OpenWeatherMap API key.

## How to Run
1. Add your API key in `WeatherService.java`.
2. Add JavaFX and Gson to your project libraries.
3. Run `WeatherApp.java`.

## Example Usage
- Enter `Lagos`.
- Select `metric`.
- Click `Search`.

## Notes
- The app uses OpenWeatherMap current weather and 5-day forecast endpoints.
- Search history is saved in `weather_history.txt`.