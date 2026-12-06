package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class dp implements eq<dp, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f316a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public dn f317a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f318a = new BitSet(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<dr> f319a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f315a = new ff("NormalConfig");
    private static final ex a = new ex("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5432b = new ex("", (byte) 15, 2);
    private static final ex c = new ex("", (byte) 8, 3);

    public int a() {
        return this.f316a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(dp dpVar) {
        int iA;
        int iA2;
        int iA3;
        if (!dp.class.equals(dpVar.getClass())) {
            return dp.class.getName().compareTo(dpVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m292a()).compareTo(Boolean.valueOf(dpVar.m292a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m292a() && (iA3 = er.a(this.f316a, dpVar.f316a)) != 0) {
            return iA3;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(dpVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (b() && (iA2 = er.a(this.f319a, dpVar.f319a)) != 0) {
            return iA2;
        }
        int iCompareTo3 = Boolean.valueOf(c()).compareTo(Boolean.valueOf(dpVar.c()));
        if (iCompareTo3 != 0) {
            return iCompareTo3;
        }
        if (!c() || (iA = er.a(this.f317a, dpVar.f317a)) == 0) {
            return 0;
        }
        return iA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public dn m290a() {
        return this.f317a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m291a() throws fb {
        if (this.f319a != null) {
            return;
        }
        throw new fb("Required field 'configItems' was not present! Struct: " + toString());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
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
                    if (s == 3 && b2 == 8) {
                        this.f317a = dn.a(faVar.mo410a());
                    } else {
                        fd.a(faVar, b2);
                    }
                } else if (b2 == 15) {
                    ey eyVarMo413a = faVar.mo413a();
                    this.f319a = new ArrayList(eyVarMo413a.f619a);
                    for (int i = 0; i < eyVarMo413a.f619a; i++) {
                        dr drVar = new dr();
                        drVar.a(faVar);
                        this.f319a.add(drVar);
                    }
                    faVar.i();
                } else {
                    fd.a(faVar, b2);
                }
            } else if (b2 == 8) {
                this.f316a = faVar.mo410a();
                a(true);
            } else {
                fd.a(faVar, b2);
            }
            faVar.g();
        }
        faVar.f();
        if (m292a()) {
            m291a();
            return;
        }
        throw new fb("Required field 'version' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean z) {
        this.f318a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m292a() {
        return this.f318a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m293a(dp dpVar) {
        if (dpVar == null || this.f316a != dpVar.f316a) {
            return false;
        }
        boolean zB = b();
        boolean zB2 = dpVar.b();
        if ((zB || zB2) && !(zB && zB2 && this.f319a.equals(dpVar.f319a))) {
            return false;
        }
        boolean zC = c();
        boolean zC2 = dpVar.c();
        if (zC || zC2) {
            return zC && zC2 && this.f317a.equals(dpVar.f317a);
        }
        return true;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m291a();
        faVar.a(f315a);
        faVar.a(a);
        faVar.mo421a(this.f316a);
        faVar.b();
        if (this.f319a != null) {
            faVar.a(f5432b);
            faVar.a(new ey((byte) 12, this.f319a.size()));
            Iterator<dr> it = this.f319a.iterator();
            while (it.hasNext()) {
                it.next().b(faVar);
            }
            faVar.e();
            faVar.b();
        }
        if (this.f317a != null && c()) {
            faVar.a(c);
            faVar.mo421a(this.f317a.a());
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public boolean b() {
        return this.f319a != null;
    }

    public boolean c() {
        return this.f317a != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof dp)) {
            return m293a((dp) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NormalConfig(");
        sb.append("version:");
        sb.append(this.f316a);
        sb.append(", ");
        sb.append("configItems:");
        List<dr> list = this.f319a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        if (c()) {
            sb.append(", ");
            sb.append("type:");
            dn dnVar = this.f317a;
            if (dnVar == null) {
                sb.append("null");
            } else {
                sb.append(dnVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
