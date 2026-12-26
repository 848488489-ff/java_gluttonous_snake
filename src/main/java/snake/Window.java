package snake;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.KeyListener;
import java.util.ArrayList;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.JFrame;

/**
 * The game window. The board is a {@code GridLayout} of one {@link SquarePanel}
 * per cell, so it always fills the window (no margins) and its cells scale when
 * the window is resized or maximized.
 *
 * <p>Source: hexadeciman/Snake (https://github.com/hexadeciman/Snake),
 * MIT License, Copyright (c) 2017 Hexadeciman. Adapted to the {@code snake}
 * package; the window is resizable and the game freezes on collision.</p>
 */
class Window extends JFrame {

	private static final long serialVersionUID = -2542001418764869760L;

	public static ArrayList<ArrayList<DataOfSquare>> Grid;
	public static int width = 20;
	public static int height = 20;

	private final JPanel boardPanel;
	private final ThreadsController controller;

	public Window() {
		Grid = new ArrayList<ArrayList<DataOfSquare>>();

		// Build the grid: Grid[y][x], outer index is the row (y).
		for (int y = 0; y < height; y++) {
			ArrayList<DataOfSquare> row = new ArrayList<DataOfSquare>();
			for (int x = 0; x < width; x++) {
				row.add(new DataOfSquare(2));
			}
			Grid.add(row);
		}

		// The board fills the window: cells grow when the window is enlarged.
		boardPanel = new JPanel();
		boardPanel.setLayout(new GridLayout(height, width, 0, 0));
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				boardPanel.add(Grid.get(y).get(x).square);
			}
		}

		setLayout(new BorderLayout());
		add(boardPanel, BorderLayout.CENTER);

		// Initial position of the snake.
		Tuple position = new Tuple(10, 10);
		controller = new ThreadsController(position);
		controller.start();

		this.addKeyListener((KeyListener) new KeyboardListener());
	}

	/** Restarts the game by replacing the window. */
	public static void restart() {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				Window win = currentWindow();
				if (win != null) {
					win.controller.stopGame();
					win.dispose();
				}
				Main.start();
			}
		});
	}

	private static Window currentWindow() {
		for (java.awt.Frame f : java.awt.Frame.getFrames()) {
			if (f instanceof Window && f.isVisible()) {
				return (Window) f;
			}
		}
		return null;
	}
}
