package live.hms.video.sdk.models.enums;

/* JADX INFO: compiled from: RetrySchedulerState.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum RetrySchedulerState {
    PREVIEW("Preview"),
    JOINED("Joined");

    private final String currentState;

    RetrySchedulerState(String str) {
        this.currentState = str;
    }

    public final String getCurrentState() {
        return this.currentState;
    }
}
