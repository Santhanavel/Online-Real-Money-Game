package com.facebook.common.memory;

/* JADX INFO: compiled from: NoOpMemoryTrimmableRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements c {
    private static d a;

    public static synchronized d b() {
        if (a == null) {
            a = new d();
        }
        return a;
    }

    @Override // com.facebook.common.memory.c
    public void a(b bVar) {
    }
}
