package com.improvemyskills.clean_code.tp2.ports;

public interface NotificationPort {

    void send(
            String email,
            String message);
}
