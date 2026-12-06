package com.facebook.react.modules.network;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.p;
import okhttp3.w;
import okhttp3.x;

/* JADX INFO: compiled from: ReactCookieJarContainer.java */
/* JADX INFO: loaded from: classes2.dex */
public class l implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f3092b = null;

    @Override // okhttp3.p
    public void a(x xVar, List<okhttp3.n> list) {
        p pVar = this.f3092b;
        if (pVar != null) {
            pVar.a(xVar, list);
        }
    }

    @Override // com.facebook.react.modules.network.a
    public void b() {
        this.f3092b = null;
    }

    @Override // okhttp3.p
    public List<okhttp3.n> c(x xVar) {
        p pVar = this.f3092b;
        if (pVar == null) {
            return Collections.emptyList();
        }
        List<okhttp3.n> listC = pVar.c(xVar);
        ArrayList arrayList = new ArrayList();
        for (okhttp3.n nVar : listC) {
            try {
                new w.a().a(nVar.e(), nVar.g());
                arrayList.add(nVar);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    @Override // com.facebook.react.modules.network.a
    public void d(p pVar) {
        this.f3092b = pVar;
    }
}
