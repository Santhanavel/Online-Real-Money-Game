package com.facebook.react.animated;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: AnimatedNode.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class b {
    List<b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f2991b = 0;
    int c = 0;
    int d = -1;

    b() {
    }

    public final void a(b bVar) {
        if (this.a == null) {
            this.a = new ArrayList(1);
        }
        List<b> list = this.a;
        com.facebook.infer.annotation.a.c(list);
        list.add(bVar);
        bVar.b(this);
    }

    public void b(b bVar) {
    }

    public void c(b bVar) {
    }

    public abstract String d();

    public String e() {
        String str;
        List<b> list = this.a;
        String str2 = "";
        if (list == null || list.size() <= 0) {
            str = "";
        } else {
            Iterator<b> it = this.a.iterator();
            str = "";
            while (it.hasNext()) {
                str = str + " " + it.next().d;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(d());
        if (str.length() > 0) {
            str2 = " children: " + str;
        }
        sb.append(str2);
        return sb.toString();
    }

    public final void f(b bVar) {
        if (this.a == null) {
            return;
        }
        bVar.c(this);
        this.a.remove(bVar);
    }

    public void g() {
    }
}
