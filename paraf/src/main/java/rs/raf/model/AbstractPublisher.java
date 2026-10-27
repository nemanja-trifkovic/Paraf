package rs.raf.model;

import lombok.NonNull;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractPublisher implements Publisher
{
    private final List<Subscriber> subscribers = new ArrayList<>();

    @Override
    public void addSubscriber(@NonNull Subscriber subscriber)
    {
        if(!subscribers.contains(subscriber))
            subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(@NonNull Subscriber subscriber)
    {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers()
    {
        List.copyOf(subscribers).forEach(Subscriber::update);
    }
}
