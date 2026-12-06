package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class dw implements eq<dw, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f377a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f378a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f379a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ei f380a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f381a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f383a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public short f384a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f386b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public short f387b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f388c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f389d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f390e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f391f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f392g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f393h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f394i;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public String f395j;

    /* JADX INFO: renamed from: k, reason: collision with other field name */
    public String f396k;

    /* JADX INFO: renamed from: l, reason: collision with other field name */
    public String f397l;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f376a = new ff("XmPushActionAckMessage");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5446b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5447e = new ex("", (byte) 10, 5);
    private static final ex f = new ex("", (byte) 11, 6);
    private static final ex g = new ex("", (byte) 11, 7);
    private static final ex h = new ex("", (byte) 12, 8);
    private static final ex i = new ex("", (byte) 11, 9);
    private static final ex j = new ex("", (byte) 11, 10);
    private static final ex k = new ex("", (byte) 2, 11);
    private static final ex l = new ex("", (byte) 11, 12);
    private static final ex m = new ex("", (byte) 11, 13);
    private static final ex n = new ex("", (byte) 11, 14);
    private static final ex o = new ex("", (byte) 6, 15);
    private static final ex p = new ex("", (byte) 6, 16);
    private static final ex q = new ex("", (byte) 11, 20);
    private static final ex r = new ex("", (byte) 11, 21);
    private static final ex s = new ex("", (byte) 8, 22);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final ex f5448t = new ex("", (byte) 13, 23);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f382a = new BitSet(5);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f385a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(dw dwVar) {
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
        if (!dw.class.equals(dwVar.getClass())) {
            return dw.class.getName().compareTo(dwVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m322a()).compareTo(Boolean.valueOf(dwVar.m322a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m322a() && (iA20 = er.a(this.f381a, dwVar.f381a)) != 0) {
            return iA20;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(dwVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA19 = er.a(this.f379a, dwVar.f379a)) != 0) {
            return iA19;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(dwVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA18 = er.a(this.f386b, dwVar.f386b)) != 0) {
            return iA18;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(dwVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA17 = er.a(this.f388c, dwVar.f388c)) != 0) {
            return iA17;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(dwVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA16 = er.a(this.f378a, dwVar.f378a)) != 0) {
            return iA16;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(dwVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA15 = er.a(this.f389d, dwVar.f389d)) != 0) {
            return iA15;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(dwVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA14 = er.a(this.f390e, dwVar.f390e)) != 0) {
            return iA14;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(dwVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA13 = er.a(this.f380a, dwVar.f380a)) != 0) {
            return iA13;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(dwVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA12 = er.a(this.f391f, dwVar.f391f)) != 0) {
            return iA12;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(dwVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA11 = er.a(this.f392g, dwVar.f392g)) != 0) {
            return iA11;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(dwVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA10 = er.a(this.f385a, dwVar.f385a)) != 0) {
            return iA10;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(dwVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA9 = er.a(this.f393h, dwVar.f393h)) != 0) {
            return iA9;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(dwVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA8 = er.a(this.f394i, dwVar.f394i)) != 0) {
            return iA8;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(dwVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA7 = er.a(this.f395j, dwVar.f395j)) != 0) {
            return iA7;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(dwVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (o() && (iA6 = er.a(this.f384a, dwVar.f384a)) != 0) {
            return iA6;
        }
        int iCompareTo16 = Boolean.valueOf(p()).compareTo(Boolean.valueOf(dwVar.p()));
        if (iCompareTo16 != 0) {
            return iCompareTo16;
        }
        if (p() && (iA5 = er.a(this.f387b, dwVar.f387b)) != 0) {
            return iA5;
        }
        int iCompareTo17 = Boolean.valueOf(q()).compareTo(Boolean.valueOf(dwVar.q()));
        if (iCompareTo17 != 0) {
            return iCompareTo17;
        }
        if (q() && (iA4 = er.a(this.f396k, dwVar.f396k)) != 0) {
            return iA4;
        }
        int iCompareTo18 = Boolean.valueOf(r()).compareTo(Boolean.valueOf(dwVar.r()));
        if (iCompareTo18 != 0) {
            return iCompareTo18;
        }
        if (r() && (iA3 = er.a(this.f397l, dwVar.f397l)) != 0) {
            return iA3;
        }
        int iCompareTo19 = Boolean.valueOf(s()).compareTo(Boolean.valueOf(dwVar.s()));
        if (iCompareTo19 != 0) {
            return iCompareTo19;
        }
        if (s() && (iA2 = er.a(this.f377a, dwVar.f377a)) != 0) {
            return iA2;
        }
        int iCompareTo20 = Boolean.valueOf(t()).compareTo(Boolean.valueOf(dwVar.t()));
        if (iCompareTo20 != 0) {
            return iCompareTo20;
        }
        if (!t() || (iA = er.a(this.f383a, dwVar.f383a)) == 0) {
            return 0;
        }
        return iA;
    }

    public dw a(long j2) {
        this.f378a = j2;
        a(true);
        return this;
    }

    public dw a(String str) {
        this.f386b = str;
        return this;
    }

    public dw a(short s2) {
        this.f384a = s2;
        c(true);
        return this;
    }

    public void a() throws fb {
        if (this.f386b == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f388c != null) {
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
                    a();
                    return;
                }
                throw new fb("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f381a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f379a = dvVar;
                        dvVar.a(faVar);
                        continue;
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f386b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f388c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f378a = faVar.mo411a();
                        a(true);
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f389d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f390e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 12) {
                        ei eiVar = new ei();
                        this.f380a = eiVar;
                        eiVar.a(faVar);
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f391f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f392g = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f385a = faVar.mo422a();
                        b(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f393h = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 13:
                    if (b2 == 11) {
                        this.f394i = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 14:
                    if (b2 == 11) {
                        this.f395j = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 15:
                    if (b2 == 6) {
                        this.f384a = faVar.mo419a();
                        c(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 16:
                    if (b2 == 6) {
                        this.f387b = faVar.mo419a();
                        d(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 20:
                    if (b2 == 11) {
                        this.f396k = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 21:
                    if (b2 == 11) {
                        this.f397l = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 22:
                    if (b2 == 8) {
                        this.f377a = faVar.mo410a();
                        e(true);
                    }
                    faVar.g();
                    break;
                case 23:
                    if (b2 == 13) {
                        ez ezVarMo414a = faVar.mo414a();
                        this.f383a = new HashMap(ezVarMo414a.f620a * 2);
                        for (int i2 = 0; i2 < ezVarMo414a.f620a; i2++) {
                            this.f383a.put(faVar.mo417a(), faVar.mo417a());
                        }
                        faVar.h();
                    }
                    faVar.g();
                    break;
            }
            fd.a(faVar, b2);
            faVar.g();
        }
    }

    public void a(boolean z) {
        this.f382a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m322a() {
        return this.f381a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m323a(dw dwVar) {
        if (dwVar == null) {
            return false;
        }
        boolean zM322a = m322a();
        boolean zM322a2 = dwVar.m322a();
        if ((zM322a || zM322a2) && !(zM322a && zM322a2 && this.f381a.equals(dwVar.f381a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = dwVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f379a.m321a(dwVar.f379a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = dwVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f386b.equals(dwVar.f386b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = dwVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f388c.equals(dwVar.f388c))) || this.f378a != dwVar.f378a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = dwVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f389d.equals(dwVar.f389d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = dwVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f390e.equals(dwVar.f390e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = dwVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f380a.m382a(dwVar.f380a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = dwVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f391f.equals(dwVar.f391f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = dwVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f392g.equals(dwVar.f392g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = dwVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f385a == dwVar.f385a)) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = dwVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f393h.equals(dwVar.f393h))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = dwVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f394i.equals(dwVar.f394i))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = dwVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f395j.equals(dwVar.f395j))) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = dwVar.o();
        if ((zO || zO2) && !(zO && zO2 && this.f384a == dwVar.f384a)) {
            return false;
        }
        boolean zP = p();
        boolean zP2 = dwVar.p();
        if ((zP || zP2) && !(zP && zP2 && this.f387b == dwVar.f387b)) {
            return false;
        }
        boolean zQ = q();
        boolean zQ2 = dwVar.q();
        if ((zQ || zQ2) && !(zQ && zQ2 && this.f396k.equals(dwVar.f396k))) {
            return false;
        }
        boolean zR = r();
        boolean zR2 = dwVar.r();
        if ((zR || zR2) && !(zR && zR2 && this.f397l.equals(dwVar.f397l))) {
            return false;
        }
        boolean zS = s();
        boolean zS2 = dwVar.s();
        if ((zS || zS2) && !(zS && zS2 && this.f377a == dwVar.f377a)) {
            return false;
        }
        boolean zT = t();
        boolean zT2 = dwVar.t();
        if (zT || zT2) {
            return zT && zT2 && this.f383a.equals(dwVar.f383a);
        }
        return true;
    }

    public dw b(String str) {
        this.f388c = str;
        return this;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        a();
        faVar.a(f376a);
        if (this.f381a != null && m322a()) {
            faVar.a(a);
            faVar.a(this.f381a);
            faVar.b();
        }
        if (this.f379a != null && b()) {
            faVar.a(f5446b);
            this.f379a.b(faVar);
            faVar.b();
        }
        if (this.f386b != null) {
            faVar.a(c);
            faVar.a(this.f386b);
            faVar.b();
        }
        if (this.f388c != null) {
            faVar.a(d);
            faVar.a(this.f388c);
            faVar.b();
        }
        faVar.a(f5447e);
        faVar.a(this.f378a);
        faVar.b();
        if (this.f389d != null && f()) {
            faVar.a(f);
            faVar.a(this.f389d);
            faVar.b();
        }
        if (this.f390e != null && g()) {
            faVar.a(g);
            faVar.a(this.f390e);
            faVar.b();
        }
        if (this.f380a != null && h()) {
            faVar.a(h);
            this.f380a.b(faVar);
            faVar.b();
        }
        if (this.f391f != null && i()) {
            faVar.a(i);
            faVar.a(this.f391f);
            faVar.b();
        }
        if (this.f392g != null && j()) {
            faVar.a(j);
            faVar.a(this.f392g);
            faVar.b();
        }
        if (k()) {
            faVar.a(k);
            faVar.a(this.f385a);
            faVar.b();
        }
        if (this.f393h != null && l()) {
            faVar.a(l);
            faVar.a(this.f393h);
            faVar.b();
        }
        if (this.f394i != null && m()) {
            faVar.a(m);
            faVar.a(this.f394i);
            faVar.b();
        }
        if (this.f395j != null && n()) {
            faVar.a(n);
            faVar.a(this.f395j);
            faVar.b();
        }
        if (o()) {
            faVar.a(o);
            faVar.a(this.f384a);
            faVar.b();
        }
        if (p()) {
            faVar.a(p);
            faVar.a(this.f387b);
            faVar.b();
        }
        if (this.f396k != null && q()) {
            faVar.a(q);
            faVar.a(this.f396k);
            faVar.b();
        }
        if (this.f397l != null && r()) {
            faVar.a(r);
            faVar.a(this.f397l);
            faVar.b();
        }
        if (s()) {
            faVar.a(s);
            faVar.mo421a(this.f377a);
            faVar.b();
        }
        if (this.f383a != null && t()) {
            faVar.a(f5448t);
            faVar.a(new ez((byte) 11, (byte) 11, this.f383a.size()));
            for (Map.Entry<String, String> entry : this.f383a.entrySet()) {
                faVar.a(entry.getKey());
                faVar.a(entry.getValue());
            }
            faVar.d();
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f382a.set(1, z);
    }

    public boolean b() {
        return this.f379a != null;
    }

    public dw c(String str) {
        this.f389d = str;
        return this;
    }

    public void c(boolean z) {
        this.f382a.set(2, z);
    }

    public boolean c() {
        return this.f386b != null;
    }

    public dw d(String str) {
        this.f390e = str;
        return this;
    }

    public void d(boolean z) {
        this.f382a.set(3, z);
    }

    public boolean d() {
        return this.f388c != null;
    }

    public void e(boolean z) {
        this.f382a.set(4, z);
    }

    public boolean e() {
        return this.f382a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof dw)) {
            return m323a((dw) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f389d != null;
    }

    public boolean g() {
        return this.f390e != null;
    }

    public boolean h() {
        return this.f380a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f391f != null;
    }

    public boolean j() {
        return this.f392g != null;
    }

    public boolean k() {
        return this.f382a.get(1);
    }

    public boolean l() {
        return this.f393h != null;
    }

    public boolean m() {
        return this.f394i != null;
    }

    public boolean n() {
        return this.f395j != null;
    }

    public boolean o() {
        return this.f382a.get(2);
    }

    public boolean p() {
        return this.f382a.get(3);
    }

    public boolean q() {
        return this.f396k != null;
    }

    public boolean r() {
        return this.f397l != null;
    }

    public boolean s() {
        return this.f382a.get(4);
    }

    public boolean t() {
        return this.f383a != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckMessage(");
        boolean z2 = false;
        if (m322a()) {
            sb.append("debug:");
            String str = this.f381a;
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
            dv dvVar = this.f379a;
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
        String str2 = this.f386b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f388c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f378a);
        if (f()) {
            sb.append(", ");
            sb.append("topic:");
            String str4 = this.f389d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str5 = this.f390e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("request:");
            ei eiVar = this.f380a;
            if (eiVar == null) {
                sb.append("null");
            } else {
                sb.append(eiVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f391f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f392g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("isOnline:");
            sb.append(this.f385a);
        }
        if (l()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f393h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("callbackUrl:");
            String str9 = this.f394i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str10 = this.f395j;
            if (str10 == null) {
                sb.append("null");
            } else {
                sb.append(str10);
            }
        }
        if (o()) {
            sb.append(", ");
            sb.append("deviceStatus:");
            sb.append((int) this.f384a);
        }
        if (p()) {
            sb.append(", ");
            sb.append("geoMsgStatus:");
            sb.append((int) this.f387b);
        }
        if (q()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str11 = this.f396k;
            if (str11 == null) {
                sb.append("null");
            } else {
                sb.append(str11);
            }
        }
        if (r()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str12 = this.f397l;
            if (str12 == null) {
                sb.append("null");
            } else {
                sb.append(str12);
            }
        }
        if (s()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f377a);
        }
        if (t()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f383a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
