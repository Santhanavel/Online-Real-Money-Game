package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class eh implements eq<eh, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f521a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dv f522a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f523a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f524a = new BitSet(1);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f525b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f526c;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f527d;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public String f528e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f520a = new ff("XmPushActionSendFeedbackResult");
    private static final ex a = new ex("", (byte) 11, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5466b = new ex("", (byte) 12, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5467e = new ex("", (byte) 10, 6);
    private static final ex f = new ex("", (byte) 11, 7);
    private static final ex g = new ex("", (byte) 11, 8);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(eh ehVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        int iA7;
        if (!eh.class.equals(ehVar.getClass())) {
            return eh.class.getName().compareTo(ehVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m377a()).compareTo(Boolean.valueOf(ehVar.m377a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m377a() && (iA7 = er.a(this.f523a, ehVar.f523a)) != 0) {
            return iA7;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(ehVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA6 = er.a(this.f522a, ehVar.f522a)) != 0) {
            return iA6;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(ehVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA5 = er.a(this.f525b, ehVar.f525b)) != 0) {
            return iA5;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(ehVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA4 = er.a(this.f526c, ehVar.f526c)) != 0) {
            return iA4;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(ehVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA3 = er.a(this.f521a, ehVar.f521a)) != 0) {
            return iA3;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(ehVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (f() && (iA2 = er.a(this.f527d, ehVar.f527d)) != 0) {
            return iA2;
        }
        int iCompareTo7 = Boolean.valueOf(g()).compareTo(Boolean.valueOf(ehVar.g()));
        if (iCompareTo7 != 0) {
            return iCompareTo7;
        }
        if (!g() || (iA = er.a(this.f528e, ehVar.f528e)) == 0) {
            return 0;
        }
        return iA;
    }

    public void a() throws fb {
        if (this.f525b == null) {
            throw new fb("Required field 'id' was not present! Struct: " + toString());
        }
        if (this.f526c != null) {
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
                if (e()) {
                    a();
                    return;
                }
                throw new fb("Required field 'errorCode' was not found in serialized data! Struct: " + toString());
            }
            switch (exVarMo412a.f618a) {
                case 1:
                    if (b2 == 11) {
                        this.f523a = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 2:
                    if (b2 == 12) {
                        dv dvVar = new dv();
                        this.f522a = dvVar;
                        dvVar.a(faVar);
                    }
                    faVar.g();
                    break;
                case 3:
                    if (b2 == 11) {
                        this.f525b = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 4:
                    if (b2 == 11) {
                        this.f526c = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 6:
                    if (b2 == 10) {
                        this.f521a = faVar.mo411a();
                        a(true);
                    }
                    faVar.g();
                    break;
                case 7:
                    if (b2 == 11) {
                        this.f527d = faVar.mo417a();
                        continue;
                    }
                    faVar.g();
                    break;
                case 8:
                    if (b2 == 11) {
                        this.f528e = faVar.mo417a();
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
        this.f524a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m377a() {
        return this.f523a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m378a(eh ehVar) {
        if (ehVar == null) {
            return false;
        }
        boolean zM377a = m377a();
        boolean zM377a2 = ehVar.m377a();
        if ((zM377a || zM377a2) && !(zM377a && zM377a2 && this.f523a.equals(ehVar.f523a))) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = ehVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f522a.m321a(ehVar.f522a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = ehVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f525b.equals(ehVar.f525b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = ehVar.d();
        if (((zD || zD2) && !(zD && zD2 && this.f526c.equals(ehVar.f526c))) || this.f521a != ehVar.f521a) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = ehVar.f();
        if ((zF || zF2) && !(zF && zF2 && this.f527d.equals(ehVar.f527d))) {
            return false;
        }
        boolean zG = g();
        boolean zG2 = ehVar.g();
        if (zG || zG2) {
            return zG && zG2 && this.f528e.equals(ehVar.f528e);
        }
        return true;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        a();
        faVar.a(f520a);
        if (this.f523a != null && m377a()) {
            faVar.a(a);
            faVar.a(this.f523a);
            faVar.b();
        }
        if (this.f522a != null && b()) {
            faVar.a(f5466b);
            this.f522a.b(faVar);
            faVar.b();
        }
        if (this.f525b != null) {
            faVar.a(c);
            faVar.a(this.f525b);
            faVar.b();
        }
        if (this.f526c != null) {
            faVar.a(d);
            faVar.a(this.f526c);
            faVar.b();
        }
        faVar.a(f5467e);
        faVar.a(this.f521a);
        faVar.b();
        if (this.f527d != null && f()) {
            faVar.a(f);
            faVar.a(this.f527d);
            faVar.b();
        }
        if (this.f528e != null && g()) {
            faVar.a(g);
            faVar.a(this.f528e);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public boolean b() {
        return this.f522a != null;
    }

    public boolean c() {
        return this.f525b != null;
    }

    public boolean d() {
        return this.f526c != null;
    }

    public boolean e() {
        return this.f524a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof eh)) {
            return m378a((eh) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f527d != null;
    }

    public boolean g() {
        return this.f528e != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionSendFeedbackResult(");
        boolean z2 = false;
        if (m377a()) {
            sb.append("debug:");
            String str = this.f523a;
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
            dv dvVar = this.f522a;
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
        String str2 = this.f525b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f526c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("errorCode:");
        sb.append(this.f521a);
        if (f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f527d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        if (g()) {
            sb.append(", ");
            sb.append("category:");
            String str5 = this.f528e;
            if (str5 == null) {
                sb.append("null");
            } else {
                sb.append(str5);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
