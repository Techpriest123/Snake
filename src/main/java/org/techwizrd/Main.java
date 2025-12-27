package org.techwizrd;

import com.raylib.Colors;

import static com.raylib.Raylib.*;

public class Main {

    public static final Game game = new Game();

    private static final int CELL_SIZE = 30;
    public static final int SCREEN_WIDTH = CELL_SIZE * 27;
    public static final int SCREEN_HEIGHT = CELL_SIZE * 20;
    private static final int FPS = 10;

    private static final Color LIGHT_GREEN = Colors.GREEN;
    private static final Color SNAKE_COLOR = Colors.GREEN;
    private static final Color SNAKE_HEAD_COLOR = Colors.GREEN;
    private static final Color FOOD_COLOR = Colors.RED;
    private static final Color TEXT_COLOR = Colors.BLACK;
    private static final Color GAME_OVER_BG = Colors.RAYWHITE;

    public static void main(String[] args) {
        InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Snake");
        SetTargetFPS(FPS);

        game.initGame(SCREEN_WIDTH, SCREEN_HEIGHT, CELL_SIZE);

        while (!WindowShouldClose()) {
            game.processInput();
            game.update();
            render();
        }

        CloseWindow();
    }

    private static void render() {
        BeginDrawing();

        ClearBackground(Colors.DARKGREEN);

        for (int x = 0; x < SCREEN_WIDTH; x += CELL_SIZE) {
            DrawLine(x, 0, x, SCREEN_HEIGHT, LIGHT_GREEN);
        }
        for (int y = 0; y < SCREEN_HEIGHT; y += CELL_SIZE) {
            DrawLine(0, y, SCREEN_WIDTH, y, LIGHT_GREEN);
        }

        DrawRectangle((int) (game.food.x() * CELL_SIZE), (int) (game.food.y() * CELL_SIZE), CELL_SIZE, CELL_SIZE, FOOD_COLOR);
        DrawRectangle((int) (game.food.x() * CELL_SIZE + 5), (int) (game.food.y() * CELL_SIZE + 5), CELL_SIZE - 10, CELL_SIZE - 10, Colors.RED);

        for (int i = 0; i < game.snake.size(); i++) {
            Vector2 segment = game.snake.get(i);
            Color color = (i == 0) ? SNAKE_HEAD_COLOR : SNAKE_COLOR;
            DrawRectangle((int) (segment.x() * CELL_SIZE), (int) (segment.y() * CELL_SIZE), CELL_SIZE, CELL_SIZE, color);
        }

        DrawText("Score: " + game.score, 10, 10, 30, TEXT_COLOR);

        if (game.gameState == Game.GameState.GAME_OVER) {
            DrawRectangle(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT, GAME_OVER_BG);

            DrawText("GAME OVER", SCREEN_WIDTH / 2 - 150, SCREEN_HEIGHT / 2 - 100, 60, Colors.RED);
            DrawText("Final Score: " + game.score, SCREEN_WIDTH / 2 - 100, SCREEN_HEIGHT / 2, 40, TEXT_COLOR);
            DrawText("Press R to Restart", SCREEN_WIDTH / 2 - 150, SCREEN_HEIGHT / 2 + 60, 30, TEXT_COLOR);
            DrawText("Press ESC to Exit", SCREEN_WIDTH / 2 - 140, SCREEN_HEIGHT / 2 + 100, 30, TEXT_COLOR);
        }

        EndDrawing();
    }
}