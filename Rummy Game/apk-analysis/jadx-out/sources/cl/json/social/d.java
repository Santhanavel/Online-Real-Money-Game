package cl.json.social;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.appstate.AppStateModule;

/* JADX INFO: compiled from: FacebookStoriesShare.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends n {
    public d(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        o(new Intent("com.facebook.stories.ADD_TO_STORY"));
    }

    private void r(ReadableMap readableMap) {
        String string;
        if (!m.k("appId", readableMap)) {
            throw new IllegalArgumentException("appId was not provided.");
        }
        if (!m.k("backgroundImage", readableMap) && !m.k("backgroundVideo", readableMap) && !m.k("stickerImage", readableMap)) {
            throw new IllegalArgumentException("Invalid background or sticker assets provided.");
        }
        Activity currentActivity = this.a.getCurrentActivity();
        if (currentActivity == null) {
            TargetChosenReceiver.d(false, "Something went wrong");
            return;
        }
        this.f1951b.putExtra("com.facebook.platform.extra.APPLICATION_ID", readableMap.getString("appId"));
        this.f1951b.putExtra("bottom_background_color", "#906df4");
        this.f1951b.putExtra("top_background_color", "#837DF4");
        if (m.k("attributionURL", readableMap)) {
            this.f1951b.putExtra("content_url", readableMap.getString("attributionURL"));
        }
        if (m.k("backgroundTopColor", readableMap)) {
            this.f1951b.putExtra("top_background_color", readableMap.getString("backgroundTopColor"));
        }
        if (m.k("backgroundBottomColor", readableMap)) {
            this.f1951b.putExtra("bottom_background_color", readableMap.getString("backgroundBottomColor"));
        }
        Boolean boolValueOf = Boolean.FALSE;
        if (m.k("useInternalStorage", readableMap)) {
            boolValueOf = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        Boolean boolValueOf2 = Boolean.valueOf(m.k("backgroundImage", readableMap) || m.k("backgroundVideo", readableMap));
        if (boolValueOf2.booleanValue()) {
            if (m.k("backgroundImage", readableMap)) {
                string = readableMap.getString("backgroundImage");
            } else {
                string = m.k("backgroundVideo", readableMap) ? readableMap.getString("backgroundVideo") : "";
            }
            cl.json.d dVar = new cl.json.d(string, "image/jpeg", AppStateModule.APP_STATE_BACKGROUND, boolValueOf, this.a);
            this.f1951b.setDataAndType(dVar.d(), dVar.c());
            this.f1951b.setFlags(1);
        }
        if (m.k("stickerImage", readableMap)) {
            cl.json.d dVar2 = new cl.json.d(readableMap.getString("stickerImage"), "image/png", "sticker", boolValueOf, this.a);
            if (!boolValueOf2.booleanValue()) {
                this.f1951b.setType("image/*");
            }
            this.f1951b.putExtra("interactive_asset_uri", dVar2.d());
            currentActivity.grantUriPermission("com.facebook.katana", dVar2.d(), 1);
        }
    }

    @Override // cl.json.social.m
    protected String c() {
        return null;
    }

    @Override // cl.json.social.m
    protected String i() {
        return "com.facebook.katana";
    }

    @Override // cl.json.social.m
    protected String j() {
        return "market://details?id=com.facebook.katana";
    }

    @Override // cl.json.social.n, cl.json.social.m
    public void m(ReadableMap readableMap) throws ActivityNotFoundException, IllegalArgumentException {
        super.m(readableMap);
        r(readableMap);
        q(readableMap);
    }
}
