package q1;

import java.net.StandardSocketOptions;

public class SMSDecorator extends NotifierDecorator {

    public SMSDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        // TODO:
        this.notifier=notifier;
        System.out.println("Sending SMS:");

        // 1. Call parent behavior
        // 2. Add SMS sending functionality
    }
}
