package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ar {
    public static final a<String, String, String> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a<String, String, String> f5505b;
    public static final a<String, String, String> c;
    public static final a<String, String, String> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a<String, String, String> f5506e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f716a = {"com.mi.globalbrowser", "com.android.browser"};

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f715a = null;

    public static class a<F, S, T> {
        F a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        S f5507b;
        T c;

        private a(F f, S s, T t2) {
            this.a = f;
            this.f5507b = s;
            this.c = t2;
        }
    }

    static {
        String str = "canSound";
        a = new a<>("setSound", str, str);
        String str2 = "canVibrate";
        f5505b = new a<>("setVibrate", str2, str2);
        String str3 = "canLights";
        c = new a<>("setLights", str3, str3);
        String str4 = "canShowOnKeyguard";
        d = new a<>("setShowOnKeyguard", str4, str4);
        f5506e = new a<>("setFloat", "canFloat", "canShowFloat");
    }

    public static int a(ContentResolver contentResolver) {
        try {
            return Settings.Global.getInt(contentResolver, "user_aggregate", 0);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("get user aggregate failed, " + e2);
            return 0;
        }
    }

    static int a(Context context, String str) {
        return com.xiaomi.push.g.b(context, str);
    }

    public static int a(Context context, String str, String str2, a<String, String, String> aVar) {
        if (aVar == null) {
            return -1;
        }
        try {
            Bundle bundleA = a(context, aVar.f5507b, str, str2, (Bundle) null);
            if (bundleA == null || !bundleA.containsKey(aVar.c)) {
                return -1;
            }
            return bundleA.getBoolean(aVar.c) ? 1 : 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    private static Bundle a(Context context, String str, String str2, String str3, Bundle bundle) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("call notification provider failed!");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("package", str2);
        if (!TextUtils.isEmpty(str3)) {
            bundle2.putString("channel_id", str3);
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        return context.getContentResolver().call(Uri.parse("content://statusbar.notification"), str, (String) null, bundle2);
    }

    public static <T> T a(Notification notification, String str) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        try {
            return (T) bundle.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    public static <T> T a(Object obj, String str, T t2) {
        Object objA;
        Object obj2 = null;
        try {
            if (obj instanceof Notification) {
                objA = a((Notification) obj, str);
            } else {
                if (!(obj instanceof Map)) {
                    if (obj instanceof Bundle) {
                        objA = ((Bundle) obj).get(str);
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m28a("not support get value from classType:" + obj);
                    }
                    if (obj2 == null) {
                        return t2;
                    }
                    return (T) obj2;
                }
                objA = ((Map) obj).get(str);
            }
            obj2 = objA;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("get value error " + e2);
        }
        if (obj2 == null) {
            return t2;
        }
        return (T) obj2;
    }

    public static String a(Notification notification) {
        CharSequence charSequence;
        Bundle bundle = notification.extras;
        if (bundle != null) {
            charSequence = bundle.getCharSequence("android.title");
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("android.title.big");
            }
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("mipush.customTitle");
            }
        } else {
            charSequence = null;
        }
        return charSequence != null ? charSequence.toString() : "";
    }

    public static String a(Object obj) {
        return (String) a(obj, "msg_busi_type", "");
    }

    static void a(Notification notification, int i) {
        try {
            if (notification.extras != null) {
                notification.extras.putInt("miui.messageCount", i);
            }
            Object objA = com.xiaomi.push.am.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.am.a(objA, "setMessageCount", Integer.valueOf(i));
            }
        } catch (Exception unused) {
        }
    }

    static void a(Notification notification, int i, int i2) {
        if (notification != null) {
            if (notification.extras == null) {
                notification.extras = new Bundle();
            }
            notification.extras.putInt("is_priority", i);
            notification.extras.putInt("mipush_class", i2);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m507a(Notification notification, String str) {
        try {
            if (notification.extras != null) {
                notification.extras.putString("target_package", str);
            }
            Object objA = com.xiaomi.push.am.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.am.a(objA, "setTargetPkg", str);
            }
        } catch (Exception unused) {
        }
    }

    static void a(Notification notification, boolean z) {
        try {
            if (notification.extras != null) {
                notification.extras.putBoolean("miui.enableFloat", z);
            }
            Object objA = com.xiaomi.push.am.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.am.a(objA, "setEnableFloat", Boolean.valueOf(z));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    static void a(Context context, Intent intent) {
        String str;
        int i = -1;
        do {
            str = i < 0 ? f715a : f716a[i];
            if (TextUtils.isEmpty(str)) {
                i++;
            } else {
                intent.setPackage(str);
                try {
                    if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                        i++;
                    }
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("not found xm browser:" + e2);
                }
            }
            intent.setPackage(str);
            f715a = str;
        } while (i < f716a.length);
        str = null;
        intent.setPackage(str);
        f715a = str;
    }

    public static void a(Map<String, String> map, Bundle bundle, String str) {
        if (map == null || bundle == null || TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("cp map to b fail:" + str);
            return;
        }
        if (TextUtils.isEmpty(map.get(str))) {
            bundle.remove(str);
        } else {
            bundle.putString(str, map.get(str));
        }
    }

    public static boolean a(Notification.Builder builder, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setGroupAlertBehavior(z ? 2 : 1);
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.b("not support setGroupAlertBehavior");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m508a(ContentResolver contentResolver) {
        int iA = a(contentResolver);
        return iA == 1 || iA == 2;
    }

    public static boolean a(Context context, String str, String str2, a<String, String, String> aVar, boolean z) {
        if (aVar != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putBoolean(aVar.c, z);
                a(context, aVar.a, str, str2, bundle);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean a(Map<String, String> map) {
        return Boolean.parseBoolean((String) a(map, "not_suppress", "true"));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Notification.Action[] m509a(Notification notification) {
        Parcelable[] parcelableArray;
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            return actionArr;
        }
        Bundle bundle = notification.extras;
        if (bundle == null || (parcelableArray = bundle.getParcelableArray("mipush.customActions")) == null) {
            return null;
        }
        return (Notification.Action[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Notification.Action[].class);
    }

    public static String b(Notification notification) {
        CharSequence charSequence;
        Bundle bundle = notification.extras;
        if (bundle != null) {
            charSequence = bundle.getCharSequence("android.text");
            if (TextUtils.isEmpty(charSequence) && Build.VERSION.SDK_INT >= 21) {
                charSequence = notification.extras.getCharSequence("android.bigText");
            }
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("mipush.customContent");
            }
        } else {
            charSequence = null;
        }
        return charSequence != null ? charSequence.toString() : "";
    }

    public static void b(Notification notification, boolean z) {
        try {
            if (notification.extras != null) {
                notification.extras.putBoolean("miui.enableKeyguard", z);
            }
            Object objA = com.xiaomi.push.am.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.am.a(objA, "setEnableKeyguard", Boolean.valueOf(z));
            }
        } catch (Exception unused) {
        }
    }

    public static String c(Notification notification) {
        Object objA;
        String string = null;
        try {
            string = notification.extras != null ? notification.extras.getString("target_package") : null;
            return (!TextUtils.isEmpty(string) || (objA = com.xiaomi.push.am.a(notification, "extraNotification")) == null) ? string : (String) com.xiaomi.push.am.a(objA, "getTargetPkg", new Object[0]);
        } catch (Exception unused) {
            return string;
        }
    }
}
