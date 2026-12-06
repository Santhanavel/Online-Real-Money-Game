package com.facebook.soloader.n;

/* JADX INFO: compiled from: SystemDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements b {
    @Override // com.facebook.soloader.n.b
    public boolean a(String str, int i) {
        System.loadLibrary(str);
        return true;
    }
}
