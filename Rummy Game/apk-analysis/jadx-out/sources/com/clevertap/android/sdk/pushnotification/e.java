package com.clevertap.android.sdk.pushnotification;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.e0;
import com.clevertap.android.sdk.j0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: INotificationRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e {
    public static androidx.core.app.i.e a(f _this, Context context, Bundle bundle, int i, androidx.core.app.i.e eVar, JSONArray jSONArray) {
        int identifier;
        Intent intent;
        String strI = e0.h(context).i();
        Class<?> cls = null;
        if (strI != null) {
            try {
                try {
                    cls = Class.forName(strI);
                } catch (ClassNotFoundException unused) {
                    d0.a("No Intent Service found");
                }
            } catch (ClassNotFoundException unused2) {
                cls = Class.forName("com.clevertap.android.sdk.pushnotification.CTNotificationIntentService");
            }
        } else {
            try {
                cls = Class.forName("com.clevertap.android.sdk.pushnotification.CTNotificationIntentService");
            } catch (ClassNotFoundException unused3) {
                d0.a("No Intent Service found");
            }
        }
        boolean zT = j0.t(context, cls);
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String strOptString = jSONObject.optString("l");
                    String strOptString2 = jSONObject.optString("dl");
                    String strOptString3 = jSONObject.optString(_this.f());
                    String strOptString4 = jSONObject.optString("id");
                    boolean zOptBoolean = jSONObject.optBoolean("ac", true);
                    if (strOptString.isEmpty() || strOptString4.isEmpty()) {
                        d0.a("not adding push notification action: action label or id missing");
                    } else {
                        if (strOptString3.isEmpty()) {
                            identifier = 0;
                        } else {
                            try {
                                identifier = context.getResources().getIdentifier(strOptString3, "drawable", context.getPackageName());
                            } catch (Throwable th) {
                                d0.a("unable to add notification action icon: " + th.getLocalizedMessage());
                                identifier = 0;
                            }
                        }
                        boolean z = Build.VERSION.SDK_INT < 31 && zOptBoolean && zT;
                        String string = bundle.getString("pt_dismiss_on_click");
                        if (!z && i.e(bundle) && strOptString4.contains("remind") && string != null && string.equalsIgnoreCase("true") && zOptBoolean && zT) {
                            z = true;
                        }
                        boolean z2 = (!z && i.e(bundle) && string != null && string.equalsIgnoreCase("true") && zOptBoolean && zT) ? true : z;
                        if (z2) {
                            intent = new Intent(CTNotificationIntentService.MAIN_ACTION);
                            intent.setPackage(context.getPackageName());
                            intent.putExtra("ct_type", CTNotificationIntentService.TYPE_BUTTON_CLICK);
                            if (!strOptString2.isEmpty()) {
                                intent.putExtra("dl", strOptString2);
                            }
                        } else {
                            intent = !strOptString2.isEmpty() ? new Intent("android.intent.action.VIEW", Uri.parse(strOptString2)) : context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                        }
                        if (intent != null) {
                            intent.putExtras(bundle);
                            intent.removeExtra("wzrk_acts");
                            intent.putExtra("actionId", strOptString4);
                            intent.putExtra("autoCancel", zOptBoolean);
                            intent.putExtra("wzrk_c2a", strOptString4);
                            try {
                                intent.putExtra("notificationId", i);
                                intent.setFlags(603979776);
                            } catch (Throwable th2) {
                                th = th2;
                                d0.a("error adding notification action : " + th.getLocalizedMessage());
                            }
                        }
                        int iCurrentTimeMillis = ((int) System.currentTimeMillis()) + i2;
                        int i3 = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
                        eVar.a(identifier, strOptString, z2 ? PendingIntent.getService(context, iCurrentTimeMillis, intent, i3) : PendingIntent.getActivity(context, iCurrentTimeMillis, intent, i3));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    d0.a("error adding notification action : " + th.getLocalizedMessage());
                }
            }
        }
        return eVar;
    }
}
