package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: SubscriberMethod.java */
/* JADX INFO: loaded from: classes4.dex */
public class n {
    final Method a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadMode f6784b;
    final Class<?> c;
    final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f6785e;
    String f;

    public n(Method method, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.a = method;
        this.f6784b = threadMode;
        this.c = cls;
        this.d = i;
        this.f6785e = z;
    }

    private synchronized void a() {
        if (this.f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.a.getName());
            sb.append('(');
            sb.append(this.c.getName());
            this.f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        a();
        n nVar = (n) obj;
        nVar.a();
        return this.f.equals(nVar.f);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
