package androidx.core.app;

import android.app.AppOpsManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: NotificationManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    private static String d;
    private static d g;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f1178b;
    private static final Object c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Set<String> f1177e = new HashSet();
    private static final Object f = new Object();

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class b implements e {
        final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f1180b;
        final String c;
        final Notification d;

        b(String str, int i, String str2, Notification notification) {
            this.a = str;
            this.f1180b = i;
            this.c = str2;
            this.d = notification;
        }

        @Override // androidx.core.app.l.e
        public void a(android.support.v4.app.a aVar) throws RemoteException {
            aVar.J1(this.a, this.f1180b, this.c, this.d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.a + ", id:" + this.f1180b + ", tag:" + this.c + "]";
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class c {
        final ComponentName a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final IBinder f1181b;

        c(ComponentName componentName, IBinder iBinder) {
            this.a = componentName;
            this.f1181b = iBinder;
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class d implements Handler.Callback, ServiceConnection {
        private final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f1182b;
        private final Handler c;
        private final Map<ComponentName, a> d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Set<String> f1183e = new HashSet();

        /* JADX INFO: compiled from: NotificationManagerCompat.java */
        private static class a {
            final ComponentName a;
            android.support.v4.app.a c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f1184b = false;
            ArrayDeque<e> d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f1185e = 0;

            a(ComponentName componentName) {
                this.a = componentName;
            }
        }

        d(Context context) {
            this.a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f1182b = handlerThread;
            handlerThread.start();
            this.c = new Handler(this.f1182b.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f1184b) {
                return true;
            }
            boolean zBindService = this.a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.a), this, 33);
            aVar.f1184b = zBindService;
            if (zBindService) {
                aVar.f1185e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + aVar.a);
                this.a.unbindService(this);
            }
            return aVar.f1184b;
        }

        private void b(a aVar) {
            if (aVar.f1184b) {
                this.a.unbindService(this);
                aVar.f1184b = false;
            }
            aVar.c = null;
        }

        private void c(e eVar) {
            j();
            for (a aVar : this.d.values()) {
                aVar.d.add(eVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = this.d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.d.get(componentName);
            if (aVar != null) {
                aVar.c = android.support.v4.app.a.AbstractBinderC0001a.j(iBinder);
                aVar.f1185e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = this.d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Processing component " + aVar.a + ", " + aVar.d.size() + " queued tasks");
            }
            if (aVar.d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.c == null) {
                i(aVar);
                return;
            }
            while (true) {
                e eVarPeek = aVar.d.peek();
                if (eVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + eVarPeek);
                    }
                    eVarPeek.a(aVar.c);
                    aVar.d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + aVar.a);
                    }
                } catch (RemoteException e2) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + aVar.a, e2);
                }
            }
            if (aVar.d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.c.hasMessages(3, aVar.a)) {
                return;
            }
            int i = aVar.f1185e + 1;
            aVar.f1185e = i;
            if (i <= 6) {
                int i2 = (1 << (i - 1)) * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Scheduling retry for " + i2 + " ms");
                }
                this.c.sendMessageDelayed(this.c.obtainMessage(3, aVar.a), i2);
                return;
            }
            Log.w("NotifManCompat", "Giving up on delivering " + aVar.d.size() + " tasks to " + aVar.a + " after " + aVar.f1185e + " retries");
            aVar.d.clear();
        }

        private void j() {
            Set<String> setJ = l.j(this.a);
            if (setJ.equals(this.f1183e)) {
                return;
            }
            this.f1183e = setJ;
            List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setJ.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.d.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, a> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + next.getKey());
                    }
                    b(next.getValue());
                    it.remove();
                }
            }
        }

        public void h(e eVar) {
            this.c.obtainMessage(0, eVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                c((e) message.obj);
                return true;
            }
            if (i == 1) {
                c cVar = (c) message.obj;
                e(cVar.a, cVar.f1181b);
                return true;
            }
            if (i == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.c.obtainMessage(1, new c(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private interface e {
        void a(android.support.v4.app.a aVar) throws RemoteException;
    }

    private l(Context context) {
        this.a = context;
        this.f1178b = (NotificationManager) context.getSystemService("notification");
    }

    public static l i(Context context) {
        return new l(context);
    }

    public static Set<String> j(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (c) {
            if (string != null) {
                if (!string.equals(d)) {
                    String[] strArrSplit = string.split(Constants.COLON_SEPARATOR, -1);
                    HashSet hashSet = new HashSet(strArrSplit.length);
                    for (String str : strArrSplit) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                        if (componentNameUnflattenFromString != null) {
                            hashSet.add(componentNameUnflattenFromString.getPackageName());
                        }
                    }
                    f1177e = hashSet;
                    d = string;
                }
                set = f1177e;
            } else {
                set = f1177e;
            }
            throw th;
        }
        return set;
    }

    private void q(e eVar) {
        synchronized (f) {
            if (g == null) {
                g = new d(this.a.getApplicationContext());
            }
            g.h(eVar);
        }
    }

    private static boolean r(Notification notification) {
        Bundle bundleA = i.a(notification);
        return bundleA != null && bundleA.getBoolean("android.support.useSideChannel");
    }

    public boolean a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return this.f1178b.areNotificationsEnabled();
        }
        if (i < 19) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.a.getApplicationInfo();
        String packageName = this.a.getApplicationContext().getPackageName();
        int i2 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i2), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public void b(int i) {
        c(null, i);
    }

    public void c(String str, int i) {
        this.f1178b.cancel(str, i);
        if (Build.VERSION.SDK_INT <= 19) {
            q(new a(this.a.getPackageName(), i, str));
        }
    }

    public void d() {
        this.f1178b.cancelAll();
        if (Build.VERSION.SDK_INT <= 19) {
            q(new a(this.a.getPackageName()));
        }
    }

    public void e(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1178b.createNotificationChannel(notificationChannel);
        }
    }

    public void f(NotificationChannelGroup notificationChannelGroup) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1178b.createNotificationChannelGroup(notificationChannelGroup);
        }
    }

    public void g(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1178b.deleteNotificationChannel(str);
        }
    }

    public void h(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1178b.deleteNotificationChannelGroup(str);
        }
    }

    public NotificationChannel k(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f1178b.getNotificationChannel(str);
        }
        return null;
    }

    public NotificationChannelGroup l(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return this.f1178b.getNotificationChannelGroup(str);
        }
        if (i >= 26) {
            for (NotificationChannelGroup notificationChannelGroup : m()) {
                if (notificationChannelGroup.getId().equals(str)) {
                    return notificationChannelGroup;
                }
            }
        }
        return null;
    }

    public List<NotificationChannelGroup> m() {
        return Build.VERSION.SDK_INT >= 26 ? this.f1178b.getNotificationChannelGroups() : Collections.emptyList();
    }

    public List<NotificationChannel> n() {
        return Build.VERSION.SDK_INT >= 26 ? this.f1178b.getNotificationChannels() : Collections.emptyList();
    }

    public void o(int i, Notification notification) {
        p(null, i, notification);
    }

    public void p(String str, int i, Notification notification) {
        if (!r(notification)) {
            this.f1178b.notify(str, i, notification);
        } else {
            q(new b(this.a.getPackageName(), i, str, notification));
            this.f1178b.cancel(str, i);
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class a implements e {
        final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f1179b;
        final String c;
        final boolean d;

        a(String str) {
            this.a = str;
            this.f1179b = 0;
            this.c = null;
            this.d = true;
        }

        @Override // androidx.core.app.l.e
        public void a(android.support.v4.app.a aVar) throws RemoteException {
            if (this.d) {
                aVar.Z(this.a);
            } else {
                aVar.R0(this.a, this.f1179b, this.c);
            }
        }

        public String toString() {
            return "CancelTask[packageName:" + this.a + ", id:" + this.f1179b + ", tag:" + this.c + ", all:" + this.d + "]";
        }

        a(String str, int i, String str2) {
            this.a = str;
            this.f1179b = i;
            this.c = str2;
            this.d = false;
        }
    }
}
