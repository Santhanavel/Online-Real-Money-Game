package com.clevertap.android.sdk.inbox;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.j0;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTInboxListViewFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends Fragment {
    com.clevertap.android.sdk.n a;
    LinearLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.clevertap.android.sdk.customviews.a f2561e;
    RecyclerView f;
    com.clevertap.android.sdk.i g;
    private WeakReference<b> i;
    private int j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f2560b = j0.a;
    ArrayList<i> c = new ArrayList<>();
    private boolean h = true;

    /* JADX INFO: compiled from: CTInboxListViewFragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.f2561e.g();
        }
    }

    /* JADX INFO: compiled from: CTInboxListViewFragment.java */
    interface b {
        void b(Context context, i iVar, Bundle bundle);

        void d(Context context, i iVar, Bundle bundle, HashMap<String, String> map);
    }

    private ArrayList<i> g(ArrayList<i> arrayList, String str) {
        ArrayList<i> arrayList2 = new ArrayList<>();
        for (i iVar : arrayList) {
            if (iVar.h() != null && iVar.h().size() > 0) {
                Iterator<String> it = iVar.h().iterator();
                while (it.hasNext()) {
                    if (it.next().equalsIgnoreCase(str)) {
                        arrayList2.add(iVar);
                    }
                }
            }
        }
        return arrayList2;
    }

    private boolean o() {
        return this.j <= 0;
    }

    void e(Bundle bundle, int i, HashMap<String, String> map) {
        b bVarI = i();
        if (bVarI != null) {
            bVarI.d(getActivity().getBaseContext(), this.c.get(i), bundle, map);
        }
    }

    void f(Bundle bundle, int i) {
        b bVarI = i();
        if (bVarI != null) {
            bVarI.b(getActivity().getBaseContext(), this.c.get(i), bundle);
        }
    }

    void h(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str.replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "").replace("\r", "")));
            if (getActivity() != null) {
                j0.v(getActivity(), intent);
            }
            startActivity(intent);
        } catch (Throwable unused) {
        }
    }

    b i() {
        b bVar;
        try {
            bVar = this.i.get();
        } catch (Throwable unused) {
            bVar = null;
        }
        if (bVar == null) {
            d0.n("InboxListener is null for messages");
        }
        return bVar;
    }

    com.clevertap.android.sdk.customviews.a j() {
        return this.f2561e;
    }

    void k(int i, String str, JSONObject jSONObject, HashMap<String, String> map) {
        String strI;
        try {
            Bundle bundle = new Bundle();
            JSONObject jSONObjectJ = this.c.get(i).j();
            Iterator<String> itKeys = jSONObjectJ.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next.startsWith("wzrk_")) {
                    bundle.putString(next, jSONObjectJ.getString(next));
                }
            }
            if (str != null && !str.isEmpty()) {
                bundle.putString("wzrk_c2a", str);
            }
            e(bundle, i, map);
            boolean z = (map == null || map.isEmpty()) ? false : true;
            if (jSONObject == null) {
                String strA = this.c.get(i).e().get(0).a();
                if (strA != null) {
                    h(strA);
                    return;
                }
                return;
            }
            if (z || this.c.get(i).e().get(0).k(jSONObject).equalsIgnoreCase("copy") || (strI = this.c.get(i).e().get(0).i(jSONObject)) == null) {
                return;
            }
            h(strI);
        } catch (Throwable th) {
            d0.a("Error handling notification button click: " + th.getCause());
        }
    }

    void l(int i, int i2) {
        try {
            Bundle bundle = new Bundle();
            JSONObject jSONObjectJ = this.c.get(i).j();
            Iterator<String> itKeys = jSONObjectJ.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next.startsWith("wzrk_")) {
                    bundle.putString(next, jSONObjectJ.getString(next));
                }
            }
            e(bundle, i, null);
            h(this.c.get(i).e().get(i2).a());
        } catch (Throwable th) {
            d0.a("Error handling notification button click: " + th.getCause());
        }
    }

    void m(b bVar) {
        this.i = new WeakReference<>(bVar);
    }

    void n(com.clevertap.android.sdk.customviews.a aVar) {
        this.f2561e = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.a = (com.clevertap.android.sdk.n) arguments.getParcelable(PaymentConstants.Category.CONFIG);
            this.g = (com.clevertap.android.sdk.i) arguments.getParcelable("styleConfig");
            this.j = arguments.getInt("position", -1);
            String string = arguments.getString("filter", null);
            if (context instanceof CTInboxActivity) {
                m((b) getActivity());
            }
            CleverTapAPI cleverTapAPIS0 = CleverTapAPI.s0(getActivity(), this.a);
            if (cleverTapAPIS0 != null) {
                ArrayList<i> arrayListI = cleverTapAPIS0.I();
                if (string != null) {
                    arrayListI = g(arrayListI, string);
                }
                this.c = arrayListI;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.inbox_list_view, viewGroup, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.list_view_linear_layout);
        this.d = linearLayout;
        linearLayout.setBackgroundColor(Color.parseColor(this.g.c()));
        TextView textView = (TextView) viewInflate.findViewById(R$id.list_view_no_message_view);
        if (this.c.size() <= 0) {
            textView.setVisibility(0);
            textView.setText(this.g.g());
            textView.setTextColor(Color.parseColor(this.g.h()));
            return viewInflate;
        }
        textView.setVisibility(8);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        j jVar = new j(this.c, this);
        if (this.f2560b) {
            com.clevertap.android.sdk.customviews.a aVar = new com.clevertap.android.sdk.customviews.a(getActivity());
            this.f2561e = aVar;
            n(aVar);
            this.f2561e.setVisibility(0);
            this.f2561e.setLayoutManager(linearLayoutManager);
            this.f2561e.addItemDecoration(new com.clevertap.android.sdk.customviews.b(18));
            this.f2561e.setItemAnimator(new androidx.recyclerview.widget.c());
            this.f2561e.setAdapter(jVar);
            jVar.k();
            this.d.addView(this.f2561e);
            if (this.h && o()) {
                new Handler(Looper.getMainLooper()).postDelayed(new a(), 1000L);
                this.h = false;
            }
        } else {
            RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.list_view_recycler_view);
            this.f = recyclerView;
            recyclerView.setVisibility(0);
            this.f.setLayoutManager(linearLayoutManager);
            this.f.addItemDecoration(new com.clevertap.android.sdk.customviews.b(18));
            this.f.setItemAnimator(new androidx.recyclerview.widget.c());
            this.f.setAdapter(jVar);
            jVar.k();
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.clevertap.android.sdk.customviews.a aVar = this.f2561e;
        if (aVar != null) {
            aVar.h();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        com.clevertap.android.sdk.customviews.a aVar = this.f2561e;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        com.clevertap.android.sdk.customviews.a aVar = this.f2561e;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        com.clevertap.android.sdk.customviews.a aVar = this.f2561e;
        if (aVar != null && aVar.getLayoutManager() != null) {
            bundle.putParcelable("recyclerLayoutState", this.f2561e.getLayoutManager().d1());
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        bundle.putParcelable("recyclerLayoutState", this.f.getLayoutManager().d1());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("recyclerLayoutState");
            com.clevertap.android.sdk.customviews.a aVar = this.f2561e;
            if (aVar != null && aVar.getLayoutManager() != null) {
                this.f2561e.getLayoutManager().c1(parcelable);
            }
            RecyclerView recyclerView = this.f;
            if (recyclerView == null || recyclerView.getLayoutManager() == null) {
                return;
            }
            this.f.getLayoutManager().c1(parcelable);
        }
    }
}
