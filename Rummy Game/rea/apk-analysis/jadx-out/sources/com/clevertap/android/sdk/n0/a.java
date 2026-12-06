package com.clevertap.android.sdk.n0;

import android.content.Context;
import com.clevertap.android.sdk.events.EventGroup;

/* JADX INFO: compiled from: BaseNetworkManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public abstract void a(Context context, EventGroup eventGroup);

    public abstract int b();

    public abstract void c(EventGroup eventGroup, Runnable runnable);

    public abstract boolean d(EventGroup eventGroup);
}
