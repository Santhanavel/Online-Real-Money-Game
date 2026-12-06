package com.clevertap.android.sdk;

import java.util.Map;

/* JADX INFO: compiled from: InAppNotificationListener.java */
/* JADX INFO: loaded from: classes.dex */
public interface z {
    boolean beforeShow(Map<String, Object> map);

    void onDismissed(Map<String, Object> map, Map<String, Object> map2);
}
