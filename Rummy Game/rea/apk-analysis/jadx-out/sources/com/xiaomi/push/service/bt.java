package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.dk;
import com.xiaomi.push.dw;
import com.xiaomi.push.dx;
import com.xiaomi.push.ea;
import com.xiaomi.push.eb;
import com.xiaomi.push.ee;
import com.xiaomi.push.eg;
import com.xiaomi.push.eh;
import com.xiaomi.push.ei;
import com.xiaomi.push.ek;
import com.xiaomi.push.em;
import com.xiaomi.push.eo;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;

/* JADX INFO: loaded from: classes3.dex */
public class bt {
    public static eq a(Context context, eb ebVar) {
        if (ebVar.m350b()) {
            return null;
        }
        byte[] bArrM348a = ebVar.m348a();
        eq eqVarA = a(ebVar.a(), ebVar.f447b);
        if (eqVarA != null) {
            ep.a(eqVarA, bArrM348a);
        }
        return eqVarA;
    }

    private static eq a(dk dkVar, boolean z) {
        switch (bu.a[dkVar.ordinal()]) {
            case 1:
                return new eg();
            case 2:
                return new em();
            case 3:
                return new ek();
            case 4:
                return new eo();
            case 5:
                return new ei();
            case 6:
                return new dw();
            case 7:
                return new ea();
            case 8:
                return new eh();
            case 9:
                if (z) {
                    return new ee();
                }
                dx dxVar = new dx();
                dxVar.a(true);
                return dxVar;
            case 10:
                return new ea();
            default:
                return null;
        }
    }
}
