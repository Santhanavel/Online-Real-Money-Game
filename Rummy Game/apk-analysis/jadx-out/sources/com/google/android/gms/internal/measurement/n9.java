package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n9 extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f3740b;

    public n9(c cVar) {
        this.f3740b = cVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    @Override // com.google.android.gms.internal.measurement.n, com.google.android.gms.internal.measurement.q
    public final q j(String str, v4 v4Var, List list) {
        byte b2;
        switch (str) {
            case "getEventName":
                b2 = 0;
                break;
            case "getTimestamp":
                b2 = 3;
                break;
            case "getParamValue":
                b2 = 1;
                break;
            case "getParams":
                b2 = 2;
                break;
            case "setParamValue":
                b2 = 5;
                break;
            case "setEventName":
                b2 = 4;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            v5.h("getEventName", 0, list);
            return new u(this.f3740b.b().d());
        }
        if (b2 == 1) {
            v5.h("getParamValue", 1, list);
            return w6.b(this.f3740b.b().c(v4Var.b((q) list.get(0)).h()));
        }
        if (b2 == 2) {
            v5.h("getParams", 0, list);
            Map mapE = this.f3740b.b().e();
            n nVar = new n();
            for (String str2 : mapE.keySet()) {
                nVar.d(str2, w6.b(mapE.get(str2)));
            }
            return nVar;
        }
        if (b2 == 3) {
            v5.h("getTimestamp", 0, list);
            return new i(Double.valueOf(this.f3740b.b().a()));
        }
        if (b2 != 4) {
            if (b2 != 5) {
                return super.j(str, v4Var, list);
            }
            v5.h("setParamValue", 2, list);
            String strH = v4Var.b((q) list.get(0)).h();
            q qVarB = v4Var.b((q) list.get(1));
            this.f3740b.b().g(strH, v5.f(qVarB));
            return qVarB;
        }
        v5.h("setEventName", 1, list);
        q qVarB2 = v4Var.b((q) list.get(0));
        if (q.G.equals(qVarB2) || q.H.equals(qVarB2)) {
            throw new IllegalArgumentException("Illegal event name");
        }
        this.f3740b.b().f(qVarB2.h());
        return new u(qVarB2.h());
    }
}
