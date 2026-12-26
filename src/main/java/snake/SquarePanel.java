package snake;

import java.awt.Color;
import javax.swing.JPanel;

/**
 * A single square of the board. Changing its color repaints only this cell, so
 * per-tick work is limited to the cells that actually change.
 *
 * <p>Source: hexadeciman/Snake (https://github.com/hexadeciman/Snake),
 * MIT License, Copyright (c) 2017 Hexadeciman. Adapted to the {@code snake}
 * package.</p>
 */
public class SquarePanel extends JPanel {

	private static final long serialVersionUID = 1L;

	public SquarePanel(Color d) {
		this.setBackground(d);
	}

	public void ChangeColor(Color d) {
		this.setBackground(d);
		this.repaint();
	}
}
