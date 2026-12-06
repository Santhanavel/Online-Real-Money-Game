package okhttp3;

import in.juspay.hypersdk.core.PaymentConstants;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Request.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 {
    private e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f6583b;
    private final String c;
    private final w d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0 f6584e;
    private final Map<Class<?>, Object> f;

    public d0(x xVar, String str, w wVar, e0 e0Var, Map<Class<?>, ? extends Object> map) {
        kotlin.u.d.l.e(xVar, PaymentConstants.URL);
        kotlin.u.d.l.e(str, "method");
        kotlin.u.d.l.e(wVar, "headers");
        kotlin.u.d.l.e(map, "tags");
        this.f6583b = xVar;
        this.c = str;
        this.d = wVar;
        this.f6584e = e0Var;
        this.f = map;
    }

    public final e0 a() {
        return this.f6584e;
    }

    public final e b() {
        e eVar = this.a;
        if (eVar != null) {
            return eVar;
        }
        e eVarB = e.n.b(this.d);
        this.a = eVarB;
        return eVarB;
    }

    public final Map<Class<?>, Object> c() {
        return this.f;
    }

    public final String d(String str) {
        kotlin.u.d.l.e(str, "name");
        return this.d.a(str);
    }

    public final List<String> e(String str) {
        kotlin.u.d.l.e(str, "name");
        return this.d.i(str);
    }

    public final w f() {
        return this.d;
    }

    public final boolean g() {
        return this.f6583b.i();
    }

    public final String h() {
        return this.c;
    }

    public final a i() {
        return new a(this);
    }

    public final Object j() {
        return k(Object.class);
    }

    public final <T> T k(Class<? extends T> cls) {
        kotlin.u.d.l.e(cls, "type");
        return cls.cast(this.f.get(cls));
    }

    public final x l() {
        return this.f6583b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.c);
        sb.append(", url=");
        sb.append(this.f6583b);
        if (this.d.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (kotlin.k<? extends String, ? extends String> kVar : this.d) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.m.q();
                    throw null;
                }
                kotlin.k<? extends String, ? extends String> kVar2 = kVar;
                String strA = kVar2.a();
                String strB = kVar2.b();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(strA);
                sb.append(':');
                sb.append(strB);
                i = i2;
            }
            sb.append(']');
        }
        if (!this.f.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f);
        }
        sb.append('}');
        String string = sb.toString();
        kotlin.u.d.l.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: compiled from: Request.kt */
    public static class a {
        private x a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6585b;
        private w.a c;
        private e0 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<Class<?>, Object> f6586e;

        public a() {
            this.f6586e = new LinkedHashMap();
            this.f6585b = "GET";
            this.c = new w.a();
        }

        public a a(String str, String str2) {
            kotlin.u.d.l.e(str, "name");
            kotlin.u.d.l.e(str2, "value");
            this.c.a(str, str2);
            return this;
        }

        public d0 b() {
            x xVar = this.a;
            if (xVar != null) {
                return new d0(xVar, this.f6585b, this.c.d(), this.d, okhttp3.k0.c.R(this.f6586e));
            }
            throw new IllegalStateException("url == null".toString());
        }

        public a c(e eVar) {
            kotlin.u.d.l.e(eVar, "cacheControl");
            String string = eVar.toString();
            if (string.length() == 0) {
                i("Cache-Control");
            } else {
                e("Cache-Control", string);
            }
            return this;
        }

        public a d() {
            g("GET", null);
            return this;
        }

        public a e(String str, String str2) {
            kotlin.u.d.l.e(str, "name");
            kotlin.u.d.l.e(str2, "value");
            this.c.h(str, str2);
            return this;
        }

        public a f(w wVar) {
            kotlin.u.d.l.e(wVar, "headers");
            this.c = wVar.d();
            return this;
        }

        public a g(String str, e0 e0Var) {
            kotlin.u.d.l.e(str, "method");
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("method.isEmpty() == true".toString());
            }
            if (e0Var == null) {
                if (!(true ^ okhttp3.k0.g.f.e(str))) {
                    throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
                }
            } else if (!okhttp3.k0.g.f.b(str)) {
                throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
            }
            this.f6585b = str;
            this.d = e0Var;
            return this;
        }

        public a h(e0 e0Var) {
            kotlin.u.d.l.e(e0Var, "body");
            g("POST", e0Var);
            return this;
        }

        public a i(String str) {
            kotlin.u.d.l.e(str, "name");
            this.c.g(str);
            return this;
        }

        public <T> a j(Class<? super T> cls, T t2) {
            kotlin.u.d.l.e(cls, "type");
            if (t2 == null) {
                this.f6586e.remove(cls);
            } else {
                if (this.f6586e.isEmpty()) {
                    this.f6586e = new LinkedHashMap();
                }
                Map<Class<?>, Object> map = this.f6586e;
                T tCast = cls.cast(t2);
                kotlin.u.d.l.c(tCast);
                map.put(cls, tCast);
            }
            return this;
        }

        public a k(Object obj) {
            j(Object.class, obj);
            return this;
        }

        public a l(String str) {
            kotlin.u.d.l.e(str, PaymentConstants.URL);
            if (kotlin.text.p.z(str, "ws:", true)) {
                StringBuilder sb = new StringBuilder();
                sb.append("http:");
                String strSubstring = str.substring(3);
                kotlin.u.d.l.d(strSubstring, "(this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring);
                str = sb.toString();
            } else if (kotlin.text.p.z(str, "wss:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https:");
                String strSubstring2 = str.substring(4);
                kotlin.u.d.l.d(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring2);
                str = sb2.toString();
            }
            n(x.k.d(str));
            return this;
        }

        public a m(URL url) {
            kotlin.u.d.l.e(url, PaymentConstants.URL);
            x.b bVar = x.k;
            String string = url.toString();
            kotlin.u.d.l.d(string, "url.toString()");
            n(bVar.d(string));
            return this;
        }

        public a n(x xVar) {
            kotlin.u.d.l.e(xVar, PaymentConstants.URL);
            this.a = xVar;
            return this;
        }

        public a(d0 d0Var) {
            Map<Class<?>, Object> mapP;
            kotlin.u.d.l.e(d0Var, "request");
            this.f6586e = new LinkedHashMap();
            this.a = d0Var.l();
            this.f6585b = d0Var.h();
            this.d = d0Var.a();
            if (d0Var.c().isEmpty()) {
                mapP = new LinkedHashMap<>();
            } else {
                mapP = kotlin.collections.g0.p(d0Var.c());
            }
            this.f6586e = mapP;
            this.c = d0Var.f().d();
        }
    }
}
