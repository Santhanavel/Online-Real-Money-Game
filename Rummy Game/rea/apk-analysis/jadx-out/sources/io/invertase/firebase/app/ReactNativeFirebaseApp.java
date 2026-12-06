package io.invertase.firebase.app;

import android.content.Context;
import android.util.Log;
import com.google.firebase.h;
import com.google.firebase.j;

/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeFirebaseApp {
    private static Context applicationContext;

    public static Context getApplicationContext() {
        return applicationContext;
    }

    public static void initializeSecondaryApp(String str) {
        h.t(applicationContext, j.a(applicationContext), str);
    }

    public static void setApplicationContext(Context context) {
        Log.d("ReactNativeFirebaseApp", "received application context.");
        applicationContext = context;
    }

    public static void initializeSecondaryApp(String str, Context context) {
        h.t(context, j.a(context), str);
    }
}
