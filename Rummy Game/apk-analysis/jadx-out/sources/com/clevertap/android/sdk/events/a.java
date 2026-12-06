package com.clevertap.android.sdk.events;

import android.content.Context;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseEventQueueManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public abstract void b();

    public abstract void c(Context context, EventGroup eventGroup);

    public abstract void d(JSONObject jSONObject);

    public abstract void e();

    public abstract Future<?> f(Context context, JSONObject jSONObject, int i);
}
