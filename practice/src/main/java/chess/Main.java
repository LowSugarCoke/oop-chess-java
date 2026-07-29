package chess;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== 西洋棋 Chess ===");
        System.out.println("輸入格式範例：e2 e4　（輸入 quit 離開）");
        System.out.println();

        while (true) {
            game.getBoard().printBoard();

            if (game.isGameOver()) {
                System.out.println(game.getWinner() + " wins! 遊戲結束。");
                break;
            }

            System.out.println(game.getCurrentTurn() + " 走一步:");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine();
            if (input.trim().equalsIgnoreCase("quit")) {
                System.out.println("再見！");
                break;
            }

            try {
                TurnResult result = game.playTurn(input);
                printResultMessage(result);
            } catch (RuntimeException e) {
                System.out.println();
                System.out.println("這個功能還沒實作完成，請先完成 practice/ 裡的 TODO 步驟再來試玩。");
                System.out.println("(" + e.getMessage() + ")");
                scanner.close();
                return;
            }
        }

        scanner.close();
    }

    private static void printResultMessage(TurnResult result) {
        switch (result) {
            case SUCCESS:
            case SUCCESS_CAPTURE:
                break;
            case INVALID_FORMAT:
                System.out.println("格式錯誤，請用像 \"e2 e4\" 這樣的格式。");
                break;
            case NO_PIECE_AT_SOURCE:
                System.out.println("起始位置沒有棋子。");
                break;
            case WRONG_COLOR:
                System.out.println("那不是你的棋子。");
                break;
            case ILLEGAL_MOVE:
                System.out.println("這步棋不合法。");
                break;
            case GAME_OVER:
                System.out.println("遊戲已經結束了。");
                break;
        }
    }
}
