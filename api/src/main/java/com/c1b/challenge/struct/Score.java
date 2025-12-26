package com.c1b.challenge.struct;

public class Score {
  private int home;
  private int away;

  public Score(int home, int away) {
    this.home = home;
    this.away = away;
  }

  public void setHome(int home) {
    this.home = home;
  }

  public void setAway(int away) {
    this.away = away;
  }

  public int getHome() {
    return home;
  }

  public int getAway() {
    return away;
  }

}
