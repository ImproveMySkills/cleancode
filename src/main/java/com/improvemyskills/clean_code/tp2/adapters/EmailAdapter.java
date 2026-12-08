package com.improvemyskills.clean_code.tp2.adapters;

import com.improvemyskills.clean_code.tp2.ports.NotificationPort;
import org.springframework.stereotype.Component;

@Component
public class EmailAdapter
        implements NotificationPort {

    @Override
    public void send(
            String email,
            String message) {

        System.out.println(
                "Email sent to " + email);
    }
}