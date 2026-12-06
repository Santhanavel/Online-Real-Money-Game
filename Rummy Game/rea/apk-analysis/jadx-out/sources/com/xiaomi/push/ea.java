package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ea implements eq<ea, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f427a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f428a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f429a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<String> f431a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f433b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f434c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f435d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f436e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f437f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f426a = new ff("XmPushActionCommandResult");
    private static final ex a = new ex("", (byte) 12, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5454b = new ex("", (byte) 11, 3);
    private static final ex c = new ex("", (byte) 11, 4);
    private static final ex d = new ex("", (byte) 11, 5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5455e = new ex("", (byte) 10, 7);
    private static final ex f = new ex("", (byte) 11, 8);
    private static final ex g = new ex("", (byte) 11, 9);
    private static final ex h = new ex("", (byte) 15, 10);
    private static final ex i = new ex("", (byte) 11, 12);
    private static final ex j = new ex("", (byte) 2, 13);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f430a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f432a = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ea eaVar) {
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
        if (!ea.class.equals(eaVar.getClass())) {
            return ea.class.getName().compareTo(eaVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m338a()).compareTo(Boolean.valueOf(eaVar.m338a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m338a() && (iA10 = er.a(this.f428a, eaVar.f428a)) != 0) {
            return iA10;
        }
        int iCompareTo2 = Boolean.valueOf(m340b()).compareTo(Boolean.valueOf(eaVar.m340b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m340b() && (iA9 = er.a(this.f429a, eaVar.f429a)) != 0) {
            return iA9;
        }
        int iCompareTo3 = Boolean.valueOf(m341c()).compareTo(Boolean.valueOf(eaVar.m341c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m341c() && (iA8 = er.a(this.f433b, eaVar.f433b)) != 0) {
            return iA8;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(eaVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA7 = er.a(this.f434c, eaVar.f434c)) != 0) {
            return iA7;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(eaVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA6 = er.a(this.f427a, eaVar.f427a)) != 0) {
            return iA6;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(eaVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA5 = er.a(this.f435d, eaVar.f435d)) != 0) {
            return iA5;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(eaVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA4 = er.a(this.f436e, eaVar.f436e)) != 0) {
            return iA4;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(eaVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA3 = er.a(this.f431a, eaVar.f431a)) != 0) {
            return iA3;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(eaVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA2 = er.a(this.f437f, eaVar.f437f)) != 0) {
            return iA2;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(eaVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (!j() || (iA = er.a(this.f432a, eaVar.f432a)) == 0) {
            return 0;
        }
        return iA;
    }

    public String a() {
        return this.f429a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public List<String> m336a() {
        return this.f431a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m337a() throws fb {
        if (this.f429a == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f433b == null) {
            throw new fb("Required field 'appId' was not present! Struct: " + toString());
        }
        if (this.f434c != null) {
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
                if (e()) {
                    m337a();
                    return;
                }
                throw new fb("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (exVarMo412a.f618a) {
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f428a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f429a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f433b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f434c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 10) {
                        this.f427a = faVar.mo411a();
                        a(true);
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f435d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f436e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 15) {
                        ey eyVarMo413a = faVar.mo413a();
                        this.f431a = new ArrayList(eyVarMo413a.f619a);
                        for (int i2 = 0; i2 < eyVarMo413a.f619a; i2++) {
                            this.f431a.add(faVar.mo417a());
                        }
                        faVar.i();
                    }
                    faVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f437f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 13:
                    if (b2 == 2) {
                        this.f432a = faVar.mo422a();
                        b(true);
                    }
                    faVar.g();
                    break;
            }
            fd.a(faVar, b2);
            faVar.g();
        }
    }

    public void a(boolean z) {
        this.f430a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m338a() {
        return this.f428a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m339a(ea eaVar) {
        if (eaVar == null) {
            return false;
        }
        boolean zM338a = m338a();
        boolean zM338a2 = eaVar.m338a();
        if ((zM338a || zM338a2) && !(zM338a && zM338a2 && this.f428a.m321a(eaVar.f428a))) {
            return false;
        }
        boolean zM340b = m340b();
        boolean zM340b2 = eaVar.m340b();
        if ((zM340b || zM340b2) && !(zM340b && zM340b2 && this.f429a.equals(eaVar.f429a))) {
            return false;
        }
        boolean zM341c = m341c();
        boolean zM341c2 = eaVar.m341c();
        if ((zM341c || zM341c2) && !(zM341c && zM341c2 && this.f433b.equals(eaVar.f433b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = eaVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f434c.equals(eaVar.f434c))) || this.f427a != eaVar.f427a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = eaVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f435d.equals(eaVar.f435d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = eaVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f436e.equals(eaVar.f436e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = eaVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f431a.equals(eaVar.f431a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = eaVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f437f.equals(eaVar.f437f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = eaVar.j();
        if (zJ || zJ2) {
            return zJ && zJ2 && this.f432a == eaVar.f432a;
        }
        return true;
    }

    public String b() {
        return this.f434c;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m337a();
        faVar.a(f426a);
        if (this.f428a != null && m338a()) {
            faVar.a(a);
            this.f428a.b(faVar);
            faVar.b();
        }
        if (this.f429a != null) {
            faVar.a(f5454b);
            faVar.a(this.f429a);
            faVar.b();
        }
        if (this.f433b != null) {
            faVar.a(c);
            faVar.a(this.f433b);
            faVar.b();
        }
        if (this.f434c != null) {
            faVar.a(d);
            faVar.a(this.f434c);
            faVar.b();
        }
        faVar.a(f5455e);
        faVar.a(this.f427a);
        faVar.b();
        if (this.f435d != null && f()) {
            faVar.a(f);
            faVar.a(this.f435d);
            faVar.b();
        }
        if (this.f436e != null && g()) {
            faVar.a(g);
            faVar.a(this.f436e);
            faVar.b();
        }
        if (this.f431a != null && h()) {
            faVar.a(h);
            faVar.a(new ey((byte) 11, this.f431a.size()));
            Iterator<String> it = this.f431a.iterator();
            while (it.hasNext()) {
                faVar.a(it.next());
            }
            faVar.e();
            faVar.b();
        }
        if (this.f437f != null && i()) {
            faVar.a(i);
            faVar.a(this.f437f);
            faVar.b();
        }
        if (j()) {
            faVar.a(j);
            faVar.a(this.f432a);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f430a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m340b() {
        return this.f429a != null;
    }

    public String c() {
        return this.f437f;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m341c() {
        return this.f433b != null;
    }

    public boolean d() {
        return this.f434c != null;
    }

    public boolean e() {
        return this.f430a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ea)) {
            return m339a((ea) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f435d != null;
    }

    public boolean g() {
        return this.f436e != null;
    }

    public boolean h() {
        return this.f431a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f437f != null;
    }

    public boolean j() {
        return this.f430a.get(1);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionCommandResult(");
        if (m338a()) {
            sb.append("target:");
            dv dvVar = this.f428a;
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
        String str = this.f429a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("appId:");
        String str2 = this.f433b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("cmdName:");
        String str3 = this.f434c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f427a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f435d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f436e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("cmdArgs:");
            List<String> list = this.f431a;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("category:");
            String str6 = this.f437f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("response2Client:");
            sb.append(this.f432a);
        }
        sb.append(")");
        return sb.toString();
    }
}
