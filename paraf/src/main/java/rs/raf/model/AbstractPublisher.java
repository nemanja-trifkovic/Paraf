package rs.raf.model;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractPublisher implements Publisher
{
    private final List<Subscriber> subscribers = new ArrayList<>();

    @Override
    public void addSubscriber(Subscriber subscriber)
    {
        if(!subscribers.contains(subscriber))
            subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(Subscriber subscriber)
    {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers()
    {
        subscribers.forEach(Subscriber::update);
    }
}
