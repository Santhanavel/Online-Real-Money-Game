package app.notifee.core.event;

import app.notifee.core.KeepForSdk;
import app.notifee.core.interfaces.MethodCallResult;
import app.notifee.core.model.NotificationModel;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class ForegroundServiceEvent {
    public final NotificationModel a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MethodCallResult<Void> f1895b;
    public boolean c = false;

    public ForegroundServiceEvent(NotificationModel notificationModel, MethodCallResult<Void> methodCallResult) {
        this.a = notificationModel;
        this.f1895b = methodCallResult;
    }

    @KeepForSdk
    public NotificationModel getNotification() {
        return this.a;
    }

    @KeepForSdk
    public void setCompletionResult() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.f1895b.onComplete(null, null);
    }
}
