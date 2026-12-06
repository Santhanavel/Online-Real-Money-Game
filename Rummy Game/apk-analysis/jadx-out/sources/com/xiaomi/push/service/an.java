package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.xiaomi.push.dm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(24)
class an {
    private static an a = new an();

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        List<b> f706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<b> f5503b;

        private a() {
            this.f706a = new ArrayList();
            this.f5503b = new ArrayList();
        }
    }

    private class b {
        int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Notification f707a;

        public b(int i, Notification notification) {
            this.a = i;
            this.f707a = notification;
        }

        public String toString() {
            return "id:" + this.a;
        }
    }

    private an() {
    }

    private int a(String str, String str2) {
        return ("GroupSummary" + str + str2).hashCode();
    }

    public static an a() {
        return a;
    }

    private String a(Notification notification) {
        Bundle bundle;
        if (notification == null || (bundle = notification.extras) == null) {
            return null;
        }
        return bundle.getString("push_src_group_name");
    }

    private List<StatusBarNotification> a(aq aqVar) {
        List<StatusBarNotification> listM506b = aqVar != null ? aqVar.m506b() : null;
        if (listM506b == null || listM506b.size() == 0) {
            return null;
        }
        return listM506b;
    }

    private void a(Context context, int i, Notification notification, boolean z) {
        String str;
        String strC = ar.c(notification);
        if (TextUtils.isEmpty(strC)) {
            str = "group auto not extract pkg from notification:" + i;
        } else {
            List<StatusBarNotification> listA = a(aq.a(context, strC));
            if (listA != null) {
                String strB = b(notification);
                HashMap map = new HashMap();
                for (StatusBarNotification statusBarNotification : listA) {
                    if (statusBarNotification.getNotification() != null && statusBarNotification.getId() != i) {
                        a(map, statusBarNotification);
                    }
                }
                for (Map.Entry<String, a> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        a value = entry.getValue();
                        if (z && key.equals(strB) && !m495b(notification)) {
                            (m494a(notification) ? value.f5503b : value.f706a).add(new b(i, notification));
                        }
                        int size = value.f706a.size();
                        if (value.f5503b.size() <= 0) {
                            if (z && size >= 2) {
                                a(context, strC, key, value.f706a.get(0).f707a);
                            }
                        } else if (size <= 0) {
                            a(context, strC, key);
                        }
                    }
                }
                return;
            }
            str = "group auto not get notifications";
        }
        com.xiaomi.channel.commonutils.logger.b.m28a(str);
    }

    private void a(Context context, String str, String str2) {
        com.xiaomi.channel.commonutils.logger.b.b("group cancel summary:" + str2);
        aq.a(context, str).a(a(str, str2));
    }

    private void a(Context context, String str, String str2, Notification notification) {
        Notification.Builder defaults;
        try {
            if (TextUtils.isEmpty(str2)) {
                com.xiaomi.channel.commonutils.logger.b.m28a("group show summary group is null");
                return;
            }
            int iA = ar.a(context, str);
            if (iA == 0) {
                com.xiaomi.channel.commonutils.logger.b.m28a("group show summary not get icon from " + str);
                return;
            }
            aq aqVarA = aq.a(context, str);
            if (Build.VERSION.SDK_INT >= 26) {
                String strB = aqVarA.b(notification.getChannelId(), "groupSummary");
                NotificationChannel notificationChannelM500a = aqVarA.m500a(strB);
                if ("groupSummary".equals(strB) && notificationChannelM500a == null) {
                    aqVarA.a(new NotificationChannel(strB, "group_summary", 3));
                }
                defaults = new Notification.Builder(context, strB);
            } else {
                defaults = new Notification.Builder(context).setPriority(0).setDefaults(-1);
            }
            ar.a(defaults, true);
            Notification notificationBuild = defaults.setContentTitle("GroupSummary").setContentText("GroupSummary").setSmallIcon(Icon.createWithResource(str, iA)).setAutoCancel(true).setGroup(str2).setGroupSummary(true).build();
            if (!com.xiaomi.push.l.m442b() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                ar.m507a(notificationBuild, str);
            }
            int iA2 = a(str, str2);
            aqVarA.a(iA2, notificationBuild);
            com.xiaomi.channel.commonutils.logger.b.b("group show summary notify:" + iA2);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("group show summary error " + e2);
        }
    }

    private void a(Map<String, a> map, StatusBarNotification statusBarNotification) {
        String strB = b(statusBarNotification.getNotification());
        a aVar = map.get(strB);
        if (aVar == null) {
            aVar = new a();
            map.put(strB, aVar);
        }
        (m494a(statusBarNotification.getNotification()) ? aVar.f5503b : aVar.f706a).add(new b(statusBarNotification.getId(), statusBarNotification.getNotification()));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m493a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m494a(Notification notification) {
        if (notification == null) {
            return false;
        }
        Object objA = com.xiaomi.push.am.a((Object) notification, "isGroupSummary", (Object[]) null);
        if (objA instanceof Boolean) {
            return ((Boolean) objA).booleanValue();
        }
        return false;
    }

    private boolean a(Context context) {
        if (!b(context)) {
            return false;
        }
        aq.m498a(context);
        return false;
    }

    private String b(Notification notification) {
        if (notification == null) {
            return null;
        }
        return m495b(notification) ? a(notification) : notification.getGroup();
    }

    private void b(Context context, int i, Notification notification) {
        String str;
        String strC = ar.c(notification);
        if (TextUtils.isEmpty(strC)) {
            str = "group restore not extract pkg from notification:" + i;
        } else {
            aq aqVarA = aq.a(context, strC);
            List<StatusBarNotification> listA = a(aqVarA);
            if (listA != null) {
                for (StatusBarNotification statusBarNotification : listA) {
                    Notification notification2 = statusBarNotification.getNotification();
                    if (notification2 != null && m495b(notification2) && statusBarNotification.getId() != i) {
                        Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
                        builderRecoverBuilder.setGroup(a(notification2));
                        ar.a(builderRecoverBuilder, m494a(notification2));
                        aqVarA.a(statusBarNotification.getId(), builderRecoverBuilder.build());
                        com.xiaomi.channel.commonutils.logger.b.b("group restore notification:" + statusBarNotification.getId());
                    }
                }
                return;
            }
            str = "group restore not get notifications";
        }
        com.xiaomi.channel.commonutils.logger.b.m28a(str);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private boolean m495b(Notification notification) {
        Bundle bundle;
        if (notification == null || notification.getGroup() == null || (bundle = notification.extras) == null) {
            return false;
        }
        return notification.getGroup().equals(String.format("pushmask_%s_%s", Long.valueOf(bundle.getLong("push_src_group_time")), a(notification)));
    }

    private boolean b(Context context) {
        return at.a(context).a(dm.NotificationAutoGroupSwitch.a(), true);
    }

    public String a(Context context, Notification.Builder builder, String str) {
        if (!m493a() || !a(context)) {
            return str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle extras = builder.getExtras();
        extras.putString("push_src_group_name", str);
        extras.putLong("push_src_group_time", jCurrentTimeMillis);
        return String.format("pushmask_%s_%s", Long.valueOf(jCurrentTimeMillis), str);
    }

    public void a(Context context, int i, Notification notification) {
        if (m493a()) {
            if (a(context)) {
                try {
                    b(context, i, notification);
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("group notify handle restore error " + e2);
                }
            }
            if (b(context)) {
                try {
                    a(context, i, notification, true);
                } catch (Exception e3) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("group notify handle auto error " + e3);
                }
            }
        }
    }
}
