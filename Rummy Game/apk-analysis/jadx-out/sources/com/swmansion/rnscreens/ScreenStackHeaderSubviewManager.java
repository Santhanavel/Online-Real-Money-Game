package com.swmansion.rnscreens;

import com.facebook.react.a0.v;
import com.facebook.react.a0.w;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;
import com.facebook.react.uimanager.u0;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: ScreenStackHeaderSubviewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = ScreenStackHeaderSubviewManager.REACT_CLASS)
public final class ScreenStackHeaderSubviewManager extends ViewGroupManager<ScreenStackHeaderSubview> implements w<ScreenStackHeaderSubview> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNSScreenStackHeaderSubview";
    private final u0<ScreenStackHeaderSubview> mDelegate = new v(this);

    /* JADX INFO: compiled from: ScreenStackHeaderSubviewManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected u0<ScreenStackHeaderSubview> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ScreenStackHeaderSubview createViewInstance(g0 g0Var) {
        kotlin.u.d.l.e(g0Var, PaymentConstants.LogCategory.CONTEXT);
        return new ScreenStackHeaderSubview(g0Var);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.a0.w
    @com.facebook.react.uimanager.b1.a(name = "type")
    public void setType(ScreenStackHeaderSubview screenStackHeaderSubview, String str) {
        ScreenStackHeaderSubview.Type type;
        kotlin.u.d.l.e(screenStackHeaderSubview, "view");
        if (str != null) {
            switch (str.hashCode()) {
                case -1364013995:
                    if (str.equals("center")) {
                        type = ScreenStackHeaderSubview.Type.CENTER;
                        screenStackHeaderSubview.setType(type);
                        return;
                    }
                    break;
                case 3015911:
                    if (str.equals("back")) {
                        type = ScreenStackHeaderSubview.Type.BACK;
                        screenStackHeaderSubview.setType(type);
                        return;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        type = ScreenStackHeaderSubview.Type.LEFT;
                        screenStackHeaderSubview.setType(type);
                        return;
                    }
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        type = ScreenStackHeaderSubview.Type.RIGHT;
                        screenStackHeaderSubview.setType(type);
                        return;
                    }
                    break;
                case 1778179403:
                    if (str.equals("searchBar")) {
                        type = ScreenStackHeaderSubview.Type.SEARCH_BAR;
                        screenStackHeaderSubview.setType(type);
                        return;
                    }
                    break;
            }
        }
        throw new JSApplicationIllegalArgumentException("Unknown type " + str);
    }
}
