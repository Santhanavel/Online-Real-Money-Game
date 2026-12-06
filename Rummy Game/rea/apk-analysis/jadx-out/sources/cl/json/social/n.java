package cl.json.social;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import cl.json.RNShareModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: SingleShareIntent.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends m {
    public n(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // cl.json.social.m
    public void m(ReadableMap readableMap) throws ActivityNotFoundException {
        String strJ;
        System.out.println(i());
        if (i() != null || c() != null || j() != null) {
            if (m.l(i(), this.a)) {
                System.out.println("INSTALLED");
                if (b() != null) {
                    g().setComponent(new ComponentName(i(), b()));
                } else {
                    g().setPackage(i());
                }
                super.m(readableMap);
                return;
            }
            System.out.println("NOT INSTALLED");
            if (c() != null) {
                strJ = c().replace("{url}", m.p(readableMap.getString(PaymentConstants.URL))).replace("{message}", m.p(readableMap.getString("message")));
            } else {
                strJ = j() != null ? j() : "";
            }
            o(new Intent(new Intent("android.intent.action.VIEW", Uri.parse(strJ))));
        }
        super.m(readableMap);
    }

    @Override // cl.json.social.m
    protected void n() throws ActivityNotFoundException {
        q(null);
    }

    protected void q(ReadableMap readableMap) throws ActivityNotFoundException {
        if (!this.f1952e.hasKey("forceDialog") || !this.f1952e.getBoolean("forceDialog")) {
            g().addFlags(268435456);
            this.a.startActivity(g());
            TargetChosenReceiver.d(true, Boolean.TRUE, g().getPackage());
            return;
        }
        Activity currentActivity = this.a.getCurrentActivity();
        if (currentActivity == null) {
            TargetChosenReceiver.d(false, "Something went wrong");
            return;
        }
        if (readableMap != null && !m.k("social", readableMap)) {
            throw new IllegalArgumentException("social is empty");
        }
        if (TargetChosenReceiver.b()) {
            Intent intentCreateChooser = Intent.createChooser(g(), this.c, TargetChosenReceiver.a(this.a));
            intentCreateChooser.addFlags(1073741824);
            currentActivity.startActivityForResult(intentCreateChooser, RNShareModule.SHARE_REQUEST_CODE);
        } else {
            Intent intentCreateChooser2 = Intent.createChooser(g(), this.c);
            intentCreateChooser2.addFlags(1073741824);
            currentActivity.startActivityForResult(intentCreateChooser2, RNShareModule.SHARE_REQUEST_CODE);
            TargetChosenReceiver.d(true, Boolean.TRUE, "OK");
        }
    }
}
