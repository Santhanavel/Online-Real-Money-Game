package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class dr implements eq<dr, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f323a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f324a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f325a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f326a = new BitSet(6);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f327a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f328b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f329b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f330c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f322a = new ff("OnlineConfigItem");
    private static final ex a = new ex("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5437b = new ex("", (byte) 8, 2);
    private static final ex c = new ex("", (byte) 2, 3);
    private static final ex d = new ex("", (byte) 8, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5438e = new ex("", (byte) 10, 5);
    private static final ex f = new ex("", (byte) 11, 6);
    private static final ex g = new ex("", (byte) 2, 7);

    public int a() {
        return this.f323a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(dr drVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!dr.class.equals(drVar.getClass())) {
            return dr.class.getName().compareTo(drVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m297a()).compareTo(Boolean.valueOf(drVar.m297a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m297a() && (iA7 = er.a(this.f323a, drVar.f323a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(m299b()).compareTo(Boolean.valueOf(drVar.m299b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m299b() && (iA6 = er.a(this.f328b, drVar.f328b)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(m300c()).compareTo(Boolean.valueOf(drVar.m300c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m300c() && (iA5 = er.a(this.f327a, drVar.f327a)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(drVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = er.a(this.f330c, drVar.f330c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(drVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = er.a(this.f324a, drVar.f324a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(drVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = er.a(this.f325a, drVar.f325a)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(drVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!h() || (iA = er.a(this.f329b, drVar.f329b)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m294a() {
        return this.f324a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m295a() {
        return this.f325a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m296a() {
    }

    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                faVar.f();
                m296a();
                return;
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 8) {
                        this.f323a = faVar.mo410a();
                        a(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 8) {
                        this.f328b = faVar.mo410a();
                        b(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 2) {
                        this.f327a = faVar.mo422a();
                        c(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 8) {
                        this.f330c = faVar.mo410a();
                        d(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 10) {
                        this.f324a = faVar.mo411a();
                        e(true);
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f325a = faVar.mo417a();
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 2) {
                        this.f329b = faVar.mo422a();
                        f(true);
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
        this.f326a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m297a() {
        return this.f326a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m298a(dr drVar) {
        if (drVar == null) {
            return false;
        }
        boolean zM297a = m297a();
        boolean zM297a2 = drVar.m297a();
        if ((zM297a || zM297a2) && !(zM297a && zM297a2 && this.f323a == drVar.f323a)) {
            return false;
        }
        boolean zM299b = m299b();
        boolean zM299b2 = drVar.m299b();
        if ((zM299b || zM299b2) && !(zM299b && zM299b2 && this.f328b == drVar.f328b)) {
            return false;
        }
        boolean zM300c = m300c();
        boolean zM300c2 = drVar.m300c();
        if ((zM300c || zM300c2) && !(zM300c && zM300c2 && this.f327a == drVar.f327a)) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = drVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f330c == drVar.f330c)) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = drVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f324a == drVar.f324a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = drVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f325a.equals(drVar.f325a))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = drVar.h();
        if (zH || zH2) {
            return zH && zH2 && this.f329b == drVar.f329b;
        }
        return true;
    }

    public int b() {
        return this.f328b;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) {
        m296a();
        faVar.a(f322a);
        if (m297a()) {
            faVar.a(a);
            faVar.mo421a(this.f323a);
            faVar.b();
        }
        if (m299b()) {
            faVar.a(f5437b);
            faVar.mo421a(this.f328b);
            faVar.b();
        }
        if (m300c()) {
            faVar.a(c);
            faVar.a(this.f327a);
            faVar.b();
        }
        if (d()) {
            faVar.a(d);
            faVar.mo421a(this.f330c);
            faVar.b();
        }
        if (e()) {
            faVar.a(f5438e);
            faVar.a(this.f324a);
            faVar.b();
        }
        if (this.f325a != null && f()) {
            faVar.a(f);
            faVar.a(this.f325a);
            faVar.b();
        }
        if (h()) {
            faVar.a(g);
            faVar.a(this.f329b);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f326a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m299b() {
        return this.f326a.get(1);
    }

    public int c() {
        return this.f330c;
    }

    public void c(boolean z) {
        this.f326a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m300c() {
        return this.f326a.get(2);
    }

    public void d(boolean z) {
        this.f326a.set(3, z);
    }

    public boolean d() {
        return this.f326a.get(3);
    }

    public void e(boolean z) {
        this.f326a.set(4, z);
    }

    public boolean e() {
        return this.f326a.get(4);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof dr)) {
            return m298a((dr) obj);
        }
        return false;
    }

    public void f(boolean z) {
        this.f326a.set(5, z);
    }

    public boolean f() {
        return this.f325a != null;
    }

    public boolean g() {
        return this.f329b;
    }

    public boolean h() {
        return this.f326a.get(5);
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("OnlineConfigItem(");
        boolean z2 = false;
        if (m297a()) {
            sb.append("key:");
            sb.append(this.f323a);
            z = false;
        } else {
            z = true;
        }
        if (m299b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("type:");
            sb.append(this.f328b);
            z = false;
        }
        if (m300c()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("clear:");
            sb.append(this.f327a);
            z = false;
        }
        if (d()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("intValue:");
            sb.append(this.f330c);
            z = false;
        }
        if (e()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("longValue:");
            sb.append(this.f324a);
            z = false;
        }
        if (f()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("stringValue:");
            String str = this.f325a;
            if (str == null) {
                str = "null";
            }
            sb.append(str);
        } else {
            z2 = z;
        }
        if (h()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append("boolValue:");
            sb.append(this.f329b);
        }
        sb.append(")");
        return sb.toString();
    }
}
