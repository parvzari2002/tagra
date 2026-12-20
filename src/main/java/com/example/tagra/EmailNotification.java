package com.example.tagra;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("emailNotification")
public class EmailNotification implements SendNotification{
    @Override
    public void sendNotification(String message){
        System.out.println(message + "Email Notification");
    }
}
