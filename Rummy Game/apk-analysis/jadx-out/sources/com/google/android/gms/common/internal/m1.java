package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 extends z0 {
    public final IBinder g;
    final /* synthetic */ c h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(c cVar, int i, IBinder iBinder, Bundle bundle) {
        super(cVar, i, bundle);
        this.h = cVar;
        this.g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.z0
    protected final void f(com.google.android.gms.common.b bVar) {
        if (this.h.f3566u != null) {
            this.h.f3566u.k(bVar);
        }
        this.h.P(bVar);
    }

    @Override // com.google.android.gms.common.internal.z0
    protected final boolean g() {
        try {
            IBinder iBinder = this.g;
            r.k(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.h.I().equals(interfaceDescriptor)) {
                String strI = this.h.I();
                StringBuilder sb = new StringBuilder(String.valueOf(strI).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(strI);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface iInterfaceW = this.h.w(this.g);
            if (iInterfaceW == null || !(c.k0(this.h, 2, 4, iInterfaceW) || c.k0(this.h, 3, 4, iInterfaceW))) {
                return false;
            }
            this.h.y = null;
            Bundle bundleB = this.h.B();
            c cVar = this.h;
            if (cVar.f3565t == null) {
                return true;
            }
            cVar.f3565t.m(bundleB);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
