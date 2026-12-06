package com.clevertap.android.sdk.m0;

import com.clevertap.android.sdk.j0;
import com.clevertap.android.sdk.q;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: IdentitySet.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private final HashSet<String> a;

    private d(String[] strArr) {
        this.a = new HashSet<>();
        e(strArr);
    }

    static d b(String str) {
        return new d(str.split(Constants.ACCEPT_TIME_SEPARATOR_SP));
    }

    static d c(String[] strArr) {
        return new d(strArr);
    }

    static d d() {
        return new d(q.f2631b);
    }

    private void e(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        for (String str : strArr) {
            if (j0.b(q.c, str)) {
                this.a.add(j0.g(str));
            }
        }
    }

    boolean a(String str) {
        return j0.b(this.a, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((d) obj).a);
    }

    boolean f() {
        return !this.a.isEmpty();
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.a.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (q.c.contains(next)) {
                sb.append(next);
                sb.append(it.hasNext() ? Constants.ACCEPT_TIME_SEPARATOR_SP : "");
            }
        }
        return sb.toString();
    }

    private d(HashSet<String> hashSet) {
        HashSet<String> hashSet2 = new HashSet<>();
        this.a = hashSet2;
        hashSet2.addAll(hashSet);
    }
}
