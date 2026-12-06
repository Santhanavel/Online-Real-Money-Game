package com.gameskraft.rummyculture;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.app.i;
import com.clevertap.android.sdk.CleverTapAPI;
import com.gameskraft.rummyculture.utils.AppUtil;
import com.gameskraft.rummyculture.utils.Constants;
import com.gameskraft.rummyculture.utils.NotificationHelper;
import com.gameskraft.rummyculture.utils.SharedPreferenceUtil;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.v0;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.x;
import in.juspay.hypersdk.core.PaymentConstants;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService implements com.clevertap.android.sdk.pushnotification.amp.a {
    public static final String INTENT_FILTER = "INTENT_FILTER_INAPP_POPUP";
    private static final String TAG = "MyFirebaseMsgService";

    public static class CustomNotificationBroadcast extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getExtras() == null || !intent.getExtras().containsKey("notificationId")) {
                return;
            }
            ((android.app.NotificationManager) context.getSystemService("notification")).cancel(Integer.valueOf(intent.getExtras().get("notificationId").toString()).intValue());
        }
    }

    public static int getRandomInteger(int i, int i2) {
        return ((int) (Math.random() * ((double) (i - i2)))) + i2;
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float f = i;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    private void handleNow(Map<String, String> map) {
        Log.d(TAG, "Short lived task is done.");
        sendNotification(map);
    }

    private void sendNotification(Map<String, String> map) {
        try {
            Intent intent = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
            intent.addFlags(67108864);
            PendingIntent activity = PendingIntent.getActivity(getApplicationContext(), 0, intent, 1073741824);
            String str = map.get("image");
            String str2 = map.get(Constants.NOTIFICATION_BODY);
            String str3 = map.get(Constants.NOTIFICATION_TITLE);
            String str4 = map.get(Constants.NOTIFICATION_DEEPLINK_KEY);
            if (str4 != null && !"".equals(str4)) {
                Log.d(TAG, "Adding deeplink message to shared preferences");
                SharedPreferenceUtil.addNewKey(getApplicationContext(), Constants.NOTIFICATION_DEEPLINK_DATA, str4);
            }
            Bitmap bitmapfromUrl = null;
            if (str != null && !"".equals(str)) {
                bitmapfromUrl = getBitmapfromUrl(str);
            }
            Uri defaultUri = RingtoneManager.getDefaultUri(2);
            i.e eVar = new i.e(getApplicationContext());
            eVar.r(str3);
            eVar.q(str2);
            eVar.i(true);
            eVar.Q(defaultUri);
            eVar.p(activity);
            if (Build.VERSION.SDK_INT >= 21) {
                eVar.N(com.gameskraft.rummyculturelite.R.mipmap.whitelogo);
            } else {
                eVar.N(com.gameskraft.rummyculturelite.R.mipmap.ic_launcher);
            }
            if (bitmapfromUrl != null) {
                Log.d(TAG, "imageUrl : " + str);
                i.b bVar = new i.b();
                bVar.i(bitmapfromUrl);
                bVar.k(str2);
                eVar.R(bVar);
            } else if (str2.length() > 30) {
                Log.d(TAG, "message : " + str2);
                i.c cVar = new i.c();
                cVar.h(str2);
                cVar.i(str3);
                eVar.R(cVar);
            }
            eVar.I(2);
            ((android.app.NotificationManager) getApplicationContext().getSystemService("notification")).notify(0, eVar.d());
        } catch (Exception e2) {
            AppUtil.sendCrashlyticsException(e2);
        }
    }

    public Bitmap getBitmapfromUrl(String str) {
        try {
            Log.d(TAG, "ImageURL : " + str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            return BitmapFactory.decodeStream(httpURLConnection.getInputStream());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public void imageShowNotification(final String str, String str2, final Bundle bundle) {
        final x xVar = new x() { // from class: com.gameskraft.rummyculture.MyFirebaseMessagingService.3
            @Override // com.squareup.picasso.x
            public void onBitmapFailed(Drawable drawable) {
                CleverTapAPI.l(MyFirebaseMessagingService.this.getApplicationContext(), bundle);
            }

            @Override // com.squareup.picasso.x
            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                MyFirebaseMessagingService.this.showNotification(bitmap, bundle);
            }

            @Override // com.squareup.picasso.x
            public void onPrepareLoad(Drawable drawable) {
            }
        };
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.gameskraft.rummyculture.MyFirebaseMessagingService.4
            @Override // java.lang.Runnable
            public void run() {
                Picasso.p(MyFirebaseMessagingService.this.getApplicationContext()).k(str).d(xVar);
            }
        });
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(v0 v0Var) {
        try {
            if (v0Var.H().size() > 0) {
                final Bundle bundle = new Bundle();
                for (Map.Entry<String, String> entry : v0Var.H().entrySet()) {
                    bundle.putString(entry.getKey(), entry.getValue());
                }
                CleverTapAPI.g0(bundle);
                Log.d(TAG, "Clevertap bundle : " + bundle.toString());
                final NotificationHelper notificationHelper = NotificationHelper.getInstance(getApplicationContext());
                notificationHelper.postAsyncSafely("Duplicate Check", new Runnable() { // from class: com.gameskraft.rummyculture.MyFirebaseMessagingService.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d(MyFirebaseMessagingService.TAG, "??? = payload came = " + bundle);
                        if (notificationHelper.isNotificationPresent(bundle)) {
                            HashMap map = new HashMap();
                            map.put("source", "Fcm Push");
                            AppUtil.getClevertapInstancefromContext(MyFirebaseMessagingService.this.getApplicationContext()).N0(Constants.CT_EVENT_NOTIFICATION_REJECTED, map);
                            Log.e(MyFirebaseMessagingService.TAG, "??? rejecting notification");
                            return;
                        }
                        notificationHelper.saveNotification(bundle);
                        if (!bundle.containsKey("enableCustomNotification") || !bundle.getString("enableCustomNotification").equals("true")) {
                            CleverTapAPI.l(MyFirebaseMessagingService.this.getApplicationContext(), bundle);
                        } else if (!bundle.containsKey("imageLink") || bundle.getString("imageLink") == null) {
                            MyFirebaseMessagingService.this.showNotification(null, bundle);
                        } else {
                            MyFirebaseMessagingService.this.imageShowNotification(bundle.getString("imageLink"), "", bundle);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Log.d("MYFCMLIST", "Error parsing FCM message", th);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        super.onNewToken(str);
        Log.d(TAG, "DEBUGPREM new token = " + str);
        AppUtil.getClevertapInstancefromContext(getApplicationContext()).O0(str, true);
    }

    @Override // com.clevertap.android.sdk.pushnotification.amp.a
    public void onPushAmpPayloadReceived(final Bundle bundle) {
        CleverTapAPI.g0(bundle);
        Log.d(TAG, "Clevertap bundle : " + bundle.toString());
        final NotificationHelper notificationHelper = NotificationHelper.getInstance(getApplicationContext());
        notificationHelper.postAsyncSafely("Duplicate Check", new Runnable() { // from class: com.gameskraft.rummyculture.MyFirebaseMessagingService.2
            @Override // java.lang.Runnable
            public void run() {
                Log.d(MyFirebaseMessagingService.TAG, "??? = payload came = " + bundle);
                if (notificationHelper.isNotificationPresent(bundle)) {
                    HashMap map = new HashMap();
                    map.put("source", "Fcm Push");
                    AppUtil.getClevertapInstancefromContext(MyFirebaseMessagingService.this.getApplicationContext()).N0(Constants.CT_EVENT_NOTIFICATION_REJECTED, map);
                    Log.e(MyFirebaseMessagingService.TAG, "??? rejecting notification");
                    return;
                }
                notificationHelper.saveNotification(bundle);
                if (!bundle.containsKey("enableCustomNotification") || !bundle.getString("enableCustomNotification").equals("true")) {
                    CleverTapAPI.l(MyFirebaseMessagingService.this.getApplicationContext(), bundle);
                } else if (!bundle.containsKey("imageLink") || bundle.getString("imageLink") == null) {
                    MyFirebaseMessagingService.this.showNotification(null, bundle);
                } else {
                    MyFirebaseMessagingService.this.imageShowNotification(bundle.getString("imageLink"), "", bundle);
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:160:0x083e  */
    /* JADX WARN: Code duplicated, block: B:291:0x0ddb  */
    /* JADX WARN: Failed to find 'out' block for switch in B:161:0x083f. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void showNotification(Bitmap bitmap, Bundle bundle) {
        RemoteViews remoteViews;
        String str;
        String str2;
        boolean z;
        int i;
        int i2;
        byte b2;
        int i3;
        try {
            int randomInteger = getRandomInteger(10000, 1);
            String string = null;
            String string2 = null;
            if ((bundle.containsKey("template") && bundle.getString("template").equals("combined")) || ((bundle.containsKey("template") && bundle.getString("template").equals("collapsed_with_cta")) || ((bundle.containsKey("template") && bundle.getString("template").equals("collapsed_with_partial_image")) || ((bundle.containsKey("template") && bundle.getString("template").equals("combined_with_2_cta")) || (bundle.containsKey("template") && bundle.getString("template").equals("combined_with_1_cta")))))) {
                Log.d(TAG, "????? = payload cameokok = " + getApplicationContext().getPackageName());
                remoteViews = new RemoteViews(getApplicationContext().getPackageName(), com.gameskraft.rummyculturelite.R.layout.view_collapsed_notification_hybrid);
            } else {
                Log.d(TAG, "calling addcash = false");
                remoteViews = new RemoteViews(getApplicationContext().getPackageName(), com.gameskraft.rummyculturelite.R.layout.view_collapsed_notification);
            }
            RemoteViews remoteViews2 = new RemoteViews(getApplicationContext().getPackageName(), com.gameskraft.rummyculturelite.R.layout.view_expanded_notidication);
            if (bitmap != null) {
                remoteViews2.setImageViewBitmap(com.gameskraft.rummyculturelite.R.id.notification_img, bitmap);
                remoteViews.setImageViewBitmap(com.gameskraft.rummyculturelite.R.id.fill_image, bitmap);
            }
            if (bundle.containsKey("title") && bundle.getString("title") != null) {
                string = bundle.getString("title");
                remoteViews.setTextViewText(com.gameskraft.rummyculturelite.R.id.content_title, bundle.getString("title"));
                remoteViews2.setTextViewText(com.gameskraft.rummyculturelite.R.id.content_title, bundle.getString("title"));
            }
            if (bundle.containsKey("subTitle") && bundle.getString("subTitle") != null) {
                string2 = bundle.getString("subTitle");
                remoteViews.setTextViewText(com.gameskraft.rummyculturelite.R.id.content_text, bundle.getString("subTitle"));
                remoteViews2.setTextViewText(com.gameskraft.rummyculturelite.R.id.content_text, bundle.getString("subTitle"));
            }
            if (!bundle.containsKey("type") || bundle.getString("type") == null) {
                str = null;
            } else {
                String string3 = bundle.getString("type");
                Log.d(TAG, "DP notification 4 0 = " + string3);
                switch (string3) {
                    case "BasicWhite":
                        Log.d(TAG, "DP notification 4 1 = " + string3);
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#000000"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#000000"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.name, Color.parseColor("#000000"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.collapsedCTA, "setBackgroundColor", Color.parseColor("#C51012"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.collapsedCTA, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.right_button, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.left_button, Color.parseColor("#333333"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.right_button, "setBackgroundColor", Color.parseColor("#C51012"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#000000"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#000000"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor("#ffffff"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor("#ffffff"));
                        break;
                    case "Alert":
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#C51012"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#C51012"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.name, Color.parseColor("#C51012"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.collapsedCTA, "setBackgroundColor", Color.parseColor("#C51012"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.collapsedCTA, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.right_button, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.left_button, Color.parseColor("#333333"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.right_button, "setBackgroundColor", Color.parseColor("#C51012"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#C51012"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#C51012"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor("#F7CCCC"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor("#F7CCCC"));
                        break;
                    case "Offer":
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#000068"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#000068"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.name, Color.parseColor("#000068"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.collapsedCTA, "setBackgroundColor", Color.parseColor("#0D6FED"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.collapsedCTA, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.right_button, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.left_button, Color.parseColor("#333333"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.right_button, "setBackgroundColor", Color.parseColor("#0D6FED"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#000068"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#000068"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor("#FEF4CC"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor("#FEF4CC"));
                        break;
                    case "Success":
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#165724"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#165724"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.name, Color.parseColor("#165724"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.collapsedCTA, "setBackgroundColor", Color.parseColor("#33A133"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.collapsedCTA, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.right_button, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.left_button, Color.parseColor("#333333"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.right_button, "setBackgroundColor", Color.parseColor("#33A133"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#165724"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#165724"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor("#D6ECD6"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor("#D6ECD6"));
                        break;
                    case "Premium":
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#E8D3AF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#E8D3AF"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.name, Color.parseColor("#E8D3AF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.collapsedCTA, "setBackgroundColor", Color.parseColor("#E8D3AF"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.collapsedCTA, Color.parseColor("#440505"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.right_button, Color.parseColor("#440505"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.left_button, Color.parseColor("#333333"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.right_button, "setBackgroundColor", Color.parseColor("#E8D3AF"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#E8D3AF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#E8D3AF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor("#440505"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor("#440505"));
                        break;
                    case "Launch":
                        remoteViews.setImageViewResource(com.gameskraft.rummyculturelite.R.id.brand_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews.setImageViewResource(com.gameskraft.rummyculturelite.R.id.big_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews2.setImageViewResource(com.gameskraft.rummyculturelite.R.id.big_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#FFFFFF"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.name, Color.parseColor("#FFFFFF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.collapsedCTA, "setBackgroundColor", Color.parseColor("#FAC700"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.collapsedCTA, Color.parseColor("#440505"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.right_button, Color.parseColor("#02003B"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.left_button, Color.parseColor("#02003B"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.right_button, "setBackgroundColor", Color.parseColor("#FAC700"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#FFFFFF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor("#02003B"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor("#02003B"));
                        break;
                    case "Notify":
                        remoteViews.setImageViewResource(com.gameskraft.rummyculturelite.R.id.brand_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews.setImageViewResource(com.gameskraft.rummyculturelite.R.id.big_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews2.setImageViewResource(com.gameskraft.rummyculturelite.R.id.big_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#FFFFFF"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.name, Color.parseColor("#FFFFFF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.collapsedCTA, "setBackgroundColor", Color.parseColor("#FAC700"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.collapsedCTA, Color.parseColor("#333333"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.right_button, Color.parseColor("#333333"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.left_button, Color.parseColor("#333333"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.right_button, "setBackgroundColor", Color.parseColor("#FAC700"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#FFFFFF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor("#00826D"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor("#00826D"));
                        break;
                    case "Discount":
                        remoteViews.setImageViewResource(com.gameskraft.rummyculturelite.R.id.brand_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews.setImageViewResource(com.gameskraft.rummyculturelite.R.id.big_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews2.setImageViewResource(com.gameskraft.rummyculturelite.R.id.big_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#FFFFFF"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.name, Color.parseColor("#FFFFFF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.collapsedCTA, "setBackgroundColor", Color.parseColor("#FAC700"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.collapsedCTA, Color.parseColor("#333333"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.right_button, Color.parseColor("#333333"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.left_button, Color.parseColor("#333333"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.right_button, "setBackgroundColor", Color.parseColor("#FAC700"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#FFFFFF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor("#D14B00"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor("#D14B00"));
                        break;
                    case "BasicBlack":
                        remoteViews.setImageViewResource(com.gameskraft.rummyculturelite.R.id.brand_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews.setImageViewResource(com.gameskraft.rummyculturelite.R.id.big_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews2.setImageViewResource(com.gameskraft.rummyculturelite.R.id.big_icon, com.gameskraft.rummyculturelite.R.drawable.notification_white);
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor("#FFFFFF"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.name, Color.parseColor("#FFFFFF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.collapsedCTA, "setBackgroundColor", Color.parseColor("#FAC700"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.collapsedCTA, Color.parseColor("#02003B"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.right_button, Color.parseColor("#02003B"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.left_button, Color.parseColor("#02003B"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.right_button, "setBackgroundColor", Color.parseColor("#FAC700"));
                        remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#FFFFFF"));
                        remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor("#FFFFFF"));
                        remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor("#121212"));
                        remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor("#121212"));
                        break;
                    default:
                        break;
                }
                str = string3;
            }
            if (bundle.containsKey("cta_1_text") && bundle.getString("cta_1_text") != null) {
                remoteViews.setTextViewText(com.gameskraft.rummyculturelite.R.id.collapsedCTA, bundle.getString("cta_1_text"));
                remoteViews2.setTextViewText(com.gameskraft.rummyculturelite.R.id.right_button, bundle.getString("cta_1_text"));
            }
            if (bundle.containsKey("cta_2_text") && bundle.getString("cta_2_text") != null) {
                remoteViews2.setTextViewText(com.gameskraft.rummyculturelite.R.id.left_button, bundle.getString("cta_2_text"));
            }
            Intent intent = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
            String str3 = str;
            Intent intent2 = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
            String str4 = string2;
            Intent intent3 = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
            if (bundle != null) {
                Iterator<String> it = bundle.keySet().iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    Iterator<String> it2 = it;
                    StringBuilder sb = new StringBuilder();
                    String str5 = string;
                    sb.append("helloITS qas");
                    sb.append(next);
                    Log.d(TAG, sb.toString());
                    if (next.contains("wzrk")) {
                        intent.putExtra(next, bundle.getString(next));
                        intent2.putExtra(next, bundle.getString(next));
                        intent3.putExtra(next, bundle.getString(next));
                    }
                    it = it2;
                    string = str5;
                }
            }
            String str6 = string;
            if (bundle.containsKey("deeplink") || bundle.containsKey("cta_1_deeplink") || bundle.containsKey("cta_2_deeplink")) {
                Log.d(TAG, "clevertap bu = true sending intents");
                Iterator<String> it3 = bundle.keySet().iterator();
                while (it3.hasNext()) {
                    String next2 = it3.next();
                    Iterator<String> it4 = it3;
                    if (next2.contains("wzrk")) {
                        intent.putExtra(next2, bundle.getString(next2));
                        intent2.putExtra(next2, bundle.getString(next2));
                        intent3.putExtra(next2, bundle.getString(next2));
                    }
                    it3 = it4;
                }
            }
            intent.putExtra("appLaunchedViaNotification", "true");
            intent2.putExtra("appLaunchedViaNotification", "true");
            intent3.putExtra("appLaunchedViaNotification", "true");
            if (bundle.containsKey("template") && bundle.getString("template") != null) {
                switch (bundle.getString("template")) {
                    case "collapsed_with_image":
                        str2 = "notificationId";
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.fill_image, 0);
                        z = false;
                        break;
                    case "collapsed_only_image":
                        str2 = "notificationId";
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.fill_image, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.notification_container, 4);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.notification_main, 4);
                        z = false;
                        break;
                    case "collapsed_with_partial_image":
                        str2 = "notificationId";
                        Log.d(TAG, "DP notification 4 = notification updated");
                        remoteViews.setViewPadding(com.gameskraft.rummyculturelite.R.id.notification_main, 22, 0, 0, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.view_image, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.icon_container, 8);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.small_icon_layout, 0);
                        remoteViews.setImageViewBitmap(com.gameskraft.rummyculturelite.R.id.view_image, bitmap);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.view_image, 0);
                        z = false;
                        break;
                    case "collapsed_with_cta":
                        str2 = "notificationId";
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.collapsedCTA, 0);
                        if (bundle.containsKey("button_1_text") && bundle.getString("button_1_text") != null) {
                            remoteViews.setTextViewText(com.gameskraft.rummyculturelite.R.id.collapsedCTA, bundle.getString("button_1_text"));
                        }
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.view_image, 8);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.small_icon_layout, 8);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.icon_container, 0);
                        intent2.setAction("left");
                        intent2.putExtra(str2, String.valueOf(randomInteger));
                        intent2.setFlags(805306368);
                        if (bundle.containsKey("cta_1_deeplink") && bundle.getString("cta_1_deeplink") != null) {
                            intent2.putExtra("deeplink", bundle.getString("cta_1_deeplink"));
                        }
                        remoteViews.setOnClickPendingIntent(com.gameskraft.rummyculturelite.R.id.collapsedCTA, PendingIntent.getActivity(getApplicationContext(), 0, intent2, 134217728));
                        z = false;
                        break;
                    case "expanded":
                        intent = intent;
                        str2 = "notificationId";
                        z = true;
                        break;
                    case "expanded_with_1_cta":
                        intent = intent;
                        str2 = "notificationId";
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.right_button, 0);
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.notification_ctas, 0);
                        intent2.setAction("left");
                        intent2.putExtra(str2, String.valueOf(randomInteger));
                        intent2.setFlags(805306368);
                        if (bundle.containsKey("cta_1_deeplink") && bundle.getString("cta_1_deeplink") != null) {
                            intent2.putExtra("deeplink", bundle.getString("cta_1_deeplink"));
                        }
                        remoteViews2.setOnClickPendingIntent(com.gameskraft.rummyculturelite.R.id.right_button, PendingIntent.getActivity(getApplicationContext(), 0, intent2, 134217728));
                        z = true;
                        break;
                    case "expanded_with_2_cta":
                        intent = intent;
                        str2 = "notificationId";
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.right_button, 0);
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.notification_ctas, 0);
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.left_button, 0);
                        if (!bundle.containsKey("cta_2_deeplink") || bundle.getString("cta_2_deeplink") == null) {
                            Intent intent4 = new Intent(getApplicationContext(), (Class<?>) CustomNotificationBroadcast.class);
                            intent4.putExtra(PaymentConstants.LogCategory.ACTION, "actionName");
                            intent4.putExtra(str2, String.valueOf(randomInteger));
                            intent4.setAction("left");
                            remoteViews2.setOnClickPendingIntent(com.gameskraft.rummyculturelite.R.id.left_button, PendingIntent.getBroadcast(getApplicationContext(), 1, intent4, 134217728));
                        } else {
                            intent2.setAction("left");
                            intent2.putExtra(str2, String.valueOf(randomInteger));
                            intent2.setFlags(805306368);
                            intent2.putExtra("deeplink", bundle.getString("cta_2_deeplink"));
                            remoteViews2.setOnClickPendingIntent(com.gameskraft.rummyculturelite.R.id.left_button, PendingIntent.getActivity(getApplicationContext(), 0, intent2, 134217728));
                        }
                        intent3.setAction("right");
                        intent3.putExtra(str2, String.valueOf(randomInteger));
                        intent3.setFlags(805306368);
                        if (bundle.containsKey("cta_1_deeplink") && bundle.getString("cta_1_deeplink") != null) {
                            intent3.putExtra("deeplink", bundle.getString("cta_1_deeplink"));
                        }
                        remoteViews2.setOnClickPendingIntent(com.gameskraft.rummyculturelite.R.id.right_button, PendingIntent.getActivity(getApplicationContext(), 0, intent3, 134217728));
                        z = true;
                        break;
                    case "combined":
                        intent = intent;
                        str2 = "notificationId";
                        remoteViews.setViewPadding(com.gameskraft.rummyculturelite.R.id.notification_main, 22, 0, 0, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.view_image, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.icon_container, 8);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.small_icon_layout, 0);
                        remoteViews.setImageViewBitmap(com.gameskraft.rummyculturelite.R.id.view_image, bitmap);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.view_image, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.collapsedCTA, 8);
                        z = true;
                        break;
                    case "combined_with_1_cta":
                        intent = intent;
                        str2 = "notificationId";
                        remoteViews.setViewPadding(com.gameskraft.rummyculturelite.R.id.notification_main, 22, 0, 0, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.view_image, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.icon_container, 8);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.small_icon_layout, 0);
                        remoteViews.setImageViewBitmap(com.gameskraft.rummyculturelite.R.id.view_image, bitmap);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.view_image, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.collapsedCTA, 8);
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.right_button, 0);
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.notification_ctas, 0);
                        intent2.setAction("left");
                        intent2.putExtra(str2, String.valueOf(randomInteger));
                        intent2.setFlags(805306368);
                        if (bundle.containsKey("cta_1_deeplink") && bundle.getString("cta_1_deeplink") != null) {
                            intent2.putExtra("deeplink", bundle.getString("cta_1_deeplink"));
                        }
                        remoteViews2.setOnClickPendingIntent(com.gameskraft.rummyculturelite.R.id.right_button, PendingIntent.getActivity(getApplicationContext(), 0, intent2, 134217728));
                        z = true;
                        break;
                    case "combined_with_2_cta":
                        remoteViews.setViewPadding(com.gameskraft.rummyculturelite.R.id.notification_main, 22, 0, 0, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.view_image, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.icon_container, 8);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.small_icon_layout, 0);
                        remoteViews.setImageViewBitmap(com.gameskraft.rummyculturelite.R.id.view_image, bitmap);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.view_image, 0);
                        remoteViews.setViewVisibility(com.gameskraft.rummyculturelite.R.id.collapsedCTA, 8);
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.right_button, 0);
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.notification_ctas, 0);
                        remoteViews2.setViewVisibility(com.gameskraft.rummyculturelite.R.id.left_button, 0);
                        if (!bundle.containsKey("cta_2_deeplink") || bundle.getString("cta_2_deeplink") == null) {
                            str2 = "notificationId";
                            i3 = 134217728;
                            Intent intent5 = new Intent(getApplicationContext(), (Class<?>) CustomNotificationBroadcast.class);
                            intent5.putExtra(PaymentConstants.LogCategory.ACTION, "actionName");
                            intent5.putExtra(str2, String.valueOf(randomInteger));
                            intent5.setAction("left");
                            remoteViews2.setOnClickPendingIntent(com.gameskraft.rummyculturelite.R.id.left_button, PendingIntent.getBroadcast(getApplicationContext(), 1, intent5, 134217728));
                        } else {
                            intent2.setAction("left");
                            str2 = "notificationId";
                            intent2.putExtra(str2, String.valueOf(randomInteger));
                            intent2.setFlags(805306368);
                            intent2.putExtra("deeplink", bundle.getString("cta_2_deeplink"));
                            i3 = 134217728;
                            remoteViews2.setOnClickPendingIntent(com.gameskraft.rummyculturelite.R.id.left_button, PendingIntent.getActivity(getApplicationContext(), 0, intent2, 134217728));
                        }
                        intent3.setAction("right");
                        intent3.putExtra(str2, String.valueOf(randomInteger));
                        intent3.setFlags(805306368);
                        if (bundle.containsKey("cta_1_deeplink") && bundle.getString("cta_1_deeplink") != null) {
                            intent3.putExtra("deeplink", bundle.getString("cta_1_deeplink"));
                        }
                        remoteViews2.setOnClickPendingIntent(com.gameskraft.rummyculturelite.R.id.right_button, PendingIntent.getActivity(getApplicationContext(), 0, intent3, i3));
                        z = true;
                        break;
                    default:
                        str2 = "notificationId";
                        z = false;
                        break;
                }
            } else {
                str2 = "notificationId";
                z = false;
            }
            if (bundle.containsKey("collapsedViewColor") && bundle.getString("collapsedViewColor") != null) {
                remoteViews.setInt(com.gameskraft.rummyculturelite.R.id.layout_collapsed, "setBackgroundColor", Color.parseColor(bundle.getString("collapsedViewColor")));
            }
            if (!bundle.containsKey("titleColor") || bundle.getString("titleColor") == null) {
                i = com.gameskraft.rummyculturelite.R.id.content_title;
            } else {
                int color = Color.parseColor(bundle.getString("titleColor"));
                i = com.gameskraft.rummyculturelite.R.id.content_title;
                remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, color);
                remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_title, Color.parseColor(bundle.getString("titleColor")));
            }
            if (!bundle.containsKey("subTitleColor") || bundle.getString("subTitleColor") == null) {
                i2 = com.gameskraft.rummyculturelite.R.id.content_text;
            } else {
                int color2 = Color.parseColor(bundle.getString("subTitleColor"));
                i2 = com.gameskraft.rummyculturelite.R.id.content_text;
                remoteViews.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, color2);
                remoteViews2.setTextColor(com.gameskraft.rummyculturelite.R.id.content_text, Color.parseColor(bundle.getString("subTitleColor")));
            }
            if (bundle.containsKey("titleFontSize") && bundle.getString("titleFontSize") != null) {
                remoteViews.setTextViewTextSize(i, 2, Float.valueOf(bundle.getString("titleFontSize")).floatValue());
                remoteViews2.setTextViewTextSize(i, 2, Float.valueOf(bundle.getString("titleFontSize")).floatValue());
            }
            if (bundle.containsKey("subTitleFontSize") && bundle.getString("subTitleFontSize") != null) {
                remoteViews.setTextViewTextSize(i2, 2, Float.valueOf(bundle.getString("subTitleFontSize")).floatValue());
                remoteViews2.setTextViewTextSize(i2, 2, Float.valueOf(bundle.getString("subTitleFontSize")).floatValue());
            }
            if (bundle.containsKey("expandedViewColor") && bundle.getString("expandedViewColor") != null) {
                remoteViews2.setInt(com.gameskraft.rummyculturelite.R.id.notification_container, "setBackgroundColor", Color.parseColor(bundle.getString("expandedViewColor")));
            }
            Intent intent6 = intent;
            intent6.putExtra(str2, String.valueOf(randomInteger));
            intent6.setFlags(805306368);
            if (bundle.containsKey("deeplink") && bundle.getString("deeplink") != null) {
                intent6.setFlags(805306368);
                intent6.putExtra("deeplink", bundle.getString("deeplink"));
                intent6.putExtra("deeplinkFromNotification", "true");
            }
            PendingIntent.getActivity(getApplicationContext(), 0, intent6, 134217728);
            String string4 = "Others";
            if (bundle.containsKey("wzrk_cid") && bundle.getString("wzrk_cid") != null) {
                string4 = bundle.getString("wzrk_cid");
            }
            if (bundle.containsKey("af") && bundle.getString("af") != null) {
                intent6.putExtra("af", bundle.getString("af"));
            }
            i.e eVar = new i.e(getApplicationContext(), string4);
            eVar.N(com.gameskraft.rummyculturelite.R.drawable.notification_small_icon);
            eVar.r(str6);
            eVar.q(str4);
            eVar.C(BitmapFactory.decodeResource(getResources(), com.gameskraft.rummyculturelite.R.drawable.ic_launcher));
            eVar.i(true);
            eVar.X(1);
            eVar.p(PendingIntent.getActivity(getApplicationContext(), 0, intent6, 134217728));
            if (str3.equals("Default")) {
                Log.d(TAG, "??? noti = came inside else default");
            } else {
                Log.d(TAG, "??? noti = came inside default");
                eVar.t(remoteViews);
            }
            if (bundle.containsKey("priority") && bundle.getString("priority") != null) {
                String string5 = bundle.getString("priority");
                switch (string5.hashCode()) {
                    case 107348:
                        if (!string5.equals("low")) {
                            b2 = -1;
                        } else {
                            b2 = 1;
                        }
                        break;
                    case 107876:
                        if (!string5.equals("max")) {
                            b2 = -1;
                        } else {
                            b2 = 3;
                        }
                        break;
                    case 108114:
                        if (!string5.equals("min")) {
                            b2 = -1;
                        } else {
                            b2 = 0;
                        }
                        break;
                    case 3202466:
                        if (!string5.equals("high")) {
                            b2 = -1;
                        } else {
                            b2 = 2;
                        }
                        break;
                    case 1544803905:
                        if (!string5.equals("default")) {
                            b2 = -1;
                        } else {
                            b2 = 4;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                if (b2 == 0) {
                    eVar.I(-2);
                } else if (b2 == 1) {
                    eVar.I(-1);
                } else if (b2 == 2) {
                    eVar.I(1);
                } else if (b2 != 3) {
                    eVar.I(0);
                } else {
                    eVar.I(2);
                }
            }
            boolean z2 = (bundle.containsKey("enableExpandedView") && bundle.getString("enableExpandedView").equals("true")) ? true : z;
            if (bitmap != null && !z2 && str3.equals("Default")) {
                i.b bVar = new i.b();
                bVar.i(bitmap);
                eVar.R(bVar);
            }
            if (bundle.containsKey("keepSticky") && bundle.getString("keepSticky").equals("true")) {
                eVar.G(true);
            }
            if (z2 && !str3.equals("Default")) {
                eVar.s(remoteViews2);
            }
            ((android.app.NotificationManager) getApplicationContext().getSystemService("notification")).notify(randomInteger, eVar.d());
            AppUtil.getClevertapInstancefromContext(getApplicationContext());
            CleverTapAPI.G0(getApplicationContext(), bundle);
            AppUtil.getClevertapInstancefromContext(getApplicationContext()).U0(bundle);
        } catch (Exception e2) {
            Log.e(TAG, "DP notification crash = " + e2.getMessage());
            CleverTapAPI.l(getApplicationContext(), bundle);
        }
    }
}
