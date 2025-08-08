package application;

public class Path {
	private int cost;
	private String goingThrowCity;

	public Path(int cost, String goingThrowCity) {
		super();
		this.cost = cost;
		this.goingThrowCity = goingThrowCity;
	}

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}

	public String getGoingThrowCity() {
		return goingThrowCity;
	}

	public void setGoingThrowCity(String goingThrowCity) {
		this.goingThrowCity = goingThrowCity;
	}

	@Override
	public String toString() {
		return cost + " , " + goingThrowCity;
	}
	

}
