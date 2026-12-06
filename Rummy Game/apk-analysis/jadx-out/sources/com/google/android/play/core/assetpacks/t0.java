package com.google.android.play.core.assetpacks;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class t0 {
    private static final com.google.android.play.core.internal.g j = new com.google.android.play.core.internal.g("ExtractorLooper");
    private final k1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q0 f4357b;
    private final p2 c;
    private final y1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d2 f4358e;
    private final i2 f;
    private final com.google.android.play.core.internal.c1<j3> g;
    private final n1 h;
    private final AtomicBoolean i = new AtomicBoolean(false);

    t0(k1 k1Var, com.google.android.play.core.internal.c1<j3> c1Var, q0 q0Var, p2 p2Var, y1 y1Var, d2 d2Var, i2 i2Var, n1 n1Var) {
        this.a = k1Var;
        this.g = c1Var;
        this.f4357b = q0Var;
        this.c = p2Var;
        this.d = y1Var;
        this.f4358e = d2Var;
        this.f = i2Var;
        this.h = n1Var;
    }

    private final void b(int i, Exception exc) {
        try {
            this.a.n(i);
            this.a.g(i);
        } catch (s0 unused) {
            j.b("Error during error handling: %s", exc.getMessage());
        }
    }

    final void a() {
        j.a("Run extractor loop", new Object[0]);
        if (!this.i.compareAndSet(false, true)) {
            j.e("runLoop already looping; return", new Object[0]);
            return;
        }
        while (true) {
            m1 m1VarA = null;
            try {
                m1VarA = this.h.a();
            } catch (s0 e2) {
                j.b("Error while getting next extraction task: %s", e2.getMessage());
                if (e2.a >= 0) {
                    this.g.a().b(e2.a);
                    b(e2.a, e2);
                }
            }
            if (m1VarA == null) {
                this.i.set(false);
                return;
            }
            try {
                if (m1VarA instanceof p0) {
                    this.f4357b.a((p0) m1VarA);
                } else if (m1VarA instanceof o2) {
                    this.c.a((o2) m1VarA);
                } else if (m1VarA instanceof x1) {
                    this.d.a((x1) m1VarA);
                } else if (m1VarA instanceof a2) {
                    this.f4358e.a((a2) m1VarA);
                } else if (m1VarA instanceof h2) {
                    this.f.a((h2) m1VarA);
                } else {
                    j.b("Unknown task type: %s", m1VarA.getClass().getName());
                }
            } catch (Exception e3) {
                j.b("Error during extraction task: %s", e3.getMessage());
                this.g.a().b(m1VarA.a);
                b(m1VarA.a, e3);
            }
        }
    }
}
