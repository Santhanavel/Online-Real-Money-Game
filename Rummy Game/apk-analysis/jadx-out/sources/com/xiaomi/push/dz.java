package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class dz implements eq<dz, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f415a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f416a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f417a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f419a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f421b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f423c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f424d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f425e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f414a = new ff("XmPushActionCommand");
    private static final ex a = new ex("", (byte) 12, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5452b = new ex("", (byte) 11, 3);
    private static final ex c = new ex("", (byte) 11, 4);
    private static final ex d = new ex("", (byte) 11, 5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5453e = new ex("", (byte) 15, 6);
    private static final ex f = new ex("", (byte) 11, 7);
    private static final ex g = new ex("", (byte) 11, 9);
    private static final ex h = new ex("", (byte) 2, 10);
    private static final ex i = new ex("", (byte) 2, 11);
    private static final ex j = new ex("", (byte) 10, 12);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f418a = new BitSet(3);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f420a = false;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f422b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(dz dzVar) {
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
        if (!dz.class.equals(dzVar.getClass())) {
            return dz.class.getName().compareTo(dzVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m332a()).compareTo(Boolean.valueOf(dzVar.m332a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m332a() && (iA10 = er.a(this.f416a, dzVar.f416a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(dzVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA9 = er.a(this.f417a, dzVar.f417a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(dzVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = er.a(this.f421b, dzVar.f421b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(dzVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = er.a(this.f423c, dzVar.f423c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(dzVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = er.a(this.f419a, dzVar.f419a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(dzVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = er.a(this.f424d, dzVar.f424d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(dzVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = er.a(this.f425e, dzVar.f425e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(dzVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = er.a(this.f420a, dzVar.f420a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(dzVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = er.a(this.f422b, dzVar.f422b)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(dzVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = er.a(this.f415a, dzVar.f415a)) == 0) {
            return 0;
        }
        return iA;
    }

    public dz a(String str) {
        this.f417a = str;
        return this;
    }

    public void a() throws fb {
        if (this.f417a == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f421b == null) {
            throw new fb("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f423c != null) {
            return;
        }
        throw new fb("Required field 'cmdName' was not present! Struct: " + toString());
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
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f416a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f417a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f421b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f423c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 15) {
                        ey eyVarMo413a = faVar.mo413a();
                        this.f419a = new ArrayList(eyVarMo413a.f619a);
                        for (int i2 = 0; i2 < eyVarMo413a.f619a; i2++) {
                            this.f419a.add(faVar.mo417a());
                        }
                        faVar.i();
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f424d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f425e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 2) {
                        this.f420a = faVar.mo422a();
                        a(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 11:
                    if (b2 == 2) {
                        this.f422b = faVar.mo422a();
                        b(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 12:
                    if (b2 == 10) {
                        this.f415a = faVar.mo411a();
                        c(true);
                    }
                    faVar.g();
                    break;
            }
            fd.a(faVar, b2);
            faVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m331a(String str) {
        if (this.f419a == null) {
            this.f419a = new ArrayList();
        }
        this.f419a.add(str);
    }

    public void a(boolean z) {
        this.f418a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m332a() {
        return this.f416a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m333a(dz dzVar) {
        if (dzVar == null) {
            return false;
        }
        boolean zM332a = m332a();
        boolean zM332a2 = dzVar.m332a();
        if ((zM332a || zM332a2) && !(zM332a && zM332a2 && this.f416a.m321a(dzVar.f416a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = dzVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f417a.equals(dzVar.f417a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = dzVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f421b.equals(dzVar.f421b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = dzVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f423c.equals(dzVar.f423c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = dzVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f419a.equals(dzVar.f419a))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = dzVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f424d.equals(dzVar.f424d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = dzVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f425e.equals(dzVar.f425e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = dzVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f420a == dzVar.f420a)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = dzVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f422b == dzVar.f422b)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = dzVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f415a == dzVar.f415a;
        }
        return true;
    }

    public dz b(String str) {
        this.f421b = str;
        return this;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        a();
        faVar.a(f414a);
        if (this.f416a != null && m332a()) {
            faVar.a(a);
            this.f416a.b(faVar);
            faVar.b();
        }
        if (this.f417a != null) {
            faVar.a(f5452b);
            faVar.a(this.f417a);
            faVar.b();
        }
        if (this.f421b != null) {
            faVar.a(c);
            faVar.a(this.f421b);
            faVar.b();
        }
        if (this.f423c != null) {
            faVar.a(d);
            faVar.a(this.f423c);
            faVar.b();
        }
        if (this.f419a != null && e()) {
            faVar.a(f5453e);
            faVar.a(new ey((byte) 11, this.f419a.size()));
            Iterator<String> it = this.f419a.iterator();
            while (it.hasNext()) {
                faVar.a(it.next());
            }
            faVar.e();
            faVar.b();
        }
        if (this.f424d != null && f()) {
            faVar.a(f);
            faVar.a(this.f424d);
            faVar.b();
        }
        if (this.f425e != null && g()) {
            faVar.a(g);
            faVar.a(this.f425e);
            faVar.b();
        }
        if (h()) {
            faVar.a(h);
            faVar.a(this.f420a);
            faVar.b();
        }
        if (i()) {
            faVar.a(i);
            faVar.a(this.f422b);
            faVar.b();
        }
        if (j()) {
            faVar.a(j);
            faVar.a(this.f415a);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f418a.set(1, z);
    }

    public boolean b() {
        return this.f417a != null;
    }

    public dz c(String str) {
        this.f423c = str;
        return this;
    }

    public void c(boolean z) {
        this.f418a.set(2, z);
    }

    public boolean c() {
        return this.f421b != null;
    }

    public dz d(String str) {
        this.f424d = str;
        return this;
    }

    public boolean d() {
        return this.f423c != null;
    }

    public dz e(String str) {
        this.f425e = str;
        return this;
    }

    public boolean e() {
        return this.f419a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof dz)) {
            return m333a((dz) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f424d != null;
    }

    public boolean g() {
        return this.f425e != null;
    }

    public boolean h() {
        return this.f418a.get(0);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f418a.get(1);
    }

    public boolean j() {
        return this.f418a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommand(");
        if (m332a()) {
            sb.append("target:");
            dv dvVar = this.f416a;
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
        String str = this.f417a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f421b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f423c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (e()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f419a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f424d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f425e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("updateCache:");
            sb.append(this.f420a);
        }
        if (i()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f422b);
        }
        if (j()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f415a);
        }
        sb.append(")");
        return sb.toString();
    }
}
