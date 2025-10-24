package com.bookmaker;
public class Admin extends User { public Admin(String username,double initial){ super(username,initial);} @Override public String getRole(){return "ADMIN";} public void setBalance(User u,double b){ while(u.getBalance()>0) u.withdraw(Math.min(1000,u.getBalance())); u.deposit(b);} }
