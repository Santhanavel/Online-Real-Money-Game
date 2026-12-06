package com.facebook.fresco.ui.common;

import android.net.Uri;

/* JADX INFO: compiled from: ControllerListener2.java */
/* JADX INFO: loaded from: classes.dex */
public interface b<INFO> {

    /* JADX INFO: compiled from: ControllerListener2.java */
    public static class a {
        public Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Uri f2768b;
    }

    void a(String str, Object obj, a aVar);

    void b(String str);

    void c(String str, Throwable th, a aVar);

    void f(String str, a aVar);

    void g(String str, INFO info, a aVar);

    void onIntermediateImageSet(String str, INFO info);
}
