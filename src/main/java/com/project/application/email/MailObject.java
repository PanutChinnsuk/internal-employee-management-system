package com.project.application.email;

public class MailObject {
    private String subject;

    private String message;

    private String toAddress;



    public MailObject(Builder builder) {
        this.subject = builder.subject;
        this.message = builder.message;
        this.toAddress = builder.toAddress;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String subject;

        private String message;

        private String toAddress;


        public Builder subject(String subject) {
            this.subject = subject;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder toAddress(String toAddress) {
            this.toAddress = toAddress;
            return this;
        }

        public MailObject build() {
            return new MailObject(this);
        }

    }


    public String getMessage() {
        return message;
    }

    public String getSubject() {
        return subject;
    }

    public String getToAddress() {
        return toAddress;
    }
}
