package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l2 extends kotlinx.coroutines.internal.q implements u1 {
    public final String E(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("List{");
        sb.append(str);
        sb.append("}[");
        boolean z = true;
        for (kotlinx.coroutines.internal.s sVarS = (kotlinx.coroutines.internal.s) r(); !kotlin.u.d.l.a(sVarS, this); sVarS = sVarS.s()) {
            if (sVarS instanceof f2) {
                f2 f2Var = (f2) sVarS;
                if (z) {
                    z = false;
                } else {
                    sb.append(", ");
                }
                sb.append(f2Var);
            }
        }
        sb.append("]");
        String string = sb.toString();
        kotlin.u.d.l.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // kotlinx.coroutines.u1
    public boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.u1
    public l2 g() {
        return this;
    }

    @Override // kotlinx.coroutines.internal.s
    public String toString() {
        return r0.c() ? E("Active") : super.toString();
    }
}
