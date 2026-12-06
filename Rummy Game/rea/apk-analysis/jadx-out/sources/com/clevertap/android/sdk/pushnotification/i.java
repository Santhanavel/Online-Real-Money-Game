package com.clevertap.android.sdk.pushnotification;

import android.content.Context;
import android.os.Bundle;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.d0;

/* JADX INFO: compiled from: PushNotificationHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements com.clevertap.android.sdk.l0.a {

    /* JADX INFO: compiled from: PushNotificationHandler.java */
    private static class b {
        private static final i a = new i();
    }

    public static com.clevertap.android.sdk.l0.c d() {
        return b.a;
    }

    public static boolean e(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        String string = bundle.getString("pt_id");
        return ("0".equals(string) || string == null || string.isEmpty()) ? false : true;
    }

    @Override // com.clevertap.android.sdk.l0.c
    public boolean a(Context context, String str, String str2) {
        if (str2.equals(PushConstants.PushType.FCM.getType())) {
            CleverTapAPI.x1(context, str, PushConstants.PushType.FCM);
            return true;
        }
        if (str2.equals(PushConstants.PushType.HPS.getType())) {
            CleverTapAPI.x1(context, str, PushConstants.PushType.HPS);
            return true;
        }
        if (!str2.equals(PushConstants.PushType.XPS.getType())) {
            return true;
        }
        CleverTapAPI.x1(context, str, PushConstants.PushType.XPS);
        return true;
    }

    @Override // com.clevertap.android.sdk.l0.a
    public boolean b(Context context, Bundle bundle, int i) {
        return false;
    }

    @Override // com.clevertap.android.sdk.l0.c
    public synchronized boolean c(Context context, Bundle bundle, String str) {
        CleverTapAPI cleverTapAPIZ = CleverTapAPI.Z(context, j.a(bundle));
        if (!CleverTapAPI.g0(bundle).a) {
            return false;
        }
        if (cleverTapAPIZ != null) {
            cleverTapAPIZ.P().f().y("PushProvider", str + "received notification from CleverTap: " + bundle.toString());
            if (!e(bundle) || CleverTapAPI.f0() == null) {
                cleverTapAPIZ.b1(new d(), context, bundle);
            } else {
                CleverTapAPI.f0().c(context, bundle, str);
            }
        } else {
            d0.b("PushProvider", str + "received notification from CleverTap: " + bundle.toString());
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" not renderning since cleverTapAPI is null");
            d0.b("PushProvider", sb.toString());
        }
        return true;
    }

    private i() {
    }
}
