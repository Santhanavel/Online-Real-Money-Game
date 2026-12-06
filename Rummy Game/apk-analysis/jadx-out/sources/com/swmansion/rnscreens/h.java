package com.swmansion.rnscreens;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.u;
import kotlin.collections.w;
import kotlin.u.d.b0;

/* JADX INFO: compiled from: ScreenStack.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends f<j> {
    public static final a r = new a(null);
    private final ArrayList<j> h;
    private final Set<j> i;
    private final List<b> j;
    private final List<b> k;
    private j l;
    private boolean m;
    private boolean n;
    private boolean o;
    private int p;
    private boolean q;

    /* JADX INFO: compiled from: ScreenStack.kt */
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(j jVar) {
            return jVar.r().getStackPresentation() == Screen.StackPresentation.TRANSPARENT_MODAL;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(j jVar) {
            return jVar.r().getStackAnimation() == Screen.StackAnimation.SLIDE_FROM_BOTTOM || jVar.r().getStackAnimation() == Screen.StackAnimation.FADE_FROM_BOTTOM;
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ScreenStack.kt */
    private final class b {
        private Canvas a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f5310b;
        private long c;

        public b() {
        }

        public final void a() {
            h.this.A(this);
            this.a = null;
            this.f5310b = null;
            this.c = 0L;
        }

        public final Canvas b() {
            return this.a;
        }

        public final View c() {
            return this.f5310b;
        }

        public final long d() {
            return this.c;
        }

        public final b e(Canvas canvas, View view, long j) {
            this.a = canvas;
            this.f5310b = view;
            this.c = j;
            return this;
        }
    }

    /* JADX INFO: compiled from: ScreenStack.kt */
    static final class c implements Runnable {
        final /* synthetic */ j a;

        c(j jVar) {
            this.a = jVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Screen screenR;
            j jVar = this.a;
            if (jVar == null || (screenR = jVar.r()) == null) {
                return;
            }
            screenR.bringToFront();
        }
    }

    public h(Context context) {
        super(context);
        this.h = new ArrayList<>();
        this.i = new HashSet();
        this.j = new ArrayList();
        this.k = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(b bVar) {
        super.drawChild(bVar.b(), bVar.c(), bVar.d());
    }

    private final void B(j jVar) {
        j jVar2;
        if (this.a.size() > 1 && jVar != null && (jVar2 = this.l) != null && r.c(jVar2)) {
            ArrayList<T> arrayList = this.a;
            for (j jVar3 : u.x(w.W(arrayList, kotlin.x.i.i(0, arrayList.size() - 1)))) {
                jVar3.r().a(4);
                if (kotlin.u.d.l.a(jVar3, jVar)) {
                    break;
                }
            }
        }
        Screen topScreen = getTopScreen();
        if (topScreen != null) {
            topScreen.a(0);
        }
    }

    private final void w() {
        com.facebook.react.uimanager.events.d eventDispatcher;
        Context context = getContext();
        if (context == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        }
        UIManagerModule uIManagerModule = (UIManagerModule) ((ReactContext) context).getNativeModule(UIManagerModule.class);
        if (uIManagerModule == null || (eventDispatcher = uIManagerModule.getEventDispatcher()) == null) {
            return;
        }
        eventDispatcher.c(new com.swmansion.rnscreens.r.h(getId()));
    }

    private final void x() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.k.get(i);
            bVar.a();
            this.j.add(bVar);
        }
        this.k.clear();
    }

    private final b y() {
        if (this.j.isEmpty()) {
            return new b();
        }
        List<b> list = this.j;
        return list.remove(list.size() - 1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        kotlin.u.d.l.e(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (this.k.size() < this.p) {
            this.o = false;
        }
        this.p = this.k.size();
        if (this.o && this.k.size() >= 2) {
            List<b> list = this.k;
            Collections.swap(list, list.size() - 1, this.k.size() - 2);
        }
        x();
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        kotlin.u.d.l.e(canvas, "canvas");
        kotlin.u.d.l.e(view, "child");
        List<b> list = this.k;
        b bVarY = y();
        bVarY.e(canvas, view, j);
        list.add(bVarY);
        return true;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        kotlin.u.d.l.e(view, "view");
        super.endViewTransition(view);
        if (this.m) {
            this.m = false;
            w();
        }
    }

    public final boolean getGoingForward() {
        return this.q;
    }

    public final Screen getRootScreen() {
        int screenCount = getScreenCount();
        for (int i = 0; i < screenCount; i++) {
            Screen screenH = h(i);
            if (!w.B(this.i, screenH.getFragment())) {
                return screenH;
            }
        }
        throw new IllegalStateException("Stack has no root screen set");
    }

    @Override // com.swmansion.rnscreens.f
    public Screen getTopScreen() {
        j jVar = this.l;
        if (jVar != null) {
            return jVar.r();
        }
        return null;
    }

    @Override // com.swmansion.rnscreens.f
    public boolean i(ScreenFragment screenFragment) {
        return super.i(screenFragment) && !w.B(this.i, screenFragment);
    }

    @Override // com.swmansion.rnscreens.f
    protected void k() {
        Iterator<j> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().s();
        }
    }

    @Override // com.swmansion.rnscreens.f
    public void m() {
        boolean z;
        Screen screenR;
        j jVar;
        Screen screenR2;
        this.n = false;
        Screen.StackAnimation stackAnimation = null;
        j jVar2 = null;
        j jVar3 = null;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            Object obj = this.a.get(size);
            kotlin.u.d.l.d(obj, "mScreenFragments[i]");
            j jVar4 = (j) obj;
            if (!this.i.contains(jVar4)) {
                if (jVar2 == null) {
                    jVar2 = jVar4;
                } else {
                    jVar3 = jVar4;
                }
                if (!r.c(jVar4)) {
                    break;
                }
            }
        }
        boolean z2 = true;
        if (w.B(this.h, jVar2)) {
            j jVar5 = this.l;
            if (jVar5 == null || !(!kotlin.u.d.l.a(jVar5, jVar2))) {
                z = true;
            } else {
                j jVar6 = this.l;
                if (jVar6 != null && (screenR = jVar6.r()) != null) {
                    stackAnimation = screenR.getStackAnimation();
                }
                z = false;
            }
        } else {
            j jVar7 = this.l;
            if (jVar7 == null || jVar2 == null) {
                if (this.l == null && jVar2 != null) {
                    stackAnimation = Screen.StackAnimation.NONE;
                    this.q = true;
                }
                z = true;
            } else {
                z = (jVar7 != null && this.a.contains(jVar7)) || (jVar2.r().getReplaceAnimation() == Screen.ReplaceAnimation.PUSH);
                if (z) {
                    stackAnimation = jVar2.r().getStackAnimation();
                } else {
                    j jVar8 = this.l;
                    if (jVar8 != null && (screenR2 = jVar8.r()) != null) {
                        stackAnimation = screenR2.getStackAnimation();
                    }
                }
            }
        }
        androidx.fragment.app.w wVarE = e();
        if (stackAnimation != null) {
            if (z) {
                if (stackAnimation != null) {
                    switch (i.a[stackAnimation.ordinal()]) {
                        case 1:
                            wVarE.s(R$anim.rns_default_enter_in, R$anim.rns_default_enter_out);
                            break;
                        case 2:
                            int i = R$anim.rns_no_animation_20;
                            wVarE.s(i, i);
                            break;
                        case 3:
                            wVarE.s(R$anim.rns_fade_in, R$anim.rns_fade_out);
                            break;
                        case 4:
                            wVarE.s(R$anim.rns_slide_in_from_right, R$anim.rns_slide_out_to_left);
                            break;
                        case 5:
                            wVarE.s(R$anim.rns_slide_in_from_left, R$anim.rns_slide_out_to_right);
                            break;
                        case 6:
                            wVarE.s(R$anim.rns_slide_in_from_bottom, R$anim.rns_no_animation_medium);
                            break;
                        case 7:
                            wVarE.s(R$anim.rns_fade_from_bottom, R$anim.rns_no_animation_350);
                            break;
                    }
                }
            } else if (stackAnimation != null) {
                switch (i.f5311b[stackAnimation.ordinal()]) {
                    case 1:
                        wVarE.s(R$anim.rns_default_exit_in, R$anim.rns_default_exit_out);
                        break;
                    case 2:
                        int i2 = R$anim.rns_no_animation_20;
                        wVarE.s(i2, i2);
                        break;
                    case 3:
                        wVarE.s(R$anim.rns_fade_in, R$anim.rns_fade_out);
                        break;
                    case 4:
                        wVarE.s(R$anim.rns_slide_in_from_left, R$anim.rns_slide_out_to_right);
                        break;
                    case 5:
                        wVarE.s(R$anim.rns_slide_in_from_right, R$anim.rns_slide_out_to_left);
                        break;
                    case 6:
                        wVarE.s(R$anim.rns_no_animation_medium, R$anim.rns_slide_out_to_bottom);
                        break;
                    case 7:
                        wVarE.s(R$anim.rns_no_animation_250, R$anim.rns_fade_to_bottom);
                        break;
                }
            }
        }
        this.q = z;
        if (z && jVar2 != null && r.d(jVar2) && jVar3 == null) {
            this.n = true;
        }
        for (j jVar9 : this.h) {
            if (!this.a.contains(jVar9) || this.i.contains(jVar9)) {
                wVarE.o(jVar9);
            }
        }
        Iterator it = this.a.iterator();
        while (it.hasNext() && (jVar = (j) it.next()) != jVar3) {
            if (jVar != jVar2 && !this.i.contains(jVar)) {
                wVarE.o(jVar);
            }
        }
        if (jVar3 != null && !jVar3.isAdded()) {
            for (T t2 : this.a) {
                if (z2) {
                    if (t2 == jVar3) {
                        z2 = false;
                    }
                }
                wVarE.b(getId(), t2);
                wVarE.r(new c(jVar2));
            }
        } else if (jVar2 != null && !jVar2.isAdded()) {
            wVarE.b(getId(), jVar2);
        }
        this.l = jVar2;
        this.h.clear();
        this.h.addAll(this.a);
        B(jVar3);
        wVarE.k();
    }

    @Override // com.swmansion.rnscreens.f
    public void p() {
        this.i.clear();
        super.p();
    }

    @Override // com.swmansion.rnscreens.f
    public void r(int i) {
        Screen screenH = h(i);
        Set<j> set = this.i;
        ScreenFragment fragment = screenH.getFragment();
        if (set == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
        }
        b0.a(set).remove(fragment);
        super.r(i);
    }

    @Override // com.swmansion.rnscreens.f, android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        kotlin.u.d.l.e(view, "view");
        if (this.n) {
            this.n = false;
            this.o = true;
        }
        super.removeView(view);
    }

    public final void setGoingForward(boolean z) {
        this.q = z;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        kotlin.u.d.l.e(view, "view");
        super.startViewTransition(view);
        this.m = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.rnscreens.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public j b(Screen screen) {
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        return new j(screen);
    }

    public final void v(j jVar) {
        kotlin.u.d.l.e(jVar, "screenFragment");
        this.i.add(jVar);
        o();
    }

    public final void z() {
        if (this.m) {
            return;
        }
        w();
    }
}
