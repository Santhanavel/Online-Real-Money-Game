package okhttp3.k0.g;

import java.io.IOException;
import java.util.List;
import kotlin.u.d.l;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.y;

/* JADX INFO: compiled from: RealInterceptorChain.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements y.a {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.internal.connection.e f6705b;
    private final List<y> c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final okhttp3.internal.connection.c f6706e;
    private final d0 f;
    private final int g;
    private final int h;
    private final int i;

    /* JADX WARN: Multi-variable type inference failed */
    public g(okhttp3.internal.connection.e eVar, List<? extends y> list, int i, okhttp3.internal.connection.c cVar, d0 d0Var, int i2, int i3, int i4) {
        l.e(eVar, "call");
        l.e(list, "interceptors");
        l.e(d0Var, "request");
        this.f6705b = eVar;
        this.c = list;
        this.d = i;
        this.f6706e = cVar;
        this.f = d0Var;
        this.g = i2;
        this.h = i3;
        this.i = i4;
    }

    public static /* synthetic */ g c(g gVar, int i, okhttp3.internal.connection.c cVar, d0 d0Var, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = gVar.d;
        }
        if ((i5 & 2) != 0) {
            cVar = gVar.f6706e;
        }
        okhttp3.internal.connection.c cVar2 = cVar;
        if ((i5 & 4) != 0) {
            d0Var = gVar.f;
        }
        d0 d0Var2 = d0Var;
        if ((i5 & 8) != 0) {
            i2 = gVar.g;
        }
        int i6 = i2;
        if ((i5 & 16) != 0) {
            i3 = gVar.h;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            i4 = gVar.i;
        }
        return gVar.b(i, cVar2, d0Var2, i6, i7, i4);
    }

    @Override // okhttp3.y.a
    public d0 H() {
        return this.f;
    }

    @Override // okhttp3.y.a
    public f0 a(d0 d0Var) throws IOException {
        l.e(d0Var, "request");
        if (!(this.d < this.c.size())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.a++;
        okhttp3.internal.connection.c cVar = this.f6706e;
        if (cVar != null) {
            if (!cVar.j().g(d0Var.l())) {
                throw new IllegalStateException(("network interceptor " + this.c.get(this.d - 1) + " must retain the same host and port").toString());
            }
            if (!(this.a == 1)) {
                throw new IllegalStateException(("network interceptor " + this.c.get(this.d - 1) + " must call proceed() exactly once").toString());
            }
        }
        g gVarC = c(this, this.d + 1, null, d0Var, 0, 0, 0, 58, null);
        y yVar = this.c.get(this.d);
        f0 f0VarA = yVar.a(gVarC);
        if (f0VarA == null) {
            throw new NullPointerException("interceptor " + yVar + " returned null");
        }
        if (this.f6706e != null) {
            if (!(this.d + 1 >= this.c.size() || gVarC.a == 1)) {
                throw new IllegalStateException(("network interceptor " + yVar + " must call proceed() exactly once").toString());
            }
        }
        if (f0VarA.a() != null) {
            return f0VarA;
        }
        throw new IllegalStateException(("interceptor " + yVar + " returned a response with no body").toString());
    }

    public final g b(int i, okhttp3.internal.connection.c cVar, d0 d0Var, int i2, int i3, int i4) {
        l.e(d0Var, "request");
        return new g(this.f6705b, this.c, i, cVar, d0Var, i2, i3, i4);
    }

    @Override // okhttp3.y.a
    public okhttp3.f call() {
        return this.f6705b;
    }

    public final okhttp3.internal.connection.e d() {
        return this.f6705b;
    }

    public final int e() {
        return this.g;
    }

    public final okhttp3.internal.connection.c f() {
        return this.f6706e;
    }

    public final int g() {
        return this.h;
    }

    public final d0 h() {
        return this.f;
    }

    public final int i() {
        return this.i;
    }

    public int j() {
        return this.h;
    }
}
