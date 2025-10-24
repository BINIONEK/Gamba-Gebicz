package com.bookmaker;
public class Player extends User { private int loyalty; public Player(String username,double initial,int loyalty){ super(username,initial); this.loyalty=loyalty;} @Override public String getRole(){return "PLAYER";} public int getLoyalty(){return loyalty;} }
