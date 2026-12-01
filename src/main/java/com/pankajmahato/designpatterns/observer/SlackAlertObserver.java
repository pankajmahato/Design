package com.pankajmahato.designpatterns.observer;

public class SlackAlertObserver implements DeploymentObserver {
    @Override
    public void onDeploymentEvent(String serviceName, String status) {
        System.out.println("[Slack] Received notification for service " + serviceName + " with status " + status);
    }
}
