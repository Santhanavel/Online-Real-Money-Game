package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ei implements eq<ei, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ds f530a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f531a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f532a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f534a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f536b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f537c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f538d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f539e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f540f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f541g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f542h;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f529a = new ff("XmPushActionSendMessage");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5468b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5469e = new ex("", (byte) 11, 5);
    private static final ex f = new ex("", (byte) 11, 6);
    private static final ex g = new ex("", (byte) 11, 7);
    private static final ex h = new ex("", (byte) 12, 8);
    private static final ex i = new ex("", (byte) 2, 9);
    private static final ex j = new ex("", (byte) 13, 10);
    private static final ex k = new ex("", (byte) 11, 11);
    private static final ex l = new ex("", (byte) 11, 12);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f533a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f535a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ei eiVar) {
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
        if (!ei.class.equals(eiVar.getClass())) {
            return ei.class.getName().compareTo(eiVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m381a()).compareTo(Boolean.valueOf(eiVar.m381a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m381a() && (iA12 = er.a(this.f532a, eiVar.f532a)) != 0) {
            return iA12;
        }
        int iCompareTo2 = Boolean.valueOf(m383b()).compareTo(Boolean.valueOf(eiVar.m383b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m383b() && (iA11 = er.a(this.f531a, eiVar.f531a)) != 0) {
            return iA11;
        }
        int iCompareTo3 = Boolean.valueOf(m384c()).compareTo(Boolean.valueOf(eiVar.m384c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m384c() && (iA10 = er.a(this.f536b, eiVar.f536b)) != 0) {
            return iA10;
        }
        int iCompareTo4 = Boolean.valueOf(m385d()).compareTo(Boolean.valueOf(eiVar.m385d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m385d() && (iA9 = er.a(this.f537c, eiVar.f537c)) != 0) {
            return iA9;
        }
        int iCompareTo5 = Boolean.valueOf(m386e()).compareTo(Boolean.valueOf(eiVar.m386e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (m386e() && (iA8 = er.a(this.f538d, eiVar.f538d)) != 0) {
            return iA8;
        }
        int iCompareTo6 = Boolean.valueOf(m387f()).compareTo(Boolean.valueOf(eiVar.m387f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (m387f() && (iA7 = er.a(this.f539e, eiVar.f539e)) != 0) {
            return iA7;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(eiVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA6 = er.a(this.f540f, eiVar.f540f)) != 0) {
            return iA6;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(eiVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA5 = er.a(this.f530a, eiVar.f530a)) != 0) {
            return iA5;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(eiVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA4 = er.a(this.f535a, eiVar.f535a)) != 0) {
            return iA4;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(eiVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA3 = er.a(this.f534a, eiVar.f534a)) != 0) {
            return iA3;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(eiVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA2 = er.a(this.f541g, eiVar.f541g)) != 0) {
            return iA2;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(eiVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (!l() || (iA = er.a(this.f542h, eiVar.f542h)) == 0) {
            return 0;
        }
        return iA;
    }

    public ds a() {
        return this.f530a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m379a() {
        return this.f536b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m380a() throws fb {
        if (this.f536b == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f537c != null) {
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
                m380a();
                return;
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f532a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f531a = dvVar;
                        dvVar.a(faVar);
                        continue;
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f536b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f537c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f538d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f539e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f540f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 12) {
                        ds dsVar = new ds();
                        this.f530a = dsVar;
                        dsVar.a(faVar);
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 2) {
                        this.f535a = faVar.mo422a();
                        a(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 13) {
                        ez ezVarMo414a = faVar.mo414a();
                        this.f534a = new HashMap(ezVarMo414a.f620a * 2);
                        for (int i2 = 0; i2 < ezVarMo414a.f620a; i2++) {
                            this.f534a.put(faVar.mo417a(), faVar.mo417a());
                        }
                        faVar.h();
                    }
                    faVar.g();
                    break;
                case 11:
                    if (b2 == 11) {
                        this.f541g = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f542h = faVar.mo417a();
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
        this.f533a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m381a() {
        return this.f532a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m382a(ei eiVar) {
        if (eiVar == null) {
            return false;
        }
        boolean zM381a = m381a();
        boolean zM381a2 = eiVar.m381a();
        if ((zM381a || zM381a2) && !(zM381a && zM381a2 && this.f532a.equals(eiVar.f532a))) {
            return false;
        }
        boolean zM383b = m383b();
        boolean zM383b2 = eiVar.m383b();
        if ((zM383b || zM383b2) && !(zM383b && zM383b2 && this.f531a.m321a(eiVar.f531a))) {
            return false;
        }
        boolean zM384c = m384c();
        boolean zM384c2 = eiVar.m384c();
        if ((zM384c || zM384c2) && !(zM384c && zM384c2 && this.f536b.equals(eiVar.f536b))) {
            return false;
        }
        boolean zM385d = m385d();
        boolean zM385d2 = eiVar.m385d();
        if ((zM385d || zM385d2) && !(zM385d && zM385d2 && this.f537c.equals(eiVar.f537c))) {
            return false;
        }
        boolean zM386e = m386e();
        boolean zM386e2 = eiVar.m386e();
        if ((zM386e || zM386e2) && !(zM386e && zM386e2 && this.f538d.equals(eiVar.f538d))) {
            return false;
        }
        boolean zM387f = m387f();
        boolean zM387f2 = eiVar.m387f();
        if ((zM387f || zM387f2) && !(zM387f && zM387f2 && this.f539e.equals(eiVar.f539e))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = eiVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f540f.equals(eiVar.f540f))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = eiVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f530a.m304a(eiVar.f530a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = eiVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f535a == eiVar.f535a)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = eiVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f534a.equals(eiVar.f534a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = eiVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f541g.equals(eiVar.f541g))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = eiVar.l();
        if (zL || zL2) {
            return zL && zL2 && this.f542h.equals(eiVar.f542h);
        }
        return true;
    }

    public String b() {
        return this.f537c;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m380a();
        faVar.a(f529a);
        if (this.f532a != null && m381a()) {
            faVar.a(a);
            faVar.a(this.f532a);
            faVar.b();
        }
        if (this.f531a != null && m383b()) {
            faVar.a(f5468b);
            this.f531a.b(faVar);
            faVar.b();
        }
        if (this.f536b != null) {
            faVar.a(c);
            faVar.a(this.f536b);
            faVar.b();
        }
        if (this.f537c != null) {
            faVar.a(d);
            faVar.a(this.f537c);
            faVar.b();
        }
        if (this.f538d != null && m386e()) {
            faVar.a(f5469e);
            faVar.a(this.f538d);
            faVar.b();
        }
        if (this.f539e != null && m387f()) {
            faVar.a(f);
            faVar.a(this.f539e);
            faVar.b();
        }
        if (this.f540f != null && g()) {
            faVar.a(g);
            faVar.a(this.f540f);
            faVar.b();
        }
        if (this.f530a != null && h()) {
            faVar.a(h);
            this.f530a.b(faVar);
            faVar.b();
        }
        if (i()) {
            faVar.a(i);
            faVar.a(this.f535a);
            faVar.b();
        }
        if (this.f534a != null && j()) {
            faVar.a(j);
            faVar.a(new ez((byte) 11, (byte) 11, this.f534a.size()));
            for (Map.Entry<String, String> entry : this.f534a.entrySet()) {
                faVar.a(entry.getKey());
                faVar.a(entry.getValue());
            }
            faVar.d();
            faVar.b();
        }
        if (this.f541g != null && k()) {
            faVar.a(k);
            faVar.a(this.f541g);
            faVar.b();
        }
        if (this.f542h != null && l()) {
            faVar.a(l);
            faVar.a(this.f542h);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m383b() {
        return this.f531a != null;
    }

    public String c() {
        return this.f539e;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m384c() {
        return this.f536b != null;
    }

    public String d() {
        return this.f540f;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m385d() {
        return this.f537c != null;
    }

    public String e() {
        return this.f541g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m386e() {
        return this.f538d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ei)) {
            return m382a((ei) obj);
        }
        return false;
    }

    public String f() {
        return this.f542h;
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m387f() {
        return this.f539e != null;
    }

    public boolean g() {
        return this.f540f != null;
    }

    public boolean h() {
        return this.f530a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f533a.get(0);
    }

    public boolean j() {
        return this.f534a != null;
    }

    public boolean k() {
        return this.f541g != null;
    }

    public boolean l() {
        return this.f542h != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendMessage(");
        boolean z2 = false;
        if (m381a()) {
            sb.append("debug:");
            String str = this.f532a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m383b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            dv dvVar = this.f531a;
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
        String str2 = this.f536b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f537c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        if (m386e()) {
            sb.append(", ");
            sb.append("packageName:");
            String str4 = this.f538d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (m387f()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f539e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str6 = this.f540f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("message:");
            ds dsVar = this.f530a;
            if (dsVar == null) {
                sb.append("null");
            } else {
                sb.append(dsVar);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("needAck:");
            sb.append(this.f535a);
        }
        if (j()) {
            sb.append(", ");
            sb.append("params:");
            Map<String, String> map = this.f534a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f541g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("userAccount:");
            String str8 = this.f542h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
