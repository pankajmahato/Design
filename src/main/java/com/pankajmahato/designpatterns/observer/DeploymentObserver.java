package com.pankajmahato.designpatterns.observer;

public interface DeploymentObserver {

    void onDeploymentEvent(String serviceName, String status);
}
