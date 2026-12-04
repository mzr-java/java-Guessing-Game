package com.guessing.game;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class ScoreBoard {
    private static final String FILE_NAME = "highscores.txt"; 

    // [AI]使用 Map 存储不同难度的最高记录
    public static Map<String, Integer> getHighScores() {
        Map<String, Integer> scores = new HashMap<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return scores; 

        // [AI]文件读取逻辑
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    scores.put(parts[0], Integer.parseInt(parts[1]));
                }
            }
        } catch (Exception e) {
            System.out.println("读取排行榜失败: " + e.getMessage()); 
        }
        return scores;
    }

    // [AI]判断并保存最高分
    public static void saveHighScore(String difficulty, int score) {
        Map<String, Integer> scores = getHighScores();
        if (!scores.containsKey(difficulty) || score < scores.get(difficulty)) {
            scores.put(difficulty, score);
            
            // [AI]文件写入逻辑
            try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
                for (Map.Entry<String, Integer> entry : scores.entrySet()) {
                    writer.println(entry.getKey() + "," + entry.getValue());
                }
            } catch (IOException e) {
                System.out.println("保存排行榜失败: " + e.getMessage());
            }
        }
    }
}