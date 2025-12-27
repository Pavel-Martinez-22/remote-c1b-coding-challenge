package com.c1b.challenge.struct;

public class TeamInfo {
  private int teamId;
  private String name;
  private String foundedYear;
  private String city;

  public TeamInfo(int teamId, String name, String foundedYear, String city) {
    this.teamId = teamId;
    this.name = name;
    this.foundedYear = foundedYear;
    this.city = city;
  }

  public void setTeamId(int teamId) {
    this.teamId = teamId;
  }
  public void setName(String name) {
    this.name = name;
  }
  public void setFoundedYear(String foundedYear) {
    this.foundedYear = foundedYear;
  }
  public void setCity(String city) {
    this.city = city;
  }

  public int getTeamId() {
    return teamId;
  }
  public String getName() {
    return name;
  }
  public String getFoundedYear() {
    return foundedYear;
  }
  public String getCity() {
    return city;
  }
  
}
