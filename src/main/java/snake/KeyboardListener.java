package snake;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Keyboard input: arrow keys and WASD steer the snake, R restarts the game.
 *
 * <p>Arrow-key handling is taken from hexadeciman/Snake
 * (https://github.com/hexadeciman/Snake), MIT License,
 * Copyright (c) 2017 Hexadeciman. WASD and R are additions.</p>
 */
public class KeyboardListener extends KeyAdapter {

	public void keyPressed(KeyEvent e) {
		switch (e.getKeyCode()) {
			case KeyEvent.VK_RIGHT:
			case KeyEvent.VK_D:
				if (ThreadsController.directionSnake != ThreadsController.DIR_LEFT)
					ThreadsController.directionSnake = ThreadsController.DIR_RIGHT;
				break;
			case KeyEvent.VK_UP:
			case KeyEvent.VK_W:
				if (ThreadsController.directionSnake != ThreadsController.DIR_DOWN)
					ThreadsController.directionSnake = ThreadsController.DIR_UP;
				break;
			case KeyEvent.VK_LEFT:
			case KeyEvent.VK_A:
				if (ThreadsController.directionSnake != ThreadsController.DIR_RIGHT)
					ThreadsController.directionSnake = ThreadsController.DIR_LEFT;
				break;
			case KeyEvent.VK_DOWN:
			case KeyEvent.VK_S:
				if (ThreadsController.directionSnake != ThreadsController.DIR_UP)
					ThreadsController.directionSnake = ThreadsController.DIR_DOWN;
				break;
			case KeyEvent.VK_R:
				ThreadsController.requestRestart();
				break;
			default:
				break;
		}
	}
}
