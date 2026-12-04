package com.guessing.game;

import java.util.Random;

public class NumberGame {
    private String difficultyName; //难度
    private int targetNumber;//目标数字
    private int maxRange;//范围上限
    private int maxAttempts;//最大尝试次数
    private int currentAttempts;//当前已经尝试的次数

    // 通过难度等级（1, 2, 3）来自动配置游戏参数
    public NumberGame(int difficultyLevel) {
        this.currentAttempts = 0;
        
        // 根据传入的难度等级设置不同的范围和次数
        if (difficultyLevel == 1) {
            this.difficultyName = "简单";
            this.maxRange = 50;
            this.maxAttempts = 10;
        } else if (difficultyLevel == 2) {
            this.difficultyName = "中等";
            this.maxRange = 100;
            this.maxAttempts = 7;
        } else {
            this.difficultyName = "困难";
            this.maxRange = 200;
            this.maxAttempts = 5;
        }

        // [AI]随机数生成逻辑
        Random random = new Random();
        this.targetNumber = random.nextInt(this.maxRange) + 1; 
    }

    public int guess(int userGuess) {
        currentAttempts++;
        if (userGuess > targetNumber) return 1;
        if (userGuess < targetNumber) return -1;
        return 0;
    }

    public boolean hasAttemptsLeft() {
        return currentAttempts < maxAttempts;
    }

    // 获取当前难度名字
    public String getDifficultyName() { return difficultyName; }

    // [AI]Getters
    public int getMaxRange() { return maxRange; }
    public int getMaxAttempts() { return maxAttempts; }
    public int getCurrentAttempts() { return currentAttempts; }
    public int getTargetNumber() { return targetNumber; }
}