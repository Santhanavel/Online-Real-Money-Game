package cl.json.social;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: WhatsAppBusinessShare.java */
/* JADX INFO: loaded from: classes.dex */
public class s extends n {
    public s(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // cl.json.social.m
    protected String c() {
        return null;
    }

    @Override // cl.json.social.m
    protected String i() {
        return "com.whatsapp.w4b";
    }

    @Override // cl.json.social.m
    protected String j() {
        return "market://details?id=com.whatsapp.w4b";
    }

    @Override // cl.json.social.n, cl.json.social.m
    public void m(ReadableMap readableMap) throws ActivityNotFoundException {
        super.m(readableMap);
        if (readableMap.hasKey("whatsAppNumber")) {
            try {
                g().setComponent(new ComponentName("com.whatsapp.w4b", "com.whatsapp.Conversation"));
                n();
                Thread.sleep(10L);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        g().setComponent(null);
        n();
    }
}
