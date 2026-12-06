package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.R$styleable;
import androidx.recyclerview.widget.RecyclerView;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ListPopupWindow.java */
/* JADX INFO: loaded from: classes.dex */
public class j0 implements androidx.appcompat.view.menu.p {
    private static Method U;
    private static Method V;
    private static Method W;
    final Handler A;
    private final Rect B;
    private Rect C;
    private boolean S;
    PopupWindow T;
    private Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListAdapter f1065b;
    f0 c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1066e;
    private int f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private boolean m;
    private boolean n;
    int o;
    private View p;
    private int q;
    private DataSetObserver r;
    private View s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f1067t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AdapterView.OnItemClickListener f1068u;
    private AdapterView.OnItemSelectedListener v;
    final f w;
    private final e x;
    private final d y;
    private final b z;

    /* JADX INFO: compiled from: ListPopupWindow.java */
    class a implements AdapterView.OnItemSelectedListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            f0 f0Var;
            if (i == -1 || (f0Var = j0.this.c) == null) {
                return;
            }
            f0Var.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j0.this.r();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class c extends DataSetObserver {
        c() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (j0.this.a()) {
                j0.this.h();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            j0.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class d implements AbsListView.OnScrollListener {
        d() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || j0.this.w() || j0.this.T.getContentView() == null) {
                return;
            }
            j0 j0Var = j0.this;
            j0Var.A.removeCallbacks(j0Var.w);
            j0.this.w.run();
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class e implements View.OnTouchListener {
        e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = j0.this.T) != null && popupWindow.isShowing() && x >= 0 && x < j0.this.T.getWidth() && y >= 0 && y < j0.this.T.getHeight()) {
                j0 j0Var = j0.this;
                j0Var.A.postDelayed(j0Var.w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            j0 j0Var2 = j0.this;
            j0Var2.A.removeCallbacks(j0Var2.w);
            return false;
        }
    }

    /* JADX INFO: compiled from: ListPopupWindow.java */
    private class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0 f0Var = j0.this.c;
            if (f0Var == null || !androidx.core.view.w.T(f0Var) || j0.this.c.getCount() <= j0.this.c.getChildCount()) {
                return;
            }
            int childCount = j0.this.c.getChildCount();
            j0 j0Var = j0.this;
            if (childCount <= j0Var.o) {
                j0Var.T.setInputMethodMode(2);
                j0.this.h();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                U = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                W = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                V = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public j0(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    private void J(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            this.T.setIsClippedToScreen(z);
            return;
        }
        Method method = U;
        if (method != null) {
            try {
                method.invoke(this.T, Boolean.valueOf(z));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int q() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        View view;
        int i2;
        if (this.c == null) {
            Context context = this.a;
            f0 f0VarS = s(context, !this.S);
            this.c = f0VarS;
            Drawable drawable = this.f1067t;
            if (drawable != null) {
                f0VarS.setSelector(drawable);
            }
            this.c.setAdapter(this.f1065b);
            this.c.setOnItemClickListener(this.f1068u);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new a());
            this.c.setOnScrollListener(this.y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.v;
            if (onItemSelectedListener != null) {
                this.c.setOnItemSelectedListener(onItemSelectedListener);
            }
            f0 f0Var = this.c;
            View view2 = this.p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i3 = this.q;
                if (i3 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(f0Var, layoutParams);
                } else if (i3 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.q);
                } else {
                    linearLayout.addView(f0Var, layoutParams);
                    linearLayout.addView(view2);
                }
                int i4 = this.f1066e;
                if (i4 >= 0) {
                    i2 = RecyclerView.UNDEFINED_DURATION;
                } else {
                    i4 = 0;
                    i2 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i4, i2), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = f0Var;
            }
            this.T.setContentView(view);
        } else {
            View view3 = this.p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.T.getBackground();
        if (background != null) {
            background.getPadding(this.B);
            Rect rect = this.B;
            int i5 = rect.top;
            i = rect.bottom + i5;
            if (!this.i) {
                this.g = -i5;
            }
        } else {
            this.B.setEmpty();
            i = 0;
        }
        int iU = u(t(), this.g, this.T.getInputMethodMode() == 2);
        if (this.m || this.d == -1) {
            return iU + i;
        }
        int i6 = this.f1066e;
        if (i6 == -2) {
            int i7 = this.a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.B;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7 - (rect2.left + rect2.right), RecyclerView.UNDEFINED_DURATION);
        } else if (i6 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
        } else {
            int i8 = this.a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.B;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.c.d(iMakeMeasureSpec, 0, -1, iU - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i + this.c.getPaddingTop() + this.c.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int u(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT > 23) {
            return this.T.getMaxAvailableHeight(view, i, z);
        }
        Method method = V;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.T, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.T.getMaxAvailableHeight(view, i);
    }

    private void y() {
        View view = this.p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.p);
            }
        }
    }

    public void A(int i) {
        this.T.setAnimationStyle(i);
    }

    public void B(int i) {
        Drawable background = this.T.getBackground();
        if (background == null) {
            M(i);
            return;
        }
        background.getPadding(this.B);
        Rect rect = this.B;
        this.f1066e = rect.left + rect.right + i;
    }

    public void C(int i) {
        this.l = i;
    }

    public void D(Rect rect) {
        this.C = rect != null ? new Rect(rect) : null;
    }

    public void E(int i) {
        this.T.setInputMethodMode(i);
    }

    public void F(boolean z) {
        this.S = z;
        this.T.setFocusable(z);
    }

    public void G(PopupWindow.OnDismissListener onDismissListener) {
        this.T.setOnDismissListener(onDismissListener);
    }

    public void H(AdapterView.OnItemClickListener onItemClickListener) {
        this.f1068u = onItemClickListener;
    }

    public void I(boolean z) {
        this.k = true;
        this.j = z;
    }

    public void K(int i) {
        this.q = i;
    }

    public void L(int i) {
        f0 f0Var = this.c;
        if (!a() || f0Var == null) {
            return;
        }
        f0Var.setListSelectionHidden(false);
        f0Var.setSelection(i);
        if (f0Var.getChoiceMode() != 0) {
            f0Var.setItemChecked(i, true);
        }
    }

    public void M(int i) {
        this.f1066e = i;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.T.isShowing();
    }

    public void b(Drawable drawable) {
        this.T.setBackgroundDrawable(drawable);
    }

    public int c() {
        return this.f;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.T.dismiss();
        y();
        this.T.setContentView(null);
        this.c = null;
        this.A.removeCallbacks(this.w);
    }

    public void e(int i) {
        this.f = i;
    }

    @Override // androidx.appcompat.view.menu.p
    public void h() {
        int iQ = q();
        boolean zW = w();
        androidx.core.widget.h.b(this.T, this.h);
        if (this.T.isShowing()) {
            if (androidx.core.view.w.T(t())) {
                int width = this.f1066e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = t().getWidth();
                }
                int i = this.d;
                if (i == -1) {
                    if (!zW) {
                        iQ = -1;
                    }
                    if (zW) {
                        this.T.setWidth(this.f1066e == -1 ? -1 : 0);
                        this.T.setHeight(0);
                    } else {
                        this.T.setWidth(this.f1066e == -1 ? -1 : 0);
                        this.T.setHeight(-1);
                    }
                } else if (i != -2) {
                    iQ = i;
                }
                this.T.setOutsideTouchable((this.n || this.m) ? false : true);
                this.T.update(t(), this.f, this.g, width < 0 ? -1 : width, iQ < 0 ? -1 : iQ);
                return;
            }
            return;
        }
        int width2 = this.f1066e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = t().getWidth();
        }
        int i2 = this.d;
        if (i2 == -1) {
            iQ = -1;
        } else if (i2 != -2) {
            iQ = i2;
        }
        this.T.setWidth(width2);
        this.T.setHeight(iQ);
        J(true);
        this.T.setOutsideTouchable((this.n || this.m) ? false : true);
        this.T.setTouchInterceptor(this.x);
        if (this.k) {
            androidx.core.widget.h.a(this.T, this.j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = W;
            if (method != null) {
                try {
                    method.invoke(this.T, this.C);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            this.T.setEpicenterBounds(this.C);
        }
        androidx.core.widget.h.c(this.T, t(), this.f, this.g, this.l);
        this.c.setSelection(-1);
        if (!this.S || this.c.isInTouchMode()) {
            r();
        }
        if (this.S) {
            return;
        }
        this.A.post(this.z);
    }

    public Drawable i() {
        return this.T.getBackground();
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView j() {
        return this.c;
    }

    public void l(int i) {
        this.g = i;
        this.i = true;
    }

    public int o() {
        if (this.i) {
            return this.g;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.r;
        if (dataSetObserver == null) {
            this.r = new c();
        } else {
            ListAdapter listAdapter2 = this.f1065b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1065b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.r);
        }
        f0 f0Var = this.c;
        if (f0Var != null) {
            f0Var.setAdapter(this.f1065b);
        }
    }

    public void r() {
        f0 f0Var = this.c;
        if (f0Var != null) {
            f0Var.setListSelectionHidden(true);
            f0Var.requestLayout();
        }
    }

    f0 s(Context context, boolean z) {
        return new f0(context, z);
    }

    public View t() {
        return this.s;
    }

    public int v() {
        return this.f1066e;
    }

    public boolean w() {
        return this.T.getInputMethodMode() == 2;
    }

    public boolean x() {
        return this.S;
    }

    public void z(View view) {
        this.s = view;
    }

    public j0(Context context, AttributeSet attributeSet, int i, int i2) {
        this.d = -2;
        this.f1066e = -2;
        this.h = RNCWebViewManager.COMMAND_CLEAR_HISTORY;
        this.l = 0;
        this.m = false;
        this.n = false;
        this.o = Integer.MAX_VALUE;
        this.q = 0;
        this.w = new f();
        this.x = new e();
        this.y = new d();
        this.z = new b();
        this.B = new Rect();
        this.a = context;
        this.A = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPopupWindow, i, i2);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        p pVar = new p(context, attributeSet, i, i2);
        this.T = pVar;
        pVar.setInputMethodMode(1);
    }
}
