package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.z.j.j0;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: TransportRuntimeComponent.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class u implements Closeable {

    /* JADX INFO: compiled from: TransportRuntimeComponent.java */
    interface a {
        u F();

        a a(Context context);
    }

    u() {
    }

    abstract j0 a();

    abstract t b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a().close();
    }
}
