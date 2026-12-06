package f2;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ForwardingTimeout.kt */
/* JADX INFO: loaded from: classes4.dex */
public class m extends d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d0 f5615e;

    public m(d0 d0Var) {
        kotlin.u.d.l.e(d0Var, "delegate");
        this.f5615e = d0Var;
    }

    @Override // f2.d0
    public d0 a() {
        return this.f5615e.a();
    }

    @Override // f2.d0
    public d0 b() {
        return this.f5615e.b();
    }

    @Override // f2.d0
    public long c() {
        return this.f5615e.c();
    }

    @Override // f2.d0
    public d0 d(long j) {
        return this.f5615e.d(j);
    }

    @Override // f2.d0
    public boolean e() {
        return this.f5615e.e();
    }

    @Override // f2.d0
    public void f() throws IOException {
        this.f5615e.f();
    }

    @Override // f2.d0
    public d0 g(long j, TimeUnit timeUnit) {
        kotlin.u.d.l.e(timeUnit, "unit");
        return this.f5615e.g(j, timeUnit);
    }

    @Override // f2.d0
    public long h() {
        return this.f5615e.h();
    }

    public final d0 i() {
        return this.f5615e;
    }

    public final m j(d0 d0Var) {
        kotlin.u.d.l.e(d0Var, "delegate");
        this.f5615e = d0Var;
        return this;
    }
}
