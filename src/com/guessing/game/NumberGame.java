package com.guessing.game;
import java.util.Random;

public class NumberGame {
	private int targetNumber;
	private int maxRange;
	private int maxAttempts;
	private int currentAttempts;
	public NumberGame(int maxRange,int maxAttempts) {
		this.maxRange = maxRange;
		this.maxAttempts = maxAttempts;
		this.currentAttempts = 0;
		Random random = new Random();
		this.targetNumber = random.nextInt(this.maxRange) + 1;
	}
	public int guess(int userGuess) {
		currentAttempts++;
		if(userGuess>targetNumber)
			return 1;
		if(userGuess<targetNumber)
			return -1;
		return 0;
	}
	public int getMaxRange() {
		return maxRange;
	}
	public int getMaxAttempts() {
		return maxAttempts;
	}
	public int getCurrentAttempts() {
		return currentAttempts;
	}
	public int getTargetNumber() {
		return targetNumber;
	}
}