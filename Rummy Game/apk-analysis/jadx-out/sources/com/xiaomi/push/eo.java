package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class eo implements eq<eo, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f598a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f599a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f600a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f601a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f602b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f603c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f604d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f605e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f606f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f607g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f597a = new ff("XmPushActionUnSubscriptionResult");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5480b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5481e = new ex("", (byte) 10, 6);
    private static final ex f = new ex("", (byte) 11, 7);
    private static final ex g = new ex("", (byte) 11, 8);
    private static final ex h = new ex("", (byte) 11, 9);
    private static final ex i = new ex("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(eo eoVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!eo.class.equals(eoVar.getClass())) {
            return eo.class.getName().compareTo(eoVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m403a()).compareTo(Boolean.valueOf(eoVar.m403a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m403a() && (iA9 = er.a(this.f600a, eoVar.f600a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(m405b()).compareTo(Boolean.valueOf(eoVar.m405b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m405b() && (iA8 = er.a(this.f599a, eoVar.f599a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(m406c()).compareTo(Boolean.valueOf(eoVar.m406c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m406c() && (iA7 = er.a(this.f602b, eoVar.f602b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(eoVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = er.a(this.f603c, eoVar.f603c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(eoVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = er.a(this.f598a, eoVar.f598a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(eoVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = er.a(this.f604d, eoVar.f604d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(eoVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = er.a(this.f605e, eoVar.f605e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(eoVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = er.a(this.f606f, eoVar.f606f)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(eoVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = er.a(this.f607g, eoVar.f607g)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f602b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m402a() throws fb {
        if (this.f602b != null) {
            return;
        }
        throw new fb("Required field 'id' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                faVar.f();
                m402a();
                return;
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f600a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f599a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f602b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f603c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f598a = faVar.mo411a();
                        a(true);
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f604d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f605e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f606f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f607g = faVar.mo417a();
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
        this.f601a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m403a() {
        return this.f600a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m404a(eo eoVar) {
        if (eoVar == null) {
            return false;
        }
        boolean zM403a = m403a();
        boolean zM403a2 = eoVar.m403a();
        if ((zM403a || zM403a2) && !(zM403a && zM403a2 && this.f600a.equals(eoVar.f600a))) {
            return false;
        }
        boolean zM405b = m405b();
        boolean zM405b2 = eoVar.m405b();
        if ((zM405b || zM405b2) && !(zM405b && zM405b2 && this.f599a.m321a(eoVar.f599a))) {
            return false;
        }
        boolean zM406c = m406c();
        boolean zM406c2 = eoVar.m406c();
        if ((zM406c || zM406c2) && !(zM406c && zM406c2 && this.f602b.equals(eoVar.f602b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = eoVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f603c.equals(eoVar.f603c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = eoVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f598a == eoVar.f598a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = eoVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f604d.equals(eoVar.f604d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = eoVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f605e.equals(eoVar.f605e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = eoVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f606f.equals(eoVar.f606f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = eoVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f607g.equals(eoVar.f607g);
        }
        return true;
    }

    public String b() {
        return this.f605e;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m402a();
        faVar.a(f597a);
        if (this.f600a != null && m403a()) {
            faVar.a(a);
            faVar.a(this.f600a);
            faVar.b();
        }
        if (this.f599a != null && m405b()) {
            faVar.a(f5480b);
            this.f599a.b(faVar);
            faVar.b();
        }
        if (this.f602b != null) {
            faVar.a(c);
            faVar.a(this.f602b);
            faVar.b();
        }
        if (this.f603c != null && d()) {
            faVar.a(d);
            faVar.a(this.f603c);
            faVar.b();
        }
        if (e()) {
            faVar.a(f5481e);
            faVar.a(this.f598a);
            faVar.b();
        }
        if (this.f604d != null && f()) {
            faVar.a(f);
            faVar.a(this.f604d);
            faVar.b();
        }
        if (this.f605e != null && g()) {
            faVar.a(g);
            faVar.a(this.f605e);
            faVar.b();
        }
        if (this.f606f != null && h()) {
            faVar.a(h);
            faVar.a(this.f606f);
            faVar.b();
        }
        if (this.f607g != null && i()) {
            faVar.a(i);
            faVar.a(this.f607g);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m405b() {
        return this.f599a != null;
    }

    public String c() {
        return this.f607g;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m406c() {
        return this.f602b != null;
    }

    public boolean d() {
        return this.f603c != null;
    }

    public boolean e() {
        return this.f601a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof eo)) {
            return m404a((eo) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f604d != null;
    }

    public boolean g() {
        return this.f605e != null;
    }

    public boolean h() {
        return this.f606f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f607g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        boolean z2 = false;
        if (m403a()) {
            sb.append("debug:");
            String str = this.f600a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m405b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            dv dvVar = this.f599a;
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
        String str2 = this.f602b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f603c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f598a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f604d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f605e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f606f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f607g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
