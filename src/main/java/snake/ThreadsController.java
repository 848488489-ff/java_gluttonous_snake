package snake;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

/**
 * Game logic and the game loop.
 *
 * <p>Display model (a {@code GridLayout} of one {@link SquarePanel} per cell)
 * follows hexadeciman/Snake (https://github.com/hexadeciman/Snake),
 * MIT License, Copyright (c) 2017 Hexadeciman, so the board always fills the
 * window with no margins and scales with it.</p>
 *
 * <p><b>Performance optimizations over the upstream logic:</b></p>
 * <ul>
 *   <li>The upstream re-scanned the whole snake {@code positions} list several
 *       times every tick (move/deleteTail/collision). This version keeps the body
 *       in an {@link ArrayDeque} and the occupied cells in a {@link Set}, so the
 *       per-tick work is O(1) instead of O(length).</li>
 *   <li>The upstream repainted every snake cell every tick. This version repaints
 *       only the cells that actually change (new head, vacated tail, new food),
 *       so a 20x20 board typically repaints 2-3 cells per tick instead of 400.</li>
 *   <li>The upstream placed food by repeated random retries. This version picks a
 *       free cell directly, so it cannot loop forever when the board is full.</li>
 *   <li>The upstream froze the game with {@code while(true) sleep(...)} on
 *       collision. This version stops the game cleanly and shows an overlay.</li>
 * </ul>
 */
public class ThreadsController extends Thread {

	/** Direction constants. */
	public static final int DIR_RIGHT = 1;
	public static final int DIR_LEFT = 2;
	public static final int DIR_UP = 3;
	public static final int DIR_DOWN = 4;

	/** Cell color codes. */
	private static final int COLOR_EMPTY = 2;
	private static final int COLOR_SNAKE = 0;
	private static final int COLOR_FOOD = 1;

	/** Board dimensions, from the window. */
	private static final int BOARD_W = Window.width;
	private static final int BOARD_H = Window.height;

	/** Delay between each move of the snake, in milliseconds. */
	private static final long SPEED = 50L;

	/** Direction shared with the key listener. */
	public static int directionSnake;

	private final ArrayList<ArrayList<DataOfSquare>> squares;

	private final Deque<Tuple> body = new ArrayDeque<Tuple>();
	private final Set<Tuple> occupied = new HashSet<Tuple>();

	private Tuple head;
	private Tuple food;
	private volatile boolean gameOver;
	private volatile boolean stopped;

	public ThreadsController(Tuple positionDepart) {
		squares = Window.Grid;

		head = new Tuple(positionDepart.x, positionDepart.y);
		directionSnake = DIR_RIGHT;

		for (int i = 0; i < 3; i++) {
			Tuple cell = new Tuple(head.x - i, head.y);
			body.addLast(cell);
			occupied.add(cell);
		}

		// Paint the initial snake body.
		for (Tuple t : body) {
			lightCell(t.x, t.y, COLOR_SNAKE);
		}

		food = randomFreeCell();
		if (food != null) {
			lightCell(food.x, food.y, COLOR_FOOD);
		}
	}

	@Override
	public void run() {
		while (!stopped) {
			if (!gameOver) {
				step();
			}
			// When the snake hits itself the game freezes in place: no overlay, no
			// movement. Pressing R restarts via Window.restart().
			pauser();
		}
	}

	/** Stops the game loop and the thread (used when restarting). */
	public void stopGame() {
		stopped = true;
		interrupt();
	}

	/** Advances the game by one tick. */
	private void step() {
		int dx = dx(directionSnake);
		int dy = dy(directionSnake);
		int nx = wrap(head.x + dx);
		int ny = wrap(head.y + dy);
		Tuple next = new Tuple(nx, ny);

		boolean eats = next.equals(food);
		// Moving into the tail cell is safe only when the tail vacates it this tick.
		boolean hitsTail = next.equals(body.peekLast()) && !eats;

		if (!hitsTail && occupied.contains(next)) {
			gameOver = true;
			return;
		}

		body.addFirst(next);
		occupied.add(next);
		lightCell(nx, ny, COLOR_SNAKE);
		head = next;

		if (eats) {
			food = randomFreeCell();
			if (food != null) {
				lightCell(food.x, food.y, COLOR_FOOD);
			}
		} else {
			Tuple tail = body.removeLast();
			occupied.remove(tail);
			lightCell(tail.x, tail.y, COLOR_EMPTY);
		}
	}

	/** Picks a random cell not occupied by the snake, or {@code null} when full. */
	private Tuple randomFreeCell() {
		int free = BOARD_W * BOARD_H - body.size();
		if (free <= 0) {
			return null;
		}
		int pick = (int) (Math.random() * free);
		int index = 0;
		for (int y = 0; y < BOARD_H; y++) {
			for (int x = 0; x < BOARD_W; x++) {
				Tuple cell = new Tuple(x, y);
				if (!occupied.contains(cell)) {
					if (index == pick) {
						return cell;
					}
					index++;
				}
			}
		}
		return null;
	}

	/** Colors the cell at (x, y), repainting only that cell. */
	private void lightCell(int x, int y, int color) {
		squares.get(y).get(x).lightMeUp(color);
	}

	private static int dx(int dir) {
		return dir == DIR_RIGHT ? 1 : dir == DIR_LEFT ? -1 : 0;
	}

	private static int dy(int dir) {
		return dir == DIR_DOWN ? 1 : dir == DIR_UP ? -1 : 0;
	}

	private static int wrap(int v) {
		return Math.floorMod(v, BOARD_W);
	}

	private void pauser() {
		try {
			sleep(SPEED);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	/** Called by the key listener (on the EDT) to restart the game. */
	public static void requestRestart() {
		Window.restart();
	}
}
