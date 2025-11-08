package headfirst.designpatterns.observer.weather;

public interface Observer {
	// new data in update method
	public void update(float temp, float humidity, float pressure, float wind, float dewPoint, float uvIndex);
}