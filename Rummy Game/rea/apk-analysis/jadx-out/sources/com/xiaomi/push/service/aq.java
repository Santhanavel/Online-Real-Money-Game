package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.xiaomi.push.dm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class aq {
    private static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f711a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static WeakHashMap<Integer, aq> f712a = new WeakHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f713a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5504b;

    private aq(String str) {
        this.f714a = str;
    }

    private static int a(String str) {
        if (Build.VERSION.SDK_INT < 24) {
            return -1;
        }
        try {
            return a.getPackageManager().getPackageUid(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    private static NotificationManager a() {
        return (NotificationManager) a.getSystemService("notification");
    }

    public static aq a(Context context, String str) {
        a(context);
        int iHashCode = str.hashCode();
        aq aqVar = f712a.get(Integer.valueOf(iHashCode));
        if (aqVar != null) {
            return aqVar;
        }
        aq aqVar2 = new aq(str);
        f712a.put(Integer.valueOf(iHashCode), aqVar2);
        return aqVar2;
    }

    private static <T> T a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return (T) obj.getClass().getMethod("getList", new Class[0]).invoke(obj, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Object a(List list) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = a("mipush|%s|%s", str2, "");
        return str.startsWith(strA) ? a("mipush_%s_%s", str2, str.replace(strA, "")) : str;
    }

    private static String a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    private static void a(Context context) {
        if (a == null) {
            a = context.getApplicationContext();
            NotificationManager notificationManagerA = a();
            Boolean bool = (Boolean) com.xiaomi.push.am.a((Object) notificationManagerA, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            m496a("fwk is support.init:" + bool);
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            f713a = zBooleanValue;
            if (zBooleanValue) {
                f711a = com.xiaomi.push.am.a((Object) notificationManagerA, "getService", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m496a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m28a("NMHelper:" + str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m497a() {
        if (com.xiaomi.push.l.m438a() && at.a(a).a(dm.NotificationBelongToAppSwitch.a(), true)) {
            return f713a;
        }
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m498a(Context context) {
        a(context);
        return m497a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private StatusBarNotification[] m499a() {
        if (!com.xiaomi.push.l.m439a(m501a())) {
            return null;
        }
        try {
            Object objA = com.xiaomi.push.am.a(f711a, "getActiveNotifications", m501a().getPackageName());
            if (objA instanceof StatusBarNotification[]) {
                return (StatusBarNotification[]) objA;
            }
            return null;
        } catch (Throwable th) {
            m496a("getAllNotifications error " + th);
            return null;
        }
    }

    private String b(String str) {
        return a(m497a() ? "mipush|%s|%s" : "mipush_%s_%s", this.f714a, str);
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public NotificationChannel m500a(String str) {
        NotificationChannel notificationChannel = null;
        try {
            if (m497a()) {
                List<NotificationChannel> listM504a = m504a();
                if (listM504a != null) {
                    for (NotificationChannel notificationChannel2 : listM504a) {
                        if (str.equals(notificationChannel2.getId())) {
                            notificationChannel = notificationChannel2;
                            break;
                        }
                    }
                }
            } else {
                notificationChannel = a().getNotificationChannel(str);
            }
        } catch (Exception e2) {
            m496a("getNotificationChannel error" + e2);
        }
        return notificationChannel;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Context m501a() {
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m502a() {
        return this.f714a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m503a(String str) {
        if (TextUtils.isEmpty(str)) {
            return b();
        }
        return com.xiaomi.push.l.m439a(m501a()) ? b(str) : str;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @TargetApi(26)
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    List<NotificationChannel> m504a() {
        String str;
        String str2 = this.f714a;
        List<NotificationChannel> notificationChannels = null;
        try {
            if (m497a()) {
                int iA = a(str2);
                if (iA != -1) {
                    Object obj = f711a;
                    Object[] objArr = {str2, Integer.valueOf(iA), Boolean.FALSE};
                    str = "mipush|%s|%s";
                    notificationChannels = (List) a(com.xiaomi.push.am.a(obj, "getNotificationChannelsForPackage", objArr));
                } else {
                    str = null;
                }
            } else {
                notificationChannels = a().getNotificationChannels();
                str = "mipush_%s_%s";
            }
            if (!com.xiaomi.push.l.m438a() || notificationChannels == null) {
                return notificationChannels;
            }
            ArrayList arrayList = new ArrayList();
            String strA = a(str, str2, "");
            for (NotificationChannel notificationChannel : notificationChannels) {
                if (notificationChannel.getId().startsWith(strA)) {
                    arrayList.add(notificationChannel);
                }
            }
            return arrayList;
        } catch (Exception e2) {
            m496a("getNotificationChannels error " + e2);
            return notificationChannels;
        }
    }

    public void a(int i) {
        String str = this.f714a;
        try {
            if (!m497a()) {
                a().cancel(i);
                return;
            }
            int iA = com.xiaomi.push.i.a();
            String packageName = m501a().getPackageName();
            if (Build.VERSION.SDK_INT >= 30) {
                com.xiaomi.push.am.b(f711a, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i), Integer.valueOf(iA));
            } else {
                com.xiaomi.push.am.b(f711a, "cancelNotificationWithTag", str, null, Integer.valueOf(i), Integer.valueOf(iA));
            }
            m496a("cancel succ:" + i);
        } catch (Exception e2) {
            m496a("cancel error" + e2);
        }
    }

    public void a(int i, Notification notification) {
        String str = this.f714a;
        NotificationManager notificationManagerA = a();
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (m497a()) {
                if (i2 >= 19) {
                    notification.extras.putString("xmsf_target_package", str);
                }
                if (i2 >= 29) {
                    notificationManagerA.notifyAsPackage(str, null, i, notification);
                    return;
                }
            }
            notificationManagerA.notify(i, notification);
        } catch (Exception unused) {
        }
    }

    @TargetApi(26)
    void a(NotificationChannel notificationChannel) {
        String str = this.f714a;
        try {
            if (m497a()) {
                int iA = a(str);
                if (iA != -1) {
                    com.xiaomi.push.am.b(f711a, "createNotificationChannelsForPackage", str, Integer.valueOf(iA), a(Arrays.asList(notificationChannel)));
                }
            } else {
                a().createNotificationChannel(notificationChannel);
            }
        } catch (Exception e2) {
            m496a("createNotificationChannel error" + e2);
        }
    }

    void a(NotificationChannel notificationChannel, boolean z) {
        String str = this.f714a;
        try {
            if (z) {
                int iA = a(str);
                if (iA != -1) {
                    com.xiaomi.push.am.b(f711a, "updateNotificationChannelForPackage", str, Integer.valueOf(iA), notificationChannel);
                }
            } else {
                a(notificationChannel);
            }
        } catch (Exception e2) {
            m496a("updateNotificationChannel error " + e2);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m505a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(b(""));
    }

    String b() {
        if (TextUtils.isEmpty(this.f5504b)) {
            this.f5504b = b("default");
        }
        return this.f5504b;
    }

    String b(String str, String str2) {
        return m497a() ? str : str2;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public List<StatusBarNotification> m506b() {
        String str = this.f714a;
        NotificationManager notificationManagerA = a();
        ArrayList arrayList = null;
        try {
            if (m497a()) {
                int iA = com.xiaomi.push.i.a();
                if (iA != -1) {
                    return (List) a(com.xiaomi.push.am.a(f711a, "getAppActiveNotifications", str, Integer.valueOf(iA)));
                }
                return null;
            }
            StatusBarNotification[] activeNotifications = Build.VERSION.SDK_INT >= 23 ? notificationManagerA.getActiveNotifications() : m499a();
            boolean zM438a = com.xiaomi.push.l.m438a();
            if (activeNotifications == null || activeNotifications.length <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    if (!zM438a || str.equals(ar.c(statusBarNotification.getNotification()))) {
                        arrayList2.add(statusBarNotification);
                    }
                }
                return arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
                m496a("getActiveNotifications error " + th);
                return arrayList;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public String toString() {
        return "NotificationManagerHelper{" + this.f714a + "}";
    }
}
