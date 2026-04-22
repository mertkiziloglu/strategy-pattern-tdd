package com.mert.interview.section03_solid.case01_srp_ocp_god_class;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

// Kasitli olarak kotu yazilmis: SRP ve OCP ihlal ediyor.
// Tum sorumluluklar tek sinifta ve tek metotta toplanmis.
// Testler davranisa bakiyor, refactor ederken davranis korunmali.
public class OrderProcessor {

    private final List<Order> saved = new ArrayList<>();
    private int emailsSent = 0;
    private int smsSent = 0;
    private int creditCharged = 0;
    private int paypalCharged = 0;
    private final List<String> log = new ArrayList<>();

    public BigDecimal process(Order order, String paymentType, String notificationType) {
        // Validasyon
        if (order == null) {
            throw new IllegalArgumentException("order null olamaz");
        }
        if (order.getCustomerId() == null || order.getCustomerId().isBlank()) {
            throw new IllegalArgumentException("customerId bos olamaz");
        }
        if (order.getAmount() == null || order.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("amount pozitif olmali");
        }

        // Indirim hesabi (if/else)
        BigDecimal amount = order.getAmount();
        BigDecimal total;
        if (amount.compareTo(new BigDecimal("1000")) >= 0) {
            total = amount.multiply(new BigDecimal("0.90"));
        } else if (amount.compareTo(new BigDecimal("500")) >= 0) {
            total = amount.multiply(new BigDecimal("0.95"));
        } else {
            total = amount;
        }
        total = total.setScale(2, RoundingMode.HALF_UP);

        // Odeme (switch)
        switch (paymentType) {
            case "credit":
                log.add("charging credit card for " + total);
                creditCharged++;
                break;
            case "paypal":
                log.add("charging paypal for " + total);
                paypalCharged++;
                break;
            default:
                throw new IllegalArgumentException("desteklenmeyen odeme tipi: " + paymentType);
        }

        // Bildirim (switch)
        switch (notificationType) {
            case "email":
                log.add("sending email to " + order.getCustomerId());
                emailsSent++;
                break;
            case "sms":
                log.add("sending sms to " + order.getCustomerId());
                smsSent++;
                break;
            default:
                throw new IllegalArgumentException("desteklenmeyen bildirim tipi: " + notificationType);
        }

        // Kayit (sahte DB)
        saved.add(order);
        log.add("saved order " + order.getId());

        return total;
    }

    public List<Order> getSaved() {
        return saved;
    }

    public int getEmailsSent() {
        return emailsSent;
    }

    public int getSmsSent() {
        return smsSent;
    }

    public int getCreditCharged() {
        return creditCharged;
    }

    public int getPaypalCharged() {
        return paypalCharged;
    }
}
