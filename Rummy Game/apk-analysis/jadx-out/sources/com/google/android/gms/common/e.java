package com.google.android.gms.common;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.base.R$drawable;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.p1;
import com.google.android.gms.common.api.internal.u1;
import com.google.android.gms.common.api.internal.zabx;
import com.google.android.gms.common.internal.j0;
import com.google.android.gms.common.util.j;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class e extends f {
    private String c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f3557e = new Object();
    private static final e f = new e();
    public static final int d = f.a;

    public static e r() {
        return f;
    }

    final void A(Context context) {
        new m(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean B(Activity activity, com.google.android.gms.common.api.internal.i iVar, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogV = v(activity, i, j0.d(iVar, d(activity, i, "d"), 2), onCancelListener);
        if (dialogV == null) {
            return false;
        }
        y(activity, dialogV, GooglePlayServicesUtil.GMS_ERROR_DIALOG, onCancelListener);
        return true;
    }

    public final boolean C(Context context, b bVar, int i) {
        PendingIntent pendingIntentQ;
        if (com.google.android.gms.common.l.a.a(context) || (pendingIntentQ = q(context, bVar)) == null) {
            return false;
        }
        z(context, bVar.G(), null, p1.c.a.c.b.d.e.a(context, 0, GoogleApiActivity.a(context, pendingIntentQ, i, true), p1.c.a.c.b.d.e.a | 134217728));
        return true;
    }

    @Override // com.google.android.gms.common.f
    public Intent d(Context context, int i, String str) {
        return super.d(context, i, str);
    }

    @Override // com.google.android.gms.common.f
    public PendingIntent e(Context context, int i, int i2) {
        return super.e(context, i, i2);
    }

    @Override // com.google.android.gms.common.f
    public final String g(int i) {
        return super.g(i);
    }

    @Override // com.google.android.gms.common.f
    public int i(Context context) {
        return super.i(context);
    }

    @Override // com.google.android.gms.common.f
    public int j(Context context, int i) {
        return super.j(context, i);
    }

    @Override // com.google.android.gms.common.f
    public final boolean m(int i) {
        return super.m(i);
    }

    public Dialog o(Activity activity, int i, int i2) {
        return p(activity, i, i2, null);
    }

    public Dialog p(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return v(activity, i, j0.b(activity, d(activity, i, "d"), i2), onCancelListener);
    }

    public PendingIntent q(Context context, b bVar) {
        return bVar.T() ? bVar.L() : e(context, bVar.G(), 0);
    }

    public Task<Void> s(Activity activity) {
        int i = d;
        com.google.android.gms.common.internal.r.f("makeGooglePlayServicesAvailable must be called from the main thread");
        int iJ = j(activity, i);
        if (iJ == 0) {
            return com.google.android.gms.tasks.h.f(null);
        }
        u1 u1VarT = u1.t(activity);
        u1VarT.s(new b(iJ, null), 0);
        return u1VarT.u();
    }

    public boolean t(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogP = p(activity, i, i2, onCancelListener);
        if (dialogP == null) {
            return false;
        }
        y(activity, dialogP, GooglePlayServicesUtil.GMS_ERROR_DIALOG, onCancelListener);
        return true;
    }

    public void u(Context context, int i) {
        z(context, i, null, f(context, i, 0, "n"));
    }

    final Dialog v(Context context, int i, j0 j0Var, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(com.google.android.gms.common.internal.f0.d(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strC = com.google.android.gms.common.internal.f0.c(context, i);
        if (strC != null) {
            builder.setPositiveButton(strC, j0Var);
        }
        String strG = com.google.android.gms.common.internal.f0.g(context, i);
        if (strG != null) {
            builder.setTitle(strG);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i)), new IllegalArgumentException());
        return builder.create();
    }

    public final Dialog w(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(com.google.android.gms.common.internal.f0.d(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        y(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final zabx x(Context context, p1 p1Var) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        zabx zabxVar = new zabx(p1Var);
        context.registerReceiver(zabxVar, intentFilter);
        zabxVar.a(context);
        if (l(context, "com.google.android.gms")) {
            return zabxVar;
        }
        p1Var.a();
        zabxVar.b();
        return null;
    }

    final void y(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                i.u(dialog, onCancelListener).t(((FragmentActivity) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        c.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @TargetApi(20)
    final void z(Context context, int i, String str, PendingIntent pendingIntent) {
        int i2;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i), null), new IllegalArgumentException());
        if (i == 18) {
            A(context);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strF = com.google.android.gms.common.internal.f0.f(context, i);
        String strE = com.google.android.gms.common.internal.f0.e(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        com.google.android.gms.common.internal.r.k(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        androidx.core.app.i.e eVar = new androidx.core.app.i.e(context);
        eVar.E(true);
        eVar.i(true);
        eVar.r(strF);
        androidx.core.app.i.c cVar = new androidx.core.app.i.c();
        cVar.h(strE);
        eVar.R(cVar);
        if (j.d(context)) {
            com.google.android.gms.common.internal.r.n(com.google.android.gms.common.util.m.e());
            eVar.N(context.getApplicationInfo().icon);
            eVar.I(2);
            if (j.e(context)) {
                eVar.a(R$drawable.common_full_open_on_phone, resources.getString(com.google.android.gms.base.R$string.common_open_on_phone), pendingIntent);
            } else {
                eVar.p(pendingIntent);
            }
        } else {
            eVar.N(R.drawable.stat_sys_warning);
            eVar.T(resources.getString(com.google.android.gms.base.R$string.common_google_play_services_notification_ticker));
            eVar.Y(System.currentTimeMillis());
            eVar.p(pendingIntent);
            eVar.q(strE);
        }
        if (com.google.android.gms.common.util.m.h()) {
            com.google.android.gms.common.internal.r.n(com.google.android.gms.common.util.m.h());
            synchronized (f3557e) {
                str2 = this.c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String strB = com.google.android.gms.common.internal.f0.b(context);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", strB, 4));
                } else if (!strB.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(strB);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVar.l(str2);
        }
        Notification notificationD = eVar.d();
        if (i == 1 || i == 2 || i == 3) {
            g.sCanceledAvailabilityNotification.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationD);
    }
}
