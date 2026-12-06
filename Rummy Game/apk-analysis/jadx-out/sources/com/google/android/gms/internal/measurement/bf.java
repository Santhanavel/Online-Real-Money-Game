package com.google.android.gms.internal.measurement;

import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class bf extends j {
    private final ff c;

    public bf(ff ffVar) {
        super("internal.registerCallback");
        this.c = ffVar;
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q c(v4 v4Var, List list) {
        v5.h(this.a, 3, list);
        String strH = v4Var.b((q) list.get(0)).h();
        q qVarB = v4Var.b((q) list.get(1));
        if (!(qVarB instanceof p)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        q qVarB2 = v4Var.b((q) list.get(2));
        if (!(qVarB2 instanceof n)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        n nVar = (n) qVarB2;
        if (!nVar.a("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.c.a(strH, nVar.a("priority") ? v5.b(nVar.e("priority").g().doubleValue()) : RNCWebViewManager.COMMAND_CLEAR_FORM_DATA, (p) qVarB, nVar.e("type").h());
        return q.G;
    }
}
