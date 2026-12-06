package com.xiaomi.push;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ed implements eq<ed, Object>, Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public List<dp> f451a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ff f450a = new ff("XmPushActionNormalConfig");
    private static final ex a = new ex("", (byte) 15, 1);

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ed edVar) {
        int iA;
        if (!ed.class.equals(edVar.getClass())) {
            return ed.class.getName().compareTo(edVar.getClass().getName());
        }
        int iCompareTo = Boolean.valueOf(m355a()).compareTo(Boolean.valueOf(edVar.m355a()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        if (!m355a() || (iA = er.a(this.f451a, edVar.f451a)) == 0) {
            return 0;
        }
        return iA;
    }

    public List<dp> a() {
        return this.f451a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m354a() throws fb {
        if (this.f451a != null) {
            return;
        }
        throw new fb("Required field 'normalConfigs' was not present! Struct: " + toString());
    }

    @Override // com.xiaomi.push.eq
    public void a(fa faVar) throws eu {
        faVar.mo416a();
        while (true) {
            ex exVarMo412a = faVar.mo412a();
            byte b2 = exVarMo412a.a;
            if (b2 == 0) {
                faVar.f();
                m354a();
                return;
            }
            if (exVarMo412a.f618a == 1 && b2 == 15) {
                ey eyVarMo413a = faVar.mo413a();
                this.f451a = new ArrayList(eyVarMo413a.f619a);
                for (int i = 0; i < eyVarMo413a.f619a; i++) {
                    dp dpVar = new dp();
                    dpVar.a(faVar);
                    this.f451a.add(dpVar);
                }
                faVar.i();
            } else {
                fd.a(faVar, b2);
            }
            faVar.g();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m355a() {
        return this.f451a != null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m356a(ed edVar) {
        if (edVar == null) {
            return false;
        }
        boolean zM355a = m355a();
        boolean zM355a2 = edVar.m355a();
        if (zM355a || zM355a2) {
            return zM355a && zM355a2 && this.f451a.equals(edVar.f451a);
        }
        return true;
    }

    @Override // com.xiaomi.push.eq
    public void b(fa faVar) throws fb {
        m354a();
        faVar.a(f450a);
        if (this.f451a != null) {
            faVar.a(a);
            faVar.a(new ey((byte) 12, this.f451a.size()));
            Iterator<dp> it = this.f451a.iterator();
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
        if (obj != null && (obj instanceof ed)) {
            return m356a((ed) obj);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("XmPushActionNormalConfig(");
        sb.append("normalConfigs:");
        List<dp> list = this.f451a;
        if (list == null) {
            sb.append("null");
        } else {
            sb.append(list);
        }
        sb.append(")");
        return sb.toString();
    }
}
