package live.hms.video.sdk.models;

/* JADX INFO: compiled from: PerformanceMeasurement.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum EVENT_TYPE {
    PREVIEW_CALL("preview"),
    LOCAL_AUDIO_TRACK("local_audio_track_time"),
    LOCAL_VIDEO_TRACK("local_video_track_time"),
    INIT_CALL("init_response_time"),
    POLICY_CHANGE("on-policy-change_time"),
    WEB_SOCKET_CONNECT_TIME("ws_connect_time"),
    JOIN_CALL("join");

    private final String value;

    EVENT_TYPE(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
