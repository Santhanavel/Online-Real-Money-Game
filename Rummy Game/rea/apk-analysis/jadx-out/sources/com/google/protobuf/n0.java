package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MessageLite.java */
/* JADX INFO: loaded from: classes2.dex */
public interface n0 extends o0 {

    /* JADX INFO: compiled from: MessageLite.java */
    public interface a extends o0, Cloneable {
        n0 F();

        a j0(n0 n0Var);

        n0 m0();
    }

    a c();

    void d(CodedOutputStream codedOutputStream) throws IOException;

    h g();

    int j();

    a l();

    w0<? extends n0> m();
}
