package com.google.android.gms.common.api.internal;

import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class c0 extends com.google.android.gms.common.api.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3476b = "Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.";

    public c0(String str) {
    }

    @Override // com.google.android.gms.common.api.d
    public final void d() {
        throw new UnsupportedOperationException(this.f3476b);
    }

    @Override // com.google.android.gms.common.api.d
    public final void e() {
        throw new UnsupportedOperationException(this.f3476b);
    }

    @Override // com.google.android.gms.common.api.d
    public final void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        throw new UnsupportedOperationException(this.f3476b);
    }

    @Override // com.google.android.gms.common.api.d
    public final boolean m() {
        throw new UnsupportedOperationException(this.f3476b);
    }

    @Override // com.google.android.gms.common.api.d
    public final void p(com.google.android.gms.common.api.d.c cVar) {
        throw new UnsupportedOperationException(this.f3476b);
    }

    @Override // com.google.android.gms.common.api.d
    public final void q(com.google.android.gms.common.api.d.c cVar) {
        throw new UnsupportedOperationException(this.f3476b);
    }
}
