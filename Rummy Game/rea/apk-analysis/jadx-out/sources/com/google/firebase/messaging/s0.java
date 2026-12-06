package com.google.firebase.messaging;

/* JADX INFO: compiled from: ProtoEncoderDoNotUse.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s0 {
    private static final com.google.firebase.encoders.proto.g a;

    static {
        com.google.firebase.encoders.proto.g.a aVarA = com.google.firebase.encoders.proto.g.a();
        aVarA.c(f0.a);
        a = aVarA.b();
    }

    private s0() {
    }

    public static byte[] a(Object obj) {
        return a.c(obj);
    }

    public abstract com.google.firebase.messaging.reporting.a b();
}
