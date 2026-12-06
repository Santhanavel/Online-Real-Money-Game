package com.reactnativepagerview;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;
import com.facebook.react.uimanager.o;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.xiaomi.clientreport.data.Config;
import java.util.Arrays;
import java.util.Map;
import kotlin.u.d.a0;
import kotlin.u.d.l;

/* JADX INFO: compiled from: PagerViewViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PagerViewViewManager extends ViewGroupManager<e> {
    private static final int COMMAND_SET_PAGE = 1;
    private static final int COMMAND_SET_PAGE_WITHOUT_ANIMATION = 2;
    private static final int COMMAND_SET_SCROLL_ENABLED = 3;
    public static final a Companion = new a(null);
    private static final String REACT_CLASS = "RNCViewPager";
    private com.facebook.react.uimanager.events.d eventDispatcher;

    /* JADX INFO: compiled from: PagerViewViewManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: PagerViewViewManager.kt */
    public static final class b extends androidx.viewpager2.a.f.i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f5156b;

        b(e eVar) {
            this.f5156b = eVar;
        }

        @Override // androidx.viewpager2.a.f.i
        public void a(int i) {
            String str;
            super.a(i);
            if (i == 0) {
                str = "idle";
            } else if (i == 1) {
                str = "dragging";
            } else {
                if (i != 2) {
                    throw new IllegalStateException("Unsupported pageScrollState");
                }
                str = "settling";
            }
            com.facebook.react.uimanager.events.d dVar = PagerViewViewManager.this.eventDispatcher;
            if (dVar != null) {
                dVar.c(new com.reactnativepagerview.i.b(this.f5156b.getId(), str));
            } else {
                l.q("eventDispatcher");
                throw null;
            }
        }

        @Override // androidx.viewpager2.a.f.i
        public void b(int i, float f, int i2) {
            super.b(i, f, i2);
            com.facebook.react.uimanager.events.d dVar = PagerViewViewManager.this.eventDispatcher;
            if (dVar != null) {
                dVar.c(new com.reactnativepagerview.i.a(this.f5156b.getId(), i, f));
            } else {
                l.q("eventDispatcher");
                throw null;
            }
        }

        @Override // androidx.viewpager2.a.f.i
        public void c(int i) {
            super.c(i);
            com.facebook.react.uimanager.events.d dVar = PagerViewViewManager.this.eventDispatcher;
            if (dVar != null) {
                dVar.c(new com.reactnativepagerview.i.c(this.f5156b.getId(), i));
            } else {
                l.q("eventDispatcher");
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: createViewInstance$lambda-0, reason: not valid java name */
    public static final void m22createViewInstance$lambda0(androidx.viewpager2.a.f fVar, PagerViewViewManager pagerViewViewManager, e eVar) {
        l.e(fVar, "$vp");
        l.e(pagerViewViewManager, "this$0");
        l.e(eVar, "$host");
        fVar.g(pagerViewViewManager.new b(eVar));
        com.facebook.react.uimanager.events.d dVar = pagerViewViewManager.eventDispatcher;
        if (dVar != null) {
            dVar.c(new com.reactnativepagerview.i.c(eVar.getId(), fVar.getCurrentItem()));
        } else {
            l.q("eventDispatcher");
            throw null;
        }
    }

    private final androidx.viewpager2.a.f getViewPager(e eVar) throws ClassNotFoundException {
        if (!(eVar.getChildAt(0) instanceof androidx.viewpager2.a.f)) {
            throw new ClassNotFoundException("Could not retrieve ViewPager2 instance");
        }
        View childAt = eVar.getChildAt(0);
        if (childAt != null) {
            return (androidx.viewpager2.a.f) childAt;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
    }

    private final void refreshViewChildrenLayout(final View view) {
        view.post(new Runnable() { // from class: com.reactnativepagerview.b
            @Override // java.lang.Runnable
            public final void run() {
                PagerViewViewManager.m23refreshViewChildrenLayout$lambda3(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: refreshViewChildrenLayout$lambda-3, reason: not valid java name */
    public static final void m23refreshViewChildrenLayout$lambda3(View view) {
        l.e(view, "$view");
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(view.getHeight(), 1073741824));
        view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    private final void setCurrentItem(androidx.viewpager2.a.f fVar, int i, boolean z) {
        refreshViewChildrenLayout(fVar);
        fVar.j(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setInitialPage$lambda-1, reason: not valid java name */
    public static final void m24setInitialPage$lambda1(e eVar) {
        l.e(eVar, "$host");
        eVar.setDidSetInitialIndex(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setPageMargin$lambda-2, reason: not valid java name */
    public static final void m25setPageMargin$lambda2(int i, androidx.viewpager2.a.f fVar, View view, float f) {
        l.e(fVar, "$pager");
        l.e(view, "page");
        float f3 = i * f;
        if (fVar.getOrientation() != 0) {
            view.setTranslationY(f3);
            return;
        }
        if (fVar.getLayoutDirection() == 1) {
            f3 = -f3;
        }
        view.setTranslationX(f3);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return com.facebook.react.common.c.f("setPage", 1, "setPageWithoutAnimation", 2, "setScrollEnabled", 3);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        Map<String, Map<String, String>> mapF = com.facebook.react.common.c.f("topPageScroll", com.facebook.react.common.c.d("registrationName", "onPageScroll"), "topPageScrollStateChanged", com.facebook.react.common.c.d("registrationName", "onPageScrollStateChanged"), "topPageSelected", com.facebook.react.common.c.d("registrationName", "onPageSelected"));
        l.d(mapF, "of(\n      PageScrollEven…Name\", \"onPageSelected\"))");
        return mapF;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.g
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @com.facebook.react.uimanager.b1.a(defaultInt = -1, name = "offscreenPageLimit")
    public final void set(e eVar, int i) {
        l.e(eVar, "host");
        getViewPager(eVar).setOffscreenPageLimit(i);
    }

    @com.facebook.react.uimanager.b1.a(defaultInt = 0, name = "initialPage")
    public final void setInitialPage(final e eVar, int i) throws ClassNotFoundException {
        l.e(eVar, "host");
        androidx.viewpager2.a.f viewPager = getViewPager(eVar);
        if (eVar.getInitialIndex() == null) {
            eVar.setInitialIndex(Integer.valueOf(i));
            viewPager.post(new Runnable() { // from class: com.reactnativepagerview.d
                @Override // java.lang.Runnable
                public final void run() {
                    PagerViewViewManager.m24setInitialPage$lambda1(eVar);
                }
            });
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "layoutDirection")
    public final void setLayoutDirection(e eVar, String str) throws ClassNotFoundException {
        l.e(eVar, "host");
        l.e(str, "value");
        androidx.viewpager2.a.f viewPager = getViewPager(eVar);
        if (l.a(str, "rtl")) {
            viewPager.setLayoutDirection(1);
        } else {
            viewPager.setLayoutDirection(0);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "orientation")
    public final void setOrientation(e eVar, String str) {
        l.e(eVar, "host");
        l.e(str, "value");
        getViewPager(eVar).setOrientation(l.a(str, "vertical") ? 1 : 0);
    }

    @com.facebook.react.uimanager.b1.a(name = "overScrollMode")
    public final void setOverScrollMode(e eVar, String str) {
        l.e(eVar, "host");
        l.e(str, "value");
        View childAt = getViewPager(eVar).getChildAt(0);
        if (l.a(str, ReactScrollViewHelper.OVER_SCROLL_NEVER)) {
            childAt.setOverScrollMode(2);
        } else if (l.a(str, ReactScrollViewHelper.OVER_SCROLL_ALWAYS)) {
            childAt.setOverScrollMode(0);
        } else {
            childAt.setOverScrollMode(1);
        }
    }

    @com.facebook.react.uimanager.b1.a(defaultFloat = 0.0f, name = "pageMargin")
    public final void setPageMargin(e eVar, float f) throws ClassNotFoundException {
        l.e(eVar, "host");
        final androidx.viewpager2.a.f viewPager = getViewPager(eVar);
        final int iC = (int) o.c(f);
        viewPager.setPageTransformer(new androidx.viewpager2.a.f.k() { // from class: com.reactnativepagerview.c
            @Override // androidx.viewpager2.a.f.k
            public final void a(View view, float f3) {
                PagerViewViewManager.m25setPageMargin$lambda2(iC, viewPager, view, f3);
            }
        });
    }

    @com.facebook.react.uimanager.b1.a(defaultBoolean = Config.DEFAULT_EVENT_ENCRYPTED, name = "scrollEnabled")
    public final void setScrollEnabled(e eVar, boolean z) {
        l.e(eVar, "host");
        getViewPager(eVar).setUserInputEnabled(z);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(e eVar, View view, int i) throws ClassNotFoundException {
        Integer initialIndex;
        l.e(eVar, "host");
        if (view == null) {
            return;
        }
        androidx.viewpager2.a.f viewPager = getViewPager(eVar);
        g gVar = (g) viewPager.getAdapter();
        if (gVar != null) {
            gVar.A(view, i);
        }
        if (viewPager.getCurrentItem() == i) {
            refreshViewChildrenLayout(viewPager);
        }
        if (eVar.getDidSetInitialIndex() || (initialIndex = eVar.getInitialIndex()) == null || initialIndex.intValue() != i) {
            return;
        }
        eVar.setDidSetInitialIndex(true);
        setCurrentItem(viewPager, i, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public e createViewInstance(g0 g0Var) {
        l.e(g0Var, "reactContext");
        final e eVar = new e(g0Var);
        eVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        eVar.setSaveEnabled(false);
        final androidx.viewpager2.a.f fVar = new androidx.viewpager2.a.f(g0Var);
        fVar.setAdapter(new g());
        fVar.setSaveEnabled(false);
        NativeModule nativeModule = g0Var.getNativeModule(UIManagerModule.class);
        l.c(nativeModule);
        com.facebook.react.uimanager.events.d eventDispatcher = ((UIManagerModule) nativeModule).getEventDispatcher();
        l.d(eventDispatcher, "reactContext.getNativeMo…s.java)!!.eventDispatcher");
        this.eventDispatcher = eventDispatcher;
        fVar.post(new Runnable() { // from class: com.reactnativepagerview.a
            @Override // java.lang.Runnable
            public final void run() {
                PagerViewViewManager.m22createViewInstance$lambda0(fVar, this, eVar);
            }
        });
        eVar.addView(fVar);
        return eVar;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(e eVar, int i) {
        l.e(eVar, "parent");
        g gVar = (g) getViewPager(eVar).getAdapter();
        l.c(gVar);
        return gVar.B(i);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(e eVar) {
        l.e(eVar, "parent");
        RecyclerView.Adapter adapter = getViewPager(eVar).getAdapter();
        if (adapter == null) {
            return 0;
        }
        return adapter.f();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(e eVar, int i, ReadableArray readableArray) throws ClassNotFoundException {
        l.e(eVar, "root");
        super.receiveCommand(eVar, i, readableArray);
        androidx.viewpager2.a.f viewPager = getViewPager(eVar);
        com.facebook.infer.annotation.a.c(viewPager);
        com.facebook.infer.annotation.a.c(readableArray);
        RecyclerView.Adapter adapter = viewPager.getAdapter();
        Integer numValueOf = adapter == null ? null : Integer.valueOf(adapter.f());
        if (i != 1 && i != 2) {
            if (i == 3) {
                l.c(readableArray);
                viewPager.setUserInputEnabled(readableArray.getBoolean(0));
                return;
            } else {
                a0 a0Var = a0.a;
                String str = String.format("Unsupported command %d received by %s.", Arrays.copyOf(new Object[]{Integer.valueOf(i), PagerViewViewManager.class.getSimpleName()}, 2));
                l.d(str, "java.lang.String.format(format, *args)");
                throw new IllegalArgumentException(str);
            }
        }
        l.c(readableArray);
        int i2 = readableArray.getInt(0);
        if (numValueOf != null && numValueOf.intValue() > 0 && i2 >= 0 && i2 < numValueOf.intValue()) {
            setCurrentItem(viewPager, i2, i == 1);
            com.facebook.react.uimanager.events.d dVar = this.eventDispatcher;
            if (dVar != null) {
                dVar.c(new com.reactnativepagerview.i.c(eVar.getId(), i2));
            } else {
                l.q("eventDispatcher");
                throw null;
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeAllViews(e eVar) throws ClassNotFoundException {
        l.e(eVar, "parent");
        androidx.viewpager2.a.f viewPager = getViewPager(eVar);
        viewPager.setUserInputEnabled(false);
        g gVar = (g) viewPager.getAdapter();
        if (gVar == null) {
            return;
        }
        gVar.E();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(e eVar, View view) throws ClassNotFoundException {
        l.e(eVar, "parent");
        l.e(view, "view");
        androidx.viewpager2.a.f viewPager = getViewPager(eVar);
        g gVar = (g) viewPager.getAdapter();
        if (gVar != null) {
            gVar.F(view);
        }
        refreshViewChildrenLayout(viewPager);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(e eVar, int i) throws ClassNotFoundException {
        l.e(eVar, "parent");
        androidx.viewpager2.a.f viewPager = getViewPager(eVar);
        g gVar = (g) viewPager.getAdapter();
        if (gVar != null) {
            gVar.G(i);
        }
        refreshViewChildrenLayout(viewPager);
    }
}
