package com.bookmaker;
public abstract class BaseUser { protected String username; protected double balance; public BaseUser(String username,double initial){this.username=username;this.balance=initial;} public String getUsername(){return username;} public abstract String getRole(); }
