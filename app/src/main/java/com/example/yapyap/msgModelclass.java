package com.example.yapyap;

public class msgModelclass {

    String message;
    String senderid;
    long timeStamp;

    // ✅ Empty constructor (Firebase ke liye required)
    public msgModelclass() {
    }

    // ✅ Constructor jo aap use kar rahe ho
    public msgModelclass(String message, String senderid, long timeStamp) {
        this.message = message;
        this.senderid = senderid;
        this.timeStamp = timeStamp;
    }

    // ✅ Getters & Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSenderid() {
        return senderid;
    }

    public void setSenderid(String senderid) {
        this.senderid = senderid;
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }
}
