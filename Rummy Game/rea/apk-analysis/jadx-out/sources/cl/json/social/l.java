package cl.json.social;

import android.content.ActivityNotFoundException;
import android.os.Build;
import android.provider.Telephony;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: SMSShare.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends n {
    private ReactApplicationContext f;

    public l(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f = null;
        this.f = reactApplicationContext;
    }

    @Override // cl.json.social.m
    protected String c() {
        return null;
    }

    @Override // cl.json.social.m
    protected String i() {
        return Build.VERSION.SDK_INT >= 19 ? Telephony.Sms.getDefaultSmsPackage(this.f) : "com.android.mms";
    }

    @Override // cl.json.social.m
    protected String j() {
        return "market://details?id=com.android.mms";
    }

    @Override // cl.json.social.n, cl.json.social.m
    public void m(ReadableMap readableMap) throws ActivityNotFoundException {
        super.m(readableMap);
        n();
    }
}
