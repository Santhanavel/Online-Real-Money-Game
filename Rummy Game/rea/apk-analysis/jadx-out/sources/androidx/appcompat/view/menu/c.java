package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: BaseMenuWrapper.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c {
    final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u.b.g<androidx.core.b.a.b, MenuItem> f970b;
    private u.b.g<androidx.core.b.a.c, SubMenu> c;

    c(Context context) {
        this.a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof androidx.core.b.a.b)) {
            return menuItem;
        }
        androidx.core.b.a.b bVar = (androidx.core.b.a.b) menuItem;
        if (this.f970b == null) {
            this.f970b = new u.b.g<>();
        }
        MenuItem menuItem2 = this.f970b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.a, bVar);
        this.f970b.put(bVar, jVar);
        return jVar;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof androidx.core.b.a.c)) {
            return subMenu;
        }
        androidx.core.b.a.c cVar = (androidx.core.b.a.c) subMenu;
        if (this.c == null) {
            this.c = new u.b.g<>();
        }
        SubMenu subMenu2 = this.c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.a, cVar);
        this.c.put(cVar, sVar);
        return sVar;
    }

    final void e() {
        u.b.g<androidx.core.b.a.b, MenuItem> gVar = this.f970b;
        if (gVar != null) {
            gVar.clear();
        }
        u.b.g<androidx.core.b.a.c, SubMenu> gVar2 = this.c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    final void f(int i) {
        if (this.f970b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.f970b.size()) {
            if (this.f970b.i(i2).getGroupId() == i) {
                this.f970b.k(i2);
                i2--;
            }
            i2++;
        }
    }

    final void g(int i) {
        if (this.f970b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f970b.size(); i2++) {
            if (this.f970b.i(i2).getItemId() == i) {
                this.f970b.k(i2);
                return;
            }
        }
    }
}
