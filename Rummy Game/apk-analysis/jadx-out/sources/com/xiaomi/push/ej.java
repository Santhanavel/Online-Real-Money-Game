package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ej implements eq<ej, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f544a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f545a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f546a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f547b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f548c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f549d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f550e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f551f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f543a = new ff("XmPushActionSubscription");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5470b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5471e = new ex("", (byte) 11, 5);
    private static final ex f = new ex("", (byte) 11, 6);
    private static final ex g = new ex("", (byte) 11, 7);
    private static final ex h = new ex("", (byte) 15, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ej ejVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!ej.class.equals(ejVar.getClass())) {
            return ej.class.getName().compareTo(ejVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m388a()).compareTo(Boolean.valueOf(ejVar.m388a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m388a() && (iA8 = er.a(this.f545a, ejVar.f545a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ejVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA7 = er.a(this.f544a, ejVar.f544a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ejVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA6 = er.a(this.f547b, ejVar.f547b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ejVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA5 = er.a(this.f548c, ejVar.f548c)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ejVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA4 = er.a(this.f549d, ejVar.f549d)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ejVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA3 = er.a(this.f550e, ejVar.f550e)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ejVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA2 = er.a(this.f551f, ejVar.f551f)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ejVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!h() || (iA = er.a(this.f546a, ejVar.f546a)) == 0) {
            return 0;
        }
        return iA;
    }

    public ej a(String str) {
        this.f547b = str;
        return this;
    }

    public void a() throws fb {
        if (this.f547b == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f548c == null) {
            throw new fb("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f549d != null) {
            return;
        }
        throw new fb("Required field 'topic' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                faVar.f();
                a();
                return;
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f545a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f544a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f547b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f548c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f549d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f550e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f551f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 15) {
                        ey eyVarMo413a = faVar.mo413a();
                        this.f546a = new ArrayList(eyVarMo413a.f619a);
                        for (int i = 0; i < eyVarMo413a.f619a; i++) {
                            this.f546a.add(faVar.mo417a());
                        }
                        faVar.i();
                    }
                    faVar.g();
                    break;
            }
            fd.a(faVar, b2);
            faVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m388a() {
        return this.f545a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m389a(ej ejVar) {
        if (ejVar == null) {
            return false;
        }
        boolean zM388a = m388a();
        boolean zM388a2 = ejVar.m388a();
        if ((zM388a || zM388a2) && !(zM388a && zM388a2 && this.f545a.equals(ejVar.f545a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = ejVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f544a.m321a(ejVar.f544a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ejVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f547b.equals(ejVar.f547b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ejVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f548c.equals(ejVar.f548c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ejVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f549d.equals(ejVar.f549d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ejVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f550e.equals(ejVar.f550e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ejVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f551f.equals(ejVar.f551f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ejVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f546a.equals(ejVar.f546a);
        }
        return true;
    }

    public ej b(String str) {
        this.f548c = str;
        return this;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        a();
        faVar.a(f543a);
        if (this.f545a != null && m388a()) {
            faVar.a(a);
            faVar.a(this.f545a);
            faVar.b();
        }
        if (this.f544a != null && b()) {
            faVar.a(f5470b);
            this.f544a.b(faVar);
            faVar.b();
        }
        if (this.f547b != null) {
            faVar.a(c);
            faVar.a(this.f547b);
            faVar.b();
        }
        if (this.f548c != null) {
            faVar.a(d);
            faVar.a(this.f548c);
            faVar.b();
        }
        if (this.f549d != null) {
            faVar.a(f5471e);
            faVar.a(this.f549d);
            faVar.b();
        }
        if (this.f550e != null && f()) {
            faVar.a(f);
            faVar.a(this.f550e);
            faVar.b();
        }
        if (this.f551f != null && g()) {
            faVar.a(g);
            faVar.a(this.f551f);
            faVar.b();
        }
        if (this.f546a != null && h()) {
            faVar.a(h);
            faVar.a(new ey((byte) 11, this.f546a.size()));
            Iterator<String> it = this.f546a.iterator();
            while (it.hasNext()) {
                faVar.a(it.next());
            }
            faVar.e();
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public boolean b() {
        return this.f544a != null;
    }

    public ej c(String str) {
        this.f549d = str;
        return this;
    }

    public boolean c() {
        return this.f547b != null;
    }

    public ej d(String str) {
        this.f550e = str;
        return this;
    }

    public boolean d() {
        return this.f548c != null;
    }

    public ej e(String str) {
        this.f551f = str;
        return this;
    }

    public boolean e() {
        return this.f549d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ej)) {
            return m389a((ej) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f550e != null;
    }

    public boolean g() {
        return this.f551f != null;
    }

    public boolean h() {
        return this.f546a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscription(");
        boolean z2 = false;
        if (m388a()) {
            sb.append("debug:");
            String str = this.f545a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            dv dvVar = this.f544a;
            if (dvVar == null) {
                sb.append("null");
            } else {
                sb.append(dvVar);
            }
        } else {
            z2 = z;
        }
        if (!z2) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f547b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f548c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f549d;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f550e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f551f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f546a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
