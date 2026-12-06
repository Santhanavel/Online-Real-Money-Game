package com.facebook.react.common;

/* JADX INFO: compiled from: SingleThreadAsserter.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private Thread a = null;

    public void a() {
        Thread threadCurrentThread = Thread.currentThread();
        if (this.a == null) {
            this.a = threadCurrentThread;
        }
        com.facebook.infer.annotation.a.a(this.a == threadCurrentThread);
    }
}
