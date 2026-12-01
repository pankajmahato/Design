package com.pankajmahato.designpatterns.observer;

public class Runner {

    public static void main(String[] args) {

        ReleaseTracker releaseTracker = new ReleaseTracker();

        DeploymentObserver slackObserver = new SlackAlertObserver();
        DeploymentObserver auditLogObserver = new AuditLogObserver();

        releaseTracker.subscribe(slackObserver);
        releaseTracker.subscribe(auditLogObserver);

        releaseTracker.markComplete("order-service", "HEALTHY");
        releaseTracker.markComplete("billing-service", "HEALTHY");

        releaseTracker.unsubscribe(slackObserver
        );

        releaseTracker.markComplete("test-service", "HEALTHY");
    }
}
