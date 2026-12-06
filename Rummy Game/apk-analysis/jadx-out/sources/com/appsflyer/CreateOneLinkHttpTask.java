package com.appsflyer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class CreateOneLinkHttpTask {
    public final long AFInAppEventParameterName;
    public final String AFInAppEventType;
    private final boolean AFKeystoreWrapper;

    public interface ResponseListener {
        void onResponse(String str);

        void onResponseError(String str);
    }

    public CreateOneLinkHttpTask() {
    }

    public final boolean AFKeystoreWrapper() {
        return this.AFKeystoreWrapper;
    }

    public CreateOneLinkHttpTask(String str, long j, boolean z) {
        this.AFInAppEventType = str;
        this.AFInAppEventParameterName = j;
        this.AFKeystoreWrapper = z;
    }
}
