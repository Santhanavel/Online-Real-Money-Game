package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.PopupMenu;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.facebook.systrace.Systrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: NativeViewHierarchyManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {
    private static final String l = "l";
    private final SparseArray<View> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<ViewManager> f3150b;
    private final SparseBooleanArray c;
    private final w0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.facebook.react.z.a f3151e;
    private final RootViewManager f;
    private final com.facebook.react.uimanager.layoutanimation.c g;
    private final RectF h;
    private boolean i;
    private PopupMenu j;
    private HashMap<Integer, Set<Integer>> k;

    /* JADX INFO: compiled from: NativeViewHierarchyManager.java */
    class a implements com.facebook.react.uimanager.layoutanimation.d {
        final /* synthetic */ ViewGroupManager a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f3152b;
        final /* synthetic */ View c;
        final /* synthetic */ Set d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f3153e;

        a(ViewGroupManager viewGroupManager, ViewGroup viewGroup, View view, Set set, int i) {
            this.a = viewGroupManager;
            this.f3152b = viewGroup;
            this.c = view;
            this.d = set;
            this.f3153e = i;
        }

        @Override // com.facebook.react.uimanager.layoutanimation.d
        public void a() {
            UiThreadUtil.assertOnUiThread();
            this.a.removeView(this.f3152b, this.c);
            l.this.n(this.c);
            this.d.remove(Integer.valueOf(this.c.getId()));
            if (this.d.isEmpty()) {
                l.this.k.remove(Integer.valueOf(this.f3153e));
            }
        }
    }

    /* JADX INFO: compiled from: NativeViewHierarchyManager.java */
    private static class b implements PopupMenu.OnMenuItemClickListener, PopupMenu.OnDismissListener {
        final Callback a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f3154b;

        /* synthetic */ b(Callback callback, a aVar) {
            this(callback);
        }

        @Override // android.widget.PopupMenu.OnDismissListener
        public void onDismiss(PopupMenu popupMenu) {
            if (this.f3154b) {
                return;
            }
            this.a.invoke("dismissed");
            this.f3154b = true;
        }

        @Override // android.widget.PopupMenu.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (this.f3154b) {
                return false;
            }
            this.a.invoke("itemSelected", Integer.valueOf(menuItem.getOrder()));
            this.f3154b = true;
            return true;
        }

        private b(Callback callback) {
            this.f3154b = false;
            this.a = callback;
        }
    }

    public l(w0 w0Var) {
        this(w0Var, new RootViewManager());
    }

    private void D(View view, int i, int i2, int i3, int i4) {
        if (this.i && this.g.h(view)) {
            this.g.b(view, i, i2, i3, i4);
        } else {
            view.layout(i, i2, i3 + i, i4 + i2);
        }
    }

    private boolean d(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private void g(View view, int[] iArr) {
        this.h.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        s(view, this.h);
        iArr[0] = Math.round(this.h.left);
        iArr[1] = Math.round(this.h.top);
        RectF rectF = this.h;
        iArr[2] = Math.round(rectF.right - rectF.left);
        RectF rectF2 = this.h;
        iArr[3] = Math.round(rectF2.bottom - rectF2.top);
    }

    private static String i(ViewGroup viewGroup, ViewGroupManager viewGroupManager, int[] iArr, s0[] s0VarArr, int[] iArr2) {
        StringBuilder sb = new StringBuilder();
        if (viewGroup != null) {
            sb.append("View tag:" + viewGroup.getId() + " View Type:" + viewGroup.getClass().toString() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  children(");
            sb2.append(viewGroupManager.getChildCount(viewGroup));
            sb2.append("): [\n");
            sb.append(sb2.toString());
            for (int i = 0; viewGroupManager.getChildAt(viewGroup, i) != null; i += 16) {
                int i2 = 0;
                while (true) {
                    int i3 = i + i2;
                    if (viewGroupManager.getChildAt(viewGroup, i3) == null || i2 >= 16) {
                        break;
                    }
                    sb.append(viewGroupManager.getChildAt(viewGroup, i3).getId() + Constants.ACCEPT_TIME_SEPARATOR_SP);
                    i2++;
                }
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb.append(" ],\n");
        }
        if (iArr != null) {
            sb.append("  indicesToRemove(" + iArr.length + "): [\n");
            for (int i4 = 0; i4 < iArr.length; i4 += 16) {
                int i5 = 0;
                while (true) {
                    int i6 = i4 + i5;
                    if (i6 >= iArr.length || i5 >= 16) {
                        break;
                    }
                    sb.append(iArr[i6] + Constants.ACCEPT_TIME_SEPARATOR_SP);
                    i5++;
                }
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb.append(" ],\n");
        }
        if (s0VarArr != null) {
            sb.append("  viewsToAdd(" + s0VarArr.length + "): [\n");
            for (int i7 = 0; i7 < s0VarArr.length; i7 += 16) {
                int i8 = 0;
                while (true) {
                    int i9 = i7 + i8;
                    if (i9 >= s0VarArr.length || i8 >= 16) {
                        break;
                    }
                    sb.append("[" + s0VarArr[i9].f3200b + Constants.ACCEPT_TIME_SEPARATOR_SP + s0VarArr[i9].a + "],");
                    i8++;
                }
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb.append(" ],\n");
        }
        if (iArr2 != null) {
            sb.append("  tagsToDelete(" + iArr2.length + "): [\n");
            for (int i10 = 0; i10 < iArr2.length; i10 += 16) {
                int i11 = 0;
                while (true) {
                    int i12 = i10 + i11;
                    if (i12 >= iArr2.length || i11 >= 16) {
                        break;
                    }
                    sb.append(iArr2[i12] + Constants.ACCEPT_TIME_SEPARATOR_SP);
                    i11++;
                }
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb.append(" ]\n");
        }
        return sb.toString();
    }

    private Set<Integer> p(int i) {
        if (this.k == null) {
            this.k = new HashMap<>();
        }
        if (!this.k.containsKey(Integer.valueOf(i))) {
            this.k.put(Integer.valueOf(i), new HashSet());
        }
        return this.k.get(Integer.valueOf(i));
    }

    private g0 q(int i) {
        View view = this.a.get(i);
        if (view != null) {
            return (g0) view.getContext();
        }
        throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i);
    }

    private void s(View view, RectF rectF) {
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            matrix.mapRect(rectF);
        }
        rectF.offset(view.getLeft(), view.getTop());
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            rectF.offset(-view2.getScrollX(), -view2.getScrollY());
            Matrix matrix2 = view2.getMatrix();
            if (!matrix2.isIdentity()) {
                matrix2.mapRect(rectF);
            }
            rectF.offset(view2.getLeft(), view2.getTop());
            parent = view2.getParent();
        }
    }

    public void A(boolean z) {
        this.i = z;
    }

    public synchronized void B(int i, ReadableArray readableArray, Callback callback, Callback callback2) {
        UiThreadUtil.assertOnUiThread();
        View view = this.a.get(i);
        if (view == null) {
            callback2.invoke("Can't display popup. Could not find view with tag " + i);
            return;
        }
        PopupMenu popupMenu = new PopupMenu(q(i), view);
        this.j = popupMenu;
        Menu menu = popupMenu.getMenu();
        for (int i2 = 0; i2 < readableArray.size(); i2++) {
            menu.add(0, 0, i2, readableArray.getString(i2));
        }
        b bVar = new b(callback, null);
        this.j.setOnMenuItemClickListener(bVar);
        this.j.setOnDismissListener(bVar);
        this.j.show();
    }

    public synchronized void C(int i, int i2, int i3, int i4, int i5, int i6) {
        UiThreadUtil.assertOnUiThread();
        com.facebook.systrace.a.b bVarA = com.facebook.systrace.a.a(0L, "NativeViewHierarchyManager_updateLayout");
        bVarA.a("parentTag", i);
        bVarA.a("tag", i2);
        bVarA.c();
        try {
            View viewW = w(i2);
            viewW.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
            ViewParent parent = viewW.getParent();
            if (parent instanceof b0) {
                parent.requestLayout();
            }
            if (this.c.get(i)) {
                D(viewW, i3, i4, i5, i6);
            } else {
                NativeModule nativeModule = (ViewManager) this.f3150b.get(i);
                if (!(nativeModule instanceof g)) {
                    throw new IllegalViewOperationException("Trying to use view with tag " + i + " as a parent, but its Manager doesn't implement IViewManagerWithChildren");
                }
                g gVar = (g) nativeModule;
                if (gVar != null && !gVar.needsCustomLayoutForChildren()) {
                    D(viewW, i3, i4, i5, i6);
                }
            }
            Systrace.g(0L);
        } catch (Throwable th) {
            Systrace.g(0L);
            throw th;
        }
    }

    public synchronized void E(int i, y yVar) {
        UiThreadUtil.assertOnUiThread();
        try {
            ViewManager viewManagerX = x(i);
            View viewW = w(i);
            if (yVar != null) {
                viewManagerX.updateProperties(viewW, yVar);
            }
        } catch (IllegalViewOperationException e2) {
            p1.b.d.d.a.j(l, "Unable to update properties for view tag " + i, e2);
        }
    }

    public synchronized void F(int i, Object obj) {
        UiThreadUtil.assertOnUiThread();
        x(i).updateExtraData(w(i), obj);
    }

    public synchronized void b(int i, View view) {
        c(i, view);
    }

    protected final synchronized void c(int i, View view) {
        if (view.getId() != -1) {
            p1.b.d.d.a.i(l, "Trying to add a root view with an explicit id (" + view.getId() + ") already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView.");
        }
        this.a.put(i, view);
        this.f3150b.put(i, this.f);
        this.c.put(i, true);
        view.setId(i);
    }

    public void e() {
        this.f3151e.b();
    }

    void f() {
        this.g.f();
    }

    void h(ReadableMap readableMap, Callback callback) {
        this.g.e(readableMap, callback);
    }

    public synchronized void j(g0 g0Var, int i, String str, y yVar) {
        UiThreadUtil.assertOnUiThread();
        com.facebook.systrace.a.b bVarA = com.facebook.systrace.a.a(0L, "NativeViewHierarchyManager_createView");
        bVarA.a("tag", i);
        bVarA.b("className", str);
        bVarA.c();
        try {
            ViewManager viewManagerA = this.d.a(str);
            this.a.put(i, viewManagerA.createView(i, g0Var, yVar, null, this.f3151e));
            this.f3150b.put(i, viewManagerA);
            Systrace.g(0L);
        } catch (Throwable th) {
            Systrace.g(0L);
            throw th;
        }
    }

    public void k() {
        PopupMenu popupMenu = this.j;
        if (popupMenu != null) {
            popupMenu.dismiss();
        }
    }

    @Deprecated
    public synchronized void l(int i, int i2, ReadableArray readableArray) {
        UiThreadUtil.assertOnUiThread();
        View view = this.a.get(i);
        if (view == null) {
            throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i + "] and command " + i2);
        }
        x(i).receiveCommand(view, i2, readableArray);
    }

    public synchronized void m(int i, String str, ReadableArray readableArray) {
        u0 delegate;
        UiThreadUtil.assertOnUiThread();
        View view = this.a.get(i);
        if (view == null) {
            throw new RetryableMountingLayerException("Trying to send command to a non-existing view with tag [" + i + "] and command " + str);
        }
        ViewManager viewManagerX = x(i);
        if (!com.facebook.react.v.a.d || (delegate = viewManagerX.getDelegate()) == null) {
            viewManagerX.receiveCommand(view, str, readableArray);
        } else {
            delegate.a(view, str, readableArray);
        }
    }

    protected synchronized void n(View view) {
        UiThreadUtil.assertOnUiThread();
        if (view == null) {
            return;
        }
        if (this.f3150b.get(view.getId()) == null) {
            return;
        }
        if (!this.c.get(view.getId())) {
            x(view.getId()).onDropViewInstance(view);
        }
        ViewManager viewManager = this.f3150b.get(view.getId());
        if ((view instanceof ViewGroup) && (viewManager instanceof ViewGroupManager)) {
            ViewGroup viewGroup = (ViewGroup) view;
            ViewGroupManager viewGroupManager = (ViewGroupManager) viewManager;
            for (int childCount = viewGroupManager.getChildCount(viewGroup) - 1; childCount >= 0; childCount--) {
                View childAt = viewGroupManager.getChildAt(viewGroup, childCount);
                if (childAt == null) {
                    p1.b.d.d.a.i(l, "Unable to drop null child view");
                } else if (this.a.get(childAt.getId()) != null) {
                    n(childAt);
                }
            }
            viewGroupManager.removeAllViews(viewGroup);
        }
        this.a.remove(view.getId());
        this.f3150b.remove(view.getId());
    }

    public synchronized int o(int i, float f, float f3) {
        View view;
        UiThreadUtil.assertOnUiThread();
        view = this.a.get(i);
        if (view == null) {
            throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i);
        }
        return h0.c(f, f3, (ViewGroup) view);
    }

    public synchronized void r(int i, int[] iArr, s0[] s0VarArr, int[] iArr2) {
        int[] iArr3 = iArr;
        synchronized (this) {
            UiThreadUtil.assertOnUiThread();
            Set<Integer> setP = p(i);
            ViewGroup viewGroup = (ViewGroup) this.a.get(i);
            ViewGroupManager viewGroupManager = (ViewGroupManager) x(i);
            if (viewGroup == null) {
                throw new IllegalViewOperationException("Trying to manageChildren view with tag " + i + " which doesn't exist\n detail: " + i(viewGroup, viewGroupManager, iArr3, s0VarArr, iArr2));
            }
            int childCount = viewGroupManager.getChildCount(viewGroup);
            if (iArr3 != null) {
                int length = iArr3.length - 1;
                while (length >= 0) {
                    int i2 = iArr3[length];
                    if (i2 < 0) {
                        throw new IllegalViewOperationException("Trying to remove a negative view index:" + i2 + " view tag: " + i + "\n detail: " + i(viewGroup, viewGroupManager, iArr3, s0VarArr, iArr2));
                    }
                    if (viewGroupManager.getChildAt(viewGroup, i2) == null) {
                        if (this.c.get(i) && viewGroupManager.getChildCount(viewGroup) == 0) {
                            return;
                        }
                        throw new IllegalViewOperationException("Trying to remove a view index above child count " + i2 + " view tag: " + i + "\n detail: " + i(viewGroup, viewGroupManager, iArr3, s0VarArr, iArr2));
                    }
                    if (i2 >= childCount) {
                        throw new IllegalViewOperationException("Trying to remove an out of order view index:" + i2 + " view tag: " + i + "\n detail: " + i(viewGroup, viewGroupManager, iArr3, s0VarArr, iArr2));
                    }
                    View childAt = viewGroupManager.getChildAt(viewGroup, i2);
                    if (!this.i || !this.g.h(childAt) || !d(iArr2, childAt.getId())) {
                        viewGroupManager.removeViewAt(viewGroup, i2);
                    }
                    length--;
                    childCount = i2;
                }
            }
            if (iArr2 != null) {
                int i3 = 0;
                while (i3 < iArr2.length) {
                    int i4 = iArr2[i3];
                    View view = this.a.get(i4);
                    if (view == null) {
                        throw new IllegalViewOperationException("Trying to destroy unknown view tag: " + i4 + "\n detail: " + i(viewGroup, viewGroupManager, iArr, s0VarArr, iArr2));
                    }
                    if (this.i && this.g.h(view)) {
                        setP.add(Integer.valueOf(i4));
                        this.g.c(view, new a(viewGroupManager, viewGroup, view, setP, i));
                    } else {
                        n(view);
                    }
                    i3++;
                    iArr3 = iArr;
                }
            }
            int[] iArr4 = iArr3;
            if (s0VarArr != null) {
                for (s0 s0Var : s0VarArr) {
                    View view2 = this.a.get(s0Var.a);
                    if (view2 == null) {
                        throw new IllegalViewOperationException("Trying to add unknown view tag: " + s0Var.a + "\n detail: " + i(viewGroup, viewGroupManager, iArr4, s0VarArr, iArr2));
                    }
                    int i5 = s0Var.f3200b;
                    if (!setP.isEmpty()) {
                        i5 = 0;
                        int i6 = 0;
                        while (i5 < viewGroup.getChildCount() && i6 != s0Var.f3200b) {
                            if (!setP.contains(Integer.valueOf(viewGroup.getChildAt(i5).getId()))) {
                                i6++;
                            }
                            i5++;
                        }
                    }
                    viewGroupManager.addView(viewGroup, view2, i5);
                }
            }
            if (setP.isEmpty()) {
                this.k.remove(Integer.valueOf(i));
            }
        }
    }

    public synchronized void t(int i, int[] iArr) {
        UiThreadUtil.assertOnUiThread();
        View view = this.a.get(i);
        if (view == null) {
            throw new NoSuchNativeViewException("No native view for " + i + " currently exists");
        }
        View view2 = (View) c0.a(view);
        if (view2 == null) {
            throw new NoSuchNativeViewException("Native view " + i + " is no longer on screen");
        }
        g(view2, iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        g(view, iArr);
        iArr[0] = iArr[0] - i2;
        iArr[1] = iArr[1] - i3;
    }

    public synchronized void u(int i, int[] iArr) {
        UiThreadUtil.assertOnUiThread();
        View view = this.a.get(i);
        if (view == null) {
            throw new NoSuchNativeViewException("No native view for " + i + " currently exists");
        }
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        iArr[2] = view.getWidth();
        iArr[3] = view.getHeight();
    }

    public synchronized void v(int i) {
        UiThreadUtil.assertOnUiThread();
        if (!this.c.get(i)) {
            SoftAssertions.assertUnreachable("View with tag " + i + " is not registered as a root view");
        }
        n(this.a.get(i));
        this.c.delete(i);
    }

    public final synchronized View w(int i) {
        View view;
        view = this.a.get(i);
        if (view == null) {
            throw new IllegalViewOperationException("Trying to resolve view with tag " + i + " which doesn't exist");
        }
        return view;
    }

    public final synchronized ViewManager x(int i) {
        ViewManager viewManager;
        viewManager = this.f3150b.get(i);
        if (viewManager == null) {
            throw new IllegalViewOperationException("ViewManager for tag " + i + " could not be found.\n");
        }
        return viewManager;
    }

    public void y(int i, int i2) {
        View view = this.a.get(i);
        if (view != null) {
            view.sendAccessibilityEvent(i2);
            return;
        }
        throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void z(int i, int i2, boolean z) {
        try {
            if (!z) {
                this.f3151e.d(i2, null);
                return;
            }
            View view = this.a.get(i);
            if (i2 != i && (view instanceof ViewParent)) {
                this.f3151e.d(i2, (ViewParent) view);
                return;
            }
            if (this.c.get(i)) {
                SoftAssertions.assertUnreachable("Cannot block native responder on " + i + " that is a root view");
            }
            this.f3151e.d(i2, view.getParent());
        } catch (Throwable th) {
            throw th;
        }
    }

    public l(w0 w0Var, RootViewManager rootViewManager) {
        this.f3151e = new com.facebook.react.z.a();
        this.g = new com.facebook.react.uimanager.layoutanimation.c();
        this.h = new RectF();
        this.d = w0Var;
        this.a = new SparseArray<>();
        this.f3150b = new SparseArray<>();
        this.c = new SparseBooleanArray();
        this.f = rootViewManager;
    }
}
