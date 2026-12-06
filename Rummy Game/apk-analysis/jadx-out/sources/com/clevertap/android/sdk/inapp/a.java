package com.clevertap.android.sdk.inapp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.clevertap.android.sdk.customviews.CloseImageView;
import com.clevertap.android.sdk.j0;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CTInAppBaseFragment.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends Fragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.clevertap.android.sdk.n f2518b;
    Context c;
    int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    u f2519e;
    private WeakReference<y> g;
    CloseImageView a = null;
    AtomicBoolean f = new AtomicBoolean();

    /* JADX INFO: renamed from: com.clevertap.android.sdk.inapp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CTInAppBaseFragment.java */
    class ViewOnClickListenerC0148a implements View.OnClickListener {
        ViewOnClickListenerC0148a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.m(((Integer) view.getTag()).intValue());
        }
    }

    abstract void e();

    void f(Bundle bundle, HashMap<String, String> map) {
        y yVarK = k();
        if (yVarK != null) {
            yVarK.g(this.f2519e, bundle, map);
        }
    }

    void g(Bundle bundle) {
        e();
        y yVarK = k();
        if (yVarK == null || getActivity() == null || getActivity().getBaseContext() == null) {
            return;
        }
        yVarK.a(getActivity().getBaseContext(), this.f2519e, bundle);
    }

    void h(Bundle bundle) {
        y yVarK = k();
        if (yVarK != null) {
            yVarK.e(this.f2519e, bundle);
        }
    }

    void i(String str, Bundle bundle) {
        try {
            Uri uri = Uri.parse(str.replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "").replace("\r", ""));
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Bundle bundle2 = new Bundle();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                for (String str2 : queryParameterNames) {
                    bundle2.putString(str2, uri.getQueryParameter(str2));
                }
            }
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (!bundle2.isEmpty()) {
                intent.putExtras(bundle2);
            }
            j0.v(getActivity(), intent);
            startActivity(intent);
        } catch (Throwable unused) {
        }
        g(bundle);
    }

    abstract void j();

    y k() {
        y yVar;
        try {
            yVar = this.g.get();
        } catch (Throwable unused) {
            yVar = null;
        }
        if (yVar == null) {
            this.f2518b.m().s(this.f2518b.d(), "InAppListener is null for notification: " + this.f2519e.s());
        }
        return yVar;
    }

    int l(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    void m(int i) {
        try {
            v vVar = this.f2519e.f().get(i);
            Bundle bundle = new Bundle();
            bundle.putString("wzrk_id", this.f2519e.g());
            bundle.putString("wzrk_c2a", vVar.g());
            f(bundle, vVar.f());
            String strA = vVar.a();
            if (strA != null) {
                i(strA, bundle);
            } else {
                g(bundle);
            }
        } catch (Throwable th) {
            this.f2518b.m().e("Error handling notification button click: " + th.getCause());
            g(null);
        }
    }

    void n(y yVar) {
        this.g = new WeakReference<>(yVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.c = context;
        Bundle arguments = getArguments();
        this.f2519e = (u) arguments.getParcelable("inApp");
        this.f2518b = (com.clevertap.android.sdk.n) arguments.getParcelable(PaymentConstants.Category.CONFIG);
        this.d = getResources().getConfiguration().orientation;
        j();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        h(null);
    }
}
