package com.c1b.challenge.struct;

public class Game {
  private String date;
  private Team homeTeam;
  private Team awayTeam;
  private Score score;
  
  public Game(String date, Team homeTeam, Team awayTeam, Score score) {
    this.date = date;
    this.homeTeam = homeTeam;
    this.awayTeam = awayTeam;
    this.score = score;
  }

  public void setDate(String date) {
    this.date = date;
  }

  public void setHomeTeam(Team homeTeam) {
    this.homeTeam = homeTeam;
  }

  public void setAwayTeam(Team awayTeam) {
    this.awayTeam = awayTeam;
  }

  public void setScore(Score score) {
    this.score = score;
  }
  public String getDate() {
    return date;
  }

  public Team getHomeTeam() {
    return homeTeam;
  }

  public Team getAwayTeam() {
    return awayTeam;
  }

  public Score getScore() {
    return score;
  }
}