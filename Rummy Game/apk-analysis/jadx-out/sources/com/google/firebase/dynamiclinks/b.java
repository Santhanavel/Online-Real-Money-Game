package com.google.firebase.dynamiclinks;

import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.tasks.Task;
import com.google.firebase.h;

/* JADX INFO: compiled from: FirebaseDynamicLinks.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static synchronized b d() {
        return e(h.l());
    }

    public static synchronized b e(h hVar) {
        return (b) hVar.h(b.class);
    }

    public abstract a.c a();

    public abstract Task<c> b(Intent intent);

    public abstract Task<c> c(Uri uri);
}
