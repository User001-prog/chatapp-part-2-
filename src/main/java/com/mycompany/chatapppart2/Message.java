package com.mycompany.chatapppart2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Message {

    private String messageID;
    private String recipient;
    private String message;
    private String messageHash;

    static int totalMessages = 0;

    public Message(String recipient, String message) {

        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.message = message;

        totalMessages++;

        this.messageHash = createMessageHash();
    }

    public String generateMessageID() {

        Random rand = new Random();

        String id = "";

        for (int i = 0; i < 10; i++) {

            id += rand.nextInt(10);
        }

        return id;
    }

    public boolean checkMessageID() {

        return messageID.length() <= 10;
    }

    public String checkRecipientCell() {

        if (recipient.matches("\\\\+27\\\\d{9}")) {

            return "Cellphone number successfully captured";

        } else {

            return "Cellphone number is not correctly formatted or doesnt contain an international code. please correct the number and try again.";
        }
    }

    public String checkMessageLength() {

        if (message.length() <= 250) {

            return "Message ready to send";

        } else {

            int extra = message.length() - 250;

            return "Message exceeds 250 characters by " + extra + "; please reduce the size.";
        }
    }

    public String createMessageHash() {

        String firstTwo = messageID.substring(0, 2);

        String[] words = message.split(" ");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        return firstTwo + ":" + totalMessages + ":" + firstWord + lastWord;
    }

    public String sentMessage(int choice) {

        if (choice == 1) {

            return "Message successfully sent";

        } else if (choice == 2) {

            return "Press 0 to delete the message";

        } else if (choice == 3) {

            storeMessage();

            return "Message successfully stored";

        } else {

            return "Invalid option";
        }
    }

    public String printMessages() {

        return "Message ID: " + messageID
                + "\\nMessage Hash: " + messageHash
                + "\\nRecipient: " + recipient
                + "\\nMessage: " + message;
    }

    public int returnTotalMessages() {

        return totalMessages;
    }

    public void storeMessage() {

        try {

            FileWriter file = new FileWriter("messages.json", true);

            file.write("{\\n");
            file.write("\"MessageID\":\"" + messageID + "\",\\n");
            file.write("\"Recipient\":\"" + recipient + "\",\\n");
            file.write("\"Message\":\"" + message + "\"\\n");
            file.write("}\\n");

            file.close();

        } catch (IOException e) {

            System.out.println("Error saving message");
        }
    }
}
    
 
