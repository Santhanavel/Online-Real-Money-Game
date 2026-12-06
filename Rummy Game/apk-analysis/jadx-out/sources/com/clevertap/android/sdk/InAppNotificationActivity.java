package com.clevertap.android.sdk;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.clevertap.android.sdk.inapp.CTInAppType;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class InAppNotificationActivity extends FragmentActivity implements com.clevertap.android.sdk.inapp.y {
    private static boolean d = false;
    private n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.clevertap.android.sdk.inapp.u f2463b;
    private WeakReference<com.clevertap.android.sdk.inapp.y> c;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Bundle bundle = new Bundle();
            bundle.putString("wzrk_id", InAppNotificationActivity.this.f2463b.g());
            bundle.putString("wzrk_c2a", InAppNotificationActivity.this.f2463b.f().get(0).g());
            InAppNotificationActivity.this.j(bundle, null);
            String strA = InAppNotificationActivity.this.f2463b.f().get(0).a();
            if (strA != null) {
                InAppNotificationActivity.this.m(strA, bundle);
            } else {
                InAppNotificationActivity.this.k(bundle);
            }
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Bundle bundle = new Bundle();
            bundle.putString("wzrk_id", InAppNotificationActivity.this.f2463b.g());
            bundle.putString("wzrk_c2a", InAppNotificationActivity.this.f2463b.f().get(1).g());
            InAppNotificationActivity.this.j(bundle, null);
            String strA = InAppNotificationActivity.this.f2463b.f().get(1).a();
            if (strA != null) {
                InAppNotificationActivity.this.m(strA, bundle);
            } else {
                InAppNotificationActivity.this.k(bundle);
            }
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Bundle bundle = new Bundle();
            bundle.putString("wzrk_id", InAppNotificationActivity.this.f2463b.g());
            bundle.putString("wzrk_c2a", InAppNotificationActivity.this.f2463b.f().get(0).g());
            InAppNotificationActivity.this.j(bundle, null);
            String strA = InAppNotificationActivity.this.f2463b.f().get(0).a();
            if (strA != null) {
                InAppNotificationActivity.this.m(strA, bundle);
            } else {
                InAppNotificationActivity.this.k(bundle);
            }
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Bundle bundle = new Bundle();
            bundle.putString("wzrk_id", InAppNotificationActivity.this.f2463b.g());
            bundle.putString("wzrk_c2a", InAppNotificationActivity.this.f2463b.f().get(1).g());
            InAppNotificationActivity.this.j(bundle, null);
            String strA = InAppNotificationActivity.this.f2463b.f().get(1).a();
            if (strA != null) {
                InAppNotificationActivity.this.m(strA, bundle);
            } else {
                InAppNotificationActivity.this.k(bundle);
            }
        }
    }

    class e implements DialogInterface.OnClickListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            Bundle bundle = new Bundle();
            bundle.putString("wzrk_id", InAppNotificationActivity.this.f2463b.g());
            bundle.putString("wzrk_c2a", InAppNotificationActivity.this.f2463b.f().get(2).g());
            InAppNotificationActivity.this.j(bundle, null);
            String strA = InAppNotificationActivity.this.f2463b.f().get(2).a();
            if (strA != null) {
                InAppNotificationActivity.this.m(strA, bundle);
            } else {
                InAppNotificationActivity.this.k(bundle);
            }
        }
    }

    static /* synthetic */ class f {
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
                a[CTInAppType.CTInAppTypeInterstitial.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[CTInAppType.CTInAppTypeHalfInterstitial.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[CTInAppType.CTInAppTypeCoverImageOnly.ordinal()] = 7;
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
                a[CTInAppType.CTInAppTypeAlert.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private com.clevertap.android.sdk.inapp.b i() {
        AlertDialog alertDialogCreate;
        CTInAppType cTInAppTypeR = this.f2463b.r();
        switch (f.a[cTInAppTypeR.ordinal()]) {
            case 1:
                return new com.clevertap.android.sdk.inapp.h();
            case 2:
                return new com.clevertap.android.sdk.inapp.l();
            case 3:
                return new com.clevertap.android.sdk.inapp.j();
            case 4:
                return new com.clevertap.android.sdk.inapp.m();
            case 5:
                return new com.clevertap.android.sdk.inapp.s();
            case 6:
                return new com.clevertap.android.sdk.inapp.p();
            case 7:
                return new com.clevertap.android.sdk.inapp.n();
            case 8:
                return new com.clevertap.android.sdk.inapp.t();
            case 9:
                return new com.clevertap.android.sdk.inapp.q();
            case 10:
                if (this.f2463b.f().size() > 0) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        alertDialogCreate = new AlertDialog.Builder(this, R.style.Theme.Material.Light.Dialog.Alert).setCancelable(false).setTitle(this.f2463b.A()).setMessage(this.f2463b.v()).setPositiveButton(this.f2463b.f().get(0).g(), new a()).create();
                        if (this.f2463b.f().size() == 2) {
                            alertDialogCreate.setButton(-2, this.f2463b.f().get(1).g(), new b());
                        }
                    } else {
                        alertDialogCreate = new AlertDialog.Builder(this).setCancelable(false).setTitle(this.f2463b.A()).setMessage(this.f2463b.v()).setPositiveButton(this.f2463b.f().get(0).g(), new c()).create();
                        if (this.f2463b.f().size() == 2) {
                            alertDialogCreate.setButton(-2, this.f2463b.f().get(1).g(), new d());
                        }
                    }
                    if (this.f2463b.f().size() > 2) {
                        alertDialogCreate.setButton(-3, this.f2463b.f().get(2).g(), new e());
                    }
                } else {
                    alertDialogCreate = null;
                }
                if (alertDialogCreate == null) {
                    this.a.m().e("InAppNotificationActivity: Alert Dialog is null, not showing Alert InApp");
                    return null;
                }
                alertDialogCreate.show();
                d = true;
                l(null);
                return null;
            default:
                this.a.m().r("InAppNotificationActivity: Unhandled InApp Type: " + cTInAppTypeR);
                return null;
        }
    }

    private String n() {
        return this.a.d() + ":CT_INAPP_CONTENT_FRAGMENT";
    }

    @Override // com.clevertap.android.sdk.inapp.y
    public void a(Context context, com.clevertap.android.sdk.inapp.u uVar, Bundle bundle) {
        k(bundle);
    }

    @Override // com.clevertap.android.sdk.inapp.y
    public void e(com.clevertap.android.sdk.inapp.u uVar, Bundle bundle) {
        l(bundle);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    @Override // com.clevertap.android.sdk.inapp.y
    public void g(com.clevertap.android.sdk.inapp.u uVar, Bundle bundle, HashMap<String, String> map) {
        j(bundle, map);
    }

    void j(Bundle bundle, HashMap<String, String> map) {
        com.clevertap.android.sdk.inapp.y yVarO = o();
        if (yVarO != null) {
            yVarO.g(this.f2463b, bundle, map);
        }
    }

    void k(Bundle bundle) {
        if (d) {
            d = false;
        }
        finish();
        com.clevertap.android.sdk.inapp.y yVarO = o();
        if (yVarO == null || getBaseContext() == null) {
            return;
        }
        yVarO.a(getBaseContext(), this.f2463b, bundle);
    }

    void l(Bundle bundle) {
        com.clevertap.android.sdk.inapp.y yVarO = o();
        if (yVarO != null) {
            yVarO.e(this.f2463b, bundle);
        }
    }

    void m(String str, Bundle bundle) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str.replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "").replace("\r", ""))));
        } catch (Throwable unused) {
        }
        k(bundle);
    }

    com.clevertap.android.sdk.inapp.y o() {
        com.clevertap.android.sdk.inapp.y yVar;
        try {
            yVar = this.c.get();
        } catch (Throwable unused) {
            yVar = null;
        }
        if (yVar == null) {
            this.a.m().s(this.a.d(), "InAppActivityListener is null for notification: " + this.f2463b.s());
        }
        return yVar;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        finish();
        k(null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = getResources().getConfiguration().orientation;
        if (i == 2) {
            getWindow().addFlags(1024);
        }
        try {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                throw new IllegalArgumentException();
            }
            this.f2463b = (com.clevertap.android.sdk.inapp.u) extras.getParcelable("inApp");
            Bundle bundle2 = extras.getBundle("configBundle");
            if (bundle2 != null) {
                this.a = (n) bundle2.getParcelable(PaymentConstants.Category.CONFIG);
            }
            p(CleverTapAPI.s0(this, this.a).P().k());
            com.clevertap.android.sdk.inapp.u uVar = this.f2463b;
            if (uVar == null) {
                finish();
                return;
            }
            if (uVar.P() && !this.f2463b.O()) {
                if (i == 2) {
                    d0.a("App in Landscape, dismissing portrait InApp Notification");
                    finish();
                    k(null);
                    return;
                }
                d0.a("App in Portrait, displaying InApp Notification anyway");
            }
            if (!this.f2463b.P() && this.f2463b.O()) {
                if (i == 1) {
                    d0.a("App in Portrait, dismissing landscape InApp Notification");
                    finish();
                    k(null);
                    return;
                }
                d0.a("App in Landscape, displaying InApp Notification anyway");
            }
            if (bundle != null) {
                if (d) {
                    i();
                    return;
                }
                return;
            }
            com.clevertap.android.sdk.inapp.b bVarI = i();
            if (bVarI != null) {
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable("inApp", this.f2463b);
                bundle3.putParcelable(PaymentConstants.Category.CONFIG, this.a);
                bVarI.setArguments(bundle3);
                androidx.fragment.app.w wVarM = getSupportFragmentManager().m();
                wVarM.s(R.animator.fade_in, R.animator.fade_out);
                wVarM.c(R.id.content, bVarI, n());
                wVarM.h();
            }
        } catch (Throwable th) {
            d0.q("Cannot find a valid notification bundle to show!", th);
            finish();
        }
    }

    void p(com.clevertap.android.sdk.inapp.y yVar) {
        this.c = new WeakReference<>(yVar);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        super.setTheme(R.style.Theme.Translucent.NoTitleBar);
    }
}
