package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class en implements eq<en, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f589a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f590a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f591a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f592b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f593c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f594d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f595e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f596f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f588a = new ff("XmPushActionUnSubscription");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5478b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5479e = new ex("", (byte) 11, 5);
    private static final ex f = new ex("", (byte) 11, 6);
    private static final ex g = new ex("", (byte) 11, 7);
    private static final ex h = new ex("", (byte) 15, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(en enVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!en.class.equals(enVar.getClass())) {
            return en.class.getName().compareTo(enVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m400a()).compareTo(Boolean.valueOf(enVar.m400a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m400a() && (iA8 = er.a(this.f590a, enVar.f590a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(enVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA7 = er.a(this.f589a, enVar.f589a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(enVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA6 = er.a(this.f592b, enVar.f592b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(enVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA5 = er.a(this.f593c, enVar.f593c)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(enVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA4 = er.a(this.f594d, enVar.f594d)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(enVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA3 = er.a(this.f595e, enVar.f595e)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(enVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA2 = er.a(this.f596f, enVar.f596f)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(enVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!h() || (iA = er.a(this.f591a, enVar.f591a)) == 0) {
            return 0;
        }
        return iA;
    }

    public en a(String str) {
        this.f592b = str;
        return this;
    }

    public void a() throws fb {
        if (this.f592b == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f593c == null) {
            throw new fb("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f594d != null) {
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
                        this.f590a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f589a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f592b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f593c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f594d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f595e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f596f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 15) {
                        ey eyVarMo413a = faVar.mo413a();
                        this.f591a = new ArrayList(eyVarMo413a.f619a);
                        for (int i = 0; i < eyVarMo413a.f619a; i++) {
                            this.f591a.add(faVar.mo417a());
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
    public boolean m400a() {
        return this.f590a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m401a(en enVar) {
        if (enVar == null) {
            return false;
        }
        boolean zM400a = m400a();
        boolean zM400a2 = enVar.m400a();
        if ((zM400a || zM400a2) && !(zM400a && zM400a2 && this.f590a.equals(enVar.f590a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = enVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f589a.m321a(enVar.f589a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = enVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f592b.equals(enVar.f592b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = enVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f593c.equals(enVar.f593c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = enVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f594d.equals(enVar.f594d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = enVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f595e.equals(enVar.f595e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = enVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f596f.equals(enVar.f596f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = enVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f591a.equals(enVar.f591a);
        }
        return true;
    }

    public en b(String str) {
        this.f593c = str;
        return this;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        a();
        faVar.a(f588a);
        if (this.f590a != null && m400a()) {
            faVar.a(a);
            faVar.a(this.f590a);
            faVar.b();
        }
        if (this.f589a != null && b()) {
            faVar.a(f5478b);
            this.f589a.b(faVar);
            faVar.b();
        }
        if (this.f592b != null) {
            faVar.a(c);
            faVar.a(this.f592b);
            faVar.b();
        }
        if (this.f593c != null) {
            faVar.a(d);
            faVar.a(this.f593c);
            faVar.b();
        }
        if (this.f594d != null) {
            faVar.a(f5479e);
            faVar.a(this.f594d);
            faVar.b();
        }
        if (this.f595e != null && f()) {
            faVar.a(f);
            faVar.a(this.f595e);
            faVar.b();
        }
        if (this.f596f != null && g()) {
            faVar.a(g);
            faVar.a(this.f596f);
            faVar.b();
        }
        if (this.f591a != null && h()) {
            faVar.a(h);
            faVar.a(new ey((byte) 11, this.f591a.size()));
            Iterator<String> it = this.f591a.iterator();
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
        return this.f589a != null;
    }

    public en c(String str) {
        this.f594d = str;
        return this;
    }

    public boolean c() {
        return this.f592b != null;
    }

    public en d(String str) {
        this.f595e = str;
        return this;
    }

    public boolean d() {
        return this.f593c != null;
    }

    public en e(String str) {
        this.f596f = str;
        return this;
    }

    public boolean e() {
        return this.f594d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof en)) {
            return m401a((en) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f595e != null;
    }

    public boolean g() {
        return this.f596f != null;
    }

    public boolean h() {
        return this.f591a != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscription(");
        boolean z2 = false;
        if (m400a()) {
            sb.append("debug:");
            String str = this.f590a;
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
            dv dvVar = this.f589a;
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
        String str2 = this.f592b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f593c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("topic:");
        String str4 = this.f594d;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f595e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f596f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("aliases:");
            List<String> list = this.f591a;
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
