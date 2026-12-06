package com.google.firebase.iid.w;

import com.google.android.gms.tasks.Task;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid-interop@@17.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.firebase.iid.w.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.firebase:firebase-iid-interop@@17.1.0 */
    public interface InterfaceC0274a {
        void a(String str);
    }

    String a();

    void b(String str, String str2) throws IOException;

    Task<String> c();

    void d(InterfaceC0274a interfaceC0274a);
}
