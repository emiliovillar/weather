package headfirst.designpatterns.observer.weather;

public class WeatherStation {

	public static void main(String[] args) {
		WeatherData weatherData = new WeatherData();
	
		CurrentConditionsDisplay currentDisplay = 
			new CurrentConditionsDisplay(weatherData);
		StatisticsDisplay statisticsDisplay = new StatisticsDisplay(weatherData);
		ForecastDisplay forecastDisplay = new ForecastDisplay(weatherData);
		//  new display
		WeatherTodayDisplay weatherTodayDisplay = new WeatherTodayDisplay(weatherData);

		//  calls to setMeasurements
		System.out.println("--- First reading ---");
		weatherData.setMeasurements(80, 65, 30.4f, 5.2f, 60.1f, 7.0f);
		System.out.println("\n--- Second reading ---");
		weatherData.setMeasurements(82, 70, 29.2f, 10.1f, 62.5f, 8.0f);
		System.out.println("\n--- Third reading ---");
		weatherData.setMeasurements(78, 90, 29.2f, 2.5f, 70.0f, 4.0f);
		
		// This still works as before
		weatherData.removeObserver(forecastDisplay);
		System.out.println("\n--- Fourth reading (Forecast removed) ---");
		weatherData.setMeasurements(62, 90, 28.1f, 15.0f, 60.0f, 2.0f);
	}
}