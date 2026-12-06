package com.facebook.react.common.g;

import okhttp3.c0;
import okhttp3.f;

/* JADX INFO: compiled from: OkHttpCallUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void a(c0 c0Var, Object obj) {
        for (f fVar : c0Var.n().j()) {
            if (obj.equals(fVar.H().j())) {
                fVar.cancel();
                return;
            }
        }
        for (f fVar2 : c0Var.n().k()) {
            if (obj.equals(fVar2.H().j())) {
                fVar2.cancel();
                return;
            }
        }
    }
}
