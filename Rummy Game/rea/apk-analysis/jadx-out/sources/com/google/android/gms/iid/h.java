package com.google.android.gms.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    private SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3638b;
    private final Map<String, Object> c;

    public h(Context context) {
        this(context, new k());
    }

    public final boolean a() {
        return this.a.getAll().isEmpty();
    }

    public final synchronized void b(String str) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        for (String str2 : this.a.getAll().keySet()) {
            if (str2.startsWith(str)) {
                editorEdit.remove(str2);
            }
        }
        editorEdit.commit();
    }

    final void c(String str) {
        synchronized (this) {
            this.c.remove(str);
        }
        k.a(this.f3638b, str);
        b(String.valueOf(str).concat("|"));
    }

    public final synchronized void d() {
        this.c.clear();
        k.b(this.f3638b);
        this.a.edit().clear().commit();
    }

    private h(Context context, k kVar) {
        this.c = new u.b.a();
        this.f3638b = context;
        this.a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        File file = new File(androidx.core.content.b.i(this.f3638b), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || a()) {
                return;
            }
            Log.i("InstanceID/Store", "App restored, clearing state");
            InstanceIDListenerService.e(this.f3638b, this);
        } catch (IOException e2) {
            if (Log.isLoggable("InstanceID/Store", 3)) {
                String strValueOf = String.valueOf(e2.getMessage());
                Log.d("InstanceID/Store", strValueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(strValueOf) : new String("Error creating file in no backup dir: "));
            }
        }
    }
}
