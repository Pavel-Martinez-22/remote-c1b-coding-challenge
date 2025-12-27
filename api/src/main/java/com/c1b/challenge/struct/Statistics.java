package com.c1b.challenge.struct;

public class Statistics {
  private int totalGames;
  private String winPercentage;
  private String lossPercentage;
  private int totalGoals;

  public Statistics(int totalGames, String winPercentage, String lossPercentage, int totalGoals) {
    this.totalGames = totalGames;
    this.winPercentage = winPercentage;
    this.lossPercentage = lossPercentage;
    this.totalGoals = totalGoals;
  }
  public void setTotalGames(int totalGames) {
    this.totalGames = totalGames;
  }

  public void setWinPercentage(String winPercentage) {
    this.winPercentage = winPercentage;
  }

  public void setLossPercentage(String lossPercentage) {
    this.lossPercentage = lossPercentage;
  }

  public void setTotalGoals(int totalGoals) {
    this.totalGoals = totalGoals;
  }

  public int getTotalGames() {
    return totalGames;
  }

  public String getWinPercentage() {
    return winPercentage;
  }

  public String getLossPercentage() {
    return lossPercentage;
  }

  public int getTotalGoals() {
    return totalGoals;
  }

}