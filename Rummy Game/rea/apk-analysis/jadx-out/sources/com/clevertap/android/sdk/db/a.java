package com.clevertap.android.sdk.db;

import android.content.Context;
import com.clevertap.android.sdk.events.EventGroup;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseDatabaseManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public abstract void a(Context context);

    public abstract c b(Context context, int i, c cVar, EventGroup eventGroup);

    public abstract DBAdapter c(Context context);

    public abstract void d(Context context, JSONObject jSONObject, int i);

    public abstract void e(Context context, JSONObject jSONObject);
}
