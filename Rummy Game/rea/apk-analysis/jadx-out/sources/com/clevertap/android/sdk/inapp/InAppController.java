package com.clevertap.android.sdk.inapp;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.clevertap.android.sdk.AnalyticsManager;
import com.clevertap.android.sdk.InAppNotificationActivity;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.e0;
import com.clevertap.android.sdk.g0;
import com.clevertap.android.sdk.j0;
import com.clevertap.android.sdk.z;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class InAppController implements u.c, y {
    private static u k;
    private static final List<u> l = Collections.synchronizedList(new ArrayList());
    private final AnalyticsManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.d f2509b;
    private final com.clevertap.android.sdk.n c;
    private final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.clevertap.android.sdk.r f2510e;
    private final com.clevertap.android.sdk.s f;
    private final d0 i;
    private final com.clevertap.android.sdk.task.e j;
    private HashSet<String> h = null;
    private InAppState g = InAppState.RESUMED;

    private enum InAppState {
        DISCARDED(-1),
        SUSPENDED(0),
        RESUMED(1);

        final int state;

        InAppState(int i) {
            this.state = i;
        }

        int intValue() {
            return this.state;
        }
    }

    class a implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u f2511b;

        a(Context context, u uVar) {
            this.a = context;
            this.f2511b = uVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            InAppController.s(this.a, InAppController.this.c, this.f2511b, InAppController.this);
            InAppController.this.c(this.a);
            return null;
        }
    }

    class b implements Runnable {
        final /* synthetic */ u a;

        b(u uVar) {
            this.a = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            InAppController.this.b(this.a);
        }
    }

    class c implements Callable<Void> {
        final /* synthetic */ Context a;

        c(Context context) {
            this.a = context;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            InAppController.this.c(this.a);
            return null;
        }
    }

    class d implements Runnable {
        final /* synthetic */ u a;

        d(u uVar) {
            this.a = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            InAppController.this.r(this.a);
        }
    }

    class e implements Callable<Void> {
        final /* synthetic */ JSONObject a;

        e(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Throwable {
            InAppController inAppController = InAppController.this;
            inAppController.new i(inAppController, this.a).run();
            return null;
        }
    }

    class f implements Callable<Void> {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            InAppController inAppController = InAppController.this;
            inAppController.c(inAppController.d);
            return null;
        }
    }

    class g implements Runnable {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u f2516b;
        final /* synthetic */ com.clevertap.android.sdk.n c;
        final /* synthetic */ InAppController d;

        g(Context context, u uVar, com.clevertap.android.sdk.n nVar, InAppController inAppController) {
            this.a = context;
            this.f2516b = uVar;
            this.c = nVar;
            this.d = inAppController;
        }

        @Override // java.lang.Runnable
        public void run() {
            InAppController.v(this.a, this.f2516b, this.c, this.d);
        }
    }

    static /* synthetic */ class h {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CTInAppType.values().length];
            a = iArr;
            try {
                iArr[CTInAppType.CTInAppTypeCoverHTML.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CTInAppType.CTInAppTypeInterstitialHTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CTInAppType.CTInAppTypeHalfInterstitialHTML.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[CTInAppType.CTInAppTypeCover.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[CTInAppType.CTInAppTypeHalfInterstitial.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[CTInAppType.CTInAppTypeInterstitial.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[CTInAppType.CTInAppTypeAlert.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[CTInAppType.CTInAppTypeInterstitialImageOnly.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[CTInAppType.CTInAppTypeHalfInterstitialImageOnly.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[CTInAppType.CTInAppTypeCoverImageOnly.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[CTInAppType.CTInAppTypeFooterHTML.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[CTInAppType.CTInAppTypeHeaderHTML.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[CTInAppType.CTInAppTypeFooter.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[CTInAppType.CTInAppTypeHeader.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private final class i implements Runnable {
        private final WeakReference<InAppController> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final JSONObject f2517b;
        private final boolean c = j0.a;

        i(InAppController inAppController, JSONObject jSONObject) {
            this.a = new WeakReference<>(inAppController);
            this.f2517b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            u uVar = new u();
            uVar.H(this.f2517b, this.c);
            if (uVar.j() == null) {
                uVar.a = this.a.get();
                uVar.T();
                return;
            }
            InAppController.this.i.f(InAppController.this.c.d(), "Unable to parse inapp notification " + uVar.j());
        }
    }

    public InAppController(Context context, com.clevertap.android.sdk.n nVar, com.clevertap.android.sdk.task.e eVar, com.clevertap.android.sdk.r rVar, com.clevertap.android.sdk.d dVar, AnalyticsManager analyticsManager, com.clevertap.android.sdk.s sVar) {
        this.d = context;
        this.c = nVar;
        this.i = nVar.m();
        this.j = eVar;
        this.f2510e = rVar;
        this.f2509b = dVar;
        this.a = analyticsManager;
        this.f = sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Context context) {
        SharedPreferences sharedPreferencesG = g0.g(context);
        try {
            if (!m()) {
                d0.n("Not showing notification on blacklisted activity");
                return;
            }
            if (this.g == InAppState.SUSPENDED) {
                this.i.f(this.c.d(), "InApp Notifications are set to be suspended, not showing the InApp Notification");
                return;
            }
            p(context, this.c, this);
            JSONArray jSONArray = new JSONArray(g0.k(context, this.c, "inApp", "[]"));
            if (jSONArray.length() < 1) {
                return;
            }
            if (this.g != InAppState.DISCARDED) {
                t(jSONArray.getJSONObject(0));
            } else {
                this.i.f(this.c.d(), "InApp Notifications are set to be discarded, dropping the InApp Notification");
            }
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                if (i2 != 0) {
                    jSONArray2.put(jSONArray.get(i2));
                }
            }
            g0.l(sharedPreferencesG.edit().putString(g0.t(this.c, "inApp"), jSONArray2.toString()));
        } catch (Throwable th) {
            this.i.t(this.c.d(), "InApp: Couldn't parse JSON array string from prefs", th);
        }
    }

    private boolean m() {
        z();
        for (String str : this.h) {
            String strI = com.clevertap.android.sdk.s.i();
            if (strI != null && strI.contains(str)) {
                return false;
            }
        }
        return true;
    }

    private static void p(Context context, com.clevertap.android.sdk.n nVar, InAppController inAppController) {
        d0.o(nVar.d(), "checking Pending Notifications");
        List<u> list = l;
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            u uVar = l.get(0);
            l.remove(0);
            new com.clevertap.android.sdk.task.e().post(new g(context, uVar, nVar, inAppController));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(u uVar) {
        boolean zBeforeShow;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.j.post(new d(uVar));
            return;
        }
        if (this.f2510e.h() == null) {
            this.i.s(this.c.d(), "getCoreState().getInAppFCManager() is NULL, not showing " + uVar.g());
            return;
        }
        if (!this.f2510e.h().d(uVar)) {
            this.i.s(this.c.d(), "InApp has been rejected by FC, not showing " + uVar.g());
            w();
            return;
        }
        this.f2510e.h().g(this.d, uVar);
        z zVarG = this.f2509b.g();
        if (zVarG != null) {
            zBeforeShow = zVarG.beforeShow(uVar.h() != null ? j0.f(uVar.h()) : new HashMap<>());
        } else {
            zBeforeShow = true;
        }
        if (zBeforeShow) {
            v(this.d, uVar, this.c, this);
            return;
        }
        this.i.s(this.c.d(), "Application has decided to not show this in-app notification: " + uVar.g());
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(Context context, com.clevertap.android.sdk.n nVar, u uVar, InAppController inAppController) {
        d0.o(nVar.d(), "Running inAppDidDismiss");
        u uVar2 = k;
        if (uVar2 == null || !uVar2.g().equals(uVar.g())) {
            return;
        }
        k = null;
        p(context, nVar, inAppController);
    }

    private void t(JSONObject jSONObject) {
        this.i.f(this.c.d(), "Preparing In-App for display: " + jSONObject.toString());
        com.clevertap.android.sdk.task.a.a(this.c).d("TAG_FEATURE_IN_APPS").d("InappController#prepareNotificationForDisplay", new e(jSONObject));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void v(Context context, u uVar, com.clevertap.android.sdk.n nVar, InAppController inAppController) {
        d0.o(nVar.d(), "Attempting to show next In-App");
        if (!com.clevertap.android.sdk.s.v()) {
            l.add(uVar);
            d0.o(nVar.d(), "Not in foreground, queueing this In App");
            return;
        }
        if (k != null) {
            l.add(uVar);
            d0.o(nVar.d(), "In App already displaying, queueing this In App");
            return;
        }
        if (System.currentTimeMillis() / 1000 > uVar.z()) {
            d0.a("InApp has elapsed its time to live, not showing the InApp");
            return;
        }
        k = uVar;
        CTInAppType cTInAppTypeR = uVar.r();
        Fragment iVar = null;
        switch (h.a[cTInAppTypeR.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                Intent intent = new Intent(context, (Class<?>) InAppNotificationActivity.class);
                intent.putExtra("inApp", uVar);
                Bundle bundle = new Bundle();
                bundle.putParcelable(PaymentConstants.Category.CONFIG, nVar);
                intent.putExtra("configBundle", bundle);
                try {
                    Activity activityH = com.clevertap.android.sdk.s.h();
                    if (activityH == null) {
                        throw new IllegalStateException("Current activity reference not found");
                    }
                    nVar.m().s(nVar.d(), "calling InAppActivity for notification: " + uVar.s());
                    activityH.startActivity(intent);
                    d0.a("Displaying In-App: " + uVar.s());
                } catch (Throwable th) {
                    d0.q("Please verify the integration of your app. It is not setup to support in-app notifications yet.", th);
                }
                break;
            case 11:
                iVar = new com.clevertap.android.sdk.inapp.i();
                break;
            case 12:
                iVar = new k();
                break;
            case 13:
                iVar = new o();
                break;
            case 14:
                iVar = new r();
                break;
            default:
                d0.b(nVar.d(), "Unknown InApp Type found: " + cTInAppTypeR);
                k = null;
                return;
        }
        if (iVar != null) {
            d0.a("Displaying In-App: " + uVar.s());
            try {
                androidx.fragment.app.w wVarM = ((FragmentActivity) com.clevertap.android.sdk.s.h()).getSupportFragmentManager().m();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("inApp", uVar);
                bundle2.putParcelable(PaymentConstants.Category.CONFIG, nVar);
                iVar.setArguments(bundle2);
                wVarM.s(R.animator.fade_in, R.animator.fade_out);
                wVarM.c(R.id.content, iVar, uVar.E());
                d0.o(nVar.d(), "calling InAppFragment " + uVar.g());
                wVarM.h();
            } catch (ClassCastException e2) {
                d0.o(nVar.d(), "Fragment not able to render, please ensure your Activity is an instance of AppCompatActivity" + e2.getMessage());
            } catch (Throwable th2) {
                d0.p(nVar.d(), "Fragment not able to render", th2);
            }
        }
    }

    private void w() {
        if (this.c.o()) {
            return;
        }
        com.clevertap.android.sdk.task.a.a(this.c).d("TAG_FEATURE_IN_APPS").d("InAppController#showInAppNotificationIfAny", new f());
    }

    private void z() {
        if (this.h == null) {
            this.h = new HashSet<>();
            try {
                String strF = e0.h(this.d).f();
                if (strF != null) {
                    for (String str : strF.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                        this.h.add(str.trim());
                    }
                }
            } catch (Throwable unused) {
            }
            this.i.f(this.c.d(), "In-app notifications will not be shown on " + Arrays.toString(this.h.toArray()));
        }
    }

    @Override // com.clevertap.android.sdk.inapp.y
    public void a(Context context, u uVar, Bundle bundle) {
        uVar.b();
        if (this.f2510e.h() != null) {
            this.f2510e.h().f(uVar);
            this.i.s(this.c.d(), "InApp Dismissed: " + uVar.g());
        } else {
            this.i.s(this.c.d(), "Not calling InApp Dismissed: " + uVar.g() + " because InAppFCManager is null");
        }
        try {
            z zVarG = this.f2509b.g();
            if (zVarG != null) {
                HashMap<String, Object> mapF = uVar.h() != null ? j0.f(uVar.h()) : new HashMap<>();
                d0.n("Calling the in-app listener on behalf of " + this.f.r());
                if (bundle != null) {
                    zVarG.onDismissed(mapF, j0.c(bundle));
                } else {
                    zVarG.onDismissed(mapF, null);
                }
            }
        } catch (Throwable th) {
            this.i.t(this.c.d(), "Failed to call the in-app notification listener", th);
        }
        com.clevertap.android.sdk.task.a.a(this.c).d("TAG_FEATURE_IN_APPS").d("InappController#inAppNotificationDidDismiss", new a(context, uVar));
    }

    @Override // com.clevertap.android.sdk.inapp.u.c
    public void b(u uVar) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.j.post(new b(uVar));
            return;
        }
        if (uVar.j() != null) {
            this.i.f(this.c.d(), "Unable to process inapp notification " + uVar.j());
            return;
        }
        this.i.f(this.c.d(), "Notification ready: " + uVar.s());
        r(uVar);
    }

    @Override // com.clevertap.android.sdk.inapp.y
    public void e(u uVar, Bundle bundle) {
        this.a.K(false, uVar, bundle);
    }

    @Override // com.clevertap.android.sdk.inapp.y
    public void g(u uVar, Bundle bundle, HashMap<String, String> map) {
        this.a.K(true, uVar, bundle);
        if (map == null || map.isEmpty() || this.f2509b.f() == null) {
            return;
        }
        this.f2509b.f().onInAppButtonClick(map);
    }

    public void n(Activity activity) {
        if (!m() || k == null || System.currentTimeMillis() / 1000 >= k.z()) {
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        Fragment fragmentQ0 = fragmentActivity.getSupportFragmentManager().q0(new Bundle(), k.E());
        if (com.clevertap.android.sdk.s.h() == null || fragmentQ0 == null) {
            return;
        }
        androidx.fragment.app.w wVarM = fragmentActivity.getSupportFragmentManager().m();
        Bundle bundle = new Bundle();
        bundle.putParcelable("inApp", k);
        bundle.putParcelable(PaymentConstants.Category.CONFIG, this.c);
        fragmentQ0.setArguments(bundle);
        wVarM.s(R.animator.fade_in, R.animator.fade_out);
        wVarM.c(R.id.content, fragmentQ0, k.E());
        d0.o(this.c.d(), "calling InAppFragment " + k.g());
        wVarM.h();
    }

    public void o(Activity activity) {
        if (!m()) {
            StringBuilder sb = new StringBuilder();
            sb.append("In-app notifications will not be shown for this activity (");
            sb.append(activity != null ? activity.getLocalClassName() : "");
            sb.append(")");
            d0.a(sb.toString());
            return;
        }
        if (this.j.a() == null) {
            x(this.d);
            return;
        }
        this.i.s(this.c.d(), "Found a pending inapp runnable. Scheduling it");
        com.clevertap.android.sdk.task.e eVar = this.j;
        eVar.postDelayed(eVar.a(), 200L);
        this.j.b(null);
    }

    public void q() {
        this.g = InAppState.DISCARDED;
        this.i.s(this.c.d(), "InAppState is DISCARDED");
    }

    public void u() {
        this.g = InAppState.RESUMED;
        this.i.s(this.c.d(), "InAppState is RESUMED");
        this.i.s(this.c.d(), "Resuming InApps by calling showInAppNotificationIfAny()");
        w();
    }

    public void x(Context context) {
        if (this.c.o()) {
            return;
        }
        com.clevertap.android.sdk.task.a.a(this.c).d("TAG_FEATURE_IN_APPS").d("InappController#showNotificationIfAvailable", new c(context));
    }

    public void y() {
        this.g = InAppState.SUSPENDED;
        this.i.s(this.c.d(), "InAppState is SUSPENDED");
    }
}
