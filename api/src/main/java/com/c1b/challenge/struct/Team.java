package com.c1b.challenge.struct;

public class Team {
  private String name;
  private String logo;

  public Team(String name, String logo) {
    this.name = name;
    this.logo = logo;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setLogo(String logo) {
    this.logo = logo;
  }

  public String getName() {
    return name;
  }

  public String getLogo() {
    return logo;
  }

}