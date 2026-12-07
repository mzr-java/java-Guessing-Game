package com.guessing.game;

import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;//[AI]控制“是否再玩一局”的大循环

        System.out.println("🎮 欢迎来到《猜数字大挑战》🎮");
        
        //[AI]获取并展示历史最高分
        Map<String, Integer> bestScores = ScoreBoard.getHighScores();
        if (!bestScores.isEmpty()) {
            System.out.println("🏆 历史最佳记录:");
            for (Map.Entry<String, Integer> entry : bestScores.entrySet()) {
                System.out.println("  - " + entry.getKey() + "模式: " + entry.getValue() + " 次");
            }
        }

        while (playAgain) {
            System.out.println("\n请选择游戏难度:");
            System.out.println("1. 简单 (1-50, 10次机会)");
            System.out.println("2. 中等 (1-100, 7次机会)");
            System.out.println("3. 困难 (1-200, 5次机会)");
            System.out.print("请输入数字选择难度 (1-3): ");
            
            int difficulty = 2; 
            //[AI]异常处理，防止输入字母导致崩溃
            try {
                difficulty = scanner.nextInt();
                if (difficulty < 1 || difficulty > 3) {
                    System.out.println("⚠️ 输入有误，默认为中等难度。");
                    difficulty = 2;
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ 错误！默认为中等难度。");
                scanner.nextLine(); 
            }

            // 初始化游戏
            NumberGame game = new NumberGame(difficulty);
            System.out.println("\n【" + game.getDifficultyName() + "模式】开始！");
            System.out.println("我已经想好了一个 1 到 " + game.getMaxRange() + " 之间的数字。");
            System.out.println("你共有 " + game.getMaxAttempts() + " 次机会。");

            boolean win = false;

            // 游戏主循环
            while (game.hasAttemptsLeft()) {
                System.out.print("第 " + (game.getCurrentAttempts() + 1) + " 次猜测，请输入数字: ");
                
                int guess;
                try {
                    guess = scanner.nextInt();
                    if (guess < 1 || guess > game.getMaxRange()) {
                        System.out.println("⚠️ 请保持在 1 到 " + game.getMaxRange() + " 之间！");
                        continue;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("❌ 错误！请输入有效的整数。");
                    scanner.nextLine(); 
                    continue;
                }

                int result = game.guess(guess);

                if (result == 1) {
                    System.out.println("📉 猜大了！");
                } else if (result == -1) {
                    System.out.println("📈 猜小了！");
                } else {
                    System.out.println("🎉 恭喜你，猜中了！答案就是 " + game.getTargetNumber());
                    System.out.println("你用了 " + game.getCurrentAttempts() + " 次猜对。");
                    
                    // [AI]更新最高分逻辑
                    String currentDiff = game.getDifficultyName();
                    int currentBest = bestScores.getOrDefault(currentDiff, Integer.MAX_VALUE);
                    
                    if (game.getCurrentAttempts() < currentBest) {
                        System.out.println("✨ 太强了！你打破了 " + currentDiff + " 难度的历史最高纪录！");
                        ScoreBoard.saveHighScore(currentDiff, game.getCurrentAttempts());
                        bestScores.put(currentDiff, game.getCurrentAttempts()); 
                    }
                    win = true;
                    break;
                }
            }

            if (!win) {
                System.out.println("游戏结束！次数用完了。正确答案是: " + game.getTargetNumber());
            }

            System.out.print("\n是否再来一局？(输入 y 继续，其他任意键退出): ");
            scanner.nextLine(); 
            String choice = scanner.nextLine();
            if (!choice.equalsIgnoreCase("y")) {
                playAgain = false;
            }
        }
        System.out.println("感谢游玩，再见！");
        scanner.close();
    }
}
