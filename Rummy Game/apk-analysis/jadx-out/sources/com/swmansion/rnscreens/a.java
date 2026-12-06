package com.swmansion.rnscreens;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: CustomSearchView.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends SearchView {
    private SearchView.k G0;
    private View.OnClickListener H0;
    private androidx.activity.b I0;
    private final d J0;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomSearchView.kt */
    static final class ViewOnClickListenerC0308a implements View.OnClickListener {
        ViewOnClickListenerC0308a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener onClickListener = a.this.H0;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            a.this.J0.b();
        }
    }

    /* JADX INFO: compiled from: CustomSearchView.kt */
    static final class b implements SearchView.k {
        b() {
        }

        @Override // androidx.appcompat.widget.SearchView.k
        public final boolean a() {
            SearchView.k kVar = a.this.G0;
            boolean zA = kVar != null ? kVar.a() : false;
            a.this.J0.c();
            return zA;
        }
    }

    /* JADX INFO: compiled from: CustomSearchView.kt */
    public static final class c extends androidx.activity.b {
        c(boolean z) {
            super(z);
        }

        @Override // androidx.activity.b
        public void b() {
            a.this.setIconified(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Fragment fragment) {
        super(context);
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        kotlin.u.d.l.e(fragment, "fragment");
        c cVar = new c(true);
        this.I0 = cVar;
        this.J0 = new d(fragment, cVar);
        super.setOnSearchClickListener(new ViewOnClickListenerC0308a());
        super.setOnCloseListener(new b());
        setMaxWidth(Integer.MAX_VALUE);
    }

    public final boolean getOverrideBackAction() {
        return this.J0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (L()) {
            return;
        }
        this.J0.b();
    }

    @Override // androidx.appcompat.widget.SearchView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.J0.c();
    }

    public final void p0() {
        setIconified(false);
        requestFocusFromTouch();
    }

    @Override // androidx.appcompat.widget.SearchView
    public void setOnCloseListener(SearchView.k kVar) {
        this.G0 = kVar;
    }

    @Override // androidx.appcompat.widget.SearchView
    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.H0 = onClickListener;
    }

    public final void setOverrideBackAction(boolean z) {
        this.J0.d(z);
    }
}
