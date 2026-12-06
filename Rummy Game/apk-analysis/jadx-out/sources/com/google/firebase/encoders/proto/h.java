package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: compiled from: ProtobufValueEncoderContext.java */
/* JADX INFO: loaded from: classes2.dex */
class h implements com.google.firebase.encoders.f {
    private boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4688b = false;
    private com.google.firebase.encoders.b c;
    private final f d;

    h(f fVar) {
        this.d = fVar;
    }

    private void a() {
        if (this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    void b(com.google.firebase.encoders.b bVar, boolean z) {
        this.a = false;
        this.c = bVar;
        this.f4688b = z;
    }

    @Override // com.google.firebase.encoders.f
    public com.google.firebase.encoders.f d(String str) throws IOException {
        a();
        this.d.g(this.c, str, this.f4688b);
        return this;
    }

    @Override // com.google.firebase.encoders.f
    public com.google.firebase.encoders.f e(boolean z) throws IOException {
        a();
        this.d.m(this.c, z, this.f4688b);
        return this;
    }
}
