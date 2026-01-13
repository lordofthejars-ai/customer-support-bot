package org.acme.flight;

public class CancelException extends Throwable {
    public CancelException(String msg) {
        super(msg);
    }
}
