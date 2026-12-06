package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class dt implements eq<dt, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f352a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f353a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f354a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f355a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f356a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f357a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f358b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f359b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public Map<String, String> f360b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public int f361c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f362c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public Map<String, String> f363c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f364d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f365e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f351a = new ff("PushMetaInfo");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5441b = new ex("", (byte) 10, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5442e = new ex("", (byte) 11, 5);
    private static final ex f = new ex("", (byte) 8, 6);
    private static final ex g = new ex("", (byte) 11, 7);
    private static final ex h = new ex("", (byte) 8, 8);
    private static final ex i = new ex("", (byte) 8, 9);
    private static final ex j = new ex("", (byte) 13, 10);
    private static final ex k = new ex("", (byte) 13, 11);
    private static final ex l = new ex("", (byte) 2, 12);
    private static final ex m = new ex("", (byte) 13, 13);

    public dt() {
        this.f355a = new BitSet(5);
        this.f357a = false;
    }

    public dt(dt dtVar) {
        BitSet bitSet = new BitSet(5);
        this.f355a = bitSet;
        bitSet.clear();
        this.f355a.or(dtVar.f355a);
        if (dtVar.m312a()) {
            this.f354a = dtVar.f354a;
        }
        this.f353a = dtVar.f353a;
        if (dtVar.m318c()) {
            this.f359b = dtVar.f359b;
        }
        if (dtVar.m319d()) {
            this.f362c = dtVar.f362c;
        }
        if (dtVar.e()) {
            this.f364d = dtVar.f364d;
        }
        this.f352a = dtVar.f352a;
        if (dtVar.g()) {
            this.f365e = dtVar.f365e;
        }
        this.f358b = dtVar.f358b;
        this.f361c = dtVar.f361c;
        if (dtVar.j()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, String> entry : dtVar.f356a.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            this.f356a = map;
        }
        if (dtVar.k()) {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, String> entry2 : dtVar.f360b.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue());
            }
            this.f360b = map2;
        }
        this.f357a = dtVar.f357a;
        if (dtVar.n()) {
            HashMap map3 = new HashMap();
            for (Map.Entry<String, String> entry3 : dtVar.f363c.entrySet()) {
                map3.put(entry3.getKey(), entry3.getValue());
            }
            this.f363c = map3;
        }
    }

    public int a() {
        return this.f352a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(dt dtVar) {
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
        if (!dt.class.equals(dtVar.getClass())) {
            return dt.class.getName().compareTo(dtVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m312a()).compareTo(Boolean.valueOf(dtVar.m312a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m312a() && (iA13 = er.a(this.f354a, dtVar.f354a)) != 0) {
            return iA13;
        }
        int iCompareTo2 = Boolean.valueOf(m316b()).compareTo(Boolean.valueOf(dtVar.m316b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m316b() && (iA12 = er.a(this.f353a, dtVar.f353a)) != 0) {
            return iA12;
        }
        int iCompareTo3 = Boolean.valueOf(m318c()).compareTo(Boolean.valueOf(dtVar.m318c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m318c() && (iA11 = er.a(this.f359b, dtVar.f359b)) != 0) {
            return iA11;
        }
        int iCompareTo4 = Boolean.valueOf(m319d()).compareTo(Boolean.valueOf(dtVar.m319d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (m319d() && (iA10 = er.a(this.f362c, dtVar.f362c)) != 0) {
            return iA10;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(dtVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA9 = er.a(this.f364d, dtVar.f364d)) != 0) {
            return iA9;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(dtVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA8 = er.a(this.f352a, dtVar.f352a)) != 0) {
            return iA8;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(dtVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA7 = er.a(this.f365e, dtVar.f365e)) != 0) {
            return iA7;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(dtVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA6 = er.a(this.f358b, dtVar.f358b)) != 0) {
            return iA6;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(dtVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA5 = er.a(this.f361c, dtVar.f361c)) != 0) {
            return iA5;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(dtVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA4 = er.a(this.f356a, dtVar.f356a)) != 0) {
            return iA4;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(dtVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA3 = er.a(this.f360b, dtVar.f360b)) != 0) {
            return iA3;
        }
        int iCompareTo12 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(dtVar.m()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (m() && (iA2 = er.a(this.f357a, dtVar.f357a)) != 0) {
            return iA2;
        }
        int iCompareTo13 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(dtVar.n()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (!n() || (iA = er.a(this.f363c, dtVar.f363c)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m307a() {
        return this.f353a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public dt m308a() {
        return new dt(this);
    }

    public dt a(int i2) {
        this.f352a = i2;
        b(true);
        return this;
    }

    public dt a(String str) {
        this.f354a = str;
        return this;
    }

    public dt a(Map<String, String> map) {
        this.f356a = map;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m309a() {
        return this.f354a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m310a() {
        return this.f356a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m311a() throws fb {
        if (this.f354a != null) {
            return;
        }
        throw new fb("Required field 'id' was not present! Struct: " + toString());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                faVar.f();
                if (m316b()) {
                    m311a();
                    return;
                }
                throw new fb("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            int i2 = 0;
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 != 11) {
                        fd.a(faVar, b2);
                    } else {
                        this.f354a = faVar.mo417a();
                    }
                    break;
                case 2:
                    if (b2 != 10) {
                        fd.a(faVar, b2);
                    } else {
                        this.f353a = faVar.mo411a();
                        a(true);
                    }
                    break;
                case 3:
                    if (b2 != 11) {
                        fd.a(faVar, b2);
                    } else {
                        this.f359b = faVar.mo417a();
                    }
                    break;
                case 4:
                    if (b2 != 11) {
                        fd.a(faVar, b2);
                    } else {
                        this.f362c = faVar.mo417a();
                    }
                    break;
                case 5:
                    if (b2 != 11) {
                        fd.a(faVar, b2);
                    } else {
                        this.f364d = faVar.mo417a();
                    }
                    break;
                case 6:
                    if (b2 != 8) {
                        fd.a(faVar, b2);
                    } else {
                        this.f352a = faVar.mo410a();
                        b(true);
                    }
                    break;
                case 7:
                    if (b2 != 11) {
                        fd.a(faVar, b2);
                    } else {
                        this.f365e = faVar.mo417a();
                    }
                    break;
                case 8:
                    if (b2 != 8) {
                        fd.a(faVar, b2);
                    } else {
                        this.f358b = faVar.mo410a();
                        c(true);
                    }
                    break;
                case 9:
                    if (b2 != 8) {
                        fd.a(faVar, b2);
                    } else {
                        this.f361c = faVar.mo410a();
                        d(true);
                    }
                    break;
                case 10:
                    if (b2 != 13) {
                        fd.a(faVar, b2);
                    } else {
                        ez ezVarMo414a = faVar.mo414a();
                        this.f356a = new HashMap(ezVarMo414a.f620a * 2);
                        while (i2 < ezVarMo414a.f620a) {
                            this.f356a.put(faVar.mo417a(), faVar.mo417a());
                            i2++;
                        }
                        faVar.h();
                    }
                    break;
                case 11:
                    if (b2 != 13) {
                        fd.a(faVar, b2);
                    } else {
                        ez ezVarMo414a2 = faVar.mo414a();
                        this.f360b = new HashMap(ezVarMo414a2.f620a * 2);
                        while (i2 < ezVarMo414a2.f620a) {
                            this.f360b.put(faVar.mo417a(), faVar.mo417a());
                            i2++;
                        }
                        faVar.h();
                    }
                    break;
                case 12:
                    if (b2 != 2) {
                        fd.a(faVar, b2);
                    } else {
                        this.f357a = faVar.mo422a();
                        e(true);
                    }
                    break;
                case 13:
                    if (b2 != 13) {
                        fd.a(faVar, b2);
                    } else {
                        ez ezVarMo414a3 = faVar.mo414a();
                        this.f363c = new HashMap(ezVarMo414a3.f620a * 2);
                        while (i2 < ezVarMo414a3.f620a) {
                            this.f363c.put(faVar.mo417a(), faVar.mo417a());
                            i2++;
                        }
                        faVar.h();
                    }
                    break;
                default:
                    fd.a(faVar, b2);
                    break;
            }
            faVar.g();
        }
    }

    public void a(String str, String str2) {
        if (this.f356a == null) {
            this.f356a = new HashMap();
        }
        this.f356a.put(str, str2);
    }

    public void a(boolean z) {
        this.f355a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m312a() {
        return this.f354a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m313a(dt dtVar) {
        if (dtVar == null) {
            return false;
        }
        boolean zM312a = m312a();
        boolean zM312a2 = dtVar.m312a();
        if (((zM312a || zM312a2) && !(zM312a && zM312a2 && this.f354a.equals(dtVar.f354a))) || this.f353a != dtVar.f353a) {
            return false;
        }
        boolean zM318c = m318c();
        boolean zM318c2 = dtVar.m318c();
        if ((zM318c || zM318c2) && !(zM318c && zM318c2 && this.f359b.equals(dtVar.f359b))) {
            return false;
        }
        boolean zM319d = m319d();
        boolean zM319d2 = dtVar.m319d();
        if ((zM319d || zM319d2) && !(zM319d && zM319d2 && this.f362c.equals(dtVar.f362c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = dtVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f364d.equals(dtVar.f364d))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = dtVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f352a == dtVar.f352a)) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = dtVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f365e.equals(dtVar.f365e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = dtVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f358b == dtVar.f358b)) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = dtVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f361c == dtVar.f361c)) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = dtVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f356a.equals(dtVar.f356a))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = dtVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f360b.equals(dtVar.f360b))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = dtVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f357a == dtVar.f357a)) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = dtVar.n();
        if (zN || zN2) {
            return zN && zN2 && this.f363c.equals(dtVar.f363c);
        }
        return true;
    }

    public int b() {
        return this.f358b;
    }

    public dt b(int i2) {
        this.f358b = i2;
        c(true);
        return this;
    }

    public dt b(String str) {
        this.f359b = str;
        return this;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public String m314b() {
        return this.f359b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public Map<String, String> m315b() {
        return this.f360b;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m311a();
        faVar.a(f351a);
        if (this.f354a != null) {
            faVar.a(a);
            faVar.a(this.f354a);
            faVar.b();
        }
        faVar.a(f5441b);
        faVar.a(this.f353a);
        faVar.b();
        if (this.f359b != null && m318c()) {
            faVar.a(c);
            faVar.a(this.f359b);
            faVar.b();
        }
        if (this.f362c != null && m319d()) {
            faVar.a(d);
            faVar.a(this.f362c);
            faVar.b();
        }
        if (this.f364d != null && e()) {
            faVar.a(f5442e);
            faVar.a(this.f364d);
            faVar.b();
        }
        if (f()) {
            faVar.a(f);
            faVar.mo421a(this.f352a);
            faVar.b();
        }
        if (this.f365e != null && g()) {
            faVar.a(g);
            faVar.a(this.f365e);
            faVar.b();
        }
        if (h()) {
            faVar.a(h);
            faVar.mo421a(this.f358b);
            faVar.b();
        }
        if (i()) {
            faVar.a(i);
            faVar.mo421a(this.f361c);
            faVar.b();
        }
        if (this.f356a != null && j()) {
            faVar.a(j);
            faVar.a(new ez((byte) 11, (byte) 11, this.f356a.size()));
            for (Map.Entry<String, String> entry : this.f356a.entrySet()) {
                faVar.a(entry.getKey());
                faVar.a(entry.getValue());
            }
            faVar.d();
            faVar.b();
        }
        if (this.f360b != null && k()) {
            faVar.a(k);
            faVar.a(new ez((byte) 11, (byte) 11, this.f360b.size()));
            for (Map.Entry<String, String> entry2 : this.f360b.entrySet()) {
                faVar.a(entry2.getKey());
                faVar.a(entry2.getValue());
            }
            faVar.d();
            faVar.b();
        }
        if (m()) {
            faVar.a(l);
            faVar.a(this.f357a);
            faVar.b();
        }
        if (this.f363c != null && n()) {
            faVar.a(m);
            faVar.a(new ez((byte) 11, (byte) 11, this.f363c.size()));
            for (Map.Entry<String, String> entry3 : this.f363c.entrySet()) {
                faVar.a(entry3.getKey());
                faVar.a(entry3.getValue());
            }
            faVar.d();
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f355a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m316b() {
        return this.f355a.get(0);
    }

    public int c() {
        return this.f361c;
    }

    public dt c(int i2) {
        this.f361c = i2;
        d(true);
        return this;
    }

    public dt c(String str) {
        this.f362c = str;
        return this;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m317c() {
        return this.f362c;
    }

    public void c(boolean z) {
        this.f355a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m318c() {
        return this.f359b != null;
    }

    public dt d(String str) {
        this.f364d = str;
        return this;
    }

    public String d() {
        return this.f364d;
    }

    public void d(boolean z) {
        this.f355a.set(3, z);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m319d() {
        return this.f362c != null;
    }

    public void e(boolean z) {
        this.f355a.set(4, z);
    }

    public boolean e() {
        return this.f364d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof dt)) {
            return m313a((dt) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f355a.get(1);
    }

    public boolean g() {
        return this.f365e != null;
    }

    public boolean h() {
        return this.f355a.get(2);
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f355a.get(3);
    }

    public boolean j() {
        return this.f356a != null;
    }

    public boolean k() {
        return this.f360b != null;
    }

    public boolean l() {
        return this.f357a;
    }

    public boolean m() {
        return this.f355a.get(4);
    }

    public boolean n() {
        return this.f363c != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(");
        sb.append("id:");
        String str = this.f354a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f353a);
        if (m318c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f359b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (m319d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f362c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f364d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f352a);
        }
        if (g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f365e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f358b);
        }
        if (i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f361c);
        }
        if (j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f356a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f360b;
            if (map2 == null) {
                sb.append("null");
            } else {
                sb.append(map2);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f357a);
        }
        if (n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f363c;
            if (map3 == null) {
                sb.append("null");
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
