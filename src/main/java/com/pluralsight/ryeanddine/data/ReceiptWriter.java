package com.pluralsight.ryeanddine.data;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class ReceiptWriter {

    public void saveReceipt(String receiptText) throws IOException {
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = now.format(formatter) + ".txt";

        File receiptsFolder = new File("receipts");

        File receiptFile = new File(receiptsFolder, fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(receiptFile))) {
            writer.write(receiptText);
        }
    }
}
