package com.bookmaker;
public class VIPPlayer extends Player { public VIPPlayer(String username,double initial,int loyalty){ super(username,initial,loyalty);} @Override public String getRole(){return "VIP";} }
