package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class em implements eq<em, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f578a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f579a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f580a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f581a = new BitSet(3);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public long f582b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f583b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public long f584c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f585c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f586d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f587e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f577a = new ff("XmPushActionUnRegistrationResult");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5476b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5477e = new ex("", (byte) 10, 6);
    private static final ex f = new ex("", (byte) 11, 7);
    private static final ex g = new ex("", (byte) 11, 8);
    private static final ex h = new ex("", (byte) 10, 9);
    private static final ex i = new ex("", (byte) 10, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(em emVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!em.class.equals(emVar.getClass())) {
            return em.class.getName().compareTo(emVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m398a()).compareTo(Boolean.valueOf(emVar.m398a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m398a() && (iA9 = er.a(this.f580a, emVar.f580a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(emVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA8 = er.a(this.f579a, emVar.f579a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(emVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA7 = er.a(this.f583b, emVar.f583b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(emVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = er.a(this.f585c, emVar.f585c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(emVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = er.a(this.f578a, emVar.f578a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(emVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = er.a(this.f586d, emVar.f586d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(emVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = er.a(this.f587e, emVar.f587e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(emVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = er.a(this.f582b, emVar.f582b)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(emVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = er.a(this.f584c, emVar.f584c)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f587e;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m397a() throws fb {
        if (this.f583b == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f585c != null) {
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
                    m397a();
                    return;
                }
                throw new fb("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f580a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f579a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f583b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f585c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f578a = faVar.mo411a();
                        a(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f586d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f587e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 10) {
                        this.f582b = faVar.mo411a();
                        b(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 10) {
                        this.f584c = faVar.mo411a();
                        c(true);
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
        this.f581a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m398a() {
        return this.f580a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m399a(em emVar) {
        if (emVar == null) {
            return false;
        }
        boolean zM398a = m398a();
        boolean zM398a2 = emVar.m398a();
        if ((zM398a || zM398a2) && !(zM398a && zM398a2 && this.f580a.equals(emVar.f580a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = emVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f579a.m321a(emVar.f579a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = emVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f583b.equals(emVar.f583b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = emVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f585c.equals(emVar.f585c))) || this.f578a != emVar.f578a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = emVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f586d.equals(emVar.f586d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = emVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f587e.equals(emVar.f587e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = emVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f582b == emVar.f582b)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = emVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f584c == emVar.f584c;
        }
        return true;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m397a();
        faVar.a(f577a);
        if (this.f580a != null && m398a()) {
            faVar.a(a);
            faVar.a(this.f580a);
            faVar.b();
        }
        if (this.f579a != null && b()) {
            faVar.a(f5476b);
            this.f579a.b(faVar);
            faVar.b();
        }
        if (this.f583b != null) {
            faVar.a(c);
            faVar.a(this.f583b);
            faVar.b();
        }
        if (this.f585c != null) {
            faVar.a(d);
            faVar.a(this.f585c);
            faVar.b();
        }
        faVar.a(f5477e);
        faVar.a(this.f578a);
        faVar.b();
        if (this.f586d != null && f()) {
            faVar.a(f);
            faVar.a(this.f586d);
            faVar.b();
        }
        if (this.f587e != null && g()) {
            faVar.a(g);
            faVar.a(this.f587e);
            faVar.b();
        }
        if (h()) {
            faVar.a(h);
            faVar.a(this.f582b);
            faVar.b();
        }
        if (i()) {
            faVar.a(i);
            faVar.a(this.f584c);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f581a.set(1, z);
    }

    public boolean b() {
        return this.f579a != null;
    }

    public void c(boolean z) {
        this.f581a.set(2, z);
    }

    public boolean c() {
        return this.f583b != null;
    }

    public boolean d() {
        return this.f585c != null;
    }

    public boolean e() {
        return this.f581a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof em)) {
            return m399a((em) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f586d != null;
    }

    public boolean g() {
        return this.f587e != null;
    }

    public boolean h() {
        return this.f581a.get(1);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f581a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnRegistrationResult(");
        boolean z2 = false;
        if (m398a()) {
            sb.append("debug:");
            String str = this.f580a;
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
            dv dvVar = this.f579a;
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
        String str2 = this.f583b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f585c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f578a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f586d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f587e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("unRegisteredAt:");
            sb.append(this.f582b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("costTime:");
            sb.append(this.f584c);
        }
        sb.append(")");
        return sb.toString();
    }
}
