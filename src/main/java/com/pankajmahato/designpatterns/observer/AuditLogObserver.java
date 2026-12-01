package com.pankajmahato.designpatterns.observer;

public class AuditLogObserver implements DeploymentObserver {
    @Override
    public void onDeploymentEvent(String serviceName, String status) {
        System.out.println("[Audit Log] Received notification for service " + serviceName + " with status " + status);
    }
}
