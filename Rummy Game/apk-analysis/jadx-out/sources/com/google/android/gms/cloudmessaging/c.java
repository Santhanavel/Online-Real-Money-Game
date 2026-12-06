package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.xiaomi.mipush.sdk.Constants;
import io.sentry.protocol.App;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static int h;
    private static PendingIntent i;
    private static final Executor j = new Executor() { // from class: com.google.android.gms.cloudmessaging.c0
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    private static final Pattern k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3437b;
    private final w c;
    private final ScheduledExecutorService d;
    private Messenger f;
    private h g;
    private final u.b.g<String, com.google.android.gms.tasks.f<Bundle>> a = new u.b.g<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Messenger f3438e = new Messenger(new e(this, Looper.getMainLooper()));

    public c(Context context) {
        this.f3437b = context;
        this.c = new w(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ Task b(Bundle bundle) throws Exception {
        return j(bundle) ? com.google.android.gms.tasks.h.f(null) : com.google.android.gms.tasks.h.f(bundle);
    }

    static /* bridge */ /* synthetic */ void d(c cVar, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new g());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof h) {
                        cVar.g = (h) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        cVar.f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
                    if (Log.isLoggable("Rpc", 3)) {
                        String strValueOf = String.valueOf(action);
                        Log.d("Rpc", strValueOf.length() != 0 ? "Unexpected response action: ".concat(strValueOf) : new String("Unexpected response action: "));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", stringExtra.length() != 0 ? "Unexpected response string: ".concat(stringExtra) : new String("Unexpected response string: "));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        cVar.i(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    String strValueOf2 = String.valueOf(intent2.getExtras());
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf2).length() + 49);
                    sb.append("Unexpected response, no error or registration id ");
                    sb.append(strValueOf2);
                    Log.w("Rpc", sb.toString());
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", stringExtra2.length() != 0 ? "Received InstanceID error ".concat(stringExtra2) : new String("Received InstanceID error "));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (cVar.a) {
                        for (int i2 = 0; i2 < cVar.a.size(); i2++) {
                            cVar.i(cVar.a.i(i2), intent2.getExtras());
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !"ID".equals(strArrSplit[1])) {
                    Log.w("Rpc", stringExtra2.length() != 0 ? "Unexpected structured response ".concat(stringExtra2) : new String("Unexpected structured response "));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(Constants.COLON_SEPARATOR)) {
                    strSubstring = strSubstring.substring(1);
                }
                cVar.i(str, intent2.putExtra("error", strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cf  */
    private final Task<Bundle> f(Bundle bundle) {
        final String strG = g();
        final com.google.android.gms.tasks.f<Bundle> fVar = new com.google.android.gms.tasks.f<>();
        synchronized (this.a) {
            this.a.put(strG, fVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        h(this.f3437b, intent);
        StringBuilder sb = new StringBuilder(String.valueOf(strG).length() + 5);
        sb.append("|ID|");
        sb.append(strG);
        sb.append("|");
        intent.putExtra("kid", sb.toString());
        if (Log.isLoggable("Rpc", 3)) {
            String strValueOf = String.valueOf(intent.getExtras());
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 8);
            sb2.append("Sending ");
            sb2.append(strValueOf);
            Log.d("Rpc", sb2.toString());
        }
        intent.putExtra("google.messenger", this.f3438e);
        if (this.f != null || this.g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.g.b(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
                if (this.c.b() == 2) {
                    this.f3437b.sendBroadcast(intent);
                } else {
                    this.f3437b.startService(intent);
                }
            }
        } else if (this.c.b() == 2) {
            this.f3437b.sendBroadcast(intent);
        } else {
            this.f3437b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.d.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.b0
            @Override // java.lang.Runnable
            public final void run() {
                if (fVar.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        fVar.a().c(j, new OnCompleteListener() { // from class: com.google.android.gms.cloudmessaging.z
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.e(strG, scheduledFutureSchedule, task);
            }
        });
        return fVar.a();
    }

    private static synchronized String g() {
        int i2;
        i2 = h;
        h = i2 + 1;
        return Integer.toString(i2);
    }

    private static synchronized void h(Context context, Intent intent) {
        if (i == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            i = p1.c.a.c.b.e.a.a(context, 0, intent2, p1.c.a.c.b.e.a.a);
        }
        intent.putExtra(App.TYPE, i);
    }

    private final void i(String str, Bundle bundle) {
        synchronized (this.a) {
            com.google.android.gms.tasks.f<Bundle> fVarRemove = this.a.remove(str);
            if (fVarRemove != null) {
                fVarRemove.c(bundle);
            } else {
                String strValueOf = String.valueOf(str);
                Log.w("Rpc", strValueOf.length() != 0 ? "Missing callback for ".concat(strValueOf) : new String("Missing callback for "));
            }
        }
    }

    private static boolean j(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public Task<Bundle> a(final Bundle bundle) {
        if (this.c.a() < 12000000) {
            return this.c.b() != 0 ? f(bundle).l(j, new com.google.android.gms.tasks.a() { // from class: com.google.android.gms.cloudmessaging.x
                @Override // com.google.android.gms.tasks.a
                public final Object a(Task task) {
                    return this.a.c(bundle, task);
                }
            }) : com.google.android.gms.tasks.h.e(new IOException("MISSING_INSTANCEID_SERVICE"));
        }
        return v.b(this.f3437b).d(1, bundle).k(j, new com.google.android.gms.tasks.a() { // from class: com.google.android.gms.cloudmessaging.y
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) throws IOException {
                if (task.r()) {
                    return (Bundle) task.n();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    String strValueOf = String.valueOf(task.m());
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 22);
                    sb.append("Error making request: ");
                    sb.append(strValueOf);
                    Log.d("Rpc", sb.toString());
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", task.m());
            }
        });
    }

    public final /* synthetic */ Task c(Bundle bundle, Task task) throws Exception {
        return (task.r() && j((Bundle) task.n())) ? f(bundle).t(j, new com.google.android.gms.tasks.e() { // from class: com.google.android.gms.cloudmessaging.a0
            @Override // com.google.android.gms.tasks.e
            public final Task a(Object obj) {
                return c.b((Bundle) obj);
            }
        }) : task;
    }

    public final /* synthetic */ void e(String str, ScheduledFuture scheduledFuture, Task task) {
        synchronized (this.a) {
            this.a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
