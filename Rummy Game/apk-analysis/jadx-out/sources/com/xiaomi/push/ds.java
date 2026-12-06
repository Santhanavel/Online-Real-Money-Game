package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class ds implements eq<ds, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f332a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dt f333a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f334a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f335a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f336a = new BitSet(4);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f337a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f338b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f339b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f340c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f341c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f342d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f343e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f344f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f345g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f346h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f347i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f348j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f349k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f350l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f331a = new ff("PushMessage");
    private static final ex a = new ex("", (byte) 12, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5439b = new ex("", (byte) 11, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5440e = new ex("", (byte) 10, 5);
    private static final ex f = new ex("", (byte) 10, 6);
    private static final ex g = new ex("", (byte) 11, 7);
    private static final ex h = new ex("", (byte) 11, 8);
    private static final ex i = new ex("", (byte) 11, 9);
    private static final ex j = new ex("", (byte) 11, 10);
    private static final ex k = new ex("", (byte) 11, 11);
    private static final ex l = new ex("", (byte) 12, 12);
    private static final ex m = new ex("", (byte) 11, 13);
    private static final ex n = new ex("", (byte) 2, 14);
    private static final ex o = new ex("", (byte) 11, 15);
    private static final ex p = new ex("", (byte) 10, 16);
    private static final ex q = new ex("", (byte) 11, 20);
    private static final ex r = new ex("", (byte) 11, 21);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ds dsVar) {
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
        if (!ds.class.equals(dsVar.getClass())) {
            return ds.class.getName().compareTo(dsVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m303a()).compareTo(Boolean.valueOf(dsVar.m303a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m303a() && (iA18 = er.a(this.f334a, dsVar.f334a)) != 0) {
            return iA18;
        }
        int iCompareTo2 = Boolean.valueOf(m305b()).compareTo(Boolean.valueOf(dsVar.m305b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m305b() && (iA17 = er.a(this.f335a, dsVar.f335a)) != 0) {
            return iA17;
        }
        int iCompareTo3 = Boolean.valueOf(m306c()).compareTo(Boolean.valueOf(dsVar.m306c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m306c() && (iA16 = er.a(this.f339b, dsVar.f339b)) != 0) {
            return iA16;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(dsVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA15 = er.a(this.f341c, dsVar.f341c)) != 0) {
            return iA15;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(dsVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA14 = er.a(this.f332a, dsVar.f332a)) != 0) {
            return iA14;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(dsVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA13 = er.a(this.f338b, dsVar.f338b)) != 0) {
            return iA13;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(dsVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA12 = er.a(this.f342d, dsVar.f342d)) != 0) {
            return iA12;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(dsVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA11 = er.a(this.f343e, dsVar.f343e)) != 0) {
            return iA11;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(dsVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA10 = er.a(this.f344f, dsVar.f344f)) != 0) {
            return iA10;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(dsVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA9 = er.a(this.f345g, dsVar.f345g)) != 0) {
            return iA9;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(dsVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA8 = er.a(this.f346h, dsVar.f346h)) != 0) {
            return iA8;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(dsVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA7 = er.a(this.f333a, dsVar.f333a)) != 0) {
            return iA7;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(dsVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA6 = er.a(this.f347i, dsVar.f347i)) != 0) {
            return iA6;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(dsVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA5 = er.a(this.f337a, dsVar.f337a)) != 0) {
            return iA5;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(dsVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA4 = er.a(this.f348j, dsVar.f348j)) != 0) {
            return iA4;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(dsVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA3 = er.a(this.f340c, dsVar.f340c)) != 0) {
            return iA3;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(dsVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA2 = er.a(this.f349k, dsVar.f349k)) != 0) {
            return iA2;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(dsVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (!r() || (iA = er.a(this.f350l, dsVar.f350l)) == 0) {
            return 0;
        }
        return iA;
    }

    public long a() {
        return this.f332a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m301a() {
        return this.f335a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m302a() throws fb {
        if (this.f335a == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f339b == null) {
            throw new fb("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f341c != null) {
            return;
        }
        throw new fb("Required field 'payload' was not present! Struct: " + toString());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                faVar.f();
                m302a();
                return;
            }
            short s = exVarMo412a.f618a;
            if (s != 20) {
                if (s != 21) {
                    switch (s) {
                        case 1:
                            if (b2 == 12) {
                                dv dvVar = new dv();
                                this.f334a = dvVar;
                                dvVar.a(faVar);
                                continue;
                            }
                            break;
                        case 2:
                            if (b2 == 11) {
                                this.f335a = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 3:
                            if (b2 == 11) {
                                this.f339b = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 4:
                            if (b2 == 11) {
                                this.f341c = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 5:
                            if (b2 == 10) {
                                this.f332a = faVar.mo411a();
                                a(true);
                                continue;
                            }
                            break;
                        case 6:
                            if (b2 == 10) {
                                this.f338b = faVar.mo411a();
                                b(true);
                                continue;
                            }
                            break;
                        case 7:
                            if (b2 == 11) {
                                this.f342d = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 8:
                            if (b2 == 11) {
                                this.f343e = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 9:
                            if (b2 == 11) {
                                this.f344f = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 10:
                            if (b2 == 11) {
                                this.f345g = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 11:
                            if (b2 == 11) {
                                this.f346h = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 12:
                            if (b2 == 12) {
                                dt dtVar = new dt();
                                this.f333a = dtVar;
                                dtVar.a(faVar);
                                continue;
                            }
                            break;
                        case 13:
                            if (b2 == 11) {
                                this.f347i = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 14:
                            if (b2 == 2) {
                                this.f337a = faVar.mo422a();
                                c(true);
                            }
                            break;
                        case 15:
                            if (b2 == 11) {
                                this.f348j = faVar.mo417a();
                                continue;
                            }
                            break;
                        case 16:
                            if (b2 == 10) {
                                this.f340c = faVar.mo411a();
                                d(true);
                                continue;
                            }
                            break;
                    }
                    fd.a(faVar, b2);
                } else if (b2 == 11) {
                    this.f350l = faVar.mo417a();
                } else {
                    fd.a(faVar, b2);
                }
            } else if (b2 == 11) {
                this.f349k = faVar.mo417a();
            } else {
                fd.a(faVar, b2);
            }
            faVar.g();
        }
    }

    public void a(boolean z) {
        this.f336a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m303a() {
        return this.f334a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m304a(ds dsVar) {
        if (dsVar == null) {
            return false;
        }
        boolean zM303a = m303a();
        boolean zM303a2 = dsVar.m303a();
        if ((zM303a || zM303a2) && !(zM303a && zM303a2 && this.f334a.m321a(dsVar.f334a))) {
            return false;
        }
        boolean zM305b = m305b();
        boolean zM305b2 = dsVar.m305b();
        if ((zM305b || zM305b2) && !(zM305b && zM305b2 && this.f335a.equals(dsVar.f335a))) {
            return false;
        }
        boolean zM306c = m306c();
        boolean zM306c2 = dsVar.m306c();
        if ((zM306c || zM306c2) && !(zM306c && zM306c2 && this.f339b.equals(dsVar.f339b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = dsVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f341c.equals(dsVar.f341c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = dsVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f332a == dsVar.f332a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = dsVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f338b == dsVar.f338b)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = dsVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f342d.equals(dsVar.f342d))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = dsVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f343e.equals(dsVar.f343e))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = dsVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f344f.equals(dsVar.f344f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = dsVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f345g.equals(dsVar.f345g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = dsVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f346h.equals(dsVar.f346h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = dsVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f333a.m313a(dsVar.f333a))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = dsVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f347i.equals(dsVar.f347i))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = dsVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f337a == dsVar.f337a)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = dsVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f348j.equals(dsVar.f348j))) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = dsVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f340c == dsVar.f340c)) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = dsVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f349k.equals(dsVar.f349k))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = dsVar.r();
        if (zR || zR2) {
            return zR && zR2 && this.f350l.equals(dsVar.f350l);
        }
        return true;
    }

    public String b() {
        return this.f339b;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m302a();
        faVar.a(f331a);
        if (this.f334a != null && m303a()) {
            faVar.a(a);
            this.f334a.b(faVar);
            faVar.b();
        }
        if (this.f335a != null) {
            faVar.a(f5439b);
            faVar.a(this.f335a);
            faVar.b();
        }
        if (this.f339b != null) {
            faVar.a(c);
            faVar.a(this.f339b);
            faVar.b();
        }
        if (this.f341c != null) {
            faVar.a(d);
            faVar.a(this.f341c);
            faVar.b();
        }
        if (e()) {
            faVar.a(f5440e);
            faVar.a(this.f332a);
            faVar.b();
        }
        if (f()) {
            faVar.a(f);
            faVar.a(this.f338b);
            faVar.b();
        }
        if (this.f342d != null && g()) {
            faVar.a(g);
            faVar.a(this.f342d);
            faVar.b();
        }
        if (this.f343e != null && h()) {
            faVar.a(h);
            faVar.a(this.f343e);
            faVar.b();
        }
        if (this.f344f != null && i()) {
            faVar.a(i);
            faVar.a(this.f344f);
            faVar.b();
        }
        if (this.f345g != null && j()) {
            faVar.a(j);
            faVar.a(this.f345g);
            faVar.b();
        }
        if (this.f346h != null && k()) {
            faVar.a(k);
            faVar.a(this.f346h);
            faVar.b();
        }
        if (this.f333a != null && l()) {
            faVar.a(l);
            this.f333a.b(faVar);
            faVar.b();
        }
        if (this.f347i != null && m()) {
            faVar.a(m);
            faVar.a(this.f347i);
            faVar.b();
        }
        if (n()) {
            faVar.a(n);
            faVar.a(this.f337a);
            faVar.b();
        }
        if (this.f348j != null && o()) {
            faVar.a(o);
            faVar.a(this.f348j);
            faVar.b();
        }
        if (p()) {
            faVar.a(p);
            faVar.a(this.f340c);
            faVar.b();
        }
        if (this.f349k != null && q()) {
            faVar.a(q);
            faVar.a(this.f349k);
            faVar.b();
        }
        if (this.f350l != null && r()) {
            faVar.a(r);
            faVar.a(this.f350l);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f336a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m305b() {
        return this.f335a != null;
    }

    public String c() {
        return this.f341c;
    }

    public void c(boolean z) {
        this.f336a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m306c() {
        return this.f339b != null;
    }

    public void d(boolean z) {
        this.f336a.set(3, z);
    }

    public boolean d() {
        return this.f341c != null;
    }

    public boolean e() {
        return this.f336a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ds)) {
            return m304a((ds) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f336a.get(1);
    }

    public boolean g() {
        return this.f342d != null;
    }

    public boolean h() {
        return this.f343e != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f344f != null;
    }

    public boolean j() {
        return this.f345g != null;
    }

    public boolean k() {
        return this.f346h != null;
    }

    public boolean l() {
        return this.f333a != null;
    }

    public boolean m() {
        return this.f347i != null;
    }

    public boolean n() {
        return this.f336a.get(2);
    }

    public boolean o() {
        return this.f348j != null;
    }

    public boolean p() {
        return this.f336a.get(3);
    }

    public boolean q() {
        return this.f349k != null;
    }

    public boolean r() {
        return this.f350l != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("PushMessage(");
        if (m303a()) {
            sb.append("to:");
            dv dvVar = this.f334a;
            if (dvVar == null) {
                sb.append("null");
            } else {
                sb.append(dvVar);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str = this.f335a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f339b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("payload:");
        String str3 = this.f341c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("createAt:");
            sb.append(this.f332a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("ttl:");
            sb.append(this.f338b);
        }
        if (g()) {
            sb.append(", ");
            sb.append("collapseKey:");
            String str4 = this.f342d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f343e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("regId:");
            String str6 = this.f344f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f345g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("topic:");
            String str8 = this.f346h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("metaInfo:");
            dt dtVar = this.f333a;
            if (dtVar == null) {
                sb.append("null");
            } else {
                sb.append(dtVar);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f347i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f337a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f348j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f340c);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f349k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f350l;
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
