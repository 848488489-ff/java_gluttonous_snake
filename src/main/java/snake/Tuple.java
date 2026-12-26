package snake;

/**
 * Grid coordinate used by the game logic.
 *
 * <p>Source: hexadeciman/Snake (https://github.com/hexadeciman/Snake),
 * MIT License, Copyright (c) 2017 Hexadeciman. Adapted to the {@code snake}
 * package; value-based {@code equals}/{@code hashCode} were added so the cell
 * can be used as a {@code HashSet}/{@code Deque} key for O(1) collision checks.</p>
 */
public class Tuple {
	public int x;
	public int y;
	public int xf;
	public int yf;

	public Tuple(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public void ChangeData(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public int getXf() {
		return xf;
	}

	public int getYf() {
		return yf;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Tuple)) {
			return false;
		}
		Tuple other = (Tuple) obj;
		return x == other.x && y == other.y;
	}

	@Override
	public int hashCode() {
		return 31 * x + y;
	}
}
