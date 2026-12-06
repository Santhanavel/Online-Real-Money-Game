package com.clevertap.android.sdk;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.clevertap.android.sdk.inbox.CTInboxActivity;
import com.clevertap.android.sdk.product_config.CTProductConfigController;
import com.clevertap.android.sdk.pushnotification.PushConstants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class CleverTapAPI implements CTInboxActivity.c {
    private static int d = LogLevel.INFO.intValue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static com.clevertap.android.sdk.n f2445e;
    private static HashMap<String, CleverTapAPI> f;
    private static com.clevertap.android.sdk.l0.c g;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t f2446b;
    private WeakReference<a0> c;

    public enum LogLevel {
        OFF(-1),
        INFO(0),
        DEBUG(2),
        VERBOSE(3);

        private final int value;

        LogLevel(int i) {
            this.value = i;
        }

        public int intValue() {
            return this.value;
        }
    }

    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            CleverTapAPI.this.f2446b.p().g();
            CleverTapAPI.this.f2446b.j().b0();
            CleverTapAPI.this.f2446b.j().a0();
            return null;
        }
    }

    class b implements Callable<Void> {
        final /* synthetic */ com.clevertap.android.sdk.n a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2447b;

        b(CleverTapAPI cleverTapAPI, com.clevertap.android.sdk.n nVar, Context context) {
            this.a = nVar;
            this.f2447b = context;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            String strB = this.a.B();
            if (strB == null) {
                d0.n("Unable to save config to SharedPrefs, config Json is null");
                return null;
            }
            g0.q(this.f2447b, g0.t(this.a, "instance"), strB);
            return null;
        }
    }

    class c implements Callable<Void> {
        final /* synthetic */ com.clevertap.android.sdk.inbox.i a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bundle f2448b;

        c(com.clevertap.android.sdk.inbox.i iVar, Bundle bundle) {
            this.a = iVar;
            this.f2448b = bundle;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (CleverTapAPI.this.c0(this.a.f()).k()) {
                return null;
            }
            CleverTapAPI.this.x0(this.a);
            CleverTapAPI.this.f2446b.b().L(false, this.a, this.f2448b);
            return null;
        }
    }

    class d implements Callable<Void> {
        final /* synthetic */ boolean a;

        d(boolean z) {
            this.a = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            HashMap map = new HashMap();
            map.put("ct_optout", Boolean.valueOf(this.a));
            if (this.a) {
                CleverTapAPI.this.V0(map);
                CleverTapAPI.this.f2446b.h().O(true);
            } else {
                CleverTapAPI.this.f2446b.h().O(false);
                CleverTapAPI.this.V0(map);
            }
            String strX = CleverTapAPI.this.f2446b.j().X();
            if (strX == null) {
                CleverTapAPI.this.O().s(CleverTapAPI.this.G(), "Unable to persist user OptOut state, storage key is null");
                return null;
            }
            g0.n(CleverTapAPI.this.a, g0.t(CleverTapAPI.this.N(), strX), this.a);
            CleverTapAPI.this.O().s(CleverTapAPI.this.G(), "Set current user OptOut state to: " + this.a);
            return null;
        }
    }

    class e implements Callable<Void> {
        e() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            com.clevertap.android.sdk.validation.a.d(CleverTapAPI.this.a, CleverTapAPI.this.f2446b.j(), CleverTapAPI.this.f2446b.o());
            return null;
        }
    }

    class f implements Callable<Void> {
        final /* synthetic */ com.clevertap.android.sdk.l0.d a;

        f(com.clevertap.android.sdk.l0.d dVar) {
            this.a = dVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            String strZ = CleverTapAPI.this.f2446b.j().z();
            if (strZ != null) {
                this.a.a(strZ);
                return null;
            }
            CleverTapAPI.this.f2446b.e().u(this.a);
            return null;
        }
    }

    class g implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2451b;
        final /* synthetic */ CharSequence c;
        final /* synthetic */ int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f2452e;
        final /* synthetic */ boolean f;
        final /* synthetic */ CleverTapAPI g;

        g(Context context, String str, CharSequence charSequence, int i, String str2, boolean z, CleverTapAPI cleverTapAPI) {
            this.a = context;
            this.f2451b = str;
            this.c = charSequence;
            this.d = i;
            this.f2452e = str2;
            this.f = z;
            this.g = cleverTapAPI;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            NotificationManager notificationManager = (NotificationManager) this.a.getSystemService("notification");
            if (notificationManager == null) {
                return null;
            }
            NotificationChannel notificationChannel = new NotificationChannel(this.f2451b, this.c, this.d);
            notificationChannel.setDescription(this.f2452e);
            notificationChannel.setShowBadge(this.f);
            notificationManager.createNotificationChannel(notificationChannel);
            this.g.O().m(this.g.G(), "Notification channel " + this.c.toString() + " has been created");
            return null;
        }
    }

    class h implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2453b;
        final /* synthetic */ CharSequence c;
        final /* synthetic */ int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f2454e;
        final /* synthetic */ String f;
        final /* synthetic */ boolean g;
        final /* synthetic */ CleverTapAPI h;

        h(Context context, String str, CharSequence charSequence, int i, String str2, String str3, boolean z, CleverTapAPI cleverTapAPI) {
            this.a = context;
            this.f2453b = str;
            this.c = charSequence;
            this.d = i;
            this.f2454e = str2;
            this.f = str3;
            this.g = z;
            this.h = cleverTapAPI;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            NotificationManager notificationManager = (NotificationManager) this.a.getSystemService("notification");
            if (notificationManager == null) {
                return null;
            }
            NotificationChannel notificationChannel = new NotificationChannel(this.f2453b, this.c, this.d);
            notificationChannel.setDescription(this.f2454e);
            notificationChannel.setGroup(this.f);
            notificationChannel.setShowBadge(this.g);
            notificationManager.createNotificationChannel(notificationChannel);
            this.h.O().m(this.h.G(), "Notification channel " + this.c.toString() + " has been created");
            return null;
        }
    }

    class i implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2455b;
        final /* synthetic */ CleverTapAPI c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ CharSequence f2456e;
        final /* synthetic */ int f;
        final /* synthetic */ String g;
        final /* synthetic */ boolean h;

        i(Context context, String str, CleverTapAPI cleverTapAPI, String str2, CharSequence charSequence, int i, String str3, boolean z) {
            this.a = context;
            this.f2455b = str;
            this.c = cleverTapAPI;
            this.d = str2;
            this.f2456e = charSequence;
            this.f = i;
            this.g = str3;
            this.h = z;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0080  */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            Uri uri;
            String strSubstring;
            NotificationManager notificationManager = (NotificationManager) this.a.getSystemService("notification");
            if (notificationManager == null) {
                return null;
            }
            if (this.f2455b.isEmpty()) {
                uri = null;
            } else {
                if (this.f2455b.contains(".mp3") || this.f2455b.contains(".ogg") || this.f2455b.contains(".wav")) {
                    String str = this.f2455b;
                    strSubstring = str.substring(0, str.length() - 4);
                } else {
                    this.c.O().f(this.c.G(), "Sound file name not supported");
                    strSubstring = "";
                }
                if (strSubstring.isEmpty()) {
                    uri = null;
                } else {
                    uri = Uri.parse("android.resource://" + this.a.getPackageName() + "/raw/" + strSubstring);
                }
            }
            NotificationChannel notificationChannel = new NotificationChannel(this.d, this.f2456e, this.f);
            notificationChannel.setDescription(this.g);
            notificationChannel.setShowBadge(this.h);
            if (uri != null) {
                notificationChannel.setSound(uri, new AudioAttributes.Builder().setUsage(5).build());
            } else {
                this.c.O().f(this.c.G(), "Sound file not found, notification channel will be created without custom sound");
            }
            notificationManager.createNotificationChannel(notificationChannel);
            this.c.O().m(this.c.G(), "Notification channel " + this.f2456e.toString() + " has been created");
            return null;
        }
    }

    class j implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2457b;
        final /* synthetic */ CleverTapAPI c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ CharSequence f2458e;
        final /* synthetic */ int f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ boolean i;

        j(Context context, String str, CleverTapAPI cleverTapAPI, String str2, CharSequence charSequence, int i, String str3, String str4, boolean z) {
            this.a = context;
            this.f2457b = str;
            this.c = cleverTapAPI;
            this.d = str2;
            this.f2458e = charSequence;
            this.f = i;
            this.g = str3;
            this.h = str4;
            this.i = z;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0080  */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            Uri uri;
            String strSubstring;
            NotificationManager notificationManager = (NotificationManager) this.a.getSystemService("notification");
            if (notificationManager == null) {
                return null;
            }
            if (this.f2457b.isEmpty()) {
                uri = null;
            } else {
                if (this.f2457b.contains(".mp3") || this.f2457b.contains(".ogg") || this.f2457b.contains(".wav")) {
                    String str = this.f2457b;
                    strSubstring = str.substring(0, str.length() - 4);
                } else {
                    this.c.O().f(this.c.G(), "Sound file name not supported");
                    strSubstring = "";
                }
                if (strSubstring.isEmpty()) {
                    uri = null;
                } else {
                    uri = Uri.parse("android.resource://" + this.a.getPackageName() + "/raw/" + strSubstring);
                }
            }
            NotificationChannel notificationChannel = new NotificationChannel(this.d, this.f2458e, this.f);
            notificationChannel.setDescription(this.g);
            notificationChannel.setGroup(this.h);
            notificationChannel.setShowBadge(this.i);
            if (uri != null) {
                notificationChannel.setSound(uri, new AudioAttributes.Builder().setUsage(5).build());
            } else {
                this.c.O().f(this.c.G(), "Sound file not found, notification channel will be created without custom sound");
            }
            notificationManager.createNotificationChannel(notificationChannel);
            this.c.O().m(this.c.G(), "Notification channel " + this.f2458e.toString() + " has been created");
            return null;
        }
    }

    class k implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2459b;
        final /* synthetic */ CharSequence c;
        final /* synthetic */ CleverTapAPI d;

        k(Context context, String str, CharSequence charSequence, CleverTapAPI cleverTapAPI) {
            this.a = context;
            this.f2459b = str;
            this.c = charSequence;
            this.d = cleverTapAPI;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            NotificationManager notificationManager = (NotificationManager) this.a.getSystemService("notification");
            if (notificationManager == null) {
                return null;
            }
            notificationManager.createNotificationChannelGroup(new NotificationChannelGroup(this.f2459b, this.c));
            this.d.O().m(this.d.G(), "Notification channel group " + this.c.toString() + " has been created");
            return null;
        }
    }

    class l implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2460b;
        final /* synthetic */ CleverTapAPI c;

        l(Context context, String str, CleverTapAPI cleverTapAPI) {
            this.a = context;
            this.f2460b = str;
            this.c = cleverTapAPI;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            NotificationManager notificationManager = (NotificationManager) this.a.getSystemService("notification");
            if (notificationManager == null) {
                return null;
            }
            notificationManager.deleteNotificationChannel(this.f2460b);
            this.c.O().m(this.c.G(), "Notification channel " + this.f2460b + " has been deleted");
            return null;
        }
    }

    class m implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2461b;
        final /* synthetic */ CleverTapAPI c;

        m(Context context, String str, CleverTapAPI cleverTapAPI) {
            this.a = context;
            this.f2461b = str;
            this.c = cleverTapAPI;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            NotificationManager notificationManager = (NotificationManager) this.a.getSystemService("notification");
            if (notificationManager == null) {
                return null;
            }
            notificationManager.deleteNotificationChannelGroup(this.f2461b);
            this.c.O().m(this.c.G(), "Notification channel group " + this.f2461b + " has been deleted");
            return null;
        }
    }

    class n implements Callable<Void> {
        n() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (CleverTapAPI.this.L() == null) {
                return null;
            }
            CleverTapAPI.this.f2446b.n().x();
            return null;
        }
    }

    class o implements Callable<Void> {
        final /* synthetic */ com.clevertap.android.sdk.n a;

        o(com.clevertap.android.sdk.n nVar) {
            this.a = nVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (!this.a.s()) {
                return null;
            }
            CleverTapAPI.this.w0();
            return null;
        }
    }

    public interface p {
        void a(String str, PushConstants.PushType pushType);
    }

    private CleverTapAPI(Context context, com.clevertap.android.sdk.n nVar, String str) {
        this.a = context;
        j1(com.clevertap.android.sdk.m.a(context, nVar, str));
        O().s(nVar.d() + ":async_deviceID", "CoreState is set");
        com.clevertap.android.sdk.task.a.a(nVar).c().d("CleverTapAPI#initializeDeviceInfo", new o(nVar));
        if (j0.p() - s.l() > 5) {
            this.f2446b.f().A();
        }
        com.clevertap.android.sdk.task.a.a(nVar).c().d("setStatesAsync", new a());
        com.clevertap.android.sdk.task.a.a(nVar).c().d("saveConfigtoSharedPrefs", new b(this, nVar, context));
        d0.j("CleverTap SDK initialized with accountId: " + nVar.d() + " accountToken: " + nVar.f() + " accountRegion: " + nVar.e());
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #3 {all -> 0x0079, blocks: (B:28:0x005b, B:30:0x007b, B:32:0x0081), top: B:56:0x005b }] */
    static void A0(Activity activity, String str) {
        Uri data;
        String string;
        Bundle extras = null;
        if (f == null) {
            k(activity.getApplicationContext(), null, str);
        }
        if (f == null) {
            d0.n("Instances is null in onActivityCreated!");
            return;
        }
        try {
            data = activity.getIntent().getData();
            if (data != null) {
                try {
                    string = com.clevertap.android.sdk.p0.e.a(data.toString(), true).getString("wzrk_acct_id");
                } catch (Throwable unused) {
                    string = null;
                }
            } else {
                string = null;
            }
        } catch (Throwable unused2) {
            data = null;
        }
        boolean z = false;
        try {
            extras = activity.getIntent().getExtras();
            if (extras != null && !extras.isEmpty()) {
                boolean z2 = extras.containsKey("wzrk_from") && "CTPushNotificationReceiver".equals(extras.get("wzrk_from"));
                if (z2) {
                    try {
                        d0.n("ActivityLifecycleCallback: Notification Clicked already processed for " + extras.toString() + ", dropping duplicate.");
                        if (extras.containsKey("wzrk_acct_id")) {
                            string = (String) extras.get("wzrk_acct_id");
                        }
                    } catch (Throwable unused3) {
                    }
                } else if (extras.containsKey("wzrk_acct_id")) {
                    string = (String) extras.get("wzrk_acct_id");
                }
                z = z2;
            }
        } catch (Throwable unused4) {
        }
        if (z && data == null) {
            return;
        }
        try {
            Iterator<String> it = f.keySet().iterator();
            while (it.hasNext()) {
                CleverTapAPI cleverTapAPI = f.get(it.next());
                if (cleverTapAPI != null) {
                    cleverTapAPI.f2446b.a().h(extras, data, string);
                }
            }
        } catch (Throwable th) {
            d0.n("Throwable - " + th.getLocalizedMessage());
        }
    }

    public static void B0() {
        HashMap<String, CleverTapAPI> map = f;
        if (map == null) {
            return;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            CleverTapAPI cleverTapAPI = f.get(it.next());
            if (cleverTapAPI != null) {
                try {
                    cleverTapAPI.f2446b.a().e();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void C0(Activity activity) {
        D0(activity, null);
    }

    public static void D0(Activity activity, String str) {
        if (f == null) {
            k(activity.getApplicationContext(), null, str);
        }
        s.G(true);
        if (f == null) {
            d0.n("Instances is null in onActivityResumed!");
            return;
        }
        String strI = s.i();
        s.L(activity);
        if (strI == null || !strI.equals(activity.getLocalClassName())) {
            s.u();
        }
        if (s.l() <= 0) {
            s.S(j0.p());
        }
        Iterator<String> it = f.keySet().iterator();
        while (it.hasNext()) {
            CleverTapAPI cleverTapAPI = f.get(it.next());
            if (cleverTapAPI != null) {
                try {
                    cleverTapAPI.f2446b.a().f(activity);
                } catch (Throwable th) {
                    d0.n("Throwable - " + th.getLocalizedMessage());
                }
            }
        }
    }

    private static CleverTapAPI E(Context context, String str) {
        HashMap<String, CleverTapAPI> map = f;
        if (map == null) {
            return j(context, str);
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            CleverTapAPI cleverTapAPI = f.get(it.next());
            boolean z = false;
            if (cleverTapAPI != null && ((str == null && cleverTapAPI.f2446b.f().s()) || cleverTapAPI.G().equals(str))) {
                z = true;
            }
            if (z) {
                return cleverTapAPI;
            }
        }
        return null;
    }

    private static CleverTapAPI F(Context context, Bundle bundle) {
        return E(context, bundle.getString("wzrk_acct_id"));
    }

    public static void G0(Context context, Bundle bundle) {
        CleverTapAPI cleverTapAPIF = F(context, bundle);
        if (cleverTapAPIF != null) {
            cleverTapAPIF.f2446b.o().P(bundle);
        }
    }

    private static ArrayList<CleverTapAPI> J(Context context) {
        ArrayList<CleverTapAPI> arrayList = new ArrayList<>();
        HashMap<String, CleverTapAPI> map = f;
        if (map == null || map.isEmpty()) {
            CleverTapAPI cleverTapAPIT = T(context);
            if (cleverTapAPIT != null) {
                arrayList.add(cleverTapAPIT);
            }
        } else {
            arrayList.addAll(f.values());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.clevertap.android.sdk.n N() {
        return this.f2446b.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d0 O() {
        return N().m();
    }

    public static int R() {
        return d;
    }

    private static com.clevertap.android.sdk.n S(Context context) {
        e0 e0VarH = e0.h(context);
        String strC = e0VarH.c();
        String strE = e0VarH.e();
        String strD = e0VarH.d();
        if (strC == null || strE == null) {
            d0.j("Account ID or Account token is missing from AndroidManifest.xml, unable to create default instance");
            return null;
        }
        if (strD == null) {
            d0.j("Account Region not specified in the AndroidManifest - using default region");
        }
        return com.clevertap.android.sdk.n.a(context, strC, strE, strD);
    }

    public static CleverTapAPI T(Context context) {
        return U(context, null);
    }

    public static CleverTapAPI U(Context context, String str) {
        com.clevertap.android.sdk.n nVar = f2445e;
        if (nVar != null) {
            return t0(context, nVar, str);
        }
        com.clevertap.android.sdk.n nVarS = S(context);
        f2445e = nVarS;
        if (nVarS != null) {
            return t0(context, nVarS, str);
        }
        return null;
    }

    private static CleverTapAPI V(Context context) {
        HashMap<String, CleverTapAPI> map;
        CleverTapAPI cleverTapAPIT = T(context);
        if (cleverTapAPIT == null && (map = f) != null && !map.isEmpty()) {
            Iterator<String> it = f.keySet().iterator();
            while (it.hasNext()) {
                cleverTapAPIT = f.get(it.next());
                if (cleverTapAPIT != null) {
                    break;
                }
            }
        }
        return cleverTapAPIT;
    }

    public static CleverTapAPI Z(Context context, String str) {
        return E(context, str);
    }

    public static void d1(Context context) {
        HashMap<String, CleverTapAPI> map = f;
        if (map == null) {
            CleverTapAPI cleverTapAPIT = T(context);
            if (cleverTapAPIT != null) {
                if (cleverTapAPIT.N().p()) {
                    cleverTapAPIT.f2446b.o().W(context, null);
                    return;
                } else {
                    d0.a("Instance doesn't allow Background sync, not running the Job");
                    return;
                }
            }
            return;
        }
        for (String str : map.keySet()) {
            CleverTapAPI cleverTapAPI = f.get(str);
            if (cleverTapAPI != null) {
                if (cleverTapAPI.N().o()) {
                    d0.b(str, "Instance is Analytics Only not processing device token");
                } else if (cleverTapAPI.N().p()) {
                    cleverTapAPI.f2446b.o().W(context, null);
                } else {
                    d0.b(str, "Instance doesn't allow Background sync, not running the Job");
                }
            }
        }
    }

    public static void e1(Context context, JobParameters jobParameters) {
        HashMap<String, CleverTapAPI> map = f;
        if (map == null) {
            CleverTapAPI cleverTapAPIT = T(context);
            if (cleverTapAPIT != null) {
                if (cleverTapAPIT.N().p()) {
                    cleverTapAPIT.f2446b.o().W(context, jobParameters);
                    return;
                } else {
                    d0.a("Instance doesn't allow Background sync, not running the Job");
                    return;
                }
            }
            return;
        }
        for (String str : map.keySet()) {
            CleverTapAPI cleverTapAPI = f.get(str);
            if (cleverTapAPI != null && cleverTapAPI.N().o()) {
                d0.b(str, "Instance is Analytics Only not running the Job");
            } else if (cleverTapAPI == null || !cleverTapAPI.N().p()) {
                d0.b(str, "Instance doesn't allow Background sync, not running the Job");
            } else {
                cleverTapAPI.f2446b.o().W(context, jobParameters);
            }
        }
    }

    public static com.clevertap.android.sdk.l0.c f0() {
        return g;
    }

    public static com.clevertap.android.sdk.pushnotification.h g0(Bundle bundle) {
        boolean z = false;
        if (bundle == null) {
            return new com.clevertap.android.sdk.pushnotification.h(false, false);
        }
        boolean zContainsKey = bundle.containsKey("wzrk_pn");
        if (zContainsKey && bundle.containsKey("nm")) {
            z = true;
        }
        return new com.clevertap.android.sdk.pushnotification.h(zContainsKey, z);
    }

    private static CleverTapAPI j(Context context, String str) {
        return k(context, str, null);
    }

    private static CleverTapAPI k(Context context, String str, String str2) {
        try {
            if (str == null) {
                try {
                    return U(context, str2);
                } catch (Throwable th) {
                    d0.q("Error creating shared Instance: ", th.getCause());
                    return null;
                }
            }
            String strI = g0.i(context, "instance:" + str, "");
            if (!strI.isEmpty()) {
                com.clevertap.android.sdk.n nVarB = com.clevertap.android.sdk.n.b(strI);
                d0.n("Inflated Instance Config: " + strI);
                if (nVarB != null) {
                    return t0(context, nVarB, str2);
                }
                return null;
            }
            try {
                CleverTapAPI cleverTapAPIT = T(context);
                if (cleverTapAPIT == null || !cleverTapAPIT.f2446b.f().d().equals(str)) {
                    return null;
                }
                return cleverTapAPIT;
            } catch (Throwable th2) {
                d0.q("Error creating shared Instance: ", th2.getCause());
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void k1(int i2) {
        d = i2;
    }

    public static void l(Context context, Bundle bundle) {
        m(context, bundle, -1000);
    }

    public static void m(Context context, Bundle bundle, int i2) {
        CleverTapAPI cleverTapAPIF = F(context, bundle);
        if (cleverTapAPIF != null) {
            try {
                cleverTapAPIF.f2446b.o().Y(new com.clevertap.android.sdk.pushnotification.d());
                cleverTapAPIF.f2446b.o().b(context, bundle, i2);
            } catch (Throwable unused) {
            }
        }
    }

    public static void n(Context context, String str, CharSequence charSequence, String str2, int i2, String str3, boolean z) {
        CleverTapAPI cleverTapAPIV = V(context);
        if (cleverTapAPIV == null) {
            d0.n("No CleverTap Instance found in CleverTapAPI#createNotificatonChannel");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                com.clevertap.android.sdk.task.a.a(cleverTapAPIV.f2446b.f()).c().d("creatingNotificationChannel", new h(context, str, charSequence, i2, str2, str3, z, cleverTapAPIV));
            }
        } catch (Throwable th) {
            cleverTapAPIV.O().t(cleverTapAPIV.G(), "Failure creating Notification Channel", th);
        }
    }

    public static void o(Context context, String str, CharSequence charSequence, String str2, int i2, String str3, boolean z, String str4) {
        CleverTapAPI cleverTapAPIV = V(context);
        if (cleverTapAPIV == null) {
            d0.n("No CleverTap Instance found in CleverTapAPI#createNotificatonChannel");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                com.clevertap.android.sdk.task.a.a(cleverTapAPIV.f2446b.f()).c().d("creatingNotificationChannel", new j(context, str4, cleverTapAPIV, str, charSequence, i2, str2, str3, z));
            }
        } catch (Throwable th) {
            cleverTapAPIV.O().t(cleverTapAPIV.G(), "Failure creating Notification Channel", th);
        }
    }

    public static void p(Context context, String str, CharSequence charSequence, String str2, int i2, boolean z) {
        CleverTapAPI cleverTapAPIV = V(context);
        if (cleverTapAPIV == null) {
            d0.n("No CleverTap Instance found in CleverTapAPI#createNotificatonChannel");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                com.clevertap.android.sdk.task.a.a(cleverTapAPIV.f2446b.f()).c().d("createNotificationChannel", new g(context, str, charSequence, i2, str2, z, cleverTapAPIV));
            }
        } catch (Throwable th) {
            cleverTapAPIV.O().t(cleverTapAPIV.G(), "Failure creating Notification Channel", th);
        }
    }

    public static void p0(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        String string = null;
        try {
            string = bundle.getString("wzrk_acct_id");
        } catch (Throwable unused) {
        }
        HashMap<String, CleverTapAPI> map = f;
        if (map == null) {
            CleverTapAPI cleverTapAPIJ = j(context, string);
            if (cleverTapAPIJ != null) {
                cleverTapAPIJ.T0(bundle);
                return;
            }
            return;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            CleverTapAPI cleverTapAPI = f.get(it.next());
            boolean z = false;
            if (cleverTapAPI != null && ((string == null && cleverTapAPI.f2446b.f().s()) || cleverTapAPI.G().equals(string))) {
                z = true;
            }
            if (z) {
                cleverTapAPI.T0(bundle);
                return;
            }
        }
    }

    public static void q(Context context, String str, CharSequence charSequence, String str2, int i2, boolean z, String str3) {
        CleverTapAPI cleverTapAPIV = V(context);
        if (cleverTapAPIV == null) {
            d0.n("No CleverTap Instance found in CleverTapAPI#createNotificatonChannel");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                com.clevertap.android.sdk.task.a.a(cleverTapAPIV.f2446b.f()).c().d("createNotificationChannel", new i(context, str3, cleverTapAPIV, str, charSequence, i2, str2, z));
            }
        } catch (Throwable th) {
            cleverTapAPIV.O().t(cleverTapAPIV.G(), "Failure creating Notification Channel", th);
        }
    }

    public static void r(Context context, String str, CharSequence charSequence) {
        CleverTapAPI cleverTapAPIV = V(context);
        if (cleverTapAPIV == null) {
            d0.n("No CleverTap Instance found in CleverTapAPI#createNotificationChannelGroup");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                com.clevertap.android.sdk.task.a.a(cleverTapAPIV.f2446b.f()).c().d("creatingNotificationChannelGroup", new k(context, str, charSequence, cleverTapAPIV));
            }
        } catch (Throwable th) {
            cleverTapAPIV.O().t(cleverTapAPIV.G(), "Failure creating Notification Channel Group", th);
        }
    }

    public static CleverTapAPI s0(Context context, com.clevertap.android.sdk.n nVar) {
        return t0(context, nVar, null);
    }

    public static CleverTapAPI t0(Context context, com.clevertap.android.sdk.n nVar, String str) {
        if (nVar == null) {
            d0.n("CleverTapInstanceConfig cannot be null");
            return null;
        }
        if (f == null) {
            f = new HashMap<>();
        }
        CleverTapAPI cleverTapAPI = f.get(nVar.d());
        if (cleverTapAPI == null) {
            cleverTapAPI = new CleverTapAPI(context, nVar, str);
            f.put(nVar.d(), cleverTapAPI);
            com.clevertap.android.sdk.task.a.a(cleverTapAPI.f2446b.f()).c().d("recordDeviceIDErrors", cleverTapAPI.new n());
        } else if (cleverTapAPI.v0() && cleverTapAPI.N().j() && j0.x(str)) {
            cleverTapAPI.f2446b.n().u(null, null, str);
        }
        d0.o(nVar.d() + ":async_deviceID", "CleverTapAPI instance = " + cleverTapAPI);
        return cleverTapAPI;
    }

    public static boolean u0() {
        return s.v();
    }

    public static void v(Context context, String str) {
        CleverTapAPI cleverTapAPIV = V(context);
        if (cleverTapAPIV == null) {
            d0.n("No CleverTap Instance found in CleverTapAPI#deleteNotificationChannel");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                com.clevertap.android.sdk.task.a.a(cleverTapAPIV.f2446b.f()).c().d("deletingNotificationChannel", new l(context, str, cleverTapAPIV));
            }
        } catch (Throwable th) {
            cleverTapAPIV.O().t(cleverTapAPIV.G(), "Failure deleting Notification Channel", th);
        }
    }

    private boolean v0() {
        return this.f2446b.j().T();
    }

    public static void w(Context context, String str) {
        CleverTapAPI cleverTapAPIV = V(context);
        if (cleverTapAPIV == null) {
            d0.n("No CleverTap Instance found in CleverTapAPI#deleteNotificationChannelGroup");
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                com.clevertap.android.sdk.task.a.a(cleverTapAPIV.f2446b.f()).c().d("deletingNotificationChannelGroup", new m(context, str, cleverTapAPIV));
            }
        } catch (Throwable th) {
            cleverTapAPIV.O().t(cleverTapAPIV.G(), "Failure deleting Notification Channel Group", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        com.clevertap.android.sdk.task.a.a(this.f2446b.f()).c().d("Manifest Validation", new e());
    }

    public static void x1(Context context, String str, PushConstants.PushType pushType) {
        Iterator<CleverTapAPI> it = J(context).iterator();
        while (it.hasNext()) {
            it.next().f2446b.o().x(str, pushType);
        }
    }

    static void z0(Activity activity) {
        A0(activity, null);
    }

    public void A(boolean z) {
        this.f2446b.j().g(z);
    }

    public void B() {
        this.f2446b.f().c(true);
    }

    public com.clevertap.android.sdk.k0.a C() {
        if (N().o()) {
            N().m().f(G(), "Feature flag is not supported with analytics only configuration");
        }
        return this.f2446b.g().d();
    }

    public void D() {
        this.f2446b.c().b();
    }

    public void E0(Map<String, Object> map) {
        F0(map, null);
    }

    public void F0(Map<String, Object> map, String str) {
        this.f2446b.n().w(map, str);
    }

    public String G() {
        return this.f2446b.f().d();
    }

    public ArrayList<com.clevertap.android.sdk.displayunits.c.a> H() {
        if (this.f2446b.g().c() != null) {
            return this.f2446b.g().c().a();
        }
        O().s(G(), "DisplayUnit : Failed to get all Display Units");
        return null;
    }

    public CTProductConfigController H0() {
        if (N().o()) {
            N().m().f(G(), "Product config is not supported with analytics only configuration");
        }
        return this.f2446b.i();
    }

    public ArrayList<com.clevertap.android.sdk.inbox.i> I() {
        ArrayList<com.clevertap.android.sdk.inbox.i> arrayList = new ArrayList<>();
        synchronized (this.f2446b.d().b()) {
            if (this.f2446b.g().e() == null) {
                O().f(G(), "Notification Inbox not initialized");
                return arrayList;
            }
            for (com.clevertap.android.sdk.inbox.m mVar : this.f2446b.g().e().k()) {
                d0.n("CTMessage Dao - " + mVar.v().toString());
                arrayList.add(new com.clevertap.android.sdk.inbox.i(mVar.v()));
            }
            return arrayList;
        }
    }

    public void I0(String str, boolean z) {
        this.f2446b.o().G(str, PushConstants.PushType.BPS, z);
    }

    public void J0(HashMap<String, Object> map, ArrayList<HashMap<String, Object>> arrayList) {
        this.f2446b.b().F(map, arrayList);
    }

    @Deprecated
    public String K() {
        return this.f2446b.j().q();
    }

    public void K0(String str) {
        this.f2446b.b().H(str);
    }

    public String L() {
        return this.f2446b.j().z();
    }

    public void L0(String str) {
        this.f2446b.b().I(str);
    }

    public void M(com.clevertap.android.sdk.l0.d dVar) {
        com.clevertap.android.sdk.task.a.a(N()).a().d("getCleverTapID", new f(dVar));
    }

    public void M0(String str) {
        if (str == null || str.trim().equals("")) {
            return;
        }
        N0(str, null);
    }

    public void N0(String str, Map<String, Object> map) {
        this.f2446b.b().J(str, map);
    }

    public void O0(String str, boolean z) {
        this.f2446b.o().G(str, PushConstants.PushType.FCM, z);
    }

    public t P() {
        return this.f2446b;
    }

    public void P0(String str, boolean z) {
        this.f2446b.o().G(str, PushConstants.PushType.HPS, z);
    }

    public int Q(String str) {
        com.clevertap.android.sdk.events.b bVarR = this.f2446b.l().r(str);
        if (bVarR != null) {
            return bVarR.a();
        }
        return -1;
    }

    public void Q0(String str) {
        this.f2446b.b().L(true, c0(str), null);
    }

    public void R0(String str) {
        this.f2446b.b().L(false, c0(str), null);
    }

    public synchronized void S0(String str, String str2, String str3) {
        this.f2446b.b().N(str, str2, str3);
    }

    public void T0(Bundle bundle) {
        this.f2446b.b().O(bundle);
    }

    public void U0(Bundle bundle) {
        this.f2446b.b().P(bundle);
    }

    public void V0(Map<String, Object> map) {
        this.f2446b.b().Q(map);
    }

    public com.clevertap.android.sdk.events.b W(String str) {
        return this.f2446b.l().r(str);
    }

    public void W0(String str, boolean z) {
        this.f2446b.o().G(str, PushConstants.PushType.XPS, z);
    }

    public com.clevertap.android.sdk.displayunits.c.a X(String str) {
        if (this.f2446b.g().c() != null) {
            return this.f2446b.g().c().b(str);
        }
        O().s(G(), "DisplayUnit : Failed to get Display Unit for id: " + str);
        return null;
    }

    public void X0(String str) {
        String strQ = this.f2446b.h().q();
        if (str != null) {
            if (strQ == null || strQ.isEmpty() || !strQ.equals(str)) {
                O().f(G(), "Screen changed to " + str);
                this.f2446b.h().M(str);
                this.f2446b.b().R(null);
            }
        }
    }

    public int Y(String str) {
        com.clevertap.android.sdk.events.b bVarR = this.f2446b.l().r(str);
        if (bVarR != null) {
            return bVarR.b();
        }
        return -1;
    }

    public void Y0(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            this.f2446b.b().f(str);
        } else {
            Z0(str, new ArrayList<>(Collections.singletonList(str2)));
        }
    }

    public void Z0(String str, ArrayList<String> arrayList) {
        this.f2446b.b().S(str, arrayList);
    }

    @Override // com.clevertap.android.sdk.inbox.CTInboxActivity.c
    public void a(CTInboxActivity cTInboxActivity, com.clevertap.android.sdk.inbox.i iVar, Bundle bundle) {
        com.clevertap.android.sdk.task.a.a(this.f2446b.f()).c().d("handleMessageDidShow", new c(iVar, bundle));
    }

    public Map<String, com.clevertap.android.sdk.events.b> a0() {
        return this.f2446b.l().s(this.a);
    }

    public void a1(String str) {
        this.f2446b.b().T(str);
    }

    @Override // com.clevertap.android.sdk.inbox.CTInboxActivity.c
    public void b(CTInboxActivity cTInboxActivity, com.clevertap.android.sdk.inbox.i iVar, Bundle bundle, HashMap<String, String> map) {
        WeakReference<a0> weakReference;
        this.f2446b.b().L(true, iVar, bundle);
        if (map == null || map.isEmpty() || (weakReference = this.c) == null || weakReference.get() == null) {
            return;
        }
        this.c.get().onInboxButtonClick(map);
    }

    public int b0() {
        synchronized (this.f2446b.d().b()) {
            if (this.f2446b.g().e() != null) {
                return this.f2446b.g().e().g();
            }
            O().f(G(), "Notification Inbox not initialized");
            return -1;
        }
    }

    public void b1(com.clevertap.android.sdk.pushnotification.f fVar, Context context, Bundle bundle) {
        this.f2446b.o().Y(fVar);
        if (bundle == null || !bundle.containsKey("notificationId")) {
            this.f2446b.o().b(context, bundle, -1000);
        } else {
            this.f2446b.o().b(context, bundle, bundle.getInt("notificationId"));
        }
    }

    public com.clevertap.android.sdk.inbox.i c0(String str) {
        synchronized (this.f2446b.d().b()) {
            if (this.f2446b.g().e() != null) {
                com.clevertap.android.sdk.inbox.m mVarJ = this.f2446b.g().e().j(str);
                return mVarJ != null ? new com.clevertap.android.sdk.inbox.i(mVarJ.v()) : null;
            }
            O().f(G(), "Notification Inbox not initialized");
            return null;
        }
    }

    public void c1() {
        if (P().f().o()) {
            O().f(G(), "CleverTap instance is set for Analytics only! Cannot resume InApp Notifications.");
        } else {
            O().f(G(), "Resuming InApp Notifications...");
            P().k().u();
        }
    }

    public int d0() {
        synchronized (this.f2446b.d().b()) {
            if (this.f2446b.g().e() != null) {
                return this.f2446b.g().e().o();
            }
            O().f(G(), "Notification Inbox not initialized");
            return -1;
        }
    }

    public int e0(String str) {
        com.clevertap.android.sdk.events.b bVarR = this.f2446b.l().r(str);
        if (bVarR != null) {
            return bVarR.c();
        }
        return -1;
    }

    public void f1(com.clevertap.android.sdk.g gVar) {
        this.f2446b.e().q(gVar);
    }

    public void g1(com.clevertap.android.sdk.h hVar) {
        this.f2446b.e().t(hVar);
    }

    public void h(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            this.f2446b.b().f(str);
        } else {
            i(str, new ArrayList<>(Collections.singletonList(str2)));
        }
    }

    public int h0() {
        return this.f2446b.p().d();
    }

    public void h1(com.clevertap.android.sdk.product_config.c cVar) {
        this.f2446b.e().v(cVar);
    }

    public void i(String str, ArrayList<String> arrayList) {
        this.f2446b.b().x(str, arrayList);
    }

    public Object i0(String str) {
        if (this.f2446b.f().u()) {
            return this.f2446b.l().w(str);
        }
        return null;
    }

    public void i1(com.clevertap.android.sdk.pushnotification.a aVar) {
        this.f2446b.e().w(aVar);
    }

    public int j0() {
        return s.e();
    }

    void j1(t tVar) {
        this.f2446b = tVar;
    }

    public h0 k0() {
        return this.f2446b.e().l();
    }

    public int l0() {
        int iJ = this.f2446b.h().j();
        if (iJ == 0) {
            return -1;
        }
        return j0.p() - iJ;
    }

    public void l1(com.clevertap.android.sdk.displayunits.b bVar) {
        this.f2446b.e().o(bVar);
    }

    public int m0() {
        com.clevertap.android.sdk.events.b bVarR = this.f2446b.l().r("App Launched");
        if (bVarR != null) {
            return bVarR.a();
        }
        return 0;
    }

    public void m1(y yVar) {
        this.f2446b.e().r(yVar);
    }

    public i0 n0() {
        i0 i0Var = new i0();
        i0Var.f(this.f2446b.h().r());
        i0Var.e(this.f2446b.h().o());
        i0Var.d(this.f2446b.h().g());
        return i0Var;
    }

    public void n1(z zVar) {
        this.f2446b.e().s(zVar);
    }

    public ArrayList<com.clevertap.android.sdk.inbox.i> o0() {
        ArrayList<com.clevertap.android.sdk.inbox.i> arrayList = new ArrayList<>();
        synchronized (this.f2446b.d().b()) {
            if (this.f2446b.g().e() == null) {
                O().f(G(), "Notification Inbox not initialized");
                return arrayList;
            }
            Iterator<com.clevertap.android.sdk.inbox.m> it = this.f2446b.g().e().l().iterator();
            while (it.hasNext()) {
                arrayList.add(new com.clevertap.android.sdk.inbox.i(it.next().v()));
            }
            return arrayList;
        }
    }

    public void o1(a0 a0Var) {
        this.c = new WeakReference<>(a0Var);
    }

    public void p1(String str) {
        if (this.f2446b.j() != null) {
            this.f2446b.j().c0(str);
        }
    }

    public void q0(String str, Number number) {
        this.f2446b.b().D(str, number);
    }

    public void q1(Location location) {
        this.f2446b.m().a(location);
    }

    public void r0() {
        this.f2446b.g().j();
    }

    public void r1(String str, ArrayList<String> arrayList) {
        this.f2446b.b().W(str, arrayList);
    }

    public void s(String str, Number number) {
        this.f2446b.b().z(str, number);
    }

    public void s1(boolean z) {
        this.f2446b.h().Y(z);
        if (z) {
            O().f(G(), "CleverTap Instance has been set to offline, won't send events queue");
        } else {
            O().f(G(), "CleverTap Instance has been set to online, sending events queue");
            D();
        }
    }

    public void t(com.clevertap.android.sdk.inbox.i iVar) {
        if (this.f2446b.g().e() != null) {
            this.f2446b.g().e().h(iVar);
        } else {
            O().f(G(), "Notification Inbox not initialized");
        }
    }

    public void t1(boolean z) {
        com.clevertap.android.sdk.task.a.a(this.f2446b.f()).c().d("setOptOut", new d(z));
    }

    public void u(String str) {
        t(c0(str));
    }

    public void u1(h0 h0Var) {
        this.f2446b.e().x(h0Var);
    }

    public void v1(com.clevertap.android.sdk.i iVar) {
        synchronized (this.f2446b.d().b()) {
            if (this.f2446b.g().e() == null) {
                O().f(G(), "Notification Inbox not initialized");
                return;
            }
            com.clevertap.android.sdk.i iVar2 = new com.clevertap.android.sdk.i(iVar);
            Intent intent = new Intent(this.a, (Class<?>) CTInboxActivity.class);
            intent.putExtra("styleConfig", iVar2);
            Bundle bundle = new Bundle();
            bundle.putParcelable(PaymentConstants.Category.CONFIG, N());
            intent.putExtra("configBundle", bundle);
            try {
                Activity activityH = s.h();
                if (activityH == null) {
                    throw new IllegalStateException("Current activity reference not found");
                }
                activityH.startActivity(intent);
                d0.a("Displaying Notification Inbox");
            } catch (Throwable th) {
                d0.q("Please verify the integration of your app. It is not setup to support Notification Inbox yet.", th);
            }
        }
    }

    public void w1() {
        if (P().f().o()) {
            O().f(G(), "CleverTap instance is set for Analytics only! Cannot suspend InApp Notifications.");
            return;
        }
        O().f(G(), "Suspending InApp Notifications...");
        O().f(G(), "Please Note - InApp Notifications will be suspended till resumeInAppNotifications() is not called again");
        P().k().y();
    }

    void x(String str) {
        String strD = this.f2446b.f().d();
        if (this.f2446b.g() == null) {
            O().s(strD + ":async_deviceID", "ControllerManager not set yet! Returning from deviceIDCreated()");
            return;
        }
        if (this.f2446b.g().h() == null) {
            O().s(strD + ":async_deviceID", "Initializing InAppFC after Device ID Created = " + str);
            this.f2446b.g().p(new x(this.a, this.f2446b.f(), str));
        }
        com.clevertap.android.sdk.k0.a aVarD = this.f2446b.g().d();
        if (aVarD != null && TextUtils.isEmpty(aVarD.k())) {
            O().s(strD + ":async_deviceID", "Initializing Feature Flags after Device ID Created = " + str);
            aVarD.q(str);
        }
        CTProductConfigController cTProductConfigControllerF = this.f2446b.g().f();
        if (cTProductConfigControllerF != null && TextUtils.isEmpty(cTProductConfigControllerF.s().g())) {
            O().s(strD + ":async_deviceID", "Initializing Product Config after Device ID Created = " + str);
            cTProductConfigControllerF.I(str);
        }
        O().s(strD + ":async_deviceID", "Got device id from DeviceInfo, notifying user profile initialized to SyncListener");
        this.f2446b.e().n(str);
        if (this.f2446b.e().h() != null) {
            this.f2446b.e().h().a(str);
        }
    }

    public void x0(com.clevertap.android.sdk.inbox.i iVar) {
        if (this.f2446b.g().e() != null) {
            this.f2446b.g().e().m(iVar);
        } else {
            O().f(G(), "Notification Inbox not initialized");
        }
    }

    public void y() {
        this.f2446b.f().c(false);
    }

    public void y0(String str) {
        x0(c0(str));
    }

    public void z() {
        if (P().f().o()) {
            O().f(G(), "CleverTap instance is set for Analytics only! Cannot discard InApp Notifications.");
            return;
        }
        O().f(G(), "Discarding InApp Notifications...");
        O().f(G(), "Please Note - InApp Notifications will be dropped till resumeInAppNotifications() is not called again");
        P().k().q();
    }
}
