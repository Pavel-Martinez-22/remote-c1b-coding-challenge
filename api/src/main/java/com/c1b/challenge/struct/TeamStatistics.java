package com.c1b.challenge.struct;

public class TeamStatistics {
  private Team team;
  private Country country;
  private Statistics statistics;

  public TeamStatistics(Team team, Country country, Statistics statistics) {
    this.team = team;
    this.country = country;
    this.statistics = statistics;
  }
  public void setTeam(Team team) {
    this.team = team;
  }
  public void setCountry(Country country) {
    this.country = country;
  }
  public void setStatistics(Statistics statistics) {
    this.statistics = statistics;
  }
  public Team getTeam() {
    return team;
  }
  public Country getCountry() {
    return country;
  }
  public Statistics getStatistics() {
    return statistics;
  }
}
