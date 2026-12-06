package androidx.appcompat.d;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;

/* JADX INFO: compiled from: SupportActionModeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {
    final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f949b;

    /* JADX INFO: compiled from: SupportActionModeWrapper.java */
    public static class a implements b.a {
        final ActionMode.Callback a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f950b;
        final ArrayList<f> c = new ArrayList<>();
        final u.b.g<Menu, Menu> d = new u.b.g<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f950b = context;
            this.a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f950b, (androidx.core.b.a.a) menu);
            this.d.put(menu, oVar);
            return oVar;
        }

        @Override // androidx.appcompat.d.b.a
        public void a(b bVar) {
            this.a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.d.b.a
        public boolean b(b bVar, Menu menu) {
            return this.a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.d.b.a
        public boolean c(b bVar, Menu menu) {
            return this.a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.d.b.a
        public boolean d(b bVar, MenuItem menuItem) {
            return this.a.onActionItemClicked(e(bVar), new j(this.f950b, (androidx.core.b.a.b) menuItem));
        }

        public ActionMode e(b bVar) {
            int size = this.c.size();
            for (int i = 0; i < size; i++) {
                f fVar = this.c.get(i);
                if (fVar != null && fVar.f949b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f950b, bVar);
            this.c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.a = context;
        this.f949b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f949b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f949b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.a, (androidx.core.b.a.a) this.f949b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f949b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f949b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f949b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f949b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f949b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f949b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f949b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f949b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f949b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f949b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f949b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f949b.s(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f949b.n(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f949b.q(i);
    }
}
