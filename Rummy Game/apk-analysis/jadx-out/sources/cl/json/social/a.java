package cl.json.social;

import android.content.ActivityNotFoundException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: EmailShare.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends n {
    public a(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // cl.json.social.m
    protected String c() {
        return null;
    }

    @Override // cl.json.social.m
    protected String i() {
        return "com.google.android.gm";
    }

    @Override // cl.json.social.m
    protected String j() {
        return null;
    }

    @Override // cl.json.social.n, cl.json.social.m
    public void m(ReadableMap readableMap) throws ActivityNotFoundException {
        super.m(readableMap);
        n();
    }
}
