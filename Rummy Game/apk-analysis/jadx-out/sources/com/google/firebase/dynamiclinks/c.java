package com.google.firebase.dynamiclinks;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.util.i;

/* JADX INFO: compiled from: PendingDynamicLinkData.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private final com.google.firebase.dynamiclinks.internal.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.dynamiclinks.internal.b f4668b;

    public c(com.google.firebase.dynamiclinks.internal.b bVar) {
        if (bVar == null) {
            this.f4668b = null;
            this.a = null;
        } else {
            if (bVar.G() == 0) {
                bVar.j0(i.d().a());
            }
            this.f4668b = bVar;
            this.a = new com.google.firebase.dynamiclinks.internal.d(bVar);
        }
    }

    public Uri a() {
        String strH;
        com.google.firebase.dynamiclinks.internal.b bVar = this.f4668b;
        if (bVar == null || (strH = bVar.H()) == null) {
            return null;
        }
        return Uri.parse(strH);
    }

    public int b() {
        com.google.firebase.dynamiclinks.internal.b bVar = this.f4668b;
        if (bVar == null) {
            return 0;
        }
        return bVar.a0();
    }

    public Bundle c() {
        com.google.firebase.dynamiclinks.internal.d dVar = this.a;
        return dVar == null ? new Bundle() : dVar.a();
    }
}
