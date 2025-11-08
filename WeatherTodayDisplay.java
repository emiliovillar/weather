package headfirst.designpatterns.observer.weather;

public class WeatherTodayDisplay implements Observer, DisplayElement {
	private float wind;
	private float dewPoint;
	private float uvIndex;
	private WeatherData weatherData;

	public WeatherTodayDisplay(WeatherData weatherData) {
		this.weatherData = weatherData;
		weatherData.registerObserver(this);
	}

	public void update(float temp, float humidity, float pressure, float wind, float dewPoint, float uvIndex) {
		this.wind = wind;
		this.dewPoint = dewPoint;
		this.uvIndex = uvIndex;
		display();
	}

	public void display() {
		System.out.println("Weather Today: Wind: " + wind + " mph, Dew Point: " + dewPoint 
			+ "F, UV Index: " + uvIndex);
	}
}