package com.xiaomi.push;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class eb implements eq<eb, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dk f439a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dt f440a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f441a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f442a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteBuffer f443a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f446b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f438a = new ff("XmPushActionContainer");
    private static final ex a = new ex("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5456b = new ex("", (byte) 2, 2);
    private static final ex c = new ex("", (byte) 2, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5457e = new ex("", (byte) 11, 5);
    private static final ex f = new ex("", (byte) 11, 6);
    private static final ex g = new ex("", (byte) 12, 7);
    private static final ex h = new ex("", (byte) 12, 8);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f444a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f445a = true;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public boolean f447b = true;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(eb ebVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        int iA8;
        if (!eb.class.equals(ebVar.getClass())) {
            return eb.class.getName().compareTo(ebVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m346a()).compareTo(Boolean.valueOf(ebVar.m346a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m346a() && (iA8 = er.a(this.f439a, ebVar.f439a)) != 0) {
            return iA8;
        }
        int iCompareTo2 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ebVar.c()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (c() && (iA7 = er.a(this.f445a, ebVar.f445a)) != 0) {
            return iA7;
        }
        int iCompareTo3 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ebVar.d()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (d() && (iA6 = er.a(this.f447b, ebVar.f447b)) != 0) {
            return iA6;
        }
        int iCompareTo4 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ebVar.e()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (e() && (iA5 = er.a(this.f443a, ebVar.f443a)) != 0) {
            return iA5;
        }
        int iCompareTo5 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ebVar.f()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (f() && (iA4 = er.a(this.f442a, ebVar.f442a)) != 0) {
            return iA4;
        }
        int iCompareTo6 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ebVar.g()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (g() && (iA3 = er.a(this.f446b, ebVar.f446b)) != 0) {
            return iA3;
        }
        int iCompareTo7 = Boolean.valueOf(h()).compareTo(Boolean.valueOf(ebVar.h()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (h() && (iA2 = er.a(this.f441a, ebVar.f441a)) != 0) {
            return iA2;
        }
        int iCompareTo8 = Boolean.valueOf(i()).compareTo(Boolean.valueOf(ebVar.i()));
        if (iCompareTo8 != 0) {
            return iCompareTo8;
        }
        if (!i() || (iA = er.a(this.f440a, ebVar.f440a)) == 0) {
            return 0;
        }
        return iA;
    }

    public dk a() {
        return this.f439a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public dt m342a() {
        return this.f440a;
    }

    public eb a(dk dkVar) {
        this.f439a = dkVar;
        return this;
    }

    public eb a(dt dtVar) {
        this.f440a = dtVar;
        return this;
    }

    public eb a(dv dvVar) {
        this.f441a = dvVar;
        return this;
    }

    public eb a(String str) {
        this.f442a = str;
        return this;
    }

    public eb a(ByteBuffer byteBuffer) {
        this.f443a = byteBuffer;
        return this;
    }

    public eb a(boolean z) {
        this.f445a = z;
        m345a(true);
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m343a() {
        return this.f442a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m344a() throws fb {
        if (this.f439a == null) {
            throw new fb("Required field 'action' was not present! Struct: " + toString());
        }
        if (this.f443a == null) {
            throw new fb("Required field 'pushAction' was not present! Struct: " + toString());
        }
        if (this.f441a != null) {
            return;
        }
        throw new fb("Required field 'target' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                faVar.f();
                if (!c()) {
                    throw new fb("Required field 'encryptAction' was not found in serialized data! Struct: " + toString());
                }
                if (d()) {
                    m344a();
                    return;
                }
                throw new fb("Required field 'isRequest' was not found in serialized data! Struct: " + toString());
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 8) {
                        this.f439a = dk.a(faVar.mo410a());
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 2) {
                        this.f445a = faVar.mo422a();
                        m345a(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 2) {
                        this.f447b = faVar.mo422a();
                        m349b(true);
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f443a = faVar.mo418a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 5:
                    if (b2 == 11) {
                        this.f442a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 11) {
                        this.f446b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f441a = dvVar;
                        dvVar.a(faVar);
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 12) {
                        dt dtVar = new dt();
                        this.f440a = dtVar;
                        dtVar.a(faVar);
                        continue;
                    }
                    faVar.g();
                    break;
            }
            fd.a(faVar, b2);
            faVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m345a(boolean z) {
        this.f444a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m346a() {
        return this.f439a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m347a(eb ebVar) {
        if (ebVar == null) {
            return false;
        }
        boolean zM346a = m346a();
        boolean zM346a2 = ebVar.m346a();
        if (((zM346a || zM346a2) && (!zM346a || !zM346a2 || !this.f439a.equals(ebVar.f439a))) || this.f445a != ebVar.f445a || this.f447b != ebVar.f447b) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = ebVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f443a.equals(ebVar.f443a))) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ebVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f442a.equals(ebVar.f442a))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ebVar.g();
        if ((zG || zG2) && !(zG && zG2 && this.f446b.equals(ebVar.f446b))) {
            return false;
        }
        boolean zH = h();
        boolean zH2 = ebVar.h();
        if ((zH || zH2) && !(zH && zH2 && this.f441a.m321a(ebVar.f441a))) {
            return false;
        }
        boolean zI = i();
        boolean zI2 = ebVar.i();
        if (zI || zI2) {
            return zI && zI2 && this.f440a.m313a(ebVar.f440a);
        }
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m348a() {
        a(er.a(this.f443a));
        return this.f443a.array();
    }

    public eb b(String str) {
        this.f446b = str;
        return this;
    }

    public eb b(boolean z) {
        this.f447b = z;
        m349b(true);
        return this;
    }

    public String b() {
        return this.f446b;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m344a();
        faVar.a(f438a);
        if (this.f439a != null) {
            faVar.a(a);
            faVar.mo421a(this.f439a.a());
            faVar.b();
        }
        faVar.a(f5456b);
        faVar.a(this.f445a);
        faVar.b();
        faVar.a(c);
        faVar.a(this.f447b);
        faVar.b();
        if (this.f443a != null) {
            faVar.a(d);
            faVar.a(this.f443a);
            faVar.b();
        }
        if (this.f442a != null && f()) {
            faVar.a(f5457e);
            faVar.a(this.f442a);
            faVar.b();
        }
        if (this.f446b != null && g()) {
            faVar.a(f);
            faVar.a(this.f446b);
            faVar.b();
        }
        if (this.f441a != null) {
            faVar.a(g);
            this.f441a.b(faVar);
            faVar.b();
        }
        if (this.f440a != null && i()) {
            faVar.a(h);
            this.f440a.b(faVar);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m349b(boolean z) {
        this.f444a.set(1, z);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m350b() {
        return this.f445a;
    }

    public boolean c() {
        return this.f444a.get(0);
    }

    public boolean d() {
        return this.f444a.get(1);
    }

    public boolean e() {
        return this.f443a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof eb)) {
            return m347a((eb) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f442a != null;
    }

    public boolean g() {
        return this.f446b != null;
    }

    public boolean h() {
        return this.f441a != null;
    }

    public int hashCode() {
        return 0;
    }

    public boolean i() {
        return this.f440a != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionContainer(");
        sb.append("action:");
        dk dkVar = this.f439a;
        if (dkVar == null) {
            sb.append("null");
        } else {
            sb.append(dkVar);
        }
        sb.append(", ");
        sb.append("encryptAction:");
        sb.append(this.f445a);
        sb.append(", ");
        sb.append("isRequest:");
        sb.append(this.f447b);
        sb.append(", ");
        sb.append("pushAction:");
        ByteBuffer byteBuffer = this.f443a;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            er.a(byteBuffer, sb);
        }
        if (f()) {
            sb.append(", ");
            sb.append("appid:");
            String str = this.f442a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("packageName:");
            String str2 = this.f446b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("target:");
        dv dvVar = this.f441a;
        if (dvVar == null) {
            sb.append("null");
        } else {
            sb.append(dvVar);
        }
        if (i()) {
            sb.append(", ");
            sb.append("metaInfo:");
            dt dtVar = this.f440a;
            if (dtVar == null) {
                sb.append("null");
            } else {
                sb.append(dtVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
