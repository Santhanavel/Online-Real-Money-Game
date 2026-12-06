package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: SearchBarView.kt */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public final class SearchBarView extends ReactViewGroup {
    private SearchBarInputTypes a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SearchBarAutoCapitalize f5303b;
    private Integer c;
    private Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f5304e;
    private Integer f;
    private String g;
    private boolean h;
    private boolean i;
    private boolean j;
    private q k;
    private boolean l;

    /* JADX INFO: compiled from: SearchBarView.kt */
    public enum SearchBarAutoCapitalize {
        NONE,
        WORDS,
        SENTENCES,
        CHARACTERS
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SearchBarView.kt */
    public static final class SearchBarInputTypes {
        private static final /* synthetic */ SearchBarInputTypes[] $VALUES;
        public static final SearchBarInputTypes EMAIL;
        public static final SearchBarInputTypes NUMBER;
        public static final SearchBarInputTypes PHONE;
        public static final SearchBarInputTypes TEXT;

        /* JADX INFO: compiled from: SearchBarView.kt */
        static final class EMAIL extends SearchBarInputTypes {
            EMAIL(String str, int i) {
                super(str, i, null);
            }

            @Override // com.swmansion.rnscreens.SearchBarView.SearchBarInputTypes
            public int toAndroidInputType(SearchBarAutoCapitalize searchBarAutoCapitalize) {
                kotlin.u.d.l.e(searchBarAutoCapitalize, "capitalize");
                return 32;
            }
        }

        /* JADX INFO: compiled from: SearchBarView.kt */
        static final class NUMBER extends SearchBarInputTypes {
            NUMBER(String str, int i) {
                super(str, i, null);
            }

            @Override // com.swmansion.rnscreens.SearchBarView.SearchBarInputTypes
            public int toAndroidInputType(SearchBarAutoCapitalize searchBarAutoCapitalize) {
                kotlin.u.d.l.e(searchBarAutoCapitalize, "capitalize");
                return 2;
            }
        }

        /* JADX INFO: compiled from: SearchBarView.kt */
        static final class PHONE extends SearchBarInputTypes {
            PHONE(String str, int i) {
                super(str, i, null);
            }

            @Override // com.swmansion.rnscreens.SearchBarView.SearchBarInputTypes
            public int toAndroidInputType(SearchBarAutoCapitalize searchBarAutoCapitalize) {
                kotlin.u.d.l.e(searchBarAutoCapitalize, "capitalize");
                return 3;
            }
        }

        /* JADX INFO: compiled from: SearchBarView.kt */
        static final class TEXT extends SearchBarInputTypes {
            TEXT(String str, int i) {
                super(str, i, null);
            }

            @Override // com.swmansion.rnscreens.SearchBarView.SearchBarInputTypes
            public int toAndroidInputType(SearchBarAutoCapitalize searchBarAutoCapitalize) {
                kotlin.u.d.l.e(searchBarAutoCapitalize, "capitalize");
                int i = p.a[searchBarAutoCapitalize.ordinal()];
                if (i == 1) {
                    return 1;
                }
                if (i == 2) {
                    return 8192;
                }
                if (i == 3) {
                    return 16384;
                }
                if (i == 4) {
                    return 4096;
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        static {
            TEXT text = new TEXT("TEXT", 0);
            TEXT = text;
            PHONE phone = new PHONE("PHONE", 1);
            PHONE = phone;
            NUMBER number = new NUMBER("NUMBER", 2);
            NUMBER = number;
            EMAIL email = new EMAIL("EMAIL", 3);
            EMAIL = email;
            $VALUES = new SearchBarInputTypes[]{text, phone, number, email};
        }

        private SearchBarInputTypes(String str, int i) {
            super(str, i);
        }

        public static SearchBarInputTypes valueOf(String str) {
            return (SearchBarInputTypes) Enum.valueOf(SearchBarInputTypes.class, str);
        }

        public static SearchBarInputTypes[] values() {
            return (SearchBarInputTypes[]) $VALUES.clone();
        }

        public abstract int toAndroidInputType(SearchBarAutoCapitalize searchBarAutoCapitalize);

        public /* synthetic */ SearchBarInputTypes(String str, int i, kotlin.u.d.g gVar) {
            this(str, i);
        }
    }

    /* JADX INFO: compiled from: SearchBarView.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.l<com.swmansion.rnscreens.a, kotlin.q> {
        a() {
            super(1);
        }

        public final void a(com.swmansion.rnscreens.a aVar) {
            j screenStackFragment;
            com.swmansion.rnscreens.a aVarD;
            kotlin.u.d.l.e(aVar, "newSearchView");
            if (SearchBarView.this.k == null) {
                SearchBarView.this.k = new q(aVar);
            }
            SearchBarView.this.q();
            if (!SearchBarView.this.getAutoFocus() || (screenStackFragment = SearchBarView.this.getScreenStackFragment()) == null || (aVarD = screenStackFragment.D()) == null) {
                return;
            }
            aVarD.p0();
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(com.swmansion.rnscreens.a aVar) {
            a(aVar);
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SearchBarView.kt */
    public static final class b implements SearchView.l {
        b() {
        }

        @Override // androidx.appcompat.widget.SearchView.l
        public boolean a(String str) {
            SearchBarView.this.m(str);
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.l
        public boolean b(String str) {
            SearchBarView.this.n(str);
            return true;
        }
    }

    /* JADX INFO: compiled from: SearchBarView.kt */
    static final class c implements View.OnFocusChangeListener {
        c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            SearchBarView.this.k(z);
        }
    }

    /* JADX INFO: compiled from: SearchBarView.kt */
    static final class d implements SearchView.k {
        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.k
        public final boolean a() {
            SearchBarView.this.j();
            return false;
        }
    }

    /* JADX INFO: compiled from: SearchBarView.kt */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SearchBarView.this.l();
        }
    }

    public SearchBarView(ReactContext reactContext) {
        super(reactContext);
        this.a = SearchBarInputTypes.TEXT;
        this.f5303b = SearchBarAutoCapitalize.NONE;
        this.g = "";
        this.h = true;
        this.j = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j getScreenStackFragment() {
        l config;
        ViewParent parent = getParent();
        if (!(parent instanceof ScreenStackHeaderSubview) || (config = ((ScreenStackHeaderSubview) parent).getConfig()) == null) {
            return null;
        }
        return config.getScreenFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        p("onClose", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(boolean z) {
        p(z ? "onFocus" : "onBlur", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        p("onOpen", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("text", str);
        p("onChangeText", writableMapCreateMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("text", str);
        p("onSearchButtonPress", writableMapCreateMap);
    }

    private final void p(String str, WritableMap writableMap) {
        Context context = getContext();
        if (context == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        }
        RCTEventEmitter rCTEventEmitter = (RCTEventEmitter) ((ReactContext) context).getJSModule(RCTEventEmitter.class);
        if (rCTEventEmitter != null) {
            rCTEventEmitter.receiveEvent(getId(), str, writableMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        j screenStackFragment = getScreenStackFragment();
        com.swmansion.rnscreens.a aVarD = screenStackFragment != null ? screenStackFragment.D() : null;
        if (aVarD != null) {
            if (!this.l) {
                setSearchViewListeners(aVarD);
                this.l = true;
            }
            aVarD.setInputType(this.a.toAndroidInputType(this.f5303b));
            q qVar = this.k;
            if (qVar != null) {
                qVar.h(this.c);
            }
            q qVar2 = this.k;
            if (qVar2 != null) {
                qVar2.i(this.d);
            }
            q qVar3 = this.k;
            if (qVar3 != null) {
                qVar3.e(this.f5304e);
            }
            q qVar4 = this.k;
            if (qVar4 != null) {
                qVar4.f(this.f);
            }
            q qVar5 = this.k;
            if (qVar5 != null) {
                qVar5.g(this.g, this.j);
            }
            aVarD.setOverrideBackAction(this.h);
        }
    }

    private final void setSearchViewListeners(SearchView searchView) {
        searchView.setOnQueryTextListener(new b());
        searchView.setOnQueryTextFocusChangeListener(new c());
        searchView.setOnCloseListener(new d());
        searchView.setOnSearchClickListener(new e());
    }

    public final SearchBarAutoCapitalize getAutoCapitalize() {
        return this.f5303b;
    }

    public final boolean getAutoFocus() {
        return this.i;
    }

    public final Integer getHeaderIconColor() {
        return this.f5304e;
    }

    public final Integer getHintTextColor() {
        return this.f;
    }

    public final SearchBarInputTypes getInputType() {
        return this.a;
    }

    public final String getPlaceholder() {
        return this.g;
    }

    public final boolean getShouldOverrideBackButton() {
        return this.h;
    }

    public final boolean getShouldShowHintSearchIcon() {
        return this.j;
    }

    public final Integer getTextColor() {
        return this.c;
    }

    public final Integer getTintColor() {
        return this.d;
    }

    public final void o() {
        q();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        j screenStackFragment = getScreenStackFragment();
        if (screenStackFragment != null) {
            screenStackFragment.G(new a());
        }
    }

    public final void setAutoCapitalize(SearchBarAutoCapitalize searchBarAutoCapitalize) {
        kotlin.u.d.l.e(searchBarAutoCapitalize, "<set-?>");
        this.f5303b = searchBarAutoCapitalize;
    }

    public final void setAutoFocus(boolean z) {
        this.i = z;
    }

    public final void setHeaderIconColor(Integer num) {
        this.f5304e = num;
    }

    public final void setHintTextColor(Integer num) {
        this.f = num;
    }

    public final void setInputType(SearchBarInputTypes searchBarInputTypes) {
        kotlin.u.d.l.e(searchBarInputTypes, "<set-?>");
        this.a = searchBarInputTypes;
    }

    public final void setPlaceholder(String str) {
        kotlin.u.d.l.e(str, "<set-?>");
        this.g = str;
    }

    public final void setShouldOverrideBackButton(boolean z) {
        this.h = z;
    }

    public final void setShouldShowHintSearchIcon(boolean z) {
        this.j = z;
    }

    public final void setTextColor(Integer num) {
        this.c = num;
    }

    public final void setTintColor(Integer num) {
        this.d = num;
    }
}
