package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface q {
    public static final q G = new v();
    public static final q H = new o();
    public static final q I = new h("continue");
    public static final q J = new h("break");
    public static final q K = new h("return");
    public static final q L = new g(Boolean.TRUE);
    public static final q M = new g(Boolean.FALSE);
    public static final q N = new u("");

    q F();

    Boolean b();

    Double g();

    String h();

    Iterator i();

    q j(String str, v4 v4Var, List list);
}
