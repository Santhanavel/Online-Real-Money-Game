package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ec implements eq<ec, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<dr> f449a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f448a = new ff("XmPushActionCustomConfig");
    private static final ex a = new ex("", (byte) 15, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ec ecVar) {
        int iA;
        if (!ec.class.equals(ecVar.getClass())) {
            return ec.class.getName().compareTo(ecVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m352a()).compareTo(Boolean.valueOf(ecVar.m352a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m352a() || (iA = er.a(this.f449a, ecVar.f449a)) == 0) {
            return 0;
        }
        return iA;
    }

    public List<dr> a() {
        return this.f449a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m351a() throws fb {
        if (this.f449a != null) {
            return;
        }
        throw new fb("Required field 'customConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                faVar.f();
                m351a();
                return;
            }
            if (exVarMo412a.f618a == 1 && b2 == 15) {
                ey eyVarMo413a = faVar.mo413a();
                this.f449a = new ArrayList(eyVarMo413a.f619a);
                for (int i = 0; i < eyVarMo413a.f619a; i++) {
                    dr drVar = new dr();
                    drVar.a(faVar);
                    this.f449a.add(drVar);
                }
                faVar.i();
            } else {
                fd.a(faVar, b2);
            }
            faVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m352a() {
        return this.f449a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m353a(ec ecVar) {
        if (ecVar == null) {
            return false;
        }
        boolean zM352a = m352a();
        boolean zM352a2 = ecVar.m352a();
        if (zM352a || zM352a2) {
            return zM352a && zM352a2 && this.f449a.equals(ecVar.f449a);
        }
        return true;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m351a();
        faVar.a(f448a);
        if (this.f449a != null) {
            faVar.a(a);
            faVar.a(new ey((byte) 12, this.f449a.size()));
            Iterator<dr> it = this.f449a.iterator();
            while (it.hasNext()) {
                it.next().b(faVar);
            }
            faVar.e();
            faVar.b();
        }
        faVar.c();
        faVar.mo420a();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ec)) {
            return m353a((ec) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionCustomConfig(");
        sb.append("customConfigs:");
        List<dr> list = this.f449a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
