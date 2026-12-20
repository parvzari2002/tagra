package com.example.tagra;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("smsNotification")
public class SmsNotification implements SendNotification{
    @Override
    public void sendNotification(String message){
        System.out.println(message + "SMS Notification");
    }
}
