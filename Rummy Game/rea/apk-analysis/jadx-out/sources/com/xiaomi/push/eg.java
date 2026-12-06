package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class eg implements eq<eg, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f501a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f502a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f503a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f504a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f505a = new BitSet(5);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f506b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f507b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f508b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f509c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f510c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f511d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f512e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f513f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f514g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f515h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f516i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f517j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f518k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f519l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f500a = new ff("XmPushActionRegistrationResult");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5464b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5465e = new ex("", (byte) 10, 6);
    private static final ex f = new ex("", (byte) 11, 7);
    private static final ex g = new ex("", (byte) 11, 8);
    private static final ex h = new ex("", (byte) 11, 9);
    private static final ex i = new ex("", (byte) 11, 10);
    private static final ex j = new ex("", (byte) 10, 11);
    private static final ex k = new ex("", (byte) 11, 12);
    private static final ex l = new ex("", (byte) 11, 13);
    private static final ex m = new ex("", (byte) 10, 14);
    private static final ex n = new ex("", (byte) 11, 15);
    private static final ex o = new ex("", (byte) 8, 16);
    private static final ex p = new ex("", (byte) 11, 17);
    private static final ex q = new ex("", (byte) 8, 18);
    private static final ex r = new ex("", (byte) 11, 19);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(eg egVar) {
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
        int iA13;
        int iA14;
        int iA15;
        int iA16;
        int iA17;
        int iA18;
        if (!eg.class.equals(egVar.getClass())) {
            return eg.class.getName().compareTo(egVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m373a()).compareTo(Boolean.valueOf(egVar.m373a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m373a() && (iA18 = er.a(this.f504a, egVar.f504a)) != 0) {
            return iA18;
        }
        int iCompareTo2 = Boolean.valueOf(m375b()).compareTo(Boolean.valueOf(egVar.m375b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m375b() && (iA17 = er.a(this.f503a, egVar.f503a)) != 0) {
            return iA17;
        }
        int iCompareTo3 = Boolean.valueOf(m376c()).compareTo(Boolean.valueOf(egVar.m376c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m376c() && (iA16 = er.a(this.f508b, egVar.f508b)) != 0) {
            return iA16;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(egVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA15 = er.a(this.f510c, egVar.f510c)) != 0) {
            return iA15;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(egVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA14 = er.a(this.f502a, egVar.f502a)) != 0) {
            return iA14;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(egVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA13 = er.a(this.f511d, egVar.f511d)) != 0) {
            return iA13;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(egVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA12 = er.a(this.f512e, egVar.f512e)) != 0) {
            return iA12;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(egVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA11 = er.a(this.f513f, egVar.f513f)) != 0) {
            return iA11;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(egVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA10 = er.a(this.f514g, egVar.f514g)) != 0) {
            return iA10;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(egVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA9 = er.a(this.f507b, egVar.f507b)) != 0) {
            return iA9;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(egVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA8 = er.a(this.f515h, egVar.f515h)) != 0) {
            return iA8;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(egVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA7 = er.a(this.f516i, egVar.f516i)) != 0) {
            return iA7;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(egVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA6 = er.a(this.f509c, egVar.f509c)) != 0) {
            return iA6;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(egVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA5 = er.a(this.f517j, egVar.f517j)) != 0) {
            return iA5;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(egVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA4 = er.a(this.f501a, egVar.f501a)) != 0) {
            return iA4;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(egVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA3 = er.a(this.f518k, egVar.f518k)) != 0) {
            return iA3;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(egVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA2 = er.a(this.f506b, egVar.f506b)) != 0) {
            return iA2;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(egVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!r() || (iA = er.a(this.f519l, egVar.f519l)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f502a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m371a() {
        return this.f508b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m372a() throws fb {
        if (this.f508b == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f510c != null) {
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
                if (e()) {
                    m372a();
                    return;
                }
                throw new fb("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f504a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f503a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f508b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f510c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f502a = faVar.mo411a();
                        a(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f511d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f512e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f513f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f514g = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 11:
                    if (b2 == 10) {
                        this.f507b = faVar.mo411a();
                        b(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f515h = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 13:
                    if (b2 == 11) {
                        this.f516i = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 14:
                    if (b2 == 10) {
                        this.f509c = faVar.mo411a();
                        c(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 15:
                    if (b2 == 11) {
                        this.f517j = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 16:
                    if (b2 == 8) {
                        this.f501a = faVar.mo410a();
                        d(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 17:
                    if (b2 == 11) {
                        this.f518k = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 18:
                    if (b2 == 8) {
                        this.f506b = faVar.mo410a();
                        e(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 19:
                    if (b2 == 11) {
                        this.f519l = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
            }
            fd.a(faVar, b2);
            faVar.g();
        }
    }

    public void a(boolean z) {
        this.f505a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m373a() {
        return this.f504a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m374a(eg egVar) {
        if (egVar == null) {
            return false;
        }
        boolean zM373a = m373a();
        boolean zM373a2 = egVar.m373a();
        if ((zM373a || zM373a2) && !(zM373a && zM373a2 && this.f504a.equals(egVar.f504a))) {
            return false;
        }
        boolean zM375b = m375b();
        boolean zM375b2 = egVar.m375b();
        if ((zM375b || zM375b2) && !(zM375b && zM375b2 && this.f503a.m321a(egVar.f503a))) {
            return false;
        }
        boolean zM376c = m376c();
        boolean zM376c2 = egVar.m376c();
        if ((zM376c || zM376c2) && !(zM376c && zM376c2 && this.f508b.equals(egVar.f508b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = egVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f510c.equals(egVar.f510c))) || this.f502a != egVar.f502a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = egVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f511d.equals(egVar.f511d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = egVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f512e.equals(egVar.f512e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = egVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f513f.equals(egVar.f513f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = egVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f514g.equals(egVar.f514g))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = egVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f507b == egVar.f507b)) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = egVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f515h.equals(egVar.f515h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = egVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f516i.equals(egVar.f516i))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = egVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f509c == egVar.f509c)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = egVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f517j.equals(egVar.f517j))) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = egVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f501a == egVar.f501a)) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = egVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f518k.equals(egVar.f518k))) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = egVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f506b == egVar.f506b)) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = egVar.r();
        if (zR || zR2) {
            return zR && zR2 && this.f519l.equals(egVar.f519l);
        }
        return true;
    }

    public String b() {
        return this.f513f;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m372a();
        faVar.a(f500a);
        if (this.f504a != null && m373a()) {
            faVar.a(a);
            faVar.a(this.f504a);
            faVar.b();
        }
        if (this.f503a != null && m375b()) {
            faVar.a(f5464b);
            this.f503a.b(faVar);
            faVar.b();
        }
        if (this.f508b != null) {
            faVar.a(c);
            faVar.a(this.f508b);
            faVar.b();
        }
        if (this.f510c != null) {
            faVar.a(d);
            faVar.a(this.f510c);
            faVar.b();
        }
        faVar.a(f5465e);
        faVar.a(this.f502a);
        faVar.b();
        if (this.f511d != null && f()) {
            faVar.a(f);
            faVar.a(this.f511d);
            faVar.b();
        }
        if (this.f512e != null && g()) {
            faVar.a(g);
            faVar.a(this.f512e);
            faVar.b();
        }
        if (this.f513f != null && h()) {
            faVar.a(h);
            faVar.a(this.f513f);
            faVar.b();
        }
        if (this.f514g != null && i()) {
            faVar.a(i);
            faVar.a(this.f514g);
            faVar.b();
        }
        if (j()) {
            faVar.a(j);
            faVar.a(this.f507b);
            faVar.b();
        }
        if (this.f515h != null && k()) {
            faVar.a(k);
            faVar.a(this.f515h);
            faVar.b();
        }
        if (this.f516i != null && l()) {
            faVar.a(l);
            faVar.a(this.f516i);
            faVar.b();
        }
        if (m()) {
            faVar.a(m);
            faVar.a(this.f509c);
            faVar.b();
        }
        if (this.f517j != null && n()) {
            faVar.a(n);
            faVar.a(this.f517j);
            faVar.b();
        }
        if (o()) {
            faVar.a(o);
            faVar.mo421a(this.f501a);
            faVar.b();
        }
        if (this.f518k != null && p()) {
            faVar.a(p);
            faVar.a(this.f518k);
            faVar.b();
        }
        if (q()) {
            faVar.a(q);
            faVar.mo421a(this.f506b);
            faVar.b();
        }
        if (this.f519l != null && r()) {
            faVar.a(r);
            faVar.a(this.f519l);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f505a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m375b() {
        return this.f503a != null;
    }

    public String c() {
        return this.f514g;
    }

    public void c(boolean z) {
        this.f505a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m376c() {
        return this.f508b != null;
    }

    public void d(boolean z) {
        this.f505a.set(3, z);
    }

    public boolean d() {
        return this.f510c != null;
    }

    public void e(boolean z) {
        this.f505a.set(4, z);
    }

    public boolean e() {
        return this.f505a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof eg)) {
            return m374a((eg) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f511d != null;
    }

    public boolean g() {
        return this.f512e != null;
    }

    public boolean h() {
        return this.f513f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f514g != null;
    }

    public boolean j() {
        return this.f505a.get(1);
    }

    public boolean k() {
        return this.f515h != null;
    }

    public boolean l() {
        return this.f516i != null;
    }

    public boolean m() {
        return this.f505a.get(2);
    }

    public boolean n() {
        return this.f517j != null;
    }

    public boolean o() {
        return this.f505a.get(3);
    }

    public boolean p() {
        return this.f518k != null;
    }

    public boolean q() {
        return this.f505a.get(4);
    }

    public boolean r() {
        return this.f519l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionRegistrationResult(");
        boolean z2 = false;
        if (m373a()) {
            sb.append("debug:");
            String str = this.f504a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m375b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            dv dvVar = this.f503a;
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
        String str2 = this.f508b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f510c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f502a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f511d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("regId:");
            String str5 = this.f512e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("regSecret:");
            String str6 = this.f513f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str7 = this.f514g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("registeredAt:");
            sb.append(this.f507b);
        }
        if (k()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f515h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("clientId:");
            String str9 = this.f516i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f509c);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str10 = this.f517j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f501a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("hybridPushEndpoint:");
            String str11 = this.f518k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (q()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f506b);
        }
        if (r()) {
            sb.append(", ");
            sb.append("region:");
            String str12 = this.f519l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
