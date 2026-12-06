package okhttp3.k0.e;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.text.p;
import kotlin.u.d.g;
import kotlin.u.d.l;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.w;

/* JADX INFO: compiled from: CacheStrategy.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final a c = new a(null);
    private final d0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f6683b;

    /* JADX INFO: compiled from: CacheStrategy.kt */
    public static final class a {
        private a() {
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003b  */
        public final boolean a(f0 f0Var, d0 d0Var) {
            l.e(f0Var, "response");
            l.e(d0Var, "request");
            int iG = f0Var.g();
            if (iG != 200 && iG != 410 && iG != 414 && iG != 501 && iG != 203 && iG != 204) {
                if (iG == 307) {
                    if (f0.w(f0Var, "Expires", null, 2, null) == null && f0Var.b().c() == -1 && !f0Var.b().b() && !f0Var.b().a()) {
                        return false;
                    }
                } else if (iG != 308 && iG != 404 && iG != 405) {
                    switch (iG) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (f0.w(f0Var, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (f0Var.b().h() || d0Var.b().h()) ? false : true;
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: CacheStrategy.kt */
    public static final class b {
        private Date a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6684b;
        private Date c;
        private String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Date f6685e;
        private long f;
        private long g;
        private String h;
        private int i;
        private final long j;
        private final d0 k;
        private final f0 l;

        public b(long j, d0 d0Var, f0 f0Var) {
            l.e(d0Var, "request");
            this.j = j;
            this.k = d0Var;
            this.l = f0Var;
            this.i = -1;
            if (f0Var != null) {
                this.f = f0Var.L();
                this.g = this.l.H();
                w wVarX = this.l.x();
                int size = wVarX.size();
                for (int i = 0; i < size; i++) {
                    String strB = wVarX.b(i);
                    String strH = wVarX.h(i);
                    if (p.o(strB, "Date", true)) {
                        this.a = okhttp3.k0.g.c.a(strH);
                        this.f6684b = strH;
                    } else if (p.o(strB, "Expires", true)) {
                        this.f6685e = okhttp3.k0.g.c.a(strH);
                    } else if (p.o(strB, "Last-Modified", true)) {
                        this.c = okhttp3.k0.g.c.a(strH);
                        this.d = strH;
                    } else if (p.o(strB, "ETag", true)) {
                        this.h = strH;
                    } else if (p.o(strB, "Age", true)) {
                        this.i = okhttp3.k0.c.T(strH, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.a;
            long jMax = date != null ? Math.max(0L, this.g - date.getTime()) : 0L;
            int i = this.i;
            if (i != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
            }
            long j = this.g;
            return jMax + (j - this.f) + (this.j - j);
        }

        private final c c() {
            if (this.l == null) {
                return new c(this.k, null);
            }
            if (this.k.g() && this.l.m() == null) {
                return new c(this.k, null);
            }
            if (!c.c.a(this.l, this.k)) {
                return new c(this.k, null);
            }
            okhttp3.e eVarB = this.k.b();
            if (eVarB.g() || e(this.k)) {
                return new c(this.k, null);
            }
            okhttp3.e eVarB2 = this.l.b();
            long jA = a();
            long jD = d();
            if (eVarB.c() != -1) {
                jD = Math.min(jD, TimeUnit.SECONDS.toMillis(eVarB.c()));
            }
            long millis = 0;
            long millis2 = eVarB.e() != -1 ? TimeUnit.SECONDS.toMillis(eVarB.e()) : 0L;
            if (!eVarB2.f() && eVarB.d() != -1) {
                millis = TimeUnit.SECONDS.toMillis(eVarB.d());
            }
            if (!eVarB2.g()) {
                long j = millis2 + jA;
                if (j < millis + jD) {
                    f0.a aVarE = this.l.E();
                    if (j >= jD) {
                        aVarE.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarE.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, aVarE.c());
                }
            }
            String str = this.h;
            String str2 = "If-Modified-Since";
            if (str != null) {
                str2 = "If-None-Match";
            } else if (this.c != null) {
                str = this.d;
            } else {
                if (this.a == null) {
                    return new c(this.k, null);
                }
                str = this.f6684b;
            }
            w.a aVarD = this.k.f().d();
            l.c(str);
            aVarD.c(str2, str);
            d0.a aVarI = this.k.i();
            aVarI.f(aVarD.d());
            return new c(aVarI.b(), this.l);
        }

        private final long d() {
            f0 f0Var = this.l;
            l.c(f0Var);
            okhttp3.e eVarB = f0Var.b();
            if (eVarB.c() != -1) {
                return TimeUnit.SECONDS.toMillis(eVarB.c());
            }
            Date date = this.f6685e;
            if (date != null) {
                Date date2 = this.a;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.g);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.c == null || this.l.J().l().n() != null) {
                return 0L;
            }
            Date date3 = this.a;
            long time2 = date3 != null ? date3.getTime() : this.f;
            Date date4 = this.c;
            l.c(date4);
            long time3 = time2 - date4.getTime();
            if (time3 > 0) {
                return time3 / ((long) 10);
            }
            return 0L;
        }

        private final boolean e(d0 d0Var) {
            return (d0Var.d("If-Modified-Since") == null && d0Var.d("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            f0 f0Var = this.l;
            l.c(f0Var);
            return f0Var.b().c() == -1 && this.f6685e == null;
        }

        public final c b() {
            c cVarC = c();
            return (cVarC.b() == null || !this.k.b().i()) ? cVarC : new c(null, null);
        }
    }

    public c(d0 d0Var, f0 f0Var) {
        this.a = d0Var;
        this.f6683b = f0Var;
    }

    public final f0 a() {
        return this.f6683b;
    }

    public final d0 b() {
        return this.a;
    }
}
