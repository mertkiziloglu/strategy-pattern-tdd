package com.mert.interview.section03_solid.case02_dip_hardcoded_dependencies;

// Paket icinde gozlemlenebilir sahte bir SMTP implementasyonu.
// Uretimde gercek SMTP olurdu; testlerin bu sinifa dogrudan erisebilmesi
// icin sayac package-private olarak acik birakildi.
class SmtpEmailSender {

    static int inMemorySent = 0;

    public void send(String to, String subject, String body) {
        if (to == null || to.isBlank()) {
            throw new IllegalArgumentException("to bos olamaz");
        }
        inMemorySent++;
    }
}
