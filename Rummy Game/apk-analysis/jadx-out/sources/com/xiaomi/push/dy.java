package com.xiaomi.push;

import java.io.Serializable;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public class dy implements eq<dy, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public int f411a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private BitSet f412a = new BitSet(2);

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public int f413b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f410a = new ff("XmPushActionCheckClientInfo");
    private static final ex a = new ex("", (byte) 8, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ex f5451b = new ex("", (byte) 8, 2);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(dy dyVar) {
        int iA;
        int iA2;
        if (!dy.class.equals(dyVar.getClass())) {
            return dy.class.getName().compareTo(dyVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m329a()).compareTo(Boolean.valueOf(dyVar.m329a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (m329a() && (iA2 = er.a(this.f411a, dyVar.f411a)) != 0) {
            return iA2;
        }
        int iCompareTo2 = Boolean.valueOf(b()).compareTo(Boolean.valueOf(dyVar.b()));
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        if (!b() || (iA = er.a(this.f413b, dyVar.f413b)) == 0) {
            return 0;
        }
        return iA;
    }

    public dy a(int i) {
        this.f411a = i;
        a(true);
        return this;
    }

    public void a() {
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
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
                if (s == 2 && b2 == 8) {
                    this.f413b = faVar.mo410a();
                    b(true);
                } else {
                    fd.a(faVar, b2);
                }
            } else if (b2 == 8) {
                this.f411a = faVar.mo410a();
                a(true);
            } else {
                fd.a(faVar, b2);
            }
            faVar.g();
        }
        faVar.f();
        if (!m329a()) {
            throw new fb("Required field 'miscConfigVersion' was not found in serialized data! Struct: " + toString());
        }
        if (b()) {
            a();
            return;
        }
        throw new fb("Required field 'pluginConfigVersion' was not found in serialized data! Struct: " + toString());
    }

    public void a(boolean z) {
        this.f412a.set(0, z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m329a() {
        return this.f412a.get(0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m330a(dy dyVar) {
        return dyVar != null && this.f411a == dyVar.f411a && this.f413b == dyVar.f413b;
    }

    public dy b(int i) {
        this.f413b = i;
        b(true);
        return this;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) {
        a();
        faVar.a(f410a);
        faVar.a(a);
        faVar.mo421a(this.f411a);
        faVar.b();
        faVar.a(f5451b);
        faVar.mo421a(this.f413b);
        faVar.b();
        faVar.c();
        faVar.mo420a();
    }

    public void b(boolean z) {
        this.f412a.set(1, z);
    }

    public boolean b() {
        return this.f412a.get(1);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof dy)) {
            return m330a((dy) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "XmPushActionCheckClientInfo(miscConfigVersion:" + this.f411a + ", pluginConfigVersion:" + this.f413b + ")";
    }
}
