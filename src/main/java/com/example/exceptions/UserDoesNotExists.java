package com.example.exceptions;


public class UserDoesNotExists extends RuntimeException{
      private static final long serialVersionUID = 26430954720961862L;
      public UserDoesNotExists() {
    	  super("User does not exists");
      }
}
