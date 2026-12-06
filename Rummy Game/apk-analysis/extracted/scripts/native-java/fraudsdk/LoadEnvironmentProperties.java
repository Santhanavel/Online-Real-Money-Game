package com.gameskraft.fraudsdk;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Properties;
import kotlin.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: LoadEnvironmentProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadEnvironmentProperties {
    private boolean isFileExist;
    private Properties properties;

    public LoadEnvironmentProperties(Context context, String str) {
        l.e(context, "appContext");
        l.e(str, "build_env");
        this.properties = new Properties();
        try {
            String str2 = l.a(str, ENVIRONMENT_MODE.dev.toString()) ? "fSecure.dev.properties" : "fSecure.prod.properties";
            AssetManager assets = context.getAssets();
            l.d(assets, "appContext.getAssets()");
            InputStream inputStreamOpen = assets.open(str2);
            l.d(inputStreamOpen, "assetManager.open(fileName)");
            this.properties.load(inputStreamOpen);
        } catch (FileNotFoundException e2) {
            PrintStream printStream = System.out;
            e2.printStackTrace();
            printStream.println((Object) l.l("FSDK load env property file error: ", q.a));
        } catch (Exception e3) {
            PrintStream printStream2 = System.out;
            e3.printStackTrace();
            printStream2.println((Object) l.l("FSDK load env property file error:", q.a));
        }
    }

    public final String getProps(String str) {
        l.e(str, "key");
        return this.properties.getProperty(str);
    }
}
