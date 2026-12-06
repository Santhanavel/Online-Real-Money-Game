package com.google.android.datatransport.runtime;

/* JADX INFO: compiled from: ProtoEncoderDoNotUse.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m {
    private static final com.google.firebase.encoders.proto.g a;

    static {
        com.google.firebase.encoders.proto.g.a aVarA = com.google.firebase.encoders.proto.g.a();
        aVarA.c(b.a);
        a = aVarA.b();
    }

    private m() {
    }

    public static byte[] a(Object obj) {
        return a.c(obj);
    }

    public abstract com.google.android.datatransport.runtime.firebase.transport.a b();
}
