package snake;

import javax.swing.JFrame;

/**
 * Application entry point.
 *
 * <p>Source: hexadeciman/Snake (https://github.com/hexadeciman/Snake),
 * MIT License, Copyright (c) 2017 Hexadeciman. Adapted to the {@code snake}
 * package; the window is now resizable and fills its content with the board.</p>
 */
public class Main {

	public static void main(String[] args) {
		start();
	}

	/** Creates and shows a new game window. */
	public static void start() {
		Window f1 = new Window();
		f1.setTitle("Snake");
		f1.setSize(300, 300);
		f1.setResizable(true);
		f1.setLocationRelativeTo(null);
		f1.setVisible(true);
		f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
