package io.invertase.firebase.messaging;

import android.content.Intent;
import com.facebook.react.HeadlessJsTaskService;
import com.google.firebase.messaging.v0;
import io.invertase.firebase.common.ReactNativeFirebaseJSON;

/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeFirebaseMessagingHeadlessService extends HeadlessJsTaskService {
    private static final String TASK_KEY = "ReactNativeFirebaseMessagingHeadlessTask";
    private static final long TIMEOUT_DEFAULT = 60000;
    private static final String TIMEOUT_JSON_KEY = "messaging_android_headless_task_timeout";

    @Override // com.facebook.react.HeadlessJsTaskService
    protected com.facebook.react.w.a getTaskConfig(Intent intent) {
        if (intent.getExtras() == null) {
            return null;
        }
        return new com.facebook.react.w.a(TASK_KEY, ReactNativeFirebaseMessagingSerializer.remoteMessageToWritableMap((v0) intent.getParcelableExtra("message")), ReactNativeFirebaseJSON.getSharedInstance().getLongValue(TIMEOUT_JSON_KEY, TIMEOUT_DEFAULT), true);
    }
}
