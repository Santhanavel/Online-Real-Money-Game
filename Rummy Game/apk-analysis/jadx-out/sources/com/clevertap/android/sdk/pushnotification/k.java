package com.clevertap.android.sdk.pushnotification;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.clevertap.android.sdk.AnalyticsManager;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.db.DBAdapter;
import com.clevertap.android.sdk.e0;
import com.clevertap.android.sdk.g0;
import com.clevertap.android.sdk.j0;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.pushnotification.amp.CTBackgroundJobService;
import com.clevertap.android.sdk.r;
import com.clevertap.android.sdk.u;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushClient;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PushProviders.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements com.clevertap.android.sdk.pushnotification.c {
    private final AnalyticsManager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.clevertap.android.sdk.db.a f2625e;
    private final n f;
    private final Context g;
    private final com.clevertap.android.sdk.validation.d i;
    private CleverTapAPI.p k;
    private final ArrayList<PushConstants.PushType> a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.clevertap.android.sdk.pushnotification.b> f2624b = new ArrayList<>();
    private final ArrayList<PushConstants.PushType> c = new ArrayList<>();
    private com.clevertap.android.sdk.pushnotification.f h = new com.clevertap.android.sdk.pushnotification.d();
    private final Object j = new Object();

    /* JADX INFO: compiled from: PushProviders.java */
    class a implements Callable<Void> {
        final /* synthetic */ Bundle a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2626b;
        final /* synthetic */ int c;

        a(Bundle bundle, Context context, int i) {
            this.a = bundle;
            this.f2626b = context;
            this.c = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            try {
                String string = this.a.getString("extras_from");
                if (string == null || !string.equals("PTReceiver")) {
                    k.this.f.m().f(k.this.f.d(), "Handling notification: " + this.a.toString());
                    if (this.a.getString("wzrk_pid") != null && k.this.f2625e.c(this.f2626b).x(this.a.getString("wzrk_pid"))) {
                        k.this.f.m().f(k.this.f.d(), "Push Notification already rendered, not showing again");
                        return null;
                    }
                    String strG = k.this.h.g(this.a);
                    if (strG == null) {
                        strG = "";
                    }
                    if (strG.isEmpty()) {
                        k.this.f.m().s(k.this.f.d(), "Push notification message is empty, not rendering");
                        k.this.f2625e.c(this.f2626b).L();
                        String string2 = this.a.getString("pf", "");
                        if (!TextUtils.isEmpty(string2)) {
                            k.this.c0(this.f2626b, Integer.parseInt(string2));
                        }
                        return null;
                    }
                    if (k.this.h.e(this.a, this.f2626b).isEmpty()) {
                        String str = this.f2626b.getApplicationInfo().name;
                    }
                }
                k.this.a0(this.f2626b, this.a, this.c);
            } catch (Throwable th) {
                k.this.f.m().g(k.this.f.d(), "Couldn't render notification: ", th);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: PushProviders.java */
    class b implements Callable<Void> {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PushConstants.PushType f2627b;

        b(String str, PushConstants.PushType pushType) {
            this.a = str;
            this.f2627b = pushType;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (k.this.r(this.a, this.f2627b)) {
                return null;
            }
            String tokenPrefKey = this.f2627b.getTokenPrefKey();
            if (TextUtils.isEmpty(tokenPrefKey)) {
                return null;
            }
            g0.r(k.this.g, g0.t(k.this.f, tokenPrefKey), this.a);
            k.this.f.y("PushProvider", this.f2627b + "Cached New Token successfully " + this.a);
            return null;
        }
    }

    /* JADX INFO: compiled from: PushProviders.java */
    class c implements Callable<Void> {
        final /* synthetic */ Bundle a;

        c(Bundle bundle) {
            this.a = bundle;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            String string = this.a.getString("nm");
            if (string == null) {
                string = "";
            }
            if (string.isEmpty()) {
                k.this.f.m().s(k.this.f.d(), "Push notification message is empty, not rendering");
                k.this.f2625e.c(k.this.g).L();
                String string2 = this.a.getString("pf", "");
                if (TextUtils.isEmpty(string2)) {
                    return null;
                }
                k kVar = k.this;
                kVar.c0(kVar.g, Integer.parseInt(string2));
                return null;
            }
            String string3 = this.a.getString("wzrk_pid");
            String string4 = this.a.getString("wzrk_ttl", ((System.currentTimeMillis() + 345600000) / 1000) + "");
            long j = Long.parseLong(string4);
            DBAdapter dBAdapterC = k.this.f2625e.c(k.this.g);
            k.this.f.m().r("Storing Push Notification..." + string3 + " - with ttl - " + string4);
            dBAdapterC.K(string3, j);
            return null;
        }
    }

    /* JADX INFO: compiled from: PushProviders.java */
    class d implements Callable<Void> {
        final /* synthetic */ Context a;

        d(Context context) {
            this.a = context;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (Build.VERSION.SDK_INT >= 21) {
                k.this.f.m().r("Creating job");
                k.this.u(this.a);
                return null;
            }
            k.this.f.m().r("Resetting alarm");
            k.this.V(this.a);
            return null;
        }
    }

    /* JADX INFO: compiled from: PushProviders.java */
    class e implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JobParameters f2630b;

        e(Context context, JobParameters jobParameters) {
            this.a = context;
            this.f2630b = jobParameters;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (!k.this.J()) {
                d0.o(k.this.f.d(), "Token is not present, not running the Job");
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(11);
            int i2 = calendar.get(12);
            if (k.this.K(k.this.O("22:00"), k.this.O("06:00"), k.this.O(i + Constants.COLON_SEPARATOR + i2))) {
                d0.o(k.this.f.d(), "Job Service won't run in default DND hours");
                return null;
            }
            long jE = k.this.f2625e.c(this.a).E();
            if (jE == 0 || jE > System.currentTimeMillis() - 86400000) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("bk", 1);
                    k.this.d.V(jSONObject);
                    int i3 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
                    if (this.f2630b == null) {
                        int iF = k.this.F(this.a);
                        AlarmManager alarmManager = (AlarmManager) this.a.getSystemService("alarm");
                        Intent intent = new Intent("com.clevertap.BG_EVENT");
                        intent.setPackage(this.a.getPackageName());
                        PendingIntent service = PendingIntent.getService(this.a, k.this.f.d().hashCode(), intent, i3);
                        if (alarmManager != null) {
                            alarmManager.cancel(service);
                        }
                        Intent intent2 = new Intent("com.clevertap.BG_EVENT");
                        intent2.setPackage(this.a.getPackageName());
                        PendingIntent service2 = PendingIntent.getService(this.a, k.this.f.d().hashCode(), intent2, i3);
                        if (alarmManager != null && iF != -1) {
                            long j = ((long) iF) * 60000;
                            alarmManager.setInexactRepeating(2, SystemClock.elapsedRealtime() + j, j, service2);
                        }
                    }
                } catch (JSONException unused) {
                    d0.n("Unable to raise background Ping event");
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: PushProviders.java */
    class f implements Callable<Void> {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (Build.VERSION.SDK_INT >= 21) {
                k kVar = k.this;
                kVar.u(kVar.g);
                return null;
            }
            k kVar2 = k.this;
            kVar2.t(kVar2.g);
            return null;
        }
    }

    /* JADX INFO: compiled from: PushProviders.java */
    class g implements Callable<Void> {
        g() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            k.this.S();
            k.this.T();
            return null;
        }
    }

    /* JADX INFO: compiled from: PushProviders.java */
    static /* synthetic */ class h {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PushConstants.PushType.values().length];
            a = iArr;
            try {
                iArr[PushConstants.PushType.FCM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PushConstants.PushType.XPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[PushConstants.PushType.HPS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[PushConstants.PushType.BPS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[PushConstants.PushType.ADM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private k(Context context, n nVar, com.clevertap.android.sdk.db.a aVar, com.clevertap.android.sdk.validation.d dVar, AnalyticsManager analyticsManager) {
        this.g = context;
        this.f = nVar;
        this.f2625e = aVar;
        this.i = dVar;
        this.d = analyticsManager;
        I();
    }

    private void A() {
        for (PushConstants.PushType pushType : j.c(this.f.g())) {
            String messagingSDKClassName = pushType.getMessagingSDKClassName();
            try {
                Class.forName(messagingSDKClassName);
                this.a.add(pushType);
                this.f.y("PushProvider", "SDK Class Available :" + messagingSDKClassName);
            } catch (Exception e2) {
                this.f.y("PushProvider", "SDK class Not available " + messagingSDKClassName + " Exception:" + e2.getClass().getName());
            }
        }
    }

    private static JobInfo E(int i, JobScheduler jobScheduler) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            if (jobInfo.getId() == i) {
                return jobInfo;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F(Context context) {
        return g0.c(context, "pf", 240);
    }

    private void H() {
        A();
        y(v());
        z();
    }

    private void I() {
        if (!this.f.p() || this.f.o()) {
            return;
        }
        com.clevertap.android.sdk.task.a.a(this.f).c().d("createOrResetJobScheduler", new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean K(Date date, Date date2, Date date3) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date3);
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTime(date2);
        if (date2.compareTo(date) < 0) {
            if (calendar2.compareTo(calendar3) < 0) {
                calendar2.add(5, 1);
            }
            calendar3.add(5, 1);
        }
        return calendar2.compareTo(calendar) >= 0 && calendar2.compareTo(calendar3) < 0;
    }

    private boolean L(com.clevertap.android.sdk.pushnotification.b bVar) {
        if (40400 < bVar.minSDKSupportVersionCode()) {
            this.f.y("PushProvider", "Provider: %s version %s does not match the SDK version %s. Make sure all CleverTap dependencies are the same version.");
            return false;
        }
        int i = h.a[bVar.getPushType().ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            if (bVar.getPlatform() != 1) {
                this.f.y("PushProvider", "Invalid Provider: " + bVar.getClass() + " delivery is only available for Android platforms." + bVar.getPushType());
                return false;
            }
        } else if (i == 5 && bVar.getPlatform() != 2) {
            this.f.y("PushProvider", "Invalid Provider: " + bVar.getClass() + " ADM delivery is only available for Amazon platforms." + bVar.getPushType());
            return false;
        }
        return true;
    }

    public static k M(Context context, n nVar, com.clevertap.android.sdk.db.a aVar, com.clevertap.android.sdk.validation.d dVar, AnalyticsManager analyticsManager, r rVar) {
        k kVar = new k(context, nVar, aVar, dVar, analyticsManager);
        kVar.H();
        rVar.q(kVar);
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Date O(String str) {
        try {
            return new SimpleDateFormat("HH:mm", Locale.US).parse(str);
        } catch (ParseException unused) {
            return new Date(0L);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void Q(String str, boolean z, PushConstants.PushType pushType) {
        if (pushType == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = D(pushType);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.j) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String str2 = z ? MiPushClient.COMMAND_REGISTER : MiPushClient.COMMAND_UNREGISTER;
            try {
                jSONObject2.put(PaymentConstants.LogCategory.ACTION, str2);
                jSONObject2.put("id", str);
                jSONObject2.put("type", pushType.getType());
                jSONObject.put(Labels.Device.DATA, jSONObject2);
                this.f.m().s(this.f.d(), pushType + str2 + " device token " + str);
                this.d.U(jSONObject);
            } catch (Throwable th) {
                this.f.m().t(this.f.d(), pushType + str2 + " device token failed", th);
            }
        }
    }

    private void R() {
        com.clevertap.android.sdk.task.a.a(this.f).a().d("PushProviders#refreshAllTokens", new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        for (com.clevertap.android.sdk.pushnotification.b bVar : this.f2624b) {
            try {
                bVar.requestToken();
            } catch (Throwable th) {
                this.f.z("PushProvider", "Token Refresh error " + bVar, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        for (PushConstants.PushType pushType : this.c) {
            try {
                Q(D(pushType), true, pushType);
            } catch (Throwable th) {
                this.f.z("PushProvider", "Token Refresh error " + pushType, th);
            }
        }
    }

    private void U(String str, PushConstants.PushType pushType) {
        Q(str, true, pushType);
        s(str, pushType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(Context context) {
        if (F(context) <= 0) {
            Z(context);
        } else {
            Z(context);
            t(context);
        }
    }

    private void X(Context context, int i) {
        g0.o(context, "pf", i);
    }

    private void Z(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent intent = new Intent("com.clevertap.BG_EVENT");
        intent.setPackage(context.getPackageName());
        PendingIntent service = PendingIntent.getService(context, this.f.d().hashCode(), intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        if (alarmManager == null || service == null) {
            return;
        }
        alarmManager.cancel(service);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.core.app.i$e] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.clevertap.android.sdk.pushnotification.f] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void a0(Context context, Bundle bundle, int i) {
        int iO;
        ?? Equals;
        String str;
        androidx.core.app.i.e eVar;
        String string;
        int i2;
        int iHashCode = i;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            this.f.m().f(this.f.d(), "Unable to render notification, Notification Manager is null.");
            return;
        }
        String string2 = bundle.getString("wzrk_cid", "");
        boolean z = Build.VERSION.SDK_INT >= 26;
        if (Build.VERSION.SDK_INT >= 26) {
            if (string2.isEmpty()) {
                i2 = 8;
                string = bundle.toString();
            } else if (notificationManager.getNotificationChannel(string2) == null) {
                i2 = 9;
                string = string2;
            } else {
                string = "";
                i2 = -1;
            }
            if (i2 != -1) {
                com.clevertap.android.sdk.validation.b bVarB = com.clevertap.android.sdk.validation.c.b(512, i2, string);
                this.f.m().f(this.f.d(), bVarB.b());
                this.i.b(bVarB);
                return;
            }
        }
        try {
            String strJ = e0.h(context).j();
            if (strJ == null) {
                throw new IllegalArgumentException();
            }
            iO = context.getResources().getIdentifier(strJ, "drawable", context.getPackageName());
            if (iO == 0) {
                throw new IllegalArgumentException();
            }
            this.h.c(iO, context);
            String string3 = bundle.getString("pr");
            if (string3 != null) {
                Equals = string3.equals("high");
                if (string3.equals("max")) {
                    Equals = 2;
                }
            } else {
                Equals = 0;
            }
            if (iHashCode == -1000) {
                try {
                    Object objD = this.h.d(bundle);
                    if (objD != null) {
                        if (objD instanceof Number) {
                            iHashCode = ((Number) objD).intValue();
                        } else {
                            if (objD instanceof String) {
                                try {
                                    iHashCode = Integer.parseInt(objD.toString());
                                    str = "";
                                    try {
                                        this.f.m().s(this.f.d(), "Converting collapse_key: " + objD + " to notificationId int: " + iHashCode);
                                    } catch (NumberFormatException unused) {
                                        try {
                                            iHashCode = objD.toString().hashCode();
                                            this.f.m().s(this.f.d(), "Converting collapse_key: " + objD + " to notificationId int: " + iHashCode);
                                        } catch (NumberFormatException unused2) {
                                        }
                                    }
                                } catch (NumberFormatException unused3) {
                                    str = "";
                                }
                            }
                            iHashCode = Math.abs(iHashCode);
                            this.f.m().f(this.f.d(), "Creating the notification id: " + iHashCode + " from collapse_key: " + objD);
                        }
                        str = "";
                        iHashCode = Math.abs(iHashCode);
                        this.f.m().f(this.f.d(), "Creating the notification id: " + iHashCode + " from collapse_key: " + objD);
                    } else {
                        str = "";
                    }
                } catch (NumberFormatException unused4) {
                }
            } else {
                str = "";
                this.f.m().f(this.f.d(), "Have user provided notificationId: " + iHashCode + " won't use collapse_key (if any) as basis for notificationId");
            }
            if (iHashCode == -1000) {
                iHashCode = (int) (Math.random() * 100.0d);
                this.f.m().f(this.f.d(), "Setting random notificationId: " + iHashCode);
            }
            int i3 = iHashCode;
            Uri defaultUri = null;
            if (z) {
                eVar = new androidx.core.app.i.e(context, string2);
                String string4 = bundle.getString("wzrk_bi", null);
                if (string4 != null) {
                    try {
                        int i4 = Integer.parseInt(string4);
                        if (i4 >= 0) {
                            eVar.j(i4);
                        }
                    } catch (Throwable unused5) {
                    }
                }
                String string5 = bundle.getString("wzrk_bc", null);
                if (string5 != null) {
                    try {
                        int i5 = Integer.parseInt(string5);
                        if (i5 >= 0) {
                            eVar.F(i5);
                        }
                    } catch (Throwable unused6) {
                    }
                }
            } else {
                eVar = new androidx.core.app.i.e(context);
            }
            ?? r13 = eVar;
            r13.I(Equals);
            try {
                if (bundle.containsKey("wzrk_sound")) {
                    Object obj = bundle.get("wzrk_sound");
                    if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                        defaultUri = RingtoneManager.getDefaultUri(2);
                    } else if (obj instanceof String) {
                        String strSubstring = (String) obj;
                        if (strSubstring.equals("true")) {
                            defaultUri = RingtoneManager.getDefaultUri(2);
                        } else if (!strSubstring.isEmpty()) {
                            if (strSubstring.contains(".mp3") || strSubstring.contains(".ogg") || strSubstring.contains(".wav")) {
                                strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
                            }
                            defaultUri = Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + strSubstring);
                        }
                    }
                    if (defaultUri != null) {
                        r13.Q(defaultUri);
                    }
                }
            } catch (Throwable th) {
                this.f.m().g(this.f.d(), "Could not process sound parameter", th);
            }
            this.h.a(bundle, context, r13, this.f, i3);
            Notification notificationD = r13.d();
            notificationManager.notify(i3, notificationD);
            this.f.m().f(this.f.d(), "Rendered notification: " + notificationD.toString());
            String string6 = bundle.getString("extras_from");
            if (string6 == null || !string6.equals("PTReceiver")) {
                StringBuilder sb = new StringBuilder();
                sb.append((System.currentTimeMillis() + 345600000) / 1000);
                String str2 = str;
                sb.append(str2);
                String string7 = bundle.getString("wzrk_ttl", sb.toString());
                long j = Long.parseLong(string7);
                String string8 = bundle.getString("wzrk_pid");
                DBAdapter dBAdapterC = this.f2625e.c(context);
                this.f.m().r("Storing Push Notification..." + string8 + " - with ttl - " + string7);
                dBAdapterC.K(string8, j);
                if ("true".equals(bundle.getString("wzrk_rnv", str2))) {
                    this.d.P(bundle);
                    return;
                }
                com.clevertap.android.sdk.validation.b bVarB2 = com.clevertap.android.sdk.validation.c.b(512, 10, bundle.toString());
                this.f.m().e(bVarB2.b());
                this.i.b(bVarB2);
            }
        } catch (Throwable unused7) {
            iO = u.o(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(String str, PushConstants.PushType pushType) {
        boolean z = (TextUtils.isEmpty(str) || pushType == null || !str.equalsIgnoreCase(D(pushType))) ? false : true;
        if (pushType != null) {
            this.f.y("PushProvider", pushType + "Token Already available value: " + z);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(Context context) {
        int iF = F(context);
        if (iF > 0) {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.clevertap.BG_EVENT");
            intent.setPackage(context.getPackageName());
            PendingIntent service = PendingIntent.getService(context, this.f.d().hashCode(), intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
            if (alarmManager != null) {
                alarmManager.setInexactRepeating(2, SystemClock.elapsedRealtime(), 60000 * ((long) iF), service);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void u(Context context) {
        int iC = g0.c(context, "pfjobid", -1);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (Build.VERSION.SDK_INT < 26) {
            if (iC >= 0) {
                jobScheduler.cancel(iC);
                g0.o(context, "pfjobid", -1);
            }
            this.f.m().f(this.f.d(), "Push Amplification feature is not supported below Oreo");
            return;
        }
        if (jobScheduler == null) {
            return;
        }
        int iF = F(context);
        if (iC >= 0 || iF >= 0) {
            if (iF < 0) {
                jobScheduler.cancel(iC);
                g0.o(context, "pfjobid", -1);
                return;
            }
            ComponentName componentName = new ComponentName(context, (Class<?>) CTBackgroundJobService.class);
            boolean z = iC < 0 && iF > 0;
            JobInfo jobInfoE = E(iC, jobScheduler);
            if (jobInfoE != null && jobInfoE.getIntervalMillis() != ((long) iF) * 60000) {
                jobScheduler.cancel(iC);
                g0.o(context, "pfjobid", -1);
                z = true;
            }
            if (z) {
                int iHashCode = this.f.d().hashCode();
                JobInfo.Builder builder = new JobInfo.Builder(iHashCode, componentName);
                builder.setRequiredNetworkType(1);
                builder.setRequiresCharging(false);
                builder.setPeriodic(((long) iF) * 60000, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                builder.setRequiresBatteryNotLow(true);
                if (j0.r(context, "android.permission.RECEIVE_BOOT_COMPLETED")) {
                    builder.setPersisted(true);
                }
                if (jobScheduler.schedule(builder.build()) != 1) {
                    d0.b(this.f.d(), "Job not scheduled - " + iHashCode);
                    return;
                }
                d0.b(this.f.d(), "Job scheduled - " + iHashCode);
                g0.o(context, "pfjobid", iHashCode);
            }
        }
    }

    private List<com.clevertap.android.sdk.pushnotification.b> v() {
        com.clevertap.android.sdk.pushnotification.b bVar;
        Exception e2;
        ArrayList arrayList = new ArrayList();
        Iterator<PushConstants.PushType> it = this.a.iterator();
        while (it.hasNext()) {
            String ctProviderClassName = it.next().getCtProviderClassName();
            com.clevertap.android.sdk.pushnotification.b bVar2 = null;
            try {
                bVar = (com.clevertap.android.sdk.pushnotification.b) Class.forName(ctProviderClassName).getConstructor(com.clevertap.android.sdk.pushnotification.c.class, Context.class, n.class).newInstance(this, this.g, this.f);
                try {
                    this.f.y("PushProvider", "Found provider:" + ctProviderClassName);
                } catch (ClassNotFoundException unused) {
                    bVar2 = bVar;
                    this.f.y("PushProvider", "Unable to create provider ClassNotFoundException" + ctProviderClassName);
                    bVar = bVar2;
                } catch (IllegalAccessException unused2) {
                    bVar2 = bVar;
                    this.f.y("PushProvider", "Unable to create provider IllegalAccessException" + ctProviderClassName);
                    bVar = bVar2;
                } catch (InstantiationException unused3) {
                    bVar2 = bVar;
                    this.f.y("PushProvider", "Unable to create provider InstantiationException" + ctProviderClassName);
                    bVar = bVar2;
                } catch (Exception e3) {
                    e2 = e3;
                    this.f.y("PushProvider", "Unable to create provider " + ctProviderClassName + " Exception:" + e2.getClass().getName());
                }
            } catch (ClassNotFoundException unused4) {
            } catch (IllegalAccessException unused5) {
            } catch (InstantiationException unused6) {
            } catch (Exception e4) {
                bVar = null;
                e2 = e4;
            }
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    private void w(String str, PushConstants.PushType pushType) {
        if (this.k != null) {
            this.f.m().f(this.f.d(), "Notifying devicePushTokenDidRefresh: " + str);
            this.k.a(str, pushType);
        }
    }

    private void y(List<com.clevertap.android.sdk.pushnotification.b> list) {
        if (list.isEmpty()) {
            this.f.y("PushProvider", "No push providers found!. Make sure to install at least one push provider");
            return;
        }
        for (com.clevertap.android.sdk.pushnotification.b bVar : list) {
            if (!L(bVar)) {
                this.f.y("PushProvider", "Invalid Provider: " + bVar.getClass());
            } else if (!bVar.isSupported()) {
                this.f.y("PushProvider", "Unsupported Provider: " + bVar.getClass());
            } else if (bVar.isAvailable()) {
                this.f.y("PushProvider", "Available Provider: " + bVar.getClass());
                this.f2624b.add(bVar);
            } else {
                this.f.y("PushProvider", "Unavailable Provider: " + bVar.getClass());
            }
        }
    }

    private void z() {
        this.c.addAll(this.a);
        Iterator<com.clevertap.android.sdk.pushnotification.b> it = this.f2624b.iterator();
        while (it.hasNext()) {
            this.c.remove(it.next().getPushType());
        }
    }

    public void B(boolean z) {
        Iterator<PushConstants.PushType> it = this.a.iterator();
        while (it.hasNext()) {
            Q(null, z, it.next());
        }
    }

    public ArrayList<PushConstants.PushType> C() {
        ArrayList<PushConstants.PushType> arrayList = new ArrayList<>();
        Iterator<com.clevertap.android.sdk.pushnotification.b> it = this.f2624b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getPushType());
        }
        return arrayList;
    }

    public String D(PushConstants.PushType pushType) {
        if (pushType != null) {
            String tokenPrefKey = pushType.getTokenPrefKey();
            if (!TextUtils.isEmpty(tokenPrefKey)) {
                String strK = g0.k(this.g, this.f, tokenPrefKey, null);
                this.f.y("PushProvider", pushType + "getting Cached Token - " + strK);
                return strK;
            }
        }
        if (pushType != null) {
            this.f.y("PushProvider", pushType + " Unable to find cached Token for type ");
        }
        return null;
    }

    public void G(String str, PushConstants.PushType pushType, boolean z) {
        if (z) {
            U(str, pushType);
        } else {
            b0(str, pushType);
        }
    }

    public boolean J() {
        Iterator<PushConstants.PushType> it = C().iterator();
        while (it.hasNext()) {
            if (D(it.next()) != null) {
                return true;
            }
        }
        return false;
    }

    public void N() {
        R();
    }

    public void P(Bundle bundle) {
        com.clevertap.android.sdk.task.a.a(this.f).c().d("customHandlePushAmplification", new c(bundle));
    }

    public void W(Context context, JobParameters jobParameters) {
        com.clevertap.android.sdk.task.a.a(this.f).c().d("runningJobService", new e(context, jobParameters));
    }

    public void Y(com.clevertap.android.sdk.pushnotification.f fVar) {
        this.h = fVar;
    }

    @Override // com.clevertap.android.sdk.pushnotification.c
    public void a(String str, PushConstants.PushType pushType) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        x(str, pushType);
        w(str, pushType);
    }

    public void b(Context context, Bundle bundle, int i) {
        if (bundle == null || bundle.get("wzrk_pn") == null) {
            return;
        }
        if (this.f.o()) {
            this.f.m().f(this.f.d(), "Instance is set for Analytics only, cannot create notification");
            return;
        }
        try {
            com.clevertap.android.sdk.task.a.a(this.f).c().d("CleverTapAPI#_createNotification", new a(bundle, context, i));
        } catch (Throwable th) {
            this.f.m().g(this.f.d(), "Failed to process push notification", th);
        }
    }

    public void b0(String str, PushConstants.PushType pushType) {
        Q(str, false, pushType);
    }

    public void c0(Context context, int i) {
        this.f.m().r("Ping frequency received - " + i);
        this.f.m().r("Stored Ping Frequency - " + F(context));
        if (i != F(context)) {
            X(context, i);
            if (!this.f.p() || this.f.o()) {
                return;
            }
            com.clevertap.android.sdk.task.a.a(this.f).c().d("createOrResetJobScheduler", new d(context));
        }
    }

    public void s(String str, PushConstants.PushType pushType) {
        if (TextUtils.isEmpty(str) || pushType == null) {
            return;
        }
        try {
            com.clevertap.android.sdk.task.a.a(this.f).a().d("PushProviders#cacheToken", new b(str, pushType));
        } catch (Throwable th) {
            this.f.z("PushProvider", pushType + "Unable to cache token " + str, th);
        }
    }

    public void x(String str, PushConstants.PushType pushType) {
        if (TextUtils.isEmpty(str) || pushType == null) {
            return;
        }
        int i = h.a[pushType.ordinal()];
        if (i == 1) {
            G(str, PushConstants.PushType.FCM, true);
            return;
        }
        if (i == 2) {
            G(str, PushConstants.PushType.XPS, true);
            return;
        }
        if (i == 3) {
            G(str, PushConstants.PushType.HPS, true);
        } else if (i == 4) {
            G(str, PushConstants.PushType.BPS, true);
        } else {
            if (i != 5) {
                return;
            }
            G(str, PushConstants.PushType.ADM, true);
        }
    }
}
