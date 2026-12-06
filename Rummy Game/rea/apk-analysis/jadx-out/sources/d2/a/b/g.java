package d2.a.b;

import java.io.IOException;

/* JADX INFO: compiled from: JSONStyle.java */
/* JADX INFO: loaded from: classes4.dex */
public class g {
    public static final g h = new g(0);
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5590b;
    private boolean c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j.f f5591e;
    private j.f f;
    private j.g g;

    static {
        new g(-1);
        new g(2);
    }

    public g(int i) {
        this.a = (i & 1) == 0;
        this.c = (i & 4) == 0;
        this.f5590b = (i & 2) == 0;
        this.d = (i & 16) > 0;
        j.f fVar = (i & 8) > 0 ? j.c : j.a;
        if (this.c) {
            this.f = j.f5593b;
        } else {
            this.f = fVar;
        }
        if (this.a) {
            this.f5591e = j.f5593b;
        } else {
            this.f5591e = fVar;
        }
        if (this.f5590b) {
            this.g = j.f5594e;
        } else {
            this.g = j.d;
        }
    }

    public void a(Appendable appendable) throws IOException {
        appendable.append(',');
    }

    public void b(Appendable appendable) throws IOException {
    }

    public void c(Appendable appendable) throws IOException {
        appendable.append('[');
    }

    public void d(Appendable appendable) throws IOException {
        appendable.append(']');
    }

    public void e(Appendable appendable) throws IOException {
    }

    public void f(String str, Appendable appendable) {
        this.g.a(str, appendable);
    }

    public boolean g() {
        return this.d;
    }

    public boolean h(String str) {
        return this.f5591e.a(str);
    }

    public boolean i(String str) {
        return this.f.a(str);
    }

    public void j(Appendable appendable) throws IOException {
    }

    public void k(Appendable appendable) throws IOException {
        appendable.append(':');
    }

    public void l(Appendable appendable) throws IOException {
    }

    public void m(Appendable appendable) throws IOException {
        appendable.append(',');
    }

    public void n(Appendable appendable) throws IOException {
        appendable.append('{');
    }

    public void o(Appendable appendable) throws IOException {
        appendable.append('}');
    }

    public void p(Appendable appendable, String str) throws IOException {
        if (!i(str)) {
            appendable.append(str);
            return;
        }
        appendable.append('\"');
        i.c(str, appendable, this);
        appendable.append('\"');
    }
}
