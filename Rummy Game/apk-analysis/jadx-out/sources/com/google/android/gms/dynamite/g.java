package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class g implements DynamiteModule.a {
    g() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0226a interfaceC0226a) throws DynamiteModule.LoadingException {
        int iA;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0226a.b(context, str);
        bVar.a = iB;
        int i = 0;
        if (iB != 0) {
            iA = interfaceC0226a.a(context, str, false);
            bVar.f3630b = iA;
        } else {
            iA = interfaceC0226a.a(context, str, true);
            bVar.f3630b = iA;
        }
        int i2 = bVar.a;
        if (i2 == 0) {
            if (iA == 0) {
                bVar.c = 0;
            }
            return bVar;
        }
        i = i2;
        if (i >= iA) {
            bVar.c = -1;
        } else {
            bVar.c = 1;
        }
        return bVar;
    }
}
