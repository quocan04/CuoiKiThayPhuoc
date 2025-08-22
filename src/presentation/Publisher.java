package presentation;


import java.util.ArrayList;
import java.util.List;



public class Publisher {
	private List<MySubscriber> subscribers = new ArrayList<>();
	
	
	public void registerSubscriber(MySubscriber sub) {
		this.subscribers.add(sub);
		
	}
	 	 
	public void removeSubscriber(MySubscriber sub) {
		this.subscribers.remove(sub);
		
		
	}
	
	public void notifySubscribers() {
		for(MySubscriber subscriber : subscribers) {
			subscriber.update();
		}
	}

}