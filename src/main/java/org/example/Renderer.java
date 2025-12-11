package org.example;

class Screen {

    public void render(Snake snake, Food food, int score) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < Constants.SCREEN_HEIGHT; i++) {
            for (int j = 0; j < Constants.SCREEN_WIDTH; j++) {
                Position p = new Position(i, j);

                if (i == 0 || j == 0 || i == Constants.SCREEN_HEIGHT - 1 || j == Constants.SCREEN_WIDTH - 1) {
                    sb.append(Constants.WALL_CHAR);
                } else if (p.equals(food.getPosition())) {
                    sb.append(Constants.FOOD_CHAR);
                } else if (snake.occupies(p)) {
                    sb.append(Constants.SNAKE_CHAR);
                } else {
                    sb.append(Constants.EMPTY_CHAR);
                }
            }
            sb.append("\n");
        }

        clearConsole();
        System.out.println(sb.toString());
        System.out.println("Score: " + score);
    }

    private void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}