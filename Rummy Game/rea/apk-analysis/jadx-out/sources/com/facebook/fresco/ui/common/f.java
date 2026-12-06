package com.facebook.fresco.ui.common;

import android.net.Uri;

/* JADX INFO: compiled from: MultiUriHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static <T> Uri a(T t2, T t3, T[] tArr, p1.b.d.c.e<T, Uri> eVar) {
        Uri uriApply;
        Uri uriApply2;
        if (t2 != null && (uriApply2 = eVar.apply(t2)) != null) {
            return uriApply2;
        }
        if (tArr != null && tArr.length > 0 && tArr[0] != null && (uriApply = eVar.apply(tArr[0])) != null) {
            return uriApply;
        }
        if (t3 != null) {
            return eVar.apply(t3);
        }
        return null;
    }
}
