package com.swmansion.rnscreens;

import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Map;

/* JADX INFO: compiled from: SearchBarManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = SearchBarManager.REACT_CLASS)
public final class SearchBarManager extends ViewGroupManager<SearchBarView> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNSSearchBar";

    /* JADX INFO: compiled from: SearchBarManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b("onChangeText", com.facebook.react.common.c.d("registrationName", "onChangeText"));
        bVarA.b("onSearchButtonPress", com.facebook.react.common.c.d("registrationName", "onSearchButtonPress"));
        bVarA.b("onFocus", com.facebook.react.common.c.d("registrationName", "onFocus"));
        bVarA.b("onBlur", com.facebook.react.common.c.d("registrationName", "onBlur"));
        bVarA.b("onClose", com.facebook.react.common.c.d("registrationName", "onClose"));
        bVarA.b("onOpen", com.facebook.react.common.c.d("registrationName", "onOpen"));
        return bVarA.a();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r3.equals("none") != false) goto L19;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @com.facebook.react.uimanager.b1.a(name = "autoCapitalize")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setAutoCapitalize(com.swmansion.rnscreens.SearchBarView r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.u.d.l.e(r2, r0)
            if (r3 != 0) goto L8
            goto L39
        L8:
            int r0 = r3.hashCode()
            switch(r0) {
                case 3387192: goto L31;
                case 113318569: goto L26;
                case 490141296: goto L1b;
                case 1245424234: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L3f
        L10:
            java.lang.String r0 = "characters"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L3f
            com.swmansion.rnscreens.SearchBarView$SearchBarAutoCapitalize r3 = com.swmansion.rnscreens.SearchBarView.SearchBarAutoCapitalize.CHARACTERS
            goto L3b
        L1b:
            java.lang.String r0 = "sentences"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L3f
            com.swmansion.rnscreens.SearchBarView$SearchBarAutoCapitalize r3 = com.swmansion.rnscreens.SearchBarView.SearchBarAutoCapitalize.SENTENCES
            goto L3b
        L26:
            java.lang.String r0 = "words"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L3f
            com.swmansion.rnscreens.SearchBarView$SearchBarAutoCapitalize r3 = com.swmansion.rnscreens.SearchBarView.SearchBarAutoCapitalize.WORDS
            goto L3b
        L31:
            java.lang.String r0 = "none"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L3f
        L39:
            com.swmansion.rnscreens.SearchBarView$SearchBarAutoCapitalize r3 = com.swmansion.rnscreens.SearchBarView.SearchBarAutoCapitalize.NONE
        L3b:
            r2.setAutoCapitalize(r3)
            return
        L3f:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r2 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r3 = "Forbidden auto capitalize value passed"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setAutoCapitalize(com.swmansion.rnscreens.SearchBarView, java.lang.String):void");
    }

    @com.facebook.react.uimanager.b1.a(name = "autoFocus")
    public final void setAutoFocus(SearchBarView searchBarView, Boolean bool) {
        kotlin.u.d.l.e(searchBarView, "view");
        searchBarView.setAutoFocus(bool != null ? bool.booleanValue() : false);
    }

    @com.facebook.react.uimanager.b1.a(name = "disableBackButtonOverride")
    public final void setDisableBackButtonOverride(SearchBarView searchBarView, Boolean bool) {
        kotlin.u.d.l.e(searchBarView, "view");
        searchBarView.setShouldOverrideBackButton(!kotlin.u.d.l.a(bool, Boolean.TRUE));
    }

    @com.facebook.react.uimanager.b1.a(customType = "Color", name = "headerIconColor")
    public final void setHeaderIconColor(SearchBarView searchBarView, Integer num) {
        kotlin.u.d.l.e(searchBarView, "view");
        searchBarView.setHeaderIconColor(num);
    }

    @com.facebook.react.uimanager.b1.a(customType = "Color", name = "hintTextColor")
    public final void setHintTextColor(SearchBarView searchBarView, Integer num) {
        kotlin.u.d.l.e(searchBarView, "view");
        searchBarView.setHintTextColor(num);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r3.equals("text") != false) goto L16;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @com.facebook.react.uimanager.b1.a(name = "inputType")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setInputType(com.swmansion.rnscreens.SearchBarView r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.u.d.l.e(r2, r0)
            if (r3 != 0) goto L8
            goto L2e
        L8:
            int r0 = r3.hashCode()
            switch(r0) {
                case -1034364087: goto L31;
                case 3556653: goto L26;
                case 96619420: goto L1b;
                case 106642798: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L3f
        L10:
            java.lang.String r0 = "phone"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L3f
            com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes r3 = com.swmansion.rnscreens.SearchBarView.SearchBarInputTypes.PHONE
            goto L3b
        L1b:
            java.lang.String r0 = "email"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L3f
            com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes r3 = com.swmansion.rnscreens.SearchBarView.SearchBarInputTypes.EMAIL
            goto L3b
        L26:
            java.lang.String r0 = "text"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L3f
        L2e:
            com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes r3 = com.swmansion.rnscreens.SearchBarView.SearchBarInputTypes.TEXT
            goto L3b
        L31:
            java.lang.String r0 = "number"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L3f
            com.swmansion.rnscreens.SearchBarView$SearchBarInputTypes r3 = com.swmansion.rnscreens.SearchBarView.SearchBarInputTypes.NUMBER
        L3b:
            r2.setInputType(r3)
            return
        L3f:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r2 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r3 = "Forbidden input type value"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setInputType(com.swmansion.rnscreens.SearchBarView, java.lang.String):void");
    }

    @com.facebook.react.uimanager.b1.a(name = ReactTextInputShadowNode.PROP_PLACEHOLDER)
    public final void setPlaceholder(SearchBarView searchBarView, String str) {
        kotlin.u.d.l.e(searchBarView, "view");
        if (str != null) {
            searchBarView.setPlaceholder(str);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "shouldShowHintSearchIcon")
    public final void setShouldShowHintSearchIcon(SearchBarView searchBarView, Boolean bool) {
        kotlin.u.d.l.e(searchBarView, "view");
        searchBarView.setShouldShowHintSearchIcon(bool != null ? bool.booleanValue() : true);
    }

    @com.facebook.react.uimanager.b1.a(customType = "Color", name = "textColor")
    public final void setTextColor(SearchBarView searchBarView, Integer num) {
        kotlin.u.d.l.e(searchBarView, "view");
        searchBarView.setTextColor(num);
    }

    @com.facebook.react.uimanager.b1.a(customType = "Color", name = "barTintColor")
    public final void setTintColor(SearchBarView searchBarView, Integer num) {
        kotlin.u.d.l.e(searchBarView, "view");
        searchBarView.setTintColor(num);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public SearchBarView createViewInstance(g0 g0Var) {
        kotlin.u.d.l.e(g0Var, PaymentConstants.LogCategory.CONTEXT);
        return new SearchBarView(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(SearchBarView searchBarView) {
        kotlin.u.d.l.e(searchBarView, "view");
        super.onAfterUpdateTransaction(searchBarView);
        searchBarView.o();
    }
}
