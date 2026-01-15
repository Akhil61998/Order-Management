package com.ordermanagement.notification_service.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class NotificationService {

    @Async
    public CompletableFuture<Void> sendEmail(String orderId){
    log.info(" Sending EMAIL for order {}", orderId);

    stimulateDelay();

    return CompletableFuture.completedFuture(null);

    }

    @Async
    public CompletableFuture<Void> sendSMS(String orderId){
        log.info("Sending SMS for order {}", orderId);

        stimulateDelay();

        return CompletableFuture.completedFuture(null);
    }

    @Async
    public CompletableFuture<Void> auditLog(String orderId){
        log.info("Auditing order {}", orderId);

        stimulateDelay();
        return CompletableFuture.completedFuture(null);
    }

    private void stimulateDelay(){
        try {
            Thread.sleep(2000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }

}
