package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.widget.k0;
import androidx.appcompat.widget.l0;
import androidx.core.view.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = R$layout.abc_cascading_menu_item_layout;
    boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f971b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f972e;
    private final boolean f;
    final Handler g;
    private View o;
    View p;
    private boolean r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f973t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f974u;
    private boolean w;
    private m.a x;
    ViewTreeObserver y;
    private PopupWindow.OnDismissListener z;
    private final List<g> h = new ArrayList();
    final List<C0018d> i = new ArrayList();
    final ViewTreeObserver.OnGlobalLayoutListener j = new a();
    private final View.OnAttachStateChangeListener k = new b();
    private final k0 l = new c();
    private int m = 0;
    private int n = 0;
    private boolean v = false;
    private int q = D();

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.a() || d.this.i.size() <= 0 || d.this.i.get(0).a.x()) {
                return;
            }
            View view = d.this.p;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator<C0018d> it = d.this.i.iterator();
            while (it.hasNext()) {
                it.next().a.h();
            }
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.y = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.y.removeGlobalOnLayoutListener(dVar.j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class c implements k0 {

        /* JADX INFO: compiled from: CascadingMenuPopup.java */
        class a implements Runnable {
            final /* synthetic */ C0018d a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f975b;
            final /* synthetic */ g c;

            a(C0018d c0018d, MenuItem menuItem, g gVar) {
                this.a = c0018d;
                this.f975b = menuItem;
                this.c = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0018d c0018d = this.a;
                if (c0018d != null) {
                    d.this.A = true;
                    c0018d.f976b.e(false);
                    d.this.A = false;
                }
                if (this.f975b.isEnabled() && this.f975b.hasSubMenu()) {
                    this.c.L(this.f975b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.k0
        public void d(g gVar, MenuItem menuItem) {
            d.this.g.removeCallbacksAndMessages(null);
            int size = d.this.i.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (gVar == d.this.i.get(i).f976b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            d.this.g.postAtTime(new a(i2 < d.this.i.size() ? d.this.i.get(i2) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.k0
        public void g(g gVar, MenuItem menuItem) {
            d.this.g.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    private static class C0018d {
        public final l0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f976b;
        public final int c;

        public C0018d(l0 l0Var, g gVar, int i) {
            this.a = l0Var;
            this.f976b = gVar;
            this.c = i;
        }

        public ListView a() {
            return this.a.j();
        }
    }

    public d(Context context, View view, int i, int i2, boolean z) {
        this.f971b = context;
        this.o = view;
        this.d = i;
        this.f972e = i2;
        this.f = z;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.g = new Handler();
    }

    private int A(g gVar) {
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            if (gVar == this.i.get(i).f976b) {
                return i;
            }
        }
        return -1;
    }

    private MenuItem B(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = gVar.getItem(i);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View C(C0018d c0018d, g gVar) {
        f fVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemB = B(c0018d.f976b, gVar);
        if (menuItemB == null) {
            return null;
        }
        ListView listViewA = c0018d.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            headersCount = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemB == fVar.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int D() {
        return w.A(this.o) == 1 ? 0 : 1;
    }

    private int E(int i) {
        List<C0018d> list = this.i;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.p.getWindowVisibleDisplayFrame(rect);
        if (this.q == 1) {
            return (iArr[0] + listViewA.getWidth()) + i > rect.right ? 0 : 1;
        }
        return iArr[0] - i < 0 ? 1 : 0;
    }

    private void F(g gVar) {
        C0018d c0018d;
        View viewC;
        int i;
        int i2;
        int i3;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f971b);
        f fVar = new f(gVar, layoutInflaterFrom, this.f, B);
        if (!a() && this.v) {
            fVar.d(true);
        } else if (a()) {
            fVar.d(k.x(gVar));
        }
        int iO = k.o(fVar, null, this.f971b, this.c);
        l0 l0VarZ = z();
        l0VarZ.p(fVar);
        l0VarZ.B(iO);
        l0VarZ.C(this.n);
        if (this.i.size() > 0) {
            List<C0018d> list = this.i;
            c0018d = list.get(list.size() - 1);
            viewC = C(c0018d, gVar);
        } else {
            c0018d = null;
            viewC = null;
        }
        if (viewC != null) {
            l0VarZ.Q(false);
            l0VarZ.N(null);
            int iE = E(iO);
            boolean z = iE == 1;
            this.q = iE;
            if (Build.VERSION.SDK_INT >= 26) {
                l0VarZ.z(viewC);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewC.getLocationOnScreen(iArr2);
                if ((this.n & 7) == 5) {
                    iArr[0] = iArr[0] + this.o.getWidth();
                    iArr2[0] = iArr2[0] + viewC.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.n & 5) == 5) {
                if (z) {
                    i3 = i + iO;
                } else {
                    iO = viewC.getWidth();
                    i3 = i - iO;
                }
            } else if (z) {
                iO = viewC.getWidth();
                i3 = i + iO;
            } else {
                i3 = i - iO;
            }
            l0VarZ.e(i3);
            l0VarZ.I(true);
            l0VarZ.l(i2);
        } else {
            if (this.r) {
                l0VarZ.e(this.f973t);
            }
            if (this.s) {
                l0VarZ.l(this.f974u);
            }
            l0VarZ.D(n());
        }
        this.i.add(new C0018d(l0VarZ, gVar, this.q));
        l0VarZ.h();
        ListView listViewJ = l0VarZ.j();
        listViewJ.setOnKeyListener(this);
        if (c0018d == null && this.w && gVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.x());
            listViewJ.addHeaderView(frameLayout, null, false);
            l0VarZ.h();
        }
    }

    private l0 z() {
        l0 l0Var = new l0(this.f971b, null, this.d, this.f972e);
        l0Var.P(this.l);
        l0Var.H(this);
        l0Var.G(this);
        l0Var.z(this.o);
        l0Var.C(this.n);
        l0Var.F(true);
        l0Var.E(2);
        return l0Var;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.i.size() > 0 && this.i.get(0).a.a();
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z) {
        int iA = A(gVar);
        if (iA < 0) {
            return;
        }
        int i = iA + 1;
        if (i < this.i.size()) {
            this.i.get(i).f976b.e(false);
        }
        C0018d c0018dRemove = this.i.remove(iA);
        c0018dRemove.f976b.O(this);
        if (this.A) {
            c0018dRemove.a.O(null);
            c0018dRemove.a.A(0);
        }
        c0018dRemove.a.dismiss();
        int size = this.i.size();
        if (size > 0) {
            this.q = this.i.get(size - 1).c;
        } else {
            this.q = D();
        }
        if (size != 0) {
            if (z) {
                this.i.get(0).f976b.e(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.x;
        if (aVar != null) {
            aVar.b(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.y.removeGlobalOnLayoutListener(this.j);
            }
            this.y = null;
        }
        this.p.removeOnAttachStateChangeListener(this.k);
        this.z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(boolean z) {
        Iterator<C0018d> it = this.i.iterator();
        while (it.hasNext()) {
            k.y(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.i.size();
        if (size > 0) {
            C0018d[] c0018dArr = (C0018d[]) this.i.toArray(new C0018d[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0018d c0018d = c0018dArr[i];
                if (c0018d.a.a()) {
                    c0018d.a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void g(m.a aVar) {
        this.x = aVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public void h() {
        if (a()) {
            return;
        }
        Iterator<g> it = this.h.iterator();
        while (it.hasNext()) {
            F(it.next());
        }
        this.h.clear();
        View view = this.o;
        this.p = view;
        if (view != null) {
            boolean z = this.y == null;
            ViewTreeObserver viewTreeObserver = this.p.getViewTreeObserver();
            this.y = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.j);
            }
            this.p.addOnAttachStateChangeListener(this.k);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView j() {
        if (this.i.isEmpty()) {
            return null;
        }
        List<C0018d> list = this.i;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(r rVar) {
        for (C0018d c0018d : this.i) {
            if (rVar == c0018d.f976b) {
                c0018d.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        l(rVar);
        m.a aVar = this.x;
        if (aVar != null) {
            aVar.c(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public void l(g gVar) {
        gVar.c(this, this.f971b);
        if (a()) {
            F(gVar);
        } else {
            this.h.add(gVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean m() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0018d c0018d;
        int size = this.i.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0018d = null;
                break;
            }
            c0018d = this.i.get(i);
            if (!c0018d.a.a()) {
                break;
            } else {
                i++;
            }
        }
        if (c0018d != null) {
            c0018d.f976b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public void p(View view) {
        if (this.o != view) {
            this.o = view;
            this.n = androidx.core.view.e.b(this.m, w.A(view));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(boolean z) {
        this.v = z;
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(int i) {
        if (this.m != i) {
            this.m = i;
            this.n = androidx.core.view.e.b(i, w.A(this.o));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(int i) {
        this.r = true;
        this.f973t = i;
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(boolean z) {
        this.w = z;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i) {
        this.s = true;
        this.f974u = i;
    }
}
