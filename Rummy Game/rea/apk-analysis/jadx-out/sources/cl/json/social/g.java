package cl.json.social;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: InstagramShare.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends n {
    public g(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // cl.json.social.m
    protected String c() {
        return null;
    }

    @Override // cl.json.social.m
    protected String i() {
        return "com.instagram.android";
    }

    @Override // cl.json.social.m
    protected String j() {
        return "https://play.google.com/store/apps/details?id=com.instagram.android";
    }

    @Override // cl.json.social.n, cl.json.social.m
    public void m(ReadableMap readableMap) throws ActivityNotFoundException {
        super.m(readableMap);
        if (!m.k(PaymentConstants.URL, readableMap)) {
            Log.e("RNShare", "No url provided");
            return;
        }
        String string = readableMap.getString(PaymentConstants.URL);
        if (Boolean.valueOf(string.startsWith("instagram://")).booleanValue()) {
            s(string);
            return;
        }
        if (!m.k("type", readableMap)) {
            Log.e("RNShare", "No type provided");
        } else if (Boolean.valueOf(readableMap.getString("type").startsWith("image")).booleanValue()) {
            r(string, this.c);
        } else {
            super.n();
        }
    }

    protected void r(String str, String str2) {
        Uri uriD = new cl.json.d(str, "image/jpeg", "image", Boolean.valueOf(m.k("useInternalStorage", this.f1952e) && this.f1952e.getBoolean("useInternalStorage")), this.a).d();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.STREAM", uriD);
        intent.setPackage("com.instagram.android");
        Intent intent2 = new Intent("com.instagram.share.ADD_TO_STORY");
        intent2.setDataAndType(uriD, "jpg");
        intent2.addFlags(1);
        intent2.setPackage("com.instagram.android");
        Intent intentCreateChooser = Intent.createChooser(intent, str2);
        intentCreateChooser.addFlags(268435456);
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent2});
        this.a.getCurrentActivity().grantUriPermission("com.instagram.android", uriD, 1);
        this.a.startActivity(intentCreateChooser);
    }

    protected void s(String str) {
        Uri uri = Uri.parse(str);
        g().setAction("android.intent.action.VIEW");
        g().setData(uri);
        super.n();
    }
}
