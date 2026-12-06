package com.facebook.soloader;

/* JADX INFO: compiled from: NativeLoaderToSoLoaderDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class i implements com.facebook.soloader.n.b {
    @Override // com.facebook.soloader.n.b
    public boolean a(String str, int i) {
        return SoLoader.k(str, ((i & 1) != 0 ? 16 : 0) | 0);
    }
}
