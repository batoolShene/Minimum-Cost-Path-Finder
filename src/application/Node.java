package application;

public class Node {
	private String name;
	private int stage;

	public Node(String name, int stage) {
		super();
		this.name = name;
		this.stage = stage;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getStage() {
		return stage;
	}

	public void setStage(int stage) {
		this.stage = stage;
	}

	@Override
	public String toString() {
		return "Node [name=" + name + ", stage=" + stage + "]";
	}
}
