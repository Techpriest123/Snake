package org.techwizrd;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.raylib.Raylib.*;

public class Game {

    protected GameState gameState = GameState.PLAYING;
    protected final List<Vector2> snake = new ArrayList<>();
    protected Vector2 food;
    protected final Vector2 direction = new Vector2().x(1).y(0); // Start moving right
    protected final Vector2 nextDirection = new Vector2().x(1).y(0);
    protected int score = 0;
    protected final Random random = new Random();
    protected boolean directionChanged = false;

    private static int CELL_SIZE;
    public static int SCREEN_WIDTH;
    public static int SCREEN_HEIGHT;

    protected enum GameState {
        PLAYING,
        GAME_OVER
    }

    public void initGame(int SCREEN_WIDTH, int SCREEN_HEIGHT, int CELL_SIZE) {
        Game.SCREEN_WIDTH = SCREEN_WIDTH;
        Game.SCREEN_HEIGHT = SCREEN_HEIGHT;
        Game.CELL_SIZE = CELL_SIZE;
        gameState = GameState.PLAYING;
        score = 0;

        snake.clear();
        int startX = SCREEN_WIDTH / CELL_SIZE / 2;
        int startY = SCREEN_HEIGHT / CELL_SIZE / 2;

        snake.add(new Vector2().x(startX).y(startY));
        snake.add(new Vector2().x(startX - 1).y(startY));
        snake.add(new Vector2().x(startX - 2).y(startY));

        direction.x(1).y(0);
        nextDirection.x(1).y(0);
        directionChanged = false;

        generateFood();
    }

    public void initGame() {
        gameState = GameState.PLAYING;
        score = 0;

        snake.clear();
        int startX = SCREEN_WIDTH / 2 / CELL_SIZE;
        int startY = SCREEN_HEIGHT / 2 / CELL_SIZE;

        snake.add(new Vector2().x(startX).y(startY));
        snake.add(new Vector2().x(startX - 1).y(startY));
        snake.add(new Vector2().x(startX - 2).y(startY));

        direction.x(1).y(0);
        nextDirection.x(1).y(0);
        directionChanged = false;

        generateFood();
    }

    private void generateFood() {
        boolean validPosition;
        do {
            validPosition = true;
            int foodX = random.nextInt(SCREEN_WIDTH / CELL_SIZE);
            int foodY = random.nextInt(SCREEN_HEIGHT / CELL_SIZE);
            food = new Vector2().x(foodX).y(foodY);

            for (Vector2 segment : snake) {
                if (segment.x() == food.x() && segment.y() == food.y()) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);
    }

    protected void update() {
        if (gameState != GameState.PLAYING) {
            return;
        }

        if (directionChanged) {
            direction.x(nextDirection.x()).y(nextDirection.y());
            directionChanged = false;
        }

        Vector2 head = snake.getFirst();
        Vector2 newHead = new Vector2().x(head.x() + direction.x()).y(head.y() + direction.y());

        if (newHead.x() < 0 || newHead.x() >= SCREEN_WIDTH / CELL_SIZE ||
                newHead.y() < 0 || newHead.y() >= SCREEN_HEIGHT / CELL_SIZE) {
            gameState = GameState.GAME_OVER;
            return;
        }

        for (int i = 1; i < snake.size(); i++) {
            Vector2 segment = snake.get(i);
            if (newHead.x() == segment.x() && newHead.y() == segment.y()) {
                gameState = GameState.GAME_OVER;
                return;
            }
        }

        snake.addFirst(newHead);

        if (newHead.x() == food.x() && newHead.y() == food.y()) {
            score += 10;
            generateFood();
        } else {
            snake.removeLast();
        }
    }

    protected void processInput() {
        if (gameState == GameState.PLAYING) {
            if (IsKeyPressed(KEY_RIGHT) && direction.x() != -1) {
                nextDirection.x(1).y(0);
                directionChanged = true;
            } else if (IsKeyPressed(KEY_LEFT) && direction.x() != 1) {
                nextDirection.x(-1).y(0);
                directionChanged = true;
            } else if (IsKeyPressed(KEY_UP) && direction.y() != 1) {
                nextDirection.x(0).y(-1);
                directionChanged = true;
            } else if (IsKeyPressed(KEY_DOWN) && direction.y() != -1) {
                nextDirection.x(0).y(1);
                directionChanged = true;
            }
        }

        if (IsKeyPressed(KEY_R)) {
            initGame();
        }
    }


}
