package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class el implements eq<el, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f564a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f565a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f566a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f567a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f568a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f569b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f570c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f571d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f572e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f573f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f574g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f575h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f576i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f563a = new ff("XmPushActionUnRegistration");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5474b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5475e = new ex("", (byte) 11, 5);
    private static final ex f = new ex("", (byte) 11, 6);
    private static final ex g = new ex("", (byte) 11, 7);
    private static final ex h = new ex("", (byte) 11, 8);
    private static final ex i = new ex("", (byte) 11, 9);
    private static final ex j = new ex("", (byte) 11, 10);
    private static final ex k = new ex("", (byte) 2, 11);
    private static final ex l = new ex("", (byte) 10, 12);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(el elVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iA12;
        if (!el.class.equals(elVar.getClass())) {
            return el.class.getName().compareTo(elVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m395a()).compareTo(Boolean.valueOf(elVar.m395a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m395a() && (iA12 = er.a(this.f566a, elVar.f566a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(elVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA11 = er.a(this.f565a, elVar.f565a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(elVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA10 = er.a(this.f569b, elVar.f569b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(elVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA9 = er.a(this.f570c, elVar.f570c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(elVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA8 = er.a(this.f571d, elVar.f571d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(elVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA7 = er.a(this.f572e, elVar.f572e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(elVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = er.a(this.f573f, elVar.f573f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(elVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = er.a(this.f574g, elVar.f574g)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(elVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = er.a(this.f575h, elVar.f575h)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(elVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = er.a(this.f576i, elVar.f576i)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(elVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = er.a(this.f568a, elVar.f568a)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(elVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!l() || (iA = er.a(this.f564a, elVar.f564a)) == 0) {
            return 0;
        }
        return iA;
    }

    public el a(String str) {
        this.f569b = str;
        return this;
    }

    public void a() throws fb {
        if (this.f569b == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f570c != null) {
            return;
        }
        throw new fb("Required field 'appId' was not present! Struct: " + toString());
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
                        this.f566a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f565a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f569b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f570c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f571d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f572e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f573f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f574g = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f575h = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f576i = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f568a = faVar.mo422a();
                        a(true);
                    }
                    faVar.g();
                    break;
                case 12:
                    if (b2 == 10) {
                        this.f564a = faVar.mo411a();
                        b(true);
                    }
                    faVar.g();
                    break;
            }
            fd.a(faVar, b2);
            faVar.g();
        }
    }

    public void a(boolean z) {
        this.f567a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m395a() {
        return this.f566a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m396a(el elVar) {
        if (elVar == null) {
            return false;
        }
        boolean zM395a = m395a();
        boolean zM395a2 = elVar.m395a();
        if ((zM395a || zM395a2) && !(zM395a && zM395a2 && this.f566a.equals(elVar.f566a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = elVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f565a.m321a(elVar.f565a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = elVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f569b.equals(elVar.f569b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = elVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f570c.equals(elVar.f570c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = elVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f571d.equals(elVar.f571d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = elVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f572e.equals(elVar.f572e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = elVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f573f.equals(elVar.f573f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = elVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f574g.equals(elVar.f574g))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = elVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f575h.equals(elVar.f575h))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = elVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f576i.equals(elVar.f576i))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = elVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f568a == elVar.f568a)) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = elVar.l();
        if (zL || zL2) {
            return zL && zL2 && this.f564a == elVar.f564a;
        }
        return true;
    }

    public el b(String str) {
        this.f570c = str;
        return this;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        a();
        faVar.a(f563a);
        if (this.f566a != null && m395a()) {
            faVar.a(a);
            faVar.a(this.f566a);
            faVar.b();
        }
        if (this.f565a != null && b()) {
            faVar.a(f5474b);
            this.f565a.b(faVar);
            faVar.b();
        }
        if (this.f569b != null) {
            faVar.a(c);
            faVar.a(this.f569b);
            faVar.b();
        }
        if (this.f570c != null) {
            faVar.a(d);
            faVar.a(this.f570c);
            faVar.b();
        }
        if (this.f571d != null && e()) {
            faVar.a(f5475e);
            faVar.a(this.f571d);
            faVar.b();
        }
        if (this.f572e != null && f()) {
            faVar.a(f);
            faVar.a(this.f572e);
            faVar.b();
        }
        if (this.f573f != null && g()) {
            faVar.a(g);
            faVar.a(this.f573f);
            faVar.b();
        }
        if (this.f574g != null && h()) {
            faVar.a(h);
            faVar.a(this.f574g);
            faVar.b();
        }
        if (this.f575h != null && i()) {
            faVar.a(i);
            faVar.a(this.f575h);
            faVar.b();
        }
        if (this.f576i != null && j()) {
            faVar.a(j);
            faVar.a(this.f576i);
            faVar.b();
        }
        if (k()) {
            faVar.a(k);
            faVar.a(this.f568a);
            faVar.b();
        }
        if (l()) {
            faVar.a(l);
            faVar.a(this.f564a);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f567a.set(1, z);
    }

    public boolean b() {
        return this.f565a != null;
    }

    public el c(String str) {
        this.f571d = str;
        return this;
    }

    public boolean c() {
        return this.f569b != null;
    }

    public el d(String str) {
        this.f573f = str;
        return this;
    }

    public boolean d() {
        return this.f570c != null;
    }

    public el e(String str) {
        this.f574g = str;
        return this;
    }

    public boolean e() {
        return this.f571d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof el)) {
            return m396a((el) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f572e != null;
    }

    public boolean g() {
        return this.f573f != null;
    }

    public boolean h() {
        return this.f574g != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f575h != null;
    }

    public boolean j() {
        return this.f576i != null;
    }

    public boolean k() {
        return this.f567a.get(0);
    }

    public boolean l() {
        return this.f567a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistration(");
        boolean z2 = false;
        if (m395a()) {
            sb.append("debug:");
            String str = this.f566a;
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
            dv dvVar = this.f565a;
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
        String str2 = this.f569b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f570c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("regId:");
            String str4 = this.f571d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str5 = this.f572e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f573f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("token:");
            String str7 = this.f574g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str8 = this.f575h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f576i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f568a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f564a);
        }
        sb.append(")");
        return sb.toString();
    }
}
