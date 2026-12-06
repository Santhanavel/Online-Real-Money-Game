package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class dx implements eq<dx, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f400a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f401a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f403a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f404b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f405c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f406d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f407e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f408f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f409g;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f398a = new ff("XmPushActionAckNotification");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5449b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5450e = new ex("", (byte) 11, 5);
    private static final ex f = new ex("", (byte) 10, 7);
    private static final ex g = new ex("", (byte) 11, 8);
    private static final ex h = new ex("", (byte) 13, 9);
    private static final ex i = new ex("", (byte) 11, 10);
    private static final ex j = new ex("", (byte) 11, 11);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f402a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f399a = 0;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(dx dxVar) {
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
        if (!dx.class.equals(dxVar.getClass())) {
            return dx.class.getName().compareTo(dxVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m326a()).compareTo(Boolean.valueOf(dxVar.m326a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m326a() && (iA10 = er.a(this.f401a, dxVar.f401a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(m328b()).compareTo(Boolean.valueOf(dxVar.m328b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m328b() && (iA9 = er.a(this.f400a, dxVar.f400a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(dxVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA8 = er.a(this.f404b, dxVar.f404b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(dxVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = er.a(this.f405c, dxVar.f405c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(dxVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = er.a(this.f406d, dxVar.f406d)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(dxVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = er.a(this.f399a, dxVar.f399a)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(dxVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = er.a(this.f407e, dxVar.f407e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(dxVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = er.a(this.f403a, dxVar.f403a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(dxVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = er.a(this.f408f, dxVar.f408f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(dxVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = er.a(this.f409g, dxVar.f409g)) == 0) {
            return 0;
        }
        return iA;
    }

    public dx a(long j2) {
        this.f399a = j2;
        a(true);
        return this;
    }

    public dx a(dv dvVar) {
        this.f400a = dvVar;
        return this;
    }

    public dx a(String str) {
        this.f404b = str;
        return this;
    }

    public String a() {
        return this.f404b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m324a() {
        return this.f403a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m325a() throws fb {
        if (this.f404b != null) {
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
                m325a();
                return;
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f401a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f400a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f404b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f405c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f406d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 10) {
                        this.f399a = faVar.mo411a();
                        a(true);
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f407e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 13) {
                        ez ezVarMo414a = faVar.mo414a();
                        this.f403a = new HashMap(ezVarMo414a.f620a * 2);
                        for (int i2 = 0; i2 < ezVarMo414a.f620a; i2++) {
                            this.f403a.put(faVar.mo417a(), faVar.mo417a());
                        }
                        faVar.h();
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f408f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f409g = faVar.mo417a();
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
        this.f402a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m326a() {
        return this.f401a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m327a(dx dxVar) {
        if (dxVar == null) {
            return false;
        }
        boolean zM326a = m326a();
        boolean zM326a2 = dxVar.m326a();
        if ((zM326a || zM326a2) && !(zM326a && zM326a2 && this.f401a.equals(dxVar.f401a))) {
            return false;
        }
        boolean zM328b = m328b();
        boolean zM328b2 = dxVar.m328b();
        if ((zM328b || zM328b2) && !(zM328b && zM328b2 && this.f400a.m321a(dxVar.f400a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = dxVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f404b.equals(dxVar.f404b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = dxVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f405c.equals(dxVar.f405c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = dxVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f406d.equals(dxVar.f406d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = dxVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f399a == dxVar.f399a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = dxVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f407e.equals(dxVar.f407e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = dxVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f403a.equals(dxVar.f403a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = dxVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f408f.equals(dxVar.f408f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = dxVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f409g.equals(dxVar.f409g);
        }
        return true;
    }

    public dx b(String str) {
        this.f405c = str;
        return this;
    }

    public String b() {
        return this.f406d;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m325a();
        faVar.a(f398a);
        if (this.f401a != null && m326a()) {
            faVar.a(a);
            faVar.a(this.f401a);
            faVar.b();
        }
        if (this.f400a != null && m328b()) {
            faVar.a(f5449b);
            this.f400a.b(faVar);
            faVar.b();
        }
        if (this.f404b != null) {
            faVar.a(c);
            faVar.a(this.f404b);
            faVar.b();
        }
        if (this.f405c != null && d()) {
            faVar.a(d);
            faVar.a(this.f405c);
            faVar.b();
        }
        if (this.f406d != null && e()) {
            faVar.a(f5450e);
            faVar.a(this.f406d);
            faVar.b();
        }
        if (f()) {
            faVar.a(f);
            faVar.a(this.f399a);
            faVar.b();
        }
        if (this.f407e != null && g()) {
            faVar.a(g);
            faVar.a(this.f407e);
            faVar.b();
        }
        if (this.f403a != null && h()) {
            faVar.a(h);
            faVar.a(new ez((byte) 11, (byte) 11, this.f403a.size()));
            for (Map.Entry<String, String> entry : this.f403a.entrySet()) {
                faVar.a(entry.getKey());
                faVar.a(entry.getValue());
            }
            faVar.d();
            faVar.b();
        }
        if (this.f408f != null && i()) {
            faVar.a(i);
            faVar.a(this.f408f);
            faVar.b();
        }
        if (this.f409g != null && j()) {
            faVar.a(j);
            faVar.a(this.f409g);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m328b() {
        return this.f400a != null;
    }

    public dx c(String str) {
        this.f406d = str;
        return this;
    }

    public boolean c() {
        return this.f404b != null;
    }

    public dx d(String str) {
        this.f407e = str;
        return this;
    }

    public boolean d() {
        return this.f405c != null;
    }

    public dx e(String str) {
        this.f408f = str;
        return this;
    }

    public boolean e() {
        return this.f406d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof dx)) {
            return m327a((dx) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f402a.get(0);
    }

    public boolean g() {
        return this.f407e != null;
    }

    public boolean h() {
        return this.f403a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f408f != null;
    }

    public boolean j() {
        return this.f409g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionAckNotification(");
        boolean z2 = false;
        if (m326a()) {
            sb.append("debug:");
            String str = this.f401a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m328b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            dv dvVar = this.f400a;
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
        String str2 = this.f404b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f405c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f406d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f399a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("reason:");
            String str5 = this.f407e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f403a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f408f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f409g;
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
