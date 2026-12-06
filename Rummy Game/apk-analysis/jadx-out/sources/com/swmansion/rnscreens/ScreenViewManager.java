package com.swmansion.rnscreens;

import com.facebook.react.a0.r;
import com.facebook.react.a0.s;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;
import com.facebook.react.uimanager.u0;
import com.xiaomi.clientreport.data.Config;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Map;

/* JADX INFO: compiled from: ScreenViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = ScreenViewManager.REACT_CLASS)
public final class ScreenViewManager extends ViewGroupManager<Screen> implements s<Screen> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNSScreen";
    private final u0<Screen> mDelegate = new r(this);

    /* JADX INFO: compiled from: ScreenViewManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected u0<Screen> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> mapI = com.facebook.react.common.c.i("topDismissed", com.facebook.react.common.c.d("registrationName", "onDismissed"), "topWillAppear", com.facebook.react.common.c.d("registrationName", "onWillAppear"), "topAppear", com.facebook.react.common.c.d("registrationName", "onAppear"), "topWillDisappear", com.facebook.react.common.c.d("registrationName", "onWillDisappear"), "topDisappear", com.facebook.react.common.c.d("registrationName", "onDisappear"), "topFinishTransitioning", com.facebook.react.common.c.d("registrationName", "onFinishTransitioning"), "topTransitionProgress", com.facebook.react.common.c.d("registrationName", "onTransitionProgress"));
        kotlin.u.d.l.d(mapI, "MapBuilder.of(\n         …itionProgress\")\n        )");
        Map mapD = com.facebook.react.common.c.d("registrationName", "onHeaderBackButtonClicked");
        kotlin.u.d.l.d(mapD, "MapBuilder.of(\"registrat…HeaderBackButtonClicked\")");
        mapI.put("topHeaderBackButtonClickedEvent", mapD);
        return mapI;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public Screen createViewInstance(g0 g0Var) {
        kotlin.u.d.l.e(g0Var, "reactContext");
        return new Screen(g0Var);
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "activityState")
    public void setActivityState(Screen screen, int i) {
        kotlin.u.d.l.e(screen, "view");
        if (i == -1) {
            return;
        }
        if (i == 0) {
            screen.setActivityState(Screen.ActivityState.INACTIVE);
        } else if (i == 1) {
            screen.setActivityState(Screen.ActivityState.TRANSITIONING_OR_BELOW_TOP);
        } else {
            if (i != 2) {
                return;
            }
            screen.setActivityState(Screen.ActivityState.ON_TOP);
        }
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(defaultBoolean = Config.DEFAULT_EVENT_ENCRYPTED, name = "gestureEnabled")
    public void setGestureEnabled(Screen screen, boolean z) {
        kotlin.u.d.l.e(screen, "view");
        screen.setGestureEnabled(z);
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "nativeBackButtonDismissalEnabled")
    public void setNativeBackButtonDismissalEnabled(Screen screen, boolean z) {
        kotlin.u.d.l.e(screen, "view");
        screen.setNativeBackButtonDismissalEnabled(z);
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(customType = "Color", name = "navigationBarColor")
    public void setNavigationBarColor(Screen screen, Integer num) {
        kotlin.u.d.l.e(screen, "view");
        screen.setNavigationBarColor(num);
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "navigationBarHidden")
    public void setNavigationBarHidden(Screen screen, boolean z) {
        kotlin.u.d.l.e(screen, "view");
        screen.setNavigationBarHidden(Boolean.valueOf(z));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        if (r4.equals("pop") != false) goto L14;
     */
    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "replaceAnimation")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setReplaceAnimation(com.swmansion.rnscreens.Screen r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.u.d.l.e(r3, r0)
            if (r4 != 0) goto L8
            goto L29
        L8:
            int r0 = r4.hashCode()
            r1 = 111185(0x1b251, float:1.55803E-40)
            if (r0 == r1) goto L21
            r1 = 3452698(0x34af1a, float:4.83826E-39)
            if (r0 != r1) goto L2f
            java.lang.String r0 = "push"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L2f
            com.swmansion.rnscreens.Screen$ReplaceAnimation r4 = com.swmansion.rnscreens.Screen.ReplaceAnimation.PUSH
            goto L2b
        L21:
            java.lang.String r0 = "pop"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L2f
        L29:
            com.swmansion.rnscreens.Screen$ReplaceAnimation r4 = com.swmansion.rnscreens.Screen.ReplaceAnimation.POP
        L2b:
            r3.setReplaceAnimation(r4)
            return
        L2f:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r3 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown replace animation type "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setReplaceAnimation(com.swmansion.rnscreens.Screen, java.lang.String):void");
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = PaymentConstants.SCREEN_ORIENTATION)
    public void setScreenOrientation(Screen screen, String str) {
        kotlin.u.d.l.e(screen, "view");
        screen.setScreenOrientation(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r4.equals("default") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        if (r4.equals("flip") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
    
        if (r4.equals("simple_push") != false) goto L34;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "stackAnimation")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setStackAnimation(com.swmansion.rnscreens.Screen r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.u.d.l.e(r3, r0)
            if (r4 != 0) goto L9
            goto L6d
        L9:
            int r0 = r4.hashCode()
            switch(r0) {
                case -1418955385: goto L65;
                case -427095442: goto L5a;
                case -349395819: goto L4f;
                case 3135100: goto L44;
                case 3145837: goto L3b;
                case 3387192: goto L30;
                case 182437661: goto L25;
                case 1544803905: goto L1c;
                case 1601504978: goto L11;
                default: goto L10;
            }
        L10:
            goto L73
        L11:
            java.lang.String r0 = "slide_from_bottom"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L73
            com.swmansion.rnscreens.Screen$StackAnimation r4 = com.swmansion.rnscreens.Screen.StackAnimation.SLIDE_FROM_BOTTOM
            goto L6f
        L1c:
            java.lang.String r0 = "default"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L73
            goto L6d
        L25:
            java.lang.String r0 = "fade_from_bottom"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L73
            com.swmansion.rnscreens.Screen$StackAnimation r4 = com.swmansion.rnscreens.Screen.StackAnimation.FADE_FROM_BOTTOM
            goto L6f
        L30:
            java.lang.String r0 = "none"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L73
            com.swmansion.rnscreens.Screen$StackAnimation r4 = com.swmansion.rnscreens.Screen.StackAnimation.NONE
            goto L6f
        L3b:
            java.lang.String r0 = "flip"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L73
            goto L6d
        L44:
            java.lang.String r0 = "fade"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L73
            com.swmansion.rnscreens.Screen$StackAnimation r4 = com.swmansion.rnscreens.Screen.StackAnimation.FADE
            goto L6f
        L4f:
            java.lang.String r0 = "slide_from_right"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L73
            com.swmansion.rnscreens.Screen$StackAnimation r4 = com.swmansion.rnscreens.Screen.StackAnimation.SLIDE_FROM_RIGHT
            goto L6f
        L5a:
            java.lang.String r0 = "slide_from_left"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L73
            com.swmansion.rnscreens.Screen$StackAnimation r4 = com.swmansion.rnscreens.Screen.StackAnimation.SLIDE_FROM_LEFT
            goto L6f
        L65:
            java.lang.String r0 = "simple_push"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L73
        L6d:
            com.swmansion.rnscreens.Screen$StackAnimation r4 = com.swmansion.rnscreens.Screen.StackAnimation.DEFAULT
        L6f:
            r3.setStackAnimation(r4)
            return
        L73:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r3 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown animation type "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackAnimation(com.swmansion.rnscreens.Screen, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r4.equals("fullScreenModal") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        if (r4.equals("containedTransparentModal") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r4.equals("containedModal") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r4.equals("modal") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        r4 = com.swmansion.rnscreens.Screen.StackPresentation.MODAL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        if (r4.equals("transparentModal") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
    
        r4 = com.swmansion.rnscreens.Screen.StackPresentation.TRANSPARENT_MODAL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r4.equals("formSheet") != false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "stackPresentation")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setStackPresentation(com.swmansion.rnscreens.Screen r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.u.d.l.e(r3, r0)
            if (r4 == 0) goto L57
            int r0 = r4.hashCode()
            switch(r0) {
                case -76271493: goto L49;
                case 3452698: goto L3e;
                case 104069805: goto L33;
                case 438078970: goto L2a;
                case 955284238: goto L21;
                case 1171936146: goto L18;
                case 1798290171: goto Lf;
                default: goto Le;
            }
        Le:
            goto L57
        Lf:
            java.lang.String r0 = "formSheet"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L57
            goto L3b
        L18:
            java.lang.String r0 = "fullScreenModal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L57
            goto L3b
        L21:
            java.lang.String r0 = "containedTransparentModal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L57
            goto L51
        L2a:
            java.lang.String r0 = "containedModal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L57
            goto L3b
        L33:
            java.lang.String r0 = "modal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L57
        L3b:
            com.swmansion.rnscreens.Screen$StackPresentation r4 = com.swmansion.rnscreens.Screen.StackPresentation.MODAL
            goto L53
        L3e:
            java.lang.String r0 = "push"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L57
            com.swmansion.rnscreens.Screen$StackPresentation r4 = com.swmansion.rnscreens.Screen.StackPresentation.PUSH
            goto L53
        L49:
            java.lang.String r0 = "transparentModal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L57
        L51:
            com.swmansion.rnscreens.Screen$StackPresentation r4 = com.swmansion.rnscreens.Screen.StackPresentation.TRANSPARENT_MODAL
        L53:
            r3.setStackPresentation(r4)
            return
        L57:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r3 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown presentation type "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackPresentation(com.swmansion.rnscreens.Screen, java.lang.String):void");
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "statusBarAnimation")
    public void setStatusBarAnimation(Screen screen, String str) {
        kotlin.u.d.l.e(screen, "view");
        screen.setStatusBarAnimated(Boolean.valueOf(str != null && (kotlin.u.d.l.a("none", str) ^ true)));
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "statusBarColor")
    public void setStatusBarColor(Screen screen, Integer num) {
        kotlin.u.d.l.e(screen, "view");
        screen.setStatusBarColor(num);
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "statusBarHidden")
    public void setStatusBarHidden(Screen screen, boolean z) {
        kotlin.u.d.l.e(screen, "view");
        screen.setStatusBarHidden(Boolean.valueOf(z));
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "statusBarStyle")
    public void setStatusBarStyle(Screen screen, String str) {
        kotlin.u.d.l.e(screen, "view");
        screen.setStatusBarStyle(str);
    }

    @Override // com.facebook.react.a0.s
    @com.facebook.react.uimanager.b1.a(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(Screen screen, boolean z) {
        kotlin.u.d.l.e(screen, "view");
        screen.setStatusBarTranslucent(Boolean.valueOf(z));
    }
}
