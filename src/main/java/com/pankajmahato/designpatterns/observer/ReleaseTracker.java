package com.pankajmahato.designpatterns.observer;

import java.util.ArrayList;
import java.util.List;

public class ReleaseTracker implements DeploymentSubject {

    List<DeploymentObserver> observers = new ArrayList<>();

    @Override
    public void subscribe(DeploymentObserver observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(DeploymentObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String serviceName, String status) {
        for (DeploymentObserver observer : observers) {
            observer.onDeploymentEvent(serviceName, status);
        }
    }

    public void markComplete(String serviceName, String status) {
        System.out.println("Release marked for service " + serviceName + " with status " + status);
        notifyObservers(serviceName, status);
    }
}
