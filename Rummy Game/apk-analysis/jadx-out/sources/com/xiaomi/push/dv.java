package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class dv implements eq<dv, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f370a;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public String f375d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f368a = new ff("Target");
    private static final ex a = new ex("", (byte) 10, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5444b = new ex("", (byte) 11, 2);
    private static final ex c = new ex("", (byte) 11, 3);
    private static final ex d = new ex("", (byte) 11, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ex f5445e = new ex("", (byte) 2, 5);
    private static final ex f = new ex("", (byte) 11, 7);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f371a = new BitSet(2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public long f369a = 5;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f373b = "xiaomi.com";

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String f374c = "";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean f372a = false;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(dv dvVar) {
        int iA;
        int iA2;
        int iA3;
        int iA4;
        int iA5;
        int iA6;
        if (!dv.class.equals(dvVar.getClass())) {
            return dv.class.getName().compareTo(dvVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m320a()).compareTo(Boolean.valueOf(dvVar.m320a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m320a() && (iA6 = er.a(this.f369a, dvVar.f369a)) != 0) {
            return iA6;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(dvVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA5 = er.a(this.f370a, dvVar.f370a)) != 0) {
            return iA5;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(dvVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (c() && (iA4 = er.a(this.f373b, dvVar.f373b)) != 0) {
            return iA4;
        }
        int iCompareTo4 = Boolean.valueOf(d()).compareTo(Boolean.valueOf(dvVar.d()));
        if (iCompareTo4 != 0) {
            return iCompareTo4;
        }
        if (d() && (iA3 = er.a(this.f374c, dvVar.f374c)) != 0) {
            return iA3;
        }
        int iCompareTo5 = Boolean.valueOf(e()).compareTo(Boolean.valueOf(dvVar.e()));
        if (iCompareTo5 != 0) {
            return iCompareTo5;
        }
        if (e() && (iA2 = er.a(this.f372a, dvVar.f372a)) != 0) {
            return iA2;
        }
        int iCompareTo6 = Boolean.valueOf(f()).compareTo(Boolean.valueOf(dvVar.f()));
        if (iCompareTo6 != 0) {
            return iCompareTo6;
        }
        if (!f() || (iA = er.a(this.f375d, dvVar.f375d)) == 0) {
            return 0;
        }
        return iA;
    }

    public void a() throws fb {
        if (this.f370a != null) {
            return;
        }
        throw new fb("Required field 'userId' was not present! Struct: " + toString());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                break;
            }
            short s = exVarMo412a.f618a;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s != 5) {
                                if (s == 7 && b2 == 11) {
                                    this.f375d = faVar.mo417a();
                                } else {
                                    fd.a(faVar, b2);
                                }
                            } else if (b2 == 2) {
                                this.f372a = faVar.mo422a();
                                b(true);
                            } else {
                                fd.a(faVar, b2);
                            }
                        } else if (b2 == 11) {
                            this.f374c = faVar.mo417a();
                        } else {
                            fd.a(faVar, b2);
                        }
                    } else if (b2 == 11) {
                        this.f373b = faVar.mo417a();
                    } else {
                        fd.a(faVar, b2);
                    }
                } else if (b2 == 11) {
                    this.f370a = faVar.mo417a();
                } else {
                    fd.a(faVar, b2);
                }
            } else if (b2 == 10) {
                this.f369a = faVar.mo411a();
                a(true);
            } else {
                fd.a(faVar, b2);
            }
            faVar.g();
        }
        faVar.f();
        if (m320a()) {
            a();
            return;
        }
        throw new fb("Required field 'channelId' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean z) {
        this.f371a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m320a() {
        return this.f371a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m321a(dv dvVar) {
        if (dvVar == null || this.f369a != dvVar.f369a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = dvVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f370a.equals(dvVar.f370a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = dvVar.c();
        if ((zC || zC2) && !(zC && zC2 && this.f373b.equals(dvVar.f373b))) {
            return false;
        }
        boolean zD = d();
        boolean zD2 = dvVar.d();
        if ((zD || zD2) && !(zD && zD2 && this.f374c.equals(dvVar.f374c))) {
            return false;
        }
        boolean zE = e();
        boolean zE2 = dvVar.e();
        if ((zE || zE2) && !(zE && zE2 && this.f372a == dvVar.f372a)) {
            return false;
        }
        boolean zF = f();
        boolean zF2 = dvVar.f();
        if (zF || zF2) {
            return zF && zF2 && this.f375d.equals(dvVar.f375d);
        }
        return true;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        a();
        faVar.a(f368a);
        faVar.a(a);
        faVar.a(this.f369a);
        faVar.b();
        if (this.f370a != null) {
            faVar.a(f5444b);
            faVar.a(this.f370a);
            faVar.b();
        }
        if (this.f373b != null && c()) {
            faVar.a(c);
            faVar.a(this.f373b);
            faVar.b();
        }
        if (this.f374c != null && d()) {
            faVar.a(d);
            faVar.a(this.f374c);
            faVar.b();
        }
        if (e()) {
            faVar.a(f5445e);
            faVar.a(this.f372a);
            faVar.b();
        }
        if (this.f375d != null && f()) {
            faVar.a(f);
            faVar.a(this.f375d);
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f371a.set(1, z);
    }

    public boolean b() {
        return this.f370a != null;
    }

    public boolean c() {
        return this.f373b != null;
    }

    public boolean d() {
        return this.f374c != null;
    }

    public boolean e() {
        return this.f371a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof dv)) {
            return m321a((dv) obj);
        }
        return false;
    }

    public boolean f() {
        return this.f375d != null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Target(");
        sb.append("channelId:");
        sb.append(this.f369a);
        sb.append(", ");
        sb.append("userId:");
        String str = this.f370a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (c()) {
            sb.append(", ");
            sb.append("server:");
            String str2 = this.f373b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        if (d()) {
            sb.append(", ");
            sb.append("resource:");
            String str3 = this.f374c;
            if (str3 == null) {
                sb.append("null");
            } else {
                sb.append(str3);
            }
        }
        if (e()) {
            sb.append(", ");
            sb.append("isPreview:");
            sb.append(this.f372a);
        }
        if (f()) {
            sb.append(", ");
            sb.append("token:");
            String str4 = this.f375d;
            if (str4 == null) {
                sb.append("null");
            } else {
                sb.append(str4);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
