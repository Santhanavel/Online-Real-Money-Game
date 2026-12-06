package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class ek implements eq<ek, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f553a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f554a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f555a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f556a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f557b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f558c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f559d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f560e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f561f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f562g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f552a = new ff("XmPushActionSubscriptionResult");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5472b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5473e = new ex("", (byte) 10, 6);
    private static final ex f = new ex("", (byte) 11, 7);
    private static final ex g = new ex("", (byte) 11, 8);
    private static final ex h = new ex("", (byte) 11, 9);
    private static final ex i = new ex("", (byte) 11, 10);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ek ekVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        int iA9;
        if (!ek.class.equals(ekVar.getClass())) {
            return ek.class.getName().compareTo(ekVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m391a()).compareTo(Boolean.valueOf(ekVar.m391a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m391a() && (iA9 = er.a(this.f555a, ekVar.f555a)) != 0) {
            return iA9;
        }
        int iCompareTo2 = Boolean.valueOf(m393b()).compareTo(Boolean.valueOf(ekVar.m393b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m393b() && (iA8 = er.a(this.f554a, ekVar.f554a)) != 0) {
            return iA8;
        }
        int iCompareTo3 = Boolean.valueOf(m394c()).compareTo(Boolean.valueOf(ekVar.m394c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m394c() && (iA7 = er.a(this.f557b, ekVar.f557b)) != 0) {
            return iA7;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ekVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA6 = er.a(this.f558c, ekVar.f558c)) != 0) {
            return iA6;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ekVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA5 = er.a(this.f553a, ekVar.f553a)) != 0) {
            return iA5;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ekVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA4 = er.a(this.f559d, ekVar.f559d)) != 0) {
            return iA4;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ekVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA3 = er.a(this.f560e, ekVar.f560e)) != 0) {
            return iA3;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ekVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA2 = er.a(this.f561f, ekVar.f561f)) != 0) {
            return iA2;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ekVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (!i() || (iA = er.a(this.f562g, ekVar.f562g)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f557b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m390a() throws fb {
        if (this.f557b != null) {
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
                m390a();
                return;
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f555a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f554a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f557b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f558c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f553a = faVar.mo411a();
                        a(true);
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f559d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f560e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f561f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f562g = faVar.mo417a();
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
        this.f556a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m391a() {
        return this.f555a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m392a(ek ekVar) {
        if (ekVar == null) {
            return false;
        }
        boolean zM391a = m391a();
        boolean zM391a2 = ekVar.m391a();
        if ((zM391a || zM391a2) && !(zM391a && zM391a2 && this.f555a.equals(ekVar.f555a))) {
            return false;
        }
        boolean zM393b = m393b();
        boolean zM393b2 = ekVar.m393b();
        if ((zM393b || zM393b2) && !(zM393b && zM393b2 && this.f554a.m321a(ekVar.f554a))) {
            return false;
        }
        boolean zM394c = m394c();
        boolean zM394c2 = ekVar.m394c();
        if ((zM394c || zM394c2) && !(zM394c && zM394c2 && this.f557b.equals(ekVar.f557b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ekVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f558c.equals(ekVar.f558c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ekVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f553a == ekVar.f553a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ekVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f559d.equals(ekVar.f559d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ekVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f560e.equals(ekVar.f560e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ekVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f561f.equals(ekVar.f561f))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ekVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f562g.equals(ekVar.f562g);
        }
        return true;
    }

    public String b() {
        return this.f560e;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m390a();
        faVar.a(f552a);
        if (this.f555a != null && m391a()) {
            faVar.a(a);
            faVar.a(this.f555a);
            faVar.b();
        }
        if (this.f554a != null && m393b()) {
            faVar.a(f5472b);
            this.f554a.b(faVar);
            faVar.b();
        }
        if (this.f557b != null) {
            faVar.a(c);
            faVar.a(this.f557b);
            faVar.b();
        }
        if (this.f558c != null && d()) {
            faVar.a(d);
            faVar.a(this.f558c);
            faVar.b();
        }
        if (e()) {
            faVar.a(f5473e);
            faVar.a(this.f553a);
            faVar.b();
        }
        if (this.f559d != null && f()) {
            faVar.a(f);
            faVar.a(this.f559d);
            faVar.b();
        }
        if (this.f560e != null && g()) {
            faVar.a(g);
            faVar.a(this.f560e);
            faVar.b();
        }
        if (this.f561f != null && h()) {
            faVar.a(h);
            faVar.a(this.f561f);
            faVar.b();
        }
        if (this.f562g != null && i()) {
            faVar.a(i);
            faVar.a(this.f562g);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m393b() {
        return this.f554a != null;
    }

    public String c() {
        return this.f562g;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m394c() {
        return this.f557b != null;
    }

    public boolean d() {
        return this.f558c != null;
    }

    public boolean e() {
        return this.f556a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ek)) {
            return m392a((ek) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f559d != null;
    }

    public boolean g() {
        return this.f560e != null;
    }

    public boolean h() {
        return this.f561f != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f562g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSubscriptionResult(");
        boolean z2 = false;
        if (m391a()) {
            sb.append("debug:");
            String str = this.f555a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m393b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            dv dvVar = this.f554a;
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
        String str2 = this.f557b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f558c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f553a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f559d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f560e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f561f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f562g;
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
