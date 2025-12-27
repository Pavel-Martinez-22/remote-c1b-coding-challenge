package com.c1b.challenge.struct;

public class Country {
  private String name;
  private String flag;

  public Country(String name, String flag) {
    this.name = name;
    this.flag = flag;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setFlag(String flag) {
    this.flag = flag;
  }

  public String getName() {
    return name;
  }

  public String getFlag() {
    return flag;
  }
}
