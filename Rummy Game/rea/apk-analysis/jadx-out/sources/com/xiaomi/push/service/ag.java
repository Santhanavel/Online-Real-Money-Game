package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.gameskraft.rummyculture.BuildConfig;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.push.dt;
import com.xiaomi.push.eb;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ag {
    public static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile al f693a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final LinkedList<Pair<Integer, eb>> f694a = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ExecutorService f695a = Executors.newCachedThreadPool();

    private static class a implements Callable<Bitmap> {
        private Context a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f696a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f697a;

        public a(String str, Context context, boolean z) {
            this.a = context;
            this.f696a = str;
            this.f697a = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap call() throws Throwable {
            Bitmap bitmapA = null;
            if (TextUtils.isEmpty(this.f696a)) {
                com.xiaomi.channel.commonutils.logger.b.m28a("Failed get online picture/icon resource cause picUrl is empty");
                return null;
            }
            if (this.f696a.startsWith("http")) {
                ap.b bVarA = ap.a(this.a, this.f696a, this.f697a);
                if (bVarA != null) {
                    return bVarA.f710a;
                }
            } else {
                bitmapA = ap.a(this.a, this.f696a);
                if (bitmapA != null) {
                    return bitmapA;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m28a("Failed get online picture/icon resource");
            return bitmapA;
        }
    }

    public static class b {
        long a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Notification f698a;
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f699a;
        public long a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f700a = false;
    }

    static int a(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Integer.MAX_VALUE);
    }

    private static int a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    private static int a(Context context, String str, Map<String, String> map, int i) {
        ComponentName componentNameA;
        Intent intentB = b(context, str, map, i);
        if (intentB == null || (componentNameA = l.a(context, intentB)) == null) {
            return 0;
        }
        return componentNameA.hashCode();
    }

    private static int a(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private static Notification a(Notification notification) {
        Object objA = com.xiaomi.push.am.a(notification, "extraNotification");
        if (objA != null) {
            com.xiaomi.push.am.a(objA, "setCustomizedIcon", Boolean.TRUE);
        }
        return notification;
    }

    private static PendingIntent a(Context context, eb ebVar, String str, byte[] bArr, int i) {
        return a(context, ebVar, str, bArr, i, 0, a(context, ebVar, str));
    }

    private static PendingIntent a(Context context, eb ebVar, String str, byte[] bArr, int i, int i2, boolean z) {
        int i3;
        Intent intent;
        if (c(ebVar)) {
            i3 = RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
        } else {
            i3 = m486a(ebVar) ? 3000 : -1;
        }
        dt dtVarM342a = ebVar.m342a();
        String strM309a = dtVarM342a != null ? dtVarM342a.m309a() : "";
        boolean zM486a = m486a(ebVar);
        if (dtVarM342a != null && !TextUtils.isEmpty(dtVarM342a.f365e)) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(dtVarM342a.f365e));
            try {
                String protocol = new URL(dtVarM342a.f365e).getProtocol();
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    ar.a(context, intent2);
                } else {
                    intent2.setPackage(str);
                }
            } catch (MalformedURLException unused) {
                com.xiaomi.channel.commonutils.logger.b.m28a("meet URL exception : " + dtVarM342a.f365e);
                intent2.setPackage(str);
            }
            intent2.addFlags(268435456);
            intent2.putExtra("messageId", strM309a);
            intent2.putExtra("eventMessageType", i3);
            return Build.VERSION.SDK_INT >= 31 ? PendingIntent.getActivity(context, 0, intent2, 33554432) : PendingIntent.getActivity(context, 0, intent2, 134217728);
        }
        if (zM486a) {
            intent = new Intent();
            intent.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
        } else {
            intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent.setComponent(new ComponentName(str, "com.xiaomi.mipush.sdk.PushMessageHandler"));
        }
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_notified", true);
        intent.addCategory(String.valueOf(i));
        intent.addCategory(String.valueOf(strM309a));
        intent.putExtra("notification_click_button", i2);
        intent.putExtra("messageId", strM309a);
        intent.putExtra("eventMessageType", i3);
        if (zM486a || !z) {
            a(context, intent, ebVar, dtVarM342a, strM309a, i2);
            return Build.VERSION.SDK_INT >= 31 ? PendingIntent.getService(context, 0, intent, 33554432) : PendingIntent.getService(context, 0, intent, 134217728);
        }
        Intent intent3 = new Intent();
        intent3.setComponent(a(str));
        intent3.addFlags(276824064);
        intent3.putExtra("mipush_serviceIntent", intent);
        intent3.addCategory(String.valueOf(i));
        intent3.addCategory(String.valueOf(strM309a));
        intent3.addCategory(String.valueOf(i2));
        a(context, intent3, ebVar, dtVarM342a, strM309a, i2);
        a(intent3);
        return Build.VERSION.SDK_INT >= 31 ? PendingIntent.getActivity(context, 0, intent3, 33554432) : PendingIntent.getActivity(context, 0, intent3, 134217728);
    }

    private static PendingIntent a(Context context, String str, eb ebVar, byte[] bArr, int i, int i2) {
        Map<String, String> mapM310a = ebVar.m342a().m310a();
        if (mapM310a == null) {
            return null;
        }
        boolean zA = a(context, ebVar, str);
        if (zA) {
            return a(context, ebVar, str, bArr, i, i2, zA);
        }
        Intent intentM482a = m482a(context, str, mapM310a, i2);
        if (intentM482a != null) {
            return PendingIntent.getActivity(context, 0, intentM482a, Build.VERSION.SDK_INT >= 31 ? 33554432 : 134217728);
        }
        return null;
    }

    public static ComponentName a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Intent m482a(Context context, String str, Map<String, String> map, int i) {
        if (m490b(map)) {
            return a(context, str, map, String.format("cust_btn_%s_ne", Integer.valueOf(i)), String.format("cust_btn_%s_iu", Integer.valueOf(i)), String.format("cust_btn_%s_ic", Integer.valueOf(i)), String.format("cust_btn_%s_wu", Integer.valueOf(i)));
        }
        if (i == 1) {
            return a(context, str, map, "notification_style_button_left_notify_effect", "notification_style_button_left_intent_uri", "notification_style_button_left_intent_class", "notification_style_button_left_web_uri");
        }
        if (i == 2) {
            return a(context, str, map, "notification_style_button_mid_notify_effect", "notification_style_button_mid_intent_uri", "notification_style_button_mid_intent_class", "notification_style_button_mid_web_uri");
        }
        if (i == 3) {
            return a(context, str, map, "notification_style_button_right_notify_effect", "notification_style_button_right_intent_uri", "notification_style_button_right_intent_class", "notification_style_button_right_web_uri");
        }
        if (i != 4) {
            return null;
        }
        return a(context, str, map, "notification_colorful_button_notify_effect", "notification_colorful_button_intent_uri", "notification_colorful_button_intent_class", "notification_colorful_button_web_uri");
    }

    private static Intent a(Context context, String str, Map<String, String> map, String str2, String str3, String str4, String str5) {
        Intent launchIntentForPackage;
        Intent intent;
        StringBuilder sb;
        String message;
        String str6 = map.get(str2);
        if (TextUtils.isEmpty(str6)) {
            return null;
        }
        if (bd.a.equals(str6)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e2.getMessage());
                launchIntentForPackage = null;
            }
        } else if (bd.f5515b.equals(str6)) {
            if (map.containsKey(str3)) {
                String str7 = map.get(str3);
                if (str7 != null) {
                    try {
                        intent = Intent.parseUri(str7, 1);
                        try {
                            intent.setPackage(str);
                        } catch (URISyntaxException e3) {
                            e = e3;
                            sb = new StringBuilder();
                            sb.append("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                        }
                    } catch (URISyntaxException e4) {
                        e = e4;
                        intent = null;
                    }
                    launchIntentForPackage = intent;
                }
            } else if (map.containsKey(str4)) {
                String str8 = map.get(str4);
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(str, str8));
                launchIntentForPackage = intent2;
            }
            launchIntentForPackage = null;
        } else {
            if (bd.c.equals(str6)) {
                String str9 = map.get(str5);
                if (!TextUtils.isEmpty(str9)) {
                    String strTrim = str9.trim();
                    if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                        strTrim = "http://" + strTrim;
                    }
                    try {
                        String protocol = new URL(strTrim).getProtocol();
                        if ("http".equals(protocol) || "https".equals(protocol)) {
                            intent = new Intent("android.intent.action.VIEW");
                            try {
                                intent.setData(Uri.parse(strTrim));
                                ar.a(context, intent);
                            } catch (MalformedURLException e5) {
                                e = e5;
                                sb = new StringBuilder();
                                sb.append("Cause: ");
                                message = e.getMessage();
                                sb.append(message);
                                com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                            }
                            launchIntentForPackage = intent;
                        }
                    } catch (MalformedURLException e6) {
                        e = e6;
                        intent = null;
                    }
                }
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                    return launchIntentForPackage;
                }
                if (Build.VERSION.SDK_INT >= 30 && !com.xiaomi.push.l.m439a(context) && bd.c.equals(str6)) {
                    return launchIntentForPackage;
                }
                com.xiaomi.channel.commonutils.logger.b.m28a("not resolve activity:" + launchIntentForPackage + "for buttons");
            } catch (Exception e7) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e7.getMessage());
            }
        }
        return null;
    }

    private static Bitmap a(Context context, int i) {
        return a(context.getResources().getDrawable(i));
    }

    private static Bitmap a(Context context, String str, boolean z) {
        Bitmap bitmap;
        Future futureSubmit = f695a.submit(new a(str, context, z));
        try {
            try {
                bitmap = (Bitmap) futureSubmit.get(180L, TimeUnit.SECONDS);
                if (bitmap == null) {
                    futureSubmit.cancel(true);
                }
            } catch (Throwable th) {
                futureSubmit.cancel(true);
                throw th;
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            futureSubmit.cancel(true);
            bitmap = null;
        }
        return bitmap;
    }

    public static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private static RemoteViews a(Context context, eb ebVar, byte[] bArr) {
        dt dtVarM342a = ebVar.m342a();
        String strA = a(ebVar);
        if (dtVarM342a != null && dtVarM342a.m310a() != null) {
            Map<String, String> mapM310a = dtVarM342a.m310a();
            String str = mapM310a.get("layout_name");
            String str2 = mapM310a.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(strA);
                    int identifier = resourcesForApplication.getIdentifier(str, "layout", strA);
                    if (identifier == 0) {
                        return null;
                    }
                    RemoteViews remoteViews = new RemoteViews(strA, identifier);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("text")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("text");
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string = jSONObject2.getString(next);
                                int identifier2 = resourcesForApplication.getIdentifier(next, "id", strA);
                                if (identifier2 > 0) {
                                    remoteViews.setTextViewText(identifier2, string);
                                }
                            }
                        }
                        if (jSONObject.has("image")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("image");
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String string2 = jSONObject3.getString(next2);
                                int identifier3 = resourcesForApplication.getIdentifier(next2, "id", strA);
                                int identifier4 = resourcesForApplication.getIdentifier(string2, "drawable", strA);
                                if (identifier3 > 0) {
                                    remoteViews.setImageViewResource(identifier3, identifier4);
                                }
                            }
                        }
                        if (jSONObject.has("time")) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject("time");
                            Iterator<String> itKeys3 = jSONObject4.keys();
                            while (itKeys3.hasNext()) {
                                String next3 = itKeys3.next();
                                String string3 = jSONObject4.getString(next3);
                                if (string3.length() == 0) {
                                    string3 = "yy-MM-dd hh:mm";
                                }
                                int identifier5 = resourcesForApplication.getIdentifier(next3, "id", strA);
                                if (identifier5 > 0) {
                                    remoteViews.setTextViewText(identifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                                }
                            }
                        }
                        return remoteViews;
                    } catch (JSONException e2) {
                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e3) {
                    com.xiaomi.channel.commonutils.logger.b.a(e3);
                }
            }
        }
        return null;
    }

    @TargetApi(16)
    private static com.xiaomi.push.bj a(Context context, eb ebVar, byte[] bArr, String str, int i) {
        PendingIntent pendingIntentA;
        String strA = a(ebVar);
        Map<String, String> mapM310a = ebVar.m342a().m310a();
        String str2 = mapM310a.get("notification_style_type");
        com.xiaomi.push.bj bjVarA = (!com.xiaomi.push.l.m439a(context) || f693a == null) ? null : f693a.a(context, i, strA, mapM310a);
        if (bjVarA != null) {
            bjVarA.a(mapM310a);
            return bjVarA;
        }
        if ("2".equals(str2)) {
            com.xiaomi.push.bj bjVar = new com.xiaomi.push.bj(context);
            Bitmap bitmapA = TextUtils.isEmpty(mapM310a.get("notification_bigPic_uri")) ? null : a(context, mapM310a.get("notification_bigPic_uri"), false);
            if (bitmapA == null) {
                com.xiaomi.channel.commonutils.logger.b.m28a("can not get big picture.");
                return bjVar;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(bjVar);
            bigPictureStyle.bigPicture(bitmapA);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            bjVar.setStyle(bigPictureStyle);
            return bjVar;
        }
        if (BuildConfig.DISABLE_CONSOLE.equals(str2)) {
            com.xiaomi.push.bj bjVar2 = new com.xiaomi.push.bj(context);
            bjVar2.setStyle(new Notification.BigTextStyle().bigText(str));
            return bjVar2;
        }
        if ("4".equals(str2) && com.xiaomi.push.l.m438a()) {
            com.xiaomi.push.bi biVar = new com.xiaomi.push.bi(context, strA);
            if (!TextUtils.isEmpty(mapM310a.get("notification_banner_image_uri"))) {
                biVar.setLargeIcon(a(context, mapM310a.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(mapM310a.get("notification_banner_icon_uri"))) {
                biVar.b(a(context, mapM310a.get("notification_banner_icon_uri"), false));
            }
            biVar.a(mapM310a);
            return biVar;
        }
        if (!"3".equals(str2) || !com.xiaomi.push.l.m438a()) {
            return new com.xiaomi.push.bj(context);
        }
        com.xiaomi.push.bk bkVar = new com.xiaomi.push.bk(context, i, strA);
        if (!TextUtils.isEmpty(mapM310a.get("notification_colorful_button_text")) && (pendingIntentA = a(context, strA, ebVar, bArr, i, 4)) != null) {
            bkVar.a(mapM310a.get("notification_colorful_button_text"), pendingIntentA).mo205a(mapM310a.get("notification_colorful_button_bg_color"));
        }
        if (!TextUtils.isEmpty(mapM310a.get("notification_colorful_bg_color"))) {
            bkVar.b(mapM310a.get("notification_colorful_bg_color"));
        } else if (!TextUtils.isEmpty(mapM310a.get("notification_colorful_bg_image_uri"))) {
            bkVar.setLargeIcon(a(context, mapM310a.get("notification_colorful_bg_image_uri"), false));
        }
        bkVar.a(mapM310a);
        return bkVar;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:30:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v23 */
    @SuppressLint({"NewApi"})
    private static b a(Context context, eb ebVar, byte[] bArr, RemoteViews remoteViews, PendingIntent pendingIntent, int i) throws Throwable {
        com.xiaomi.push.bj bjVar;
        boolean z;
        int iA;
        boolean z2;
        boolean z3;
        String strA;
        boolean z4;
        boolean z5;
        boolean z6;
        b bVar;
        int iA2;
        Bitmap bitmapA;
        int i2;
        Bitmap bitmapA2;
        StringBuilder sb;
        String strA2;
        b bVar2 = new b();
        dt dtVarM342a = ebVar.m342a();
        String strA3 = a(ebVar);
        Map<String, String> mapM310a = dtVarM342a.m310a();
        String[] strArrA = a(context, dtVarM342a);
        if (remoteViews != null) {
            bjVar = new com.xiaomi.push.bj(context);
            bjVar.setCustomContentView(remoteViews);
        } else {
            bjVar = (mapM310a == null || !mapM310a.containsKey("notification_style_type")) ? new com.xiaomi.push.bj(context) : a(context, ebVar, bArr, strArrA[1], i);
        }
        com.xiaomi.push.bj bjVar2 = bjVar;
        a(bjVar2, context, ebVar.b(), ebVar, bArr, i);
        bjVar2.setContentTitle(strArrA[0]);
        bjVar2.setContentText(strArrA[1]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        bjVar2.setWhen(jCurrentTimeMillis);
        String strA4 = a(mapM310a, "notification_show_when");
        if (!TextUtils.isEmpty(strA4)) {
            bjVar2.setShowWhen(Boolean.parseBoolean(strA4));
        } else if (Build.VERSION.SDK_INT >= 24) {
            bjVar2.setShowWhen(true);
        }
        bjVar2.setContentIntent(pendingIntent);
        int iA3 = a(context, strA3, "mipush_notification");
        int iA4 = a(context, strA3, "mipush_small_notification");
        if (iA3 <= 0 || iA4 <= 0) {
            if (com.xiaomi.push.l.m439a(context)) {
                z = false;
            } else {
                String strA5 = a(mapM310a, "fcm_icon_uri");
                String strA6 = a(mapM310a, "fcm_icon_color");
                if (TextUtils.isEmpty(strA5) || TextUtils.isEmpty(strA6) || (iA = a(context, strA3, strA5)) <= 0) {
                    z = false;
                } else {
                    bjVar2.setSmallIcon(iA);
                    bjVar2.mo205a(strA6);
                    z = true;
                }
            }
            if (!z) {
                if (Build.VERSION.SDK_INT >= 23) {
                    bjVar2.setSmallIcon(Icon.createWithResource(strA3, ar.a(context, strA3)));
                } else {
                    bjVar2.setSmallIcon(b(context, strA3));
                }
            }
        } else {
            bjVar2.setLargeIcon(a(context, iA3));
            bjVar2.setSmallIcon(iA4);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (mapM310a == null) {
                bitmapA2 = null;
                i2 = 1;
            } else {
                i2 = 1;
                bitmapA2 = a(context, mapM310a.get("notification_small_icon_uri"), true);
            }
            if (bitmapA2 != null) {
                Object[] objArr = new Object[i2];
                objArr[0] = bitmapA2;
                Object objA = com.xiaomi.push.am.a("android.graphics.drawable.Icon", "createWithBitmap", objArr);
                if (objA != null) {
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = objA;
                    com.xiaomi.push.am.a((Object) bjVar2, "setSmallIcon", objArr2);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("miui.isGrayscaleIcon", i2);
                    bjVar2.addExtras(bundle);
                } else {
                    sb = new StringBuilder();
                    sb.append("failed te get small icon with url:");
                    strA2 = mapM310a.get("notification_small_icon_uri");
                }
                bjVar2.mo205a(a(mapM310a, "notification_small_icon_color"));
            } else {
                sb = new StringBuilder();
                sb.append("failed to get small icon url:");
                strA2 = a(mapM310a, "notification_small_icon_uri");
            }
            sb.append(strA2);
            com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
            bjVar2.mo205a(a(mapM310a, "notification_small_icon_color"));
        }
        String strA7 = a(mapM310a, "__dynamic_icon_uri");
        boolean z7 = Boolean.parseBoolean(a(mapM310a, "__adiom")) || !com.xiaomi.push.l.m438a();
        if (TextUtils.isEmpty(strA7) || !z7) {
            z2 = false;
        } else {
            if (strA7.startsWith("http")) {
                ap.b bVarA = ap.a(context, strA7, true);
                if (bVarA != null) {
                    bitmapA = bVarA.f710a;
                    bVar2.a = bVarA.a;
                } else {
                    bitmapA = null;
                }
            } else {
                bitmapA = ap.a(context, strA7);
            }
            if (bitmapA != null) {
                bjVar2.setLargeIcon(bitmapA);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        Bitmap bitmapA3 = mapM310a == null ? null : a(context, mapM310a.get("notification_large_icon_uri"), true);
        if (bitmapA3 != null) {
            bjVar2.setLargeIcon(bitmapA3);
        }
        String str = "com.xiaomi.xmsf";
        if (mapM310a == null || Build.VERSION.SDK_INT < 24) {
            z3 = false;
            strA = null;
            z4 = false;
            z5 = true;
        } else {
            String strA8 = mapM310a.get("notification_group");
            boolean z8 = Boolean.parseBoolean(mapM310a.get("notification_is_summary"));
            boolean z9 = Boolean.parseBoolean(mapM310a.get("notification_group_disable_default"));
            if (TextUtils.isEmpty(strA8) && (com.xiaomi.push.l.m438a() || !z9)) {
                strA8 = a(ebVar);
            }
            String str2 = strA8;
            com.xiaomi.push.am.a((Object) bjVar2, "setGroupSummary", Boolean.valueOf(z8));
            String str3 = mapM310a.get("notification_style_type");
            if ("com.xiaomi.xmsf".equals(context.getPackageName()) && ("4".equals(str3) || "3".equals(str3))) {
                z4 = true;
                z5 = true;
                strA = a(ebVar) + "_custom_" + jCurrentTimeMillis;
                z3 = z8;
            } else {
                z3 = z8;
                z4 = false;
                z5 = true;
                strA = str2;
            }
        }
        bjVar2.setAutoCancel(z5);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mapM310a != null && mapM310a.containsKey("ticker")) {
            bjVar2.setTicker(mapM310a.get("ticker"));
        }
        if (jCurrentTimeMillis2 - a > 10000) {
            a = jCurrentTimeMillis2;
            iA2 = dtVarM342a.f352a;
            if (m489b(context, strA3)) {
                iA2 = a(context, strA3);
            }
            bjVar2.setDefaults(iA2);
            if (mapM310a == null || (iA2 & 1) == 0) {
                z6 = z2;
                bVar = bVar2;
            } else {
                String str4 = mapM310a.get("sound_uri");
                if (TextUtils.isEmpty(str4)) {
                    z6 = z2;
                    bVar = bVar2;
                } else {
                    bVar = bVar2;
                    StringBuilder sb2 = new StringBuilder();
                    z6 = z2;
                    sb2.append("android.resource://");
                    sb2.append(strA3);
                    if (str4.startsWith(sb2.toString())) {
                        bjVar2.setDefaults(iA2 ^ 1);
                        bjVar2.setSound(Uri.parse(str4));
                    }
                }
            }
        } else {
            z6 = z2;
            bVar = bVar2;
            iA2 = -100;
        }
        if (mapM310a == null || Build.VERSION.SDK_INT < 26) {
            str = "com.xiaomi.xmsf";
            if (mapM310a != null && Build.VERSION.SDK_INT < 26) {
                com.xiaomi.push.am.a((Object) bjVar2, "setPriority", Integer.valueOf(c(mapM310a)));
            }
        } else {
            aq aqVarA = aq.a(context, strA3);
            int iA5 = a(mapM310a);
            if (iA5 > 0) {
                com.xiaomi.push.am.a((Object) bjVar2, "setTimeoutAfter", Long.valueOf(iA5 * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA));
            }
            am.a(dtVarM342a);
            String str5 = mapM310a.get("channel_id");
            if (!TextUtils.isEmpty(str5) || context.getApplicationInfo().targetSdkVersion >= 26) {
                String strA9 = a(context, strA3, mapM310a);
                int iB = b(mapM310a);
                int i3 = dtVarM342a.f352a;
                String str6 = mapM310a.get("channel_description");
                String str7 = mapM310a.get("sound_uri");
                String str8 = mapM310a.get("channel_perm");
                br.a(context, mapM310a, bjVar2, jCurrentTimeMillis);
                com.xiaomi.push.am.a((Object) bjVar2, "setChannelId", am.a(aqVarA, str5, strA9, str6, i3, iB, str7, str8));
                if (iA2 == -100 && ar.a(mapM310a)) {
                    ar.a(bjVar2, z3);
                }
                if ("pulldown".equals(ar.a((Object) mapM310a)) && ar.a(mapM310a) && Objects.equals(mapM310a.get("pull_down_pop_type"), "0")) {
                    ar.a(bjVar2, z3);
                }
                if ("tts".equals(ar.a((Object) mapM310a)) && ar.a(mapM310a)) {
                    ar.a(bjVar2, z3);
                }
            }
            String str9 = mapM310a.get("background_color");
            if (!TextUtils.isEmpty(str9)) {
                try {
                    int i4 = Integer.parseInt(str9);
                    bjVar2.setOngoing(true);
                    bjVar2.setColor(i4);
                    com.xiaomi.push.am.a((Object) bjVar2, "setColorized", Boolean.TRUE);
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
        }
        if (strA != null) {
            if (!z4) {
                strA = an.a().a(context, bjVar2, strA);
            }
            com.xiaomi.push.am.a((Object) bjVar2, "setGroup", strA);
        }
        if (com.xiaomi.push.l.m442b() && str.equals(context.getPackageName())) {
            com.xiaomi.push.am.a("miui.util.NotificationHelper", "setTargetPkg", context, bjVar2, a(ebVar));
        }
        Notification notification = bjVar2.getNotification();
        if (z6 && com.xiaomi.push.l.m438a()) {
            a(notification);
        }
        if (mapM310a != null) {
            if (notification.extras == null) {
                notification.extras = new Bundle();
            }
            if (!TextUtils.isEmpty(mapM310a.get("enable_keyguard"))) {
                ar.b(notification, Boolean.parseBoolean(mapM310a.get("enable_keyguard")));
            }
            if (!TextUtils.isEmpty(mapM310a.get("enable_float"))) {
                ar.a(notification, Boolean.parseBoolean(mapM310a.get("enable_float")));
            }
            if (!TextUtils.isEmpty(mapM310a.get("float_small_win")) && "0".equals(mapM310a.get("float_small_win")) && com.xiaomi.push.g.m431b(context, strA3)) {
                ar.a(notification, false);
            }
            int iA6 = com.xiaomi.push.s.a(mapM310a.get("section_is_prr"), -1);
            int iA7 = com.xiaomi.push.s.a(mapM310a.get("section_prr_cl"), -1);
            if (iA6 >= 0 && iA7 >= 0) {
                ar.a(notification, iA6, iA7);
            }
        }
        b bVar3 = bVar;
        bVar3.f698a = notification;
        return bVar3;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static c m483a(Context context, eb ebVar, byte[] bArr) {
        int iC;
        Map<String, String> mapM310a;
        StringBuilder sb;
        String str;
        String str2;
        c cVar = new c();
        com.xiaomi.push.g.a aVarA = com.xiaomi.push.g.a(context, a(ebVar), true);
        dt dtVarM342a = ebVar.m342a();
        if (dtVarM342a != null) {
            iC = dtVarM342a.c();
            mapM310a = dtVarM342a.m310a();
        } else {
            iC = 0;
            mapM310a = null;
        }
        int iB = com.xiaomi.push.s.b(a(ebVar), iC);
        if (com.xiaomi.push.l.m439a(context) && aVarA == com.xiaomi.push.g.a.NOT_ALLOWED) {
            str2 = "Do not notify because user block " + a(ebVar) + "‘s notification";
        } else if (com.xiaomi.push.l.m439a(context) && f693a != null && f693a.m491a(context, iB, a(ebVar), mapM310a)) {
            str2 = "Do not notify because card notification is canceled or sequence incorrect";
        } else {
            RemoteViews remoteViewsA = a(context, ebVar, bArr);
            PendingIntent pendingIntentA = a(context, ebVar, ebVar.b(), bArr, iB);
            if (pendingIntentA != null) {
                b bVarA = a(context, ebVar, bArr, remoteViewsA, pendingIntentA, iB);
                cVar.a = bVarA.a;
                cVar.f699a = a(ebVar);
                Notification notification = bVarA.f698a;
                String[] strArrA = a(context, dtVarM342a);
                try {
                    notification.getClass().getMethod("setLatestEventInfo", Context.class, CharSequence.class, CharSequence.class, PendingIntent.class).invoke(notification, context, strArrA[0], strArrA[1], pendingIntentA);
                } catch (IllegalAccessException e2) {
                    e = e2;
                    sb = new StringBuilder();
                    str = "meet illegal access error. ";
                    sb.append(str);
                    sb.append(e);
                    com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    sb = new StringBuilder();
                    str = "meet illegal argument error. ";
                    sb.append(str);
                    sb.append(e);
                    com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                } catch (NoSuchMethodException e4) {
                    e = e4;
                    sb = new StringBuilder();
                    str = "meet no such method error. ";
                    sb.append(str);
                    sb.append(e);
                    com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                } catch (InvocationTargetException e5) {
                    e = e5;
                    sb = new StringBuilder();
                    str = "meet invocation target error. ";
                    sb.append(str);
                    sb.append(e);
                    com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                }
                Map<String, String> mapM310a2 = dtVarM342a.m310a();
                if (mapM310a2 != null && mapM310a2.containsKey("ticker")) {
                    notification.tickerText = mapM310a2.get("ticker");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - a > 10000) {
                    a = jCurrentTimeMillis;
                    int iA = dtVarM342a.f352a;
                    if (m489b(context, a(ebVar))) {
                        iA = a(context, a(ebVar));
                    }
                    notification.defaults = iA;
                    if (mapM310a2 != null && (iA & 1) != 0) {
                        String str3 = mapM310a2.get("sound_uri");
                        if (!TextUtils.isEmpty(str3)) {
                            if (str3.startsWith("android.resource://" + a(ebVar))) {
                                notification.defaults = iA ^ 1;
                                notification.sound = Uri.parse(str3);
                            }
                        }
                    }
                }
                notification.flags |= 16;
                if (remoteViewsA != null) {
                    notification.contentView = remoteViewsA;
                }
                if (com.xiaomi.push.l.m438a() && Build.VERSION.SDK_INT >= 19) {
                    if (!TextUtils.isEmpty(dtVarM342a.m309a())) {
                        notification.extras.putString("message_id", dtVarM342a.m309a());
                    }
                    notification.extras.putString("local_paid", ebVar.m343a());
                    ar.a(mapM310a, notification.extras, "msg_busi_type");
                    ar.a(mapM310a, notification.extras, "disable_notification_flags");
                    String str4 = dtVarM342a.m315b() == null ? null : dtVarM342a.m315b().get("score_info");
                    if (!TextUtils.isEmpty(str4)) {
                        notification.extras.putString("score_info", str4);
                    }
                    notification.extras.putString("pushUid", a(dtVarM342a.f356a, "n_stats_expose"));
                    int i = -1;
                    if (c(ebVar)) {
                        i = RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
                    } else if (m486a(ebVar)) {
                        i = 3000;
                    }
                    notification.extras.putString("eventMessageType", String.valueOf(i));
                    notification.extras.putString("target_package", a(ebVar));
                }
                String str5 = dtVarM342a.m310a() == null ? null : dtVarM342a.m310a().get("message_count");
                if (com.xiaomi.push.l.m438a() && str5 != null) {
                    try {
                        ar.a(notification, Integer.parseInt(str5));
                    } catch (NumberFormatException e6) {
                        com.xiaomi.channel.commonutils.logger.b.d("fail to set message count. " + e6);
                    }
                }
                String strA = a(ebVar);
                if (!com.xiaomi.push.l.m442b() && com.xiaomi.push.l.m439a(context)) {
                    ar.m507a(notification, strA);
                }
                aq aqVarA = aq.a(context, strA);
                if (com.xiaomi.push.l.m439a(context) && f693a != null) {
                    f693a.a(ebVar, dtVarM342a.m310a(), iB, notification);
                }
                if (com.xiaomi.push.l.m439a(context) && f693a != null && f693a.a(dtVarM342a.m310a(), iB, notification)) {
                    com.xiaomi.channel.commonutils.logger.b.b("consume this notificaiton by agent");
                } else {
                    aqVarA.a(iB, notification);
                    cVar.f700a = true;
                }
                if (com.xiaomi.push.l.m438a() && com.xiaomi.push.l.m439a(context)) {
                    an.a().a(context, iB, notification);
                    br.m530a(context, strA, iB, dtVarM342a.m309a(), notification);
                }
                if (Build.VERSION.SDK_INT < 26) {
                    String strM309a = dtVarM342a != null ? dtVarM342a.m309a() : null;
                    com.xiaomi.push.ab abVarA = com.xiaomi.push.ab.a(context);
                    int iA2 = a(dtVarM342a.m310a());
                    if (iA2 > 0 && !TextUtils.isEmpty(strM309a)) {
                        String str6 = "n_timeout_" + strM309a;
                        abVarA.m87a(str6);
                        abVarA.b(new ah(str6, aqVarA, iB), iA2);
                    }
                }
                Pair<Integer, eb> pair = new Pair<>(Integer.valueOf(iB), ebVar);
                synchronized (f694a) {
                    f694a.add(pair);
                    if (f694a.size() > 100) {
                        f694a.remove();
                    }
                }
                return cVar;
            }
            str2 = "The click PendingIntent is null. ";
        }
        com.xiaomi.channel.commonutils.logger.b.m28a(str2);
        return cVar;
    }

    private static String a(Context context, String str, Map<String, String> map) {
        return (map == null || TextUtils.isEmpty(map.get("channel_name"))) ? com.xiaomi.push.g.m430b(context, str) : map.get("channel_name");
    }

    public static String a(eb ebVar) {
        dt dtVarM342a;
        if ("com.xiaomi.xmsf".equals(ebVar.f446b) && (dtVarM342a = ebVar.m342a()) != null && dtVarM342a.m310a() != null) {
            String str = dtVarM342a.m310a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return ebVar.f446b;
    }

    public static String a(Map<String, String> map, int i) {
        String str;
        if (i == 0) {
            str = "notify_effect";
        } else if (m490b(map)) {
            str = String.format("cust_btn_%s_ne", Integer.valueOf(i));
        } else if (i == 1) {
            str = "notification_style_button_left_notify_effect";
        } else if (i == 2) {
            str = "notification_style_button_mid_notify_effect";
        } else if (i == 3) {
            str = "notification_style_button_right_notify_effect";
        } else {
            str = i == 4 ? "notification_colorful_button_notify_effect" : null;
        }
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    private static String a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    private static void a(Context context, Intent intent, eb ebVar, dt dtVar, String str, int i) {
        if (ebVar == null || dtVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strA = a(dtVar.m310a(), i);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        if (bd.a.equals(strA) || bd.f5515b.equals(strA) || bd.c.equals(strA)) {
            intent.putExtra("messageId", str);
            intent.putExtra("local_paid", ebVar.f442a);
            if (!TextUtils.isEmpty(ebVar.f446b)) {
                intent.putExtra("target_package", ebVar.f446b);
            }
            intent.putExtra("job_key", a(dtVar.m310a(), "jobkey"));
            intent.putExtra(i + "_target_component", a(context, ebVar.f446b, dtVar.m310a(), i));
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m484a(Context context, String str) {
        a(context, str, -1);
    }

    public static void a(Context context, String str, int i) {
        a(context, str, i, -1);
    }

    public static void a(Context context, String str, int i, int i2) {
        int iHashCode;
        if (context == null || TextUtils.isEmpty(str) || i < -1) {
            return;
        }
        aq aqVarA = aq.a(context, str);
        List<StatusBarNotification> listM506b = aqVarA.m506b();
        if (com.xiaomi.push.s.a(listM506b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        boolean z = false;
        if (i == -1) {
            iHashCode = 0;
            z = true;
        } else {
            iHashCode = ((str.hashCode() / 10) * 10) + i;
        }
        for (StatusBarNotification statusBarNotification : listM506b) {
            if (!TextUtils.isEmpty(String.valueOf(statusBarNotification.getId()))) {
                int id = statusBarNotification.getId();
                if (!z) {
                    if (iHashCode == id) {
                        d.a(context, statusBarNotification, i2);
                        linkedList.add(statusBarNotification);
                        aqVarA.a(id);
                        break;
                    }
                } else {
                    linkedList.add(statusBarNotification);
                    aqVarA.a(id);
                }
            }
        }
        a(context, (LinkedList<? extends Object>) linkedList);
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        aq aqVarA = aq.a(context, str);
        List<StatusBarNotification> listM506b = aqVarA.m506b();
        if (com.xiaomi.push.s.a(listM506b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (StatusBarNotification statusBarNotification : listM506b) {
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && !TextUtils.isEmpty(String.valueOf(statusBarNotification.getId()))) {
                int id = statusBarNotification.getId();
                String strA = ar.a(notification);
                String strB = ar.b(notification);
                if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strB) && a(strA, str2) && a(strB, str3)) {
                    linkedList.add(statusBarNotification);
                    aqVarA.a(id);
                }
            }
        }
        a(context, (LinkedList<? extends Object>) linkedList);
    }

    public static void a(Context context, LinkedList<? extends Object> linkedList) {
    }

    private static void a(Intent intent) {
        try {
            Method declaredMethod = intent.getClass().getDeclaredMethod("addMiuiFlags", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(intent, 2);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.b("insert flags error " + e2);
        }
    }

    @TargetApi(16)
    private static void a(com.xiaomi.push.bj bjVar, Context context, String str, eb ebVar, byte[] bArr, int i) {
        PendingIntent pendingIntentA;
        PendingIntent pendingIntentA2;
        PendingIntent pendingIntentA3;
        PendingIntent pendingIntentA4;
        Map<String, String> mapM310a = ebVar.m342a().m310a();
        if (TextUtils.equals("3", mapM310a.get("notification_style_type")) || TextUtils.equals("4", mapM310a.get("notification_style_type"))) {
            return;
        }
        if (m490b(mapM310a)) {
            for (int i2 = 1; i2 <= 3; i2++) {
                String str2 = mapM310a.get(String.format("cust_btn_%s_n", Integer.valueOf(i2)));
                if (!TextUtils.isEmpty(str2) && (pendingIntentA4 = a(context, str, ebVar, bArr, i, i2)) != null) {
                    bjVar.addAction(0, str2, pendingIntentA4);
                }
            }
            return;
        }
        if (!TextUtils.isEmpty(mapM310a.get("notification_style_button_left_name")) && (pendingIntentA3 = a(context, str, ebVar, bArr, i, 1)) != null) {
            bjVar.addAction(0, mapM310a.get("notification_style_button_left_name"), pendingIntentA3);
        }
        if (!TextUtils.isEmpty(mapM310a.get("notification_style_button_mid_name")) && (pendingIntentA2 = a(context, str, ebVar, bArr, i, 2)) != null) {
            bjVar.addAction(0, mapM310a.get("notification_style_button_mid_name"), pendingIntentA2);
        }
        if (TextUtils.isEmpty(mapM310a.get("notification_style_button_right_name")) || (pendingIntentA = a(context, str, ebVar, bArr, i, 3)) == null) {
            return;
        }
        bjVar.addAction(0, mapM310a.get("notification_style_button_right_name"), pendingIntentA);
    }

    private static boolean a(Context context, eb ebVar, String str) {
        if (ebVar != null && ebVar.m342a() != null && ebVar.m342a().m310a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(ebVar.m342a().m310a().get("use_clicked_activity")) && l.a(context, a(str));
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("should clicked activity params are null.");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m485a(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && Arrays.asList(runningAppProcessInfo.pkgList).contains(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(dt dtVar) {
        if (dtVar == null) {
            return false;
        }
        String strM309a = dtVar.m309a();
        return !TextUtils.isEmpty(strM309a) && strM309a.length() == 22 && "satuigmo".indexOf(strM309a.charAt(0)) >= 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m486a(eb ebVar) {
        dt dtVarM342a = ebVar.m342a();
        return a(dtVarM342a) && dtVarM342a.l();
    }

    private static boolean a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m487a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return BuildConfig.DISABLE_CONSOLE.equals(map.get("notify_foreground"));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0072 A[PHI: r0 r3
  0x0072: PHI (r0v4 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:18:0x0070, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x0072: PHI (r3v15 java.lang.String) = (r3v14 java.lang.String), (r3v21 java.lang.String) binds: [B:18:0x0070, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    private static String[] a(Context context, dt dtVar) {
        String str;
        String strM317c = dtVar.m317c();
        String strD = dtVar.d();
        Map<String, String> mapM310a = dtVar.m310a();
        if (mapM310a != null) {
            int iIntValue = Float.valueOf((context.getResources().getDisplayMetrics().widthPixels / context.getResources().getDisplayMetrics().density) + 0.5f).intValue();
            if (iIntValue <= 320) {
                String str2 = mapM310a.get("title_short");
                if (!TextUtils.isEmpty(str2)) {
                    strM317c = str2;
                }
                str = mapM310a.get("description_short");
                if (!TextUtils.isEmpty(str)) {
                    strD = str;
                }
            } else if (iIntValue > 360) {
                String str3 = mapM310a.get("title_long");
                if (!TextUtils.isEmpty(str3)) {
                    strM317c = str3;
                }
                str = mapM310a.get("description_long");
                if (!TextUtils.isEmpty(str)) {
                    strD = str;
                }
            }
        }
        return new String[]{strM317c, strD};
    }

    private static int b(Context context, String str) {
        int iA = a(context, str, "mipush_notification");
        int iA2 = a(context, str, "mipush_small_notification");
        if (iA <= 0) {
            iA = iA2 > 0 ? iA2 : context.getApplicationInfo().icon;
        }
        return iA == 0 ? context.getApplicationInfo().logo : iA;
    }

    private static int b(Map<String, String> map) {
        if (map == null) {
            return 3;
        }
        String str = map.get("channel_importance");
        if (TextUtils.isEmpty(str)) {
            return 3;
        }
        try {
            com.xiaomi.channel.commonutils.logger.b.c("importance=" + str);
            return Integer.parseInt(str);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.d("parsing channel importance error: " + e2);
            return 3;
        }
    }

    public static Intent b(Context context, String str, Map<String, String> map, int i) {
        Intent launchIntentForPackage;
        String str2;
        Intent intent;
        StringBuilder sb;
        String message;
        if (map == null) {
            return null;
        }
        if (i != 0) {
            return m482a(context, str, map, i);
        }
        if (!map.containsKey("notify_effect")) {
            return null;
        }
        String str3 = map.get("notify_effect");
        int i2 = -1;
        String str4 = map.get("intent_flag");
        try {
            if (!TextUtils.isEmpty(str4)) {
                i2 = Integer.parseInt(str4);
            }
        } catch (NumberFormatException e2) {
            com.xiaomi.channel.commonutils.logger.b.d("Cause by intent_flag: " + e2.getMessage());
        }
        if (bd.a.equals(str3)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e3) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e3.getMessage());
                launchIntentForPackage = null;
            }
        } else if (bd.f5515b.equals(str3)) {
            if (map.containsKey("intent_uri")) {
                String str5 = map.get("intent_uri");
                if (str5 != null) {
                    try {
                        intent = Intent.parseUri(str5, 1);
                        try {
                            intent.setPackage(str);
                        } catch (URISyntaxException e4) {
                            e = e4;
                            sb = new StringBuilder();
                            sb.append("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                        }
                    } catch (URISyntaxException e5) {
                        e = e5;
                        intent = null;
                    }
                    launchIntentForPackage = intent;
                }
            } else if (map.containsKey("class_name")) {
                String str6 = map.get("class_name");
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(str, str6));
                launchIntentForPackage = intent2;
            }
            launchIntentForPackage = null;
        } else {
            if (bd.c.equals(str3) && (str2 = map.get("web_uri")) != null) {
                String strTrim = str2.trim();
                if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                    strTrim = "http://" + strTrim;
                }
                try {
                    String protocol = new URL(strTrim).getProtocol();
                    if ("http".equals(protocol) || "https".equals(protocol)) {
                        intent = new Intent("android.intent.action.VIEW");
                        try {
                            intent.setData(Uri.parse(strTrim));
                            ar.a(context, intent);
                        } catch (MalformedURLException e6) {
                            e = e6;
                            sb = new StringBuilder();
                            sb.append("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                        }
                        launchIntentForPackage = intent;
                    }
                } catch (MalformedURLException e7) {
                    e = e7;
                    intent = null;
                }
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            if (i2 >= 0) {
                launchIntentForPackage.setFlags(i2);
            }
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                    return launchIntentForPackage;
                }
                if (Build.VERSION.SDK_INT >= 30 && !com.xiaomi.push.l.m439a(context) && bd.c.equals(str3)) {
                    return launchIntentForPackage;
                }
                com.xiaomi.channel.commonutils.logger.b.m28a("not resolve activity:" + launchIntentForPackage);
            } catch (Exception e8) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e8.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static void m488b(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    static void b(Context context, String str, int i) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static boolean m489b(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    public static boolean b(eb ebVar) {
        dt dtVarM342a = ebVar.m342a();
        return a(dtVarM342a) && dtVarM342a.f358b == 1 && !m486a(ebVar);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private static boolean m490b(Map<String, String> map) {
        if (map != null) {
            return "6".equals(map.get("notification_style_type"));
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("meta extra is null");
        return false;
    }

    private static int c(Map<String, String> map) {
        if (map == null) {
            return 0;
        }
        String str = map.get("notification_priority");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            com.xiaomi.channel.commonutils.logger.b.c("priority=" + str);
            return Integer.parseInt(str);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.d("parsing notification priority error: " + e2);
            return 0;
        }
    }

    public static boolean c(eb ebVar) {
        dt dtVarM342a = ebVar.m342a();
        return a(dtVarM342a) && dtVarM342a.f358b == 0 && !m486a(ebVar);
    }
}
