package com.pankajmahato.designpatterns.observer;

public interface DeploymentSubject {

    void subscribe(DeploymentObserver observer);

    void unsubscribe(DeploymentObserver observer);

    void notifyObservers(String serviceName, String status);
}
