package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ef implements eq<ef, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f470a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f471a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public du f472a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f473a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f474a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f476a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f478b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f479b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f480b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f482c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f483c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f485d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f486e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f487f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f488g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f489h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f490i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f491j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f492k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f493l;

    /* JADX INFO: renamed from: m, reason: collision with other field name */
    public String f494m;

    /* JADX INFO: renamed from: n, reason: collision with other field name */
    public String f495n;

    /* JADX INFO: renamed from: o, reason: collision with other field name */
    public String f496o;

    /* JADX INFO: renamed from: p, reason: collision with other field name */
    public String f497p;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    public String f498q;

    /* JADX INFO: renamed from: r, reason: collision with other field name */
    public String f499r;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f469a = new ff("XmPushActionRegistration");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5460b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5461e = new ex("", (byte) 11, 5);
    private static final ex f = new ex("", (byte) 11, 6);
    private static final ex g = new ex("", (byte) 11, 7);
    private static final ex h = new ex("", (byte) 11, 8);
    private static final ex i = new ex("", (byte) 11, 9);
    private static final ex j = new ex("", (byte) 11, 10);
    private static final ex k = new ex("", (byte) 11, 11);
    private static final ex l = new ex("", (byte) 11, 12);
    private static final ex m = new ex("", (byte) 8, 13);
    private static final ex n = new ex("", (byte) 8, 14);
    private static final ex o = new ex("", (byte) 11, 15);
    private static final ex p = new ex("", (byte) 11, 16);
    private static final ex q = new ex("", (byte) 11, 17);
    private static final ex r = new ex("", (byte) 11, 18);
    private static final ex s = new ex("", (byte) 8, 19);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final ex f5462t = new ex("", (byte) 8, 20);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ex f5463u = new ex("", (byte) 2, 21);
    private static final ex v = new ex("", (byte) 10, 22);
    private static final ex w = new ex("", (byte) 10, 23);
    private static final ex x = new ex("", (byte) 11, 24);
    private static final ex y = new ex("", (byte) 11, 25);
    private static final ex z = new ex("", (byte) 2, 26);
    private static final ex A = new ex("", (byte) 13, 100);
    private static final ex B = new ex("", (byte) 2, 101);
    private static final ex C = new ex("", (byte) 11, 102);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f475a = new BitSet(8);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f477a = true;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public boolean f484c = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f481b = false;

    public boolean A() {
        return this.f476a != null;
    }

    public boolean B() {
        return this.f475a.get(7);
    }

    public boolean C() {
        return this.f499r != null;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ef efVar) {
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
        int iA19;
        int iA20;
        int iA21;
        int iA22;
        int iA23;
        int iA24;
        int iA25;
        int iA26;
        int iA27;
        int iA28;
        int iA29;
        if (!ef.class.equals(efVar.getClass())) {
            return ef.class.getName().compareTo(efVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m367a()).compareTo(Boolean.valueOf(efVar.m367a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m367a() && (iA29 = er.a(this.f474a, efVar.f474a)) != 0) {
            return iA29;
        }
        int iCompareTo2 = Boolean.valueOf(m369b()).compareTo(Boolean.valueOf(efVar.m369b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m369b() && (iA28 = er.a(this.f473a, efVar.f473a)) != 0) {
            return iA28;
        }
        int iCompareTo3 = Boolean.valueOf(m370c()).compareTo(Boolean.valueOf(efVar.m370c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m370c() && (iA27 = er.a(this.f480b, efVar.f480b)) != 0) {
            return iA27;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(efVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA26 = er.a(this.f483c, efVar.f483c)) != 0) {
            return iA26;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(efVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA25 = er.a(this.f485d, efVar.f485d)) != 0) {
            return iA25;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(efVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA24 = er.a(this.f486e, efVar.f486e)) != 0) {
            return iA24;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(efVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA23 = er.a(this.f487f, efVar.f487f)) != 0) {
            return iA23;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(efVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA22 = er.a(this.f488g, efVar.f488g)) != 0) {
            return iA22;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(efVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA21 = er.a(this.f489h, efVar.f489h)) != 0) {
            return iA21;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(efVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA20 = er.a(this.f490i, efVar.f490i)) != 0) {
            return iA20;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(efVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA19 = er.a(this.f491j, efVar.f491j)) != 0) {
            return iA19;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(efVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA18 = er.a(this.f492k, efVar.f492k)) != 0) {
            return iA18;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(efVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA17 = er.a(this.f470a, efVar.f470a)) != 0) {
            return iA17;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(efVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA16 = er.a(this.f478b, efVar.f478b)) != 0) {
            return iA16;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(efVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA15 = er.a(this.f493l, efVar.f493l)) != 0) {
            return iA15;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(efVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA14 = er.a(this.f494m, efVar.f494m)) != 0) {
            return iA14;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(efVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA13 = er.a(this.f495n, efVar.f495n)) != 0) {
            return iA13;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(efVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA12 = er.a(this.f496o, efVar.f496o)) != 0) {
            return iA12;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(efVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA11 = er.a(this.f482c, efVar.f482c)) != 0) {
            return iA11;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(efVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (t() && (iA10 = er.a(this.f472a, efVar.f472a)) != 0) {
            return iA10;
        }
        int iCompareTo21 = Boolean.valueOf(u()).compareTo(Boolean.valueOf(efVar.u()));
        if (iCompareTo21 != 0) {
            return iCompareTo21;
        }
        if (u() && (iA9 = er.a(this.f477a, efVar.f477a)) != 0) {
            return iA9;
        }
        int iCompareTo22 = Boolean.valueOf(v()).compareTo(Boolean.valueOf(efVar.v()));
        if (iCompareTo22 != 0) {
            return iCompareTo22;
        }
        if (v() && (iA8 = er.a(this.f471a, efVar.f471a)) != 0) {
            return iA8;
        }
        int iCompareTo23 = Boolean.valueOf(w()).compareTo(Boolean.valueOf(efVar.w()));
        if (iCompareTo23 != 0) {
            return iCompareTo23;
        }
        if (w() && (iA7 = er.a(this.f479b, efVar.f479b)) != 0) {
            return iA7;
        }
        int iCompareTo24 = Boolean.valueOf(x()).compareTo(Boolean.valueOf(efVar.x()));
        if (iCompareTo24 != 0) {
            return iCompareTo24;
        }
        if (x() && (iA6 = er.a(this.f497p, efVar.f497p)) != 0) {
            return iA6;
        }
        int iCompareTo25 = Boolean.valueOf(y()).compareTo(Boolean.valueOf(efVar.y()));
        if (iCompareTo25 != 0) {
            return iCompareTo25;
        }
        if (y() && (iA5 = er.a(this.f498q, efVar.f498q)) != 0) {
            return iA5;
        }
        int iCompareTo26 = Boolean.valueOf(z()).compareTo(Boolean.valueOf(efVar.z()));
        if (iCompareTo26 != 0) {
            return iCompareTo26;
        }
        if (z() && (iA4 = er.a(this.f481b, efVar.f481b)) != 0) {
            return iA4;
        }
        int iCompareTo27 = Boolean.valueOf(A()).compareTo(Boolean.valueOf(efVar.A()));
        if (iCompareTo27 != 0) {
            return iCompareTo27;
        }
        if (A() && (iA3 = er.a(this.f476a, efVar.f476a)) != 0) {
            return iA3;
        }
        int iCompareTo28 = Boolean.valueOf(B()).compareTo(Boolean.valueOf(efVar.B()));
        if (iCompareTo28 != 0) {
            return iCompareTo28;
        }
        if (B() && (iA2 = er.a(this.f484c, efVar.f484c)) != 0) {
            return iA2;
        }
        int iCompareTo29 = Boolean.valueOf(C()).compareTo(Boolean.valueOf(efVar.C()));
        if (iCompareTo29 != 0) {
            return iCompareTo29;
        }
        if (!C() || (iA = er.a(this.f499r, efVar.f499r)) == 0) {
            return 0;
        }
        return iA;
    }

    public ef a(int i2) {
        this.f470a = i2;
        a(true);
        return this;
    }

    public ef a(du duVar) {
        this.f472a = duVar;
        return this;
    }

    public ef a(String str) {
        this.f480b = str;
        return this;
    }

    public String a() {
        return this.f480b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m366a() throws fb {
        if (this.f480b == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f483c == null) {
            throw new fb("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f487f != null) {
            return;
        }
        throw new fb("Required field 'token' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                faVar.f();
                m366a();
                return;
            }
            short s2 = exVarMo412a.f618a;
            switch (s2) {
                case 1:
                    if (b2 == 11) {
                        this.f474a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f473a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f480b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f483c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f485d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f486e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f487f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f488g = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f489h = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f490i = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f491j = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f492k = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 13:
                    if (b2 == 8) {
                        this.f470a = faVar.mo410a();
                        a(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 14:
                    if (b2 == 8) {
                        this.f478b = faVar.mo410a();
                        b(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 15:
                    if (b2 == 11) {
                        this.f493l = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 16:
                    if (b2 == 11) {
                        this.f494m = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 17:
                    if (b2 == 11) {
                        this.f495n = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 18:
                    if (b2 == 11) {
                        this.f496o = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 19:
                    if (b2 == 8) {
                        this.f482c = faVar.mo410a();
                        c(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 20:
                    if (b2 == 8) {
                        this.f472a = du.a(faVar.mo410a());
                        continue;
                    }
                    faVar.g();
                    break;
                case 21:
                    if (b2 == 2) {
                        this.f477a = faVar.mo422a();
                        d(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 22:
                    if (b2 == 10) {
                        this.f471a = faVar.mo411a();
                        e(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 23:
                    if (b2 == 10) {
                        this.f479b = faVar.mo411a();
                        f(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 24:
                    if (b2 == 11) {
                        this.f497p = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 25:
                    if (b2 == 11) {
                        this.f498q = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 26:
                    if (b2 == 2) {
                        this.f481b = faVar.mo422a();
                        g(true);
                        continue;
                    }
                    faVar.g();
                    break;
                default:
                    switch (s2) {
                        case 100:
                            if (b2 == 13) {
                                ez ezVarMo414a = faVar.mo414a();
                                this.f476a = new HashMap(ezVarMo414a.f620a * 2);
                                for (int i2 = 0; i2 < ezVarMo414a.f620a; i2++) {
                                    this.f476a.put(faVar.mo417a(), faVar.mo417a());
                                }
                                faVar.h();
                            }
                            faVar.g();
                            break;
                        case 101:
                            if (b2 == 2) {
                                this.f484c = faVar.mo422a();
                                h(true);
                                continue;
                            }
                            faVar.g();
                            break;
                        case 102:
                            if (b2 == 11) {
                                this.f499r = faVar.mo417a();
                                continue;
                            }
                            faVar.g();
                            break;
                    }
                    break;
            }
            fd.a(faVar, b2);
            faVar.g();
        }
    }

    public void a(boolean z2) {
        this.f475a.set(0, z2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m367a() {
        return this.f474a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m368a(ef efVar) {
        if (efVar == null) {
            return false;
        }
        boolean zM367a = m367a();
        boolean zM367a2 = efVar.m367a();
        if ((zM367a || zM367a2) && !(zM367a && zM367a2 && this.f474a.equals(efVar.f474a))) {
            return false;
        }
        boolean zM369b = m369b();
        boolean zM369b2 = efVar.m369b();
        if ((zM369b || zM369b2) && !(zM369b && zM369b2 && this.f473a.m321a(efVar.f473a))) {
            return false;
        }
        boolean zM370c = m370c();
        boolean zM370c2 = efVar.m370c();
        if ((zM370c || zM370c2) && !(zM370c && zM370c2 && this.f480b.equals(efVar.f480b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = efVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f483c.equals(efVar.f483c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = efVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f485d.equals(efVar.f485d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = efVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f486e.equals(efVar.f486e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = efVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f487f.equals(efVar.f487f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = efVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f488g.equals(efVar.f488g))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = efVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f489h.equals(efVar.f489h))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = efVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f490i.equals(efVar.f490i))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = efVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f491j.equals(efVar.f491j))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = efVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f492k.equals(efVar.f492k))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = efVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f470a == efVar.f470a)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = efVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f478b == efVar.f478b)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = efVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f493l.equals(efVar.f493l))) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = efVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f494m.equals(efVar.f494m))) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = efVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f495n.equals(efVar.f495n))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = efVar.r();
        if ((zR || zR2) && !(zR && zR2 && this.f496o.equals(efVar.f496o))) {
            return false;
        }
        boolean zS = s();
        boolean zS2 = efVar.s();
        if ((zS || zS2) && !(zS && zS2 && this.f482c == efVar.f482c)) {
            return false;
        }
        boolean zT = t();
        boolean zT2 = efVar.t();
        if ((zT || zT2) && !(zT && zT2 && this.f472a.equals(efVar.f472a))) {
            return false;
        }
        boolean zU = u();
        boolean zU2 = efVar.u();
        if ((zU || zU2) && !(zU && zU2 && this.f477a == efVar.f477a)) {
            return false;
        }
        boolean zV = v();
        boolean zV2 = efVar.v();
        if ((zV || zV2) && !(zV && zV2 && this.f471a == efVar.f471a)) {
            return false;
        }
        boolean zW = w();
        boolean zW2 = efVar.w();
        if ((zW || zW2) && !(zW && zW2 && this.f479b == efVar.f479b)) {
            return false;
        }
        boolean zX = x();
        boolean zX2 = efVar.x();
        if ((zX || zX2) && !(zX && zX2 && this.f497p.equals(efVar.f497p))) {
            return false;
        }
        boolean zY = y();
        boolean zY2 = efVar.y();
        if ((zY || zY2) && !(zY && zY2 && this.f498q.equals(efVar.f498q))) {
            return false;
        }
        boolean z2 = z();
        boolean z3 = efVar.z();
        if ((z2 || z3) && !(z2 && z3 && this.f481b == efVar.f481b)) {
            return false;
        }
        boolean zA = A();
        boolean zA2 = efVar.A();
        if ((zA || zA2) && !(zA && zA2 && this.f476a.equals(efVar.f476a))) {
            return false;
        }
        boolean zB = B();
        boolean zB2 = efVar.B();
        if ((zB || zB2) && !(zB && zB2 && this.f484c == efVar.f484c)) {
            return false;
        }
        boolean zC = C();
        boolean zC2 = efVar.C();
        if (zC || zC2) {
            return zC && zC2 && this.f499r.equals(efVar.f499r);
        }
        return true;
    }

    public ef b(int i2) {
        this.f478b = i2;
        b(true);
        return this;
    }

    public ef b(String str) {
        this.f483c = str;
        return this;
    }

    public String b() {
        return this.f483c;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m366a();
        faVar.a(f469a);
        if (this.f474a != null && m367a()) {
            faVar.a(a);
            faVar.a(this.f474a);
            faVar.b();
        }
        if (this.f473a != null && m369b()) {
            faVar.a(f5460b);
            this.f473a.b(faVar);
            faVar.b();
        }
        if (this.f480b != null) {
            faVar.a(c);
            faVar.a(this.f480b);
            faVar.b();
        }
        if (this.f483c != null) {
            faVar.a(d);
            faVar.a(this.f483c);
            faVar.b();
        }
        if (this.f485d != null && e()) {
            faVar.a(f5461e);
            faVar.a(this.f485d);
            faVar.b();
        }
        if (this.f486e != null && f()) {
            faVar.a(f);
            faVar.a(this.f486e);
            faVar.b();
        }
        if (this.f487f != null) {
            faVar.a(g);
            faVar.a(this.f487f);
            faVar.b();
        }
        if (this.f488g != null && h()) {
            faVar.a(h);
            faVar.a(this.f488g);
            faVar.b();
        }
        if (this.f489h != null && i()) {
            faVar.a(i);
            faVar.a(this.f489h);
            faVar.b();
        }
        if (this.f490i != null && j()) {
            faVar.a(j);
            faVar.a(this.f490i);
            faVar.b();
        }
        if (this.f491j != null && k()) {
            faVar.a(k);
            faVar.a(this.f491j);
            faVar.b();
        }
        if (this.f492k != null && l()) {
            faVar.a(l);
            faVar.a(this.f492k);
            faVar.b();
        }
        if (m()) {
            faVar.a(m);
            faVar.mo421a(this.f470a);
            faVar.b();
        }
        if (n()) {
            faVar.a(n);
            faVar.mo421a(this.f478b);
            faVar.b();
        }
        if (this.f493l != null && o()) {
            faVar.a(o);
            faVar.a(this.f493l);
            faVar.b();
        }
        if (this.f494m != null && p()) {
            faVar.a(p);
            faVar.a(this.f494m);
            faVar.b();
        }
        if (this.f495n != null && q()) {
            faVar.a(q);
            faVar.a(this.f495n);
            faVar.b();
        }
        if (this.f496o != null && r()) {
            faVar.a(r);
            faVar.a(this.f496o);
            faVar.b();
        }
        if (s()) {
            faVar.a(s);
            faVar.mo421a(this.f482c);
            faVar.b();
        }
        if (this.f472a != null && t()) {
            faVar.a(f5462t);
            faVar.mo421a(this.f472a.a());
            faVar.b();
        }
        if (u()) {
            faVar.a(f5463u);
            faVar.a(this.f477a);
            faVar.b();
        }
        if (v()) {
            faVar.a(v);
            faVar.a(this.f471a);
            faVar.b();
        }
        if (w()) {
            faVar.a(w);
            faVar.a(this.f479b);
            faVar.b();
        }
        if (this.f497p != null && x()) {
            faVar.a(x);
            faVar.a(this.f497p);
            faVar.b();
        }
        if (this.f498q != null && y()) {
            faVar.a(y);
            faVar.a(this.f498q);
            faVar.b();
        }
        if (z()) {
            faVar.a(z);
            faVar.a(this.f481b);
            faVar.b();
        }
        if (this.f476a != null && A()) {
            faVar.a(A);
            faVar.a(new ez((byte) 11, (byte) 11, this.f476a.size()));
            for (Map.Entry<String, String> entry : this.f476a.entrySet()) {
                faVar.a(entry.getKey());
                faVar.a(entry.getValue());
            }
            faVar.d();
            faVar.b();
        }
        if (B()) {
            faVar.a(B);
            faVar.a(this.f484c);
            faVar.b();
        }
        if (this.f499r != null && C()) {
            faVar.a(C);
            faVar.a(this.f499r);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z2) {
        this.f475a.set(1, z2);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m369b() {
        return this.f473a != null;
    }

    public ef c(int i2) {
        this.f482c = i2;
        c(true);
        return this;
    }

    public ef c(String str) {
        this.f485d = str;
        return this;
    }

    public String c() {
        return this.f487f;
    }

    public void c(boolean z2) {
        this.f475a.set(2, z2);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m370c() {
        return this.f480b != null;
    }

    public ef d(String str) {
        this.f486e = str;
        return this;
    }

    public void d(boolean z2) {
        this.f475a.set(3, z2);
    }

    public boolean d() {
        return this.f483c != null;
    }

    public ef e(String str) {
        this.f487f = str;
        return this;
    }

    public void e(boolean z2) {
        this.f475a.set(4, z2);
    }

    public boolean e() {
        return this.f485d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ef)) {
            return m368a((ef) obj);
        }
        return false;
    }

    public ef f(String str) {
        this.f488g = str;
        return this;
    }

    public void f(boolean z2) {
        this.f475a.set(5, z2);
    }

    public boolean f() {
        return this.f486e != null;
    }

    public ef g(String str) {
        this.f489h = str;
        return this;
    }

    public void g(boolean z2) {
        this.f475a.set(6, z2);
    }

    public boolean g() {
        return this.f487f != null;
    }

    public ef h(String str) {
        this.f492k = str;
        return this;
    }

    public void h(boolean z2) {
        this.f475a.set(7, z2);
    }

    public boolean h() {
        return this.f488g != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f489h != null;
    }

    public boolean j() {
        return this.f490i != null;
    }

    public boolean k() {
        return this.f491j != null;
    }

    public boolean l() {
        return this.f492k != null;
    }

    public boolean m() {
        return this.f475a.get(0);
    }

    public boolean n() {
        return this.f475a.get(1);
    }

    public boolean o() {
        return this.f493l != null;
    }

    public boolean p() {
        return this.f494m != null;
    }

    public boolean q() {
        return this.f495n != null;
    }

    public boolean r() {
        return this.f496o != null;
    }

    public boolean s() {
        return this.f475a.get(2);
    }

    public boolean t() {
        return this.f472a != null;
    }

    public String toString() {
        boolean z2;
        StringBuilder sb = new StringBuilder("XmPushActionRegistration(");
        boolean z3 = false;
        if (m367a()) {
            sb.append("debug:");
            String str = this.f474a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (m369b()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("target:");
            dv dvVar = this.f473a;
            if (dvVar == null) {
                sb.append("null");
            } else {
                sb.append(dvVar);
            }
        } else {
            z3 = z2;
        }
        if (!z3) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f480b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f483c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str4 = this.f485d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f486e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        sb.append(", ");
        sb.append("token:");
        String str6 = this.f487f;
        if (str6 == null) {
            sb.append("null");
        } else {
            sb.append(str6);
        }
        if (h()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str7 = this.f488g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f489h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("sdkVersion:");
            String str9 = this.f490i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str10 = this.f491j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("pushSdkVersionName:");
            String str11 = this.f492k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f470a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f478b);
        }
        if (o()) {
            sb.append(", ");
            sb.append("androidId:");
            String str12 = this.f493l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        if (p()) {
            sb.append(", ");
            sb.append("imei:");
            String str13 = this.f494m;
            if (str13 == null) {
                sb.append("null");
            } else {
                sb.append(str13);
            }
        }
        if (q()) {
            sb.append(", ");
            sb.append("serial:");
            String str14 = this.f495n;
            if (str14 == null) {
                sb.append("null");
            } else {
                sb.append(str14);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str15 = this.f496o;
            if (str15 == null) {
                sb.append("null");
            } else {
                sb.append(str15);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("spaceId:");
            sb.append(this.f482c);
        }
        if (t()) {
            sb.append(", ");
            sb.append("reason:");
            du duVar = this.f472a;
            if (duVar == null) {
                sb.append("null");
            } else {
                sb.append(duVar);
            }
        }
        if (u()) {
            sb.append(", ");
            sb.append("validateToken:");
            sb.append(this.f477a);
        }
        if (v()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f471a);
        }
        if (w()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f479b);
        }
        if (x()) {
            sb.append(", ");
            sb.append("subImei:");
            String str16 = this.f497p;
            if (str16 == null) {
                sb.append("null");
            } else {
                sb.append(str16);
            }
        }
        if (y()) {
            sb.append(", ");
            sb.append("subImeiMd5:");
            String str17 = this.f498q;
            if (str17 == null) {
                sb.append("null");
            } else {
                sb.append(str17);
            }
        }
        if (z()) {
            sb.append(", ");
            sb.append("isHybridFrame:");
            sb.append(this.f481b);
        }
        if (A()) {
            sb.append(", ");
            sb.append("connectionAttrs:");
            Map<String, String> map = this.f476a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (B()) {
            sb.append(", ");
            sb.append("cleanOldRegInfo:");
            sb.append(this.f484c);
        }
        if (C()) {
            sb.append(", ");
            sb.append("oldRegId:");
            String str18 = this.f499r;
            if (str18 == null) {
                sb.append("null");
            } else {
                sb.append(str18);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public boolean u() {
        return this.f475a.get(3);
    }

    public boolean v() {
        return this.f475a.get(4);
    }

    public boolean w() {
        return this.f475a.get(5);
    }

    public boolean x() {
        return this.f497p != null;
    }

    public boolean y() {
        return this.f498q != null;
    }

    public boolean z() {
        return this.f475a.get(6);
    }
}
