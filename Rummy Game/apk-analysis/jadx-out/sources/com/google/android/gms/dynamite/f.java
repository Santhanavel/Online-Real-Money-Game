package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class f implements DynamiteModule.a {
    f() {
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0226a interfaceC0226a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        bVar.a = interfaceC0226a.b(context, str);
        int iA = interfaceC0226a.a(context, str, true);
        bVar.f3630b = iA;
        int i = bVar.a;
        if (i != 0) {
            if (i >= iA) {
                bVar.c = -1;
            } else {
                bVar.c = 1;
            }
        } else if (iA == 0) {
            bVar.c = 0;
        } else {
            i = 0;
            if (i >= iA) {
                bVar.c = -1;
            } else {
                bVar.c = 1;
            }
        }
        return bVar;
    }
}
