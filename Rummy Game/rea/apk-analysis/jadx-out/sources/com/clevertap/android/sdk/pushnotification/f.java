package com.clevertap.android.sdk.pushnotification;

import android.content.Context;
import android.os.Bundle;
import com.clevertap.android.sdk.n;
import org.json.JSONArray;

/* JADX INFO: compiled from: INotificationRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public interface f {
    androidx.core.app.i.e a(Bundle bundle, Context context, androidx.core.app.i.e eVar, n nVar, int i);

    androidx.core.app.i.e b(Context context, Bundle bundle, int i, androidx.core.app.i.e eVar, JSONArray jSONArray);

    void c(int i, Context context);

    Object d(Bundle bundle);

    String e(Bundle bundle, Context context);

    String f();

    String g(Bundle bundle);
}
