package snake;

import java.util.ArrayList;
import java.awt.Color;

/**
 * One cell of the board: holds its color and the panel that renders it.
 *
 * <p>Source: hexadeciman/Snake (https://github.com/hexadeciman/Snake),
 * MIT License, Copyright (c) 2017 Hexadeciman. Adapted to the {@code snake}
 * package.</p>
 */
public class DataOfSquare {

	// ArrayList that'll contain the colors
	ArrayList<Color> C = new ArrayList<Color>();
	int color; // 2: snake, 1: food, 0: empty
	SquarePanel square;

	public DataOfSquare(int col) {
		C.add(Color.darkGray); // 0
		C.add(Color.BLUE);     // 1
		C.add(Color.white);    // 2
		color = col;
		square = new SquarePanel(C.get(color));
	}

	public void lightMeUp(int c) {
		square.ChangeColor(C.get(c));
	}
}
