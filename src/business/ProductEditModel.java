package business;

import java.util.ArrayList;
import java.util.List;

import presentation.MySubscriber;

public class ProductEditModel {

	private List<MySubscriber> subscribers = new ArrayList<>();
    private String message;

    public void subscribe(MySubscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void notifySubscribers() {
        for (MySubscriber s : subscribers) {
            s.update();
        }
    }
    public void setMessage(String message) {
        this.message = message;
        notifySubscribers();
    }

    public String getMessage() {
        return message;
    }
}
