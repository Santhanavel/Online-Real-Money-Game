package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ee implements eq<ee, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f453a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f454a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f455a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f456a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f457a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public Map<String, String> f458a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f459a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f460b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f461b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f462c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f463d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f464e;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public String f465f;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public String f466g;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public String f467h;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public String f468i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f452a = new ff("XmPushActionNotification");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5458b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5459e = new ex("", (byte) 11, 5);
    private static final ex f = new ex("", (byte) 2, 6);
    private static final ex g = new ex("", (byte) 11, 7);
    private static final ex h = new ex("", (byte) 13, 8);
    private static final ex i = new ex("", (byte) 11, 9);
    private static final ex j = new ex("", (byte) 11, 10);
    private static final ex k = new ex("", (byte) 11, 12);
    private static final ex l = new ex("", (byte) 11, 13);
    private static final ex m = new ex("", (byte) 11, 14);
    private static final ex n = new ex("", (byte) 10, 15);
    private static final ex o = new ex("", (byte) 2, 20);

    public ee() {
        this.f457a = new BitSet(3);
        this.f459a = true;
        this.f461b = false;
    }

    public ee(String str, boolean z) {
        this();
        this.f460b = str;
        this.f459a = z;
        m360a(true);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ee eeVar) {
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
        int iA14;
        int iA15;
        if (!ee.class.equals(eeVar.getClass())) {
            return ee.class.getName().compareTo(eeVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m361a()).compareTo(Boolean.valueOf(eeVar.m361a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m361a() && (iA15 = er.a(this.f455a, eeVar.f455a)) != 0) {
            return iA15;
        }
        int iCompareTo2 = Boolean.valueOf(m364b()).compareTo(Boolean.valueOf(eeVar.m364b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (m364b() && (iA14 = er.a(this.f454a, eeVar.f454a)) != 0) {
            return iA14;
        }
        int iCompareTo3 = Boolean.valueOf(m365c()).compareTo(Boolean.valueOf(eeVar.m365c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (m365c() && (iA13 = er.a(this.f460b, eeVar.f460b)) != 0) {
            return iA13;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(eeVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA12 = er.a(this.f462c, eeVar.f462c)) != 0) {
            return iA12;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(eeVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA11 = er.a(this.f463d, eeVar.f463d)) != 0) {
            return iA11;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(eeVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA10 = er.a(this.f459a, eeVar.f459a)) != 0) {
            return iA10;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(eeVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (g() && (iA9 = er.a(this.f464e, eeVar.f464e)) != 0) {
            return iA9;
        }
        int iCompareTo8 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(eeVar.h()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (h() && (iA8 = er.a(this.f458a, eeVar.f458a)) != 0) {
            return iA8;
        }
        int iCompareTo9 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(eeVar.i()));
        if (iCompareTo9 != 0) {
            return iCompareTo9;
        }
        if (i() && (iA7 = er.a(this.f465f, eeVar.f465f)) != 0) {
            return iA7;
        }
        int iCompareTo10 = Boolean.valueOf(j()).compareTo(Boolean.valueOf(eeVar.j()));
        if (iCompareTo10 != 0) {
            return iCompareTo10;
        }
        if (j() && (iA6 = er.a(this.f466g, eeVar.f466g)) != 0) {
            return iA6;
        }
        int iCompareTo11 = Boolean.valueOf(k()).compareTo(Boolean.valueOf(eeVar.k()));
        if (iCompareTo11 != 0) {
            return iCompareTo11;
        }
        if (k() && (iA5 = er.a(this.f467h, eeVar.f467h)) != 0) {
            return iA5;
        }
        int iCompareTo12 = Boolean.valueOf(l()).compareTo(Boolean.valueOf(eeVar.l()));
        if (iCompareTo12 != 0) {
            return iCompareTo12;
        }
        if (l() && (iA4 = er.a(this.f468i, eeVar.f468i)) != 0) {
            return iA4;
        }
        int iCompareTo13 = Boolean.valueOf(m()).compareTo(Boolean.valueOf(eeVar.m()));
        if (iCompareTo13 != 0) {
            return iCompareTo13;
        }
        if (m() && (iA3 = er.a(this.f456a, eeVar.f456a)) != 0) {
            return iA3;
        }
        int iCompareTo14 = Boolean.valueOf(n()).compareTo(Boolean.valueOf(eeVar.n()));
        if (iCompareTo14 != 0) {
            return iCompareTo14;
        }
        if (n() && (iA2 = er.a(this.f453a, eeVar.f453a)) != 0) {
            return iA2;
        }
        int iCompareTo15 = Boolean.valueOf(o()).compareTo(Boolean.valueOf(eeVar.o()));
        if (iCompareTo15 != 0) {
            return iCompareTo15;
        }
        if (!o() || (iA = er.a(this.f461b, eeVar.f461b)) == 0) {
            return 0;
        }
        return iA;
    }

    public dv a() {
        return this.f454a;
    }

    public ee a(String str) {
        this.f460b = str;
        return this;
    }

    public ee a(ByteBuffer byteBuffer) {
        this.f456a = byteBuffer;
        return this;
    }

    public ee a(Map<String, String> map) {
        this.f458a = map;
        return this;
    }

    public ee a(boolean z) {
        this.f459a = z;
        m360a(true);
        return this;
    }

    public ee a(byte[] bArr) {
        a(ByteBuffer.wrap(bArr));
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m357a() {
        return this.f460b;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Map<String, String> m358a() {
        return this.f458a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m359a() throws fb {
        if (this.f460b != null) {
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
                if (f()) {
                    m359a();
                    return;
                }
                throw new fb("Required field 'requireAck' was not found in serialized data! Struct: " + toString());
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f455a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f454a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f460b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f462c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f463d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 2) {
                        this.f459a = faVar.mo422a();
                        m360a(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f464e = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 13) {
                        ez ezVarMo414a = faVar.mo414a();
                        this.f458a = new HashMap(ezVarMo414a.f620a * 2);
                        for (int i2 = 0; i2 < ezVarMo414a.f620a; i2++) {
                            this.f458a.put(faVar.mo417a(), faVar.mo417a());
                        }
                        faVar.h();
                    }
                    faVar.g();
                    break;
                case 9:
                    if (b2 == 11) {
                        this.f465f = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 10:
                    if (b2 == 11) {
                        this.f466g = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 12:
                    if (b2 == 11) {
                        this.f467h = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 13:
                    if (b2 == 11) {
                        this.f468i = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 14:
                    if (b2 == 11) {
                        this.f456a = faVar.mo418a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 15:
                    if (b2 == 10) {
                        this.f453a = faVar.mo411a();
                        b(true);
                    }
                    faVar.g();
                    break;
                case 20:
                    if (b2 == 2) {
                        this.f461b = faVar.mo422a();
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

    public void a(String str, String str2) {
        if (this.f458a == null) {
            this.f458a = new HashMap();
        }
        this.f458a.put(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m360a(boolean z) {
        this.f457a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m361a() {
        return this.f455a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m362a(ee eeVar) {
        if (eeVar == null) {
            return false;
        }
        boolean zM361a = m361a();
        boolean zM361a2 = eeVar.m361a();
        if ((zM361a || zM361a2) && !(zM361a && zM361a2 && this.f455a.equals(eeVar.f455a))) {
            return false;
        }
        boolean zM364b = m364b();
        boolean zM364b2 = eeVar.m364b();
        if ((zM364b || zM364b2) && !(zM364b && zM364b2 && this.f454a.m321a(eeVar.f454a))) {
            return false;
        }
        boolean zM365c = m365c();
        boolean zM365c2 = eeVar.m365c();
        if ((zM365c || zM365c2) && !(zM365c && zM365c2 && this.f460b.equals(eeVar.f460b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = eeVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f462c.equals(eeVar.f462c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = eeVar.e();
        if (((zE || zE2) && !(zE && zE2 && this.f463d.equals(eeVar.f463d))) || this.f459a != eeVar.f459a) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = eeVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f464e.equals(eeVar.f464e))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = eeVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f458a.equals(eeVar.f458a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = eeVar.i();
        if ((zI || zI2) && !(zI && zI2 && this.f465f.equals(eeVar.f465f))) {
            return false;
        }
        boolean zJ = j();
        boolean zJ2 = eeVar.j();
        if ((zJ || zJ2) && !(zJ && zJ2 && this.f466g.equals(eeVar.f466g))) {
            return false;
        }
        boolean zK = k();
        boolean zK2 = eeVar.k();
        if ((zK || zK2) && !(zK && zK2 && this.f467h.equals(eeVar.f467h))) {
            return false;
        }
        boolean zL = l();
        boolean zL2 = eeVar.l();
        if ((zL || zL2) && !(zL && zL2 && this.f468i.equals(eeVar.f468i))) {
            return false;
        }
        boolean zM = m();
        boolean zM2 = eeVar.m();
        if ((zM || zM2) && !(zM && zM2 && this.f456a.equals(eeVar.f456a))) {
            return false;
        }
        boolean zN = n();
        boolean zN2 = eeVar.n();
        if ((zN || zN2) && !(zN && zN2 && this.f453a == eeVar.f453a)) {
            return false;
        }
        boolean zO = o();
        boolean zO2 = eeVar.o();
        if (zO || zO2) {
            return zO && zO2 && this.f461b == eeVar.f461b;
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m363a() {
        a(er.a(this.f456a));
        return this.f456a.array();
    }

    public ee b(String str) {
        this.f462c = str;
        return this;
    }

    public String b() {
        return this.f462c;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m359a();
        faVar.a(f452a);
        if (this.f455a != null && m361a()) {
            faVar.a(a);
            faVar.a(this.f455a);
            faVar.b();
        }
        if (this.f454a != null && m364b()) {
            faVar.a(f5458b);
            this.f454a.b(faVar);
            faVar.b();
        }
        if (this.f460b != null) {
            faVar.a(c);
            faVar.a(this.f460b);
            faVar.b();
        }
        if (this.f462c != null && d()) {
            faVar.a(d);
            faVar.a(this.f462c);
            faVar.b();
        }
        if (this.f463d != null && e()) {
            faVar.a(f5459e);
            faVar.a(this.f463d);
            faVar.b();
        }
        faVar.a(f);
        faVar.a(this.f459a);
        faVar.b();
        if (this.f464e != null && g()) {
            faVar.a(g);
            faVar.a(this.f464e);
            faVar.b();
        }
        if (this.f458a != null && h()) {
            faVar.a(h);
            faVar.a(new ez((byte) 11, (byte) 11, this.f458a.size()));
            for (Map.Entry<String, String> entry : this.f458a.entrySet()) {
                faVar.a(entry.getKey());
                faVar.a(entry.getValue());
            }
            faVar.d();
            faVar.b();
        }
        if (this.f465f != null && i()) {
            faVar.a(i);
            faVar.a(this.f465f);
            faVar.b();
        }
        if (this.f466g != null && j()) {
            faVar.a(j);
            faVar.a(this.f466g);
            faVar.b();
        }
        if (this.f467h != null && k()) {
            faVar.a(k);
            faVar.a(this.f467h);
            faVar.b();
        }
        if (this.f468i != null && l()) {
            faVar.a(l);
            faVar.a(this.f468i);
            faVar.b();
        }
        if (this.f456a != null && m()) {
            faVar.a(m);
            faVar.a(this.f456a);
            faVar.b();
        }
        if (n()) {
            faVar.a(n);
            faVar.a(this.f453a);
            faVar.b();
        }
        if (o()) {
            faVar.a(o);
            faVar.a(this.f461b);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f457a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m364b() {
        return this.f454a != null;
    }

    public ee c(String str) {
        this.f463d = str;
        return this;
    }

    public String c() {
        return this.f465f;
    }

    public void c(boolean z) {
        this.f457a.set(2, z);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m365c() {
        return this.f460b != null;
    }

    public ee d(String str) {
        this.f465f = str;
        return this;
    }

    public boolean d() {
        return this.f462c != null;
    }

    public boolean e() {
        return this.f463d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ee)) {
            return m362a((ee) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f457a.get(0);
    }

    public boolean g() {
        return this.f464e != null;
    }

    public boolean h() {
        return this.f458a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f465f != null;
    }

    public boolean j() {
        return this.f466g != null;
    }

    public boolean k() {
        return this.f467h != null;
    }

    public boolean l() {
        return this.f468i != null;
    }

    public boolean m() {
        return this.f456a != null;
    }

    public boolean n() {
        return this.f457a.get(1);
    }

    public boolean o() {
        return this.f457a.get(2);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionNotification(");
        boolean z2 = false;
        if (m361a()) {
            sb.append("debug:");
            String str = this.f455a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m364b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            dv dvVar = this.f454a;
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
        String str2 = this.f460b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        if (d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f462c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("type:");
            String str4 = this.f463d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(", ");
        sb.append("requireAck:");
        sb.append(this.f459a);
        if (g()) {
            sb.append(", ");
            sb.append("payload:");
            String str5 = this.f464e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        if (h()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f458a;
            if (map == null) {
                sb.append("null");
            } else {
                sb.append(map);
            }
        }
        if (i()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f465f;
            if (str6 == null) {
                sb.append("null");
            } else {
                sb.append(str6);
            }
        }
        if (j()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f466g;
            if (str7 == null) {
                sb.append("null");
            } else {
                sb.append(str7);
            }
        }
        if (k()) {
            sb.append(", ");
            sb.append("regId:");
            String str8 = this.f467h;
            if (str8 == null) {
                sb.append("null");
            } else {
                sb.append(str8);
            }
        }
        if (l()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str9 = this.f468i;
            if (str9 == null) {
                sb.append("null");
            } else {
                sb.append(str9);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("binaryExtra:");
            ByteBuffer byteBuffer = this.f456a;
            if (byteBuffer == null) {
                sb.append("null");
            } else {
                er.a(byteBuffer, sb);
            }
        }
        if (n()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f453a);
        }
        if (o()) {
            sb.append(", ");
            sb.append("alreadyLogClickInXmq:");
            sb.append(this.f461b);
        }
        sb.append(")");
        return sb.toString();
    }
}
