package com.gameskraft.rummyculture;

import android.app.Application;
import android.content.Context;
import com.clevertap.android.sdk.b;
import com.facebook.react.f;
import com.facebook.react.i;
import com.facebook.react.k;
import com.facebook.react.n;
import com.facebook.react.o;
import com.facebook.soloader.SoLoader;
import com.gameskraft.fraudsdk.FDsdkPakage;
import com.gameskraft.rummyculture.packages.MiPushPackage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MainApplication extends Application implements i {
    private final n mReactNativeHost = new n(this) { // from class: com.gameskraft.rummyculture.MainApplication.1
        @Override // com.facebook.react.n
        protected String getJSBundleFile() {
            return com.microsoft.codepush.react.a.i();
        }

        @Override // com.facebook.react.n
        protected String getJSMainModuleName() {
            return "index";
        }

        @Override // com.facebook.react.n
        protected List<o> getPackages() {
            ArrayList<o> arrayListC = new f(this).c();
            arrayListC.add(new MyAppPackage());
            arrayListC.add(new GetDimensionsPackage());
            arrayListC.add(new InstalledAppRetrieverRNPackage());
            arrayListC.add(new BackgroundTimerPackage());
            arrayListC.add(new FDsdkPakage());
            arrayListC.add(new MiPushPackage());
            return arrayListC;
        }

        @Override // com.facebook.react.n
        public boolean getUseDeveloperSupport() {
            return false;
        }
    };

    private static void initializeFlipper(Context context, k kVar) {
    }

    @Override // com.facebook.react.i
    public n getReactNativeHost() {
        return this.mReactNativeHost;
    }

    @Override // android.app.Application
    public void onCreate() {
        b.a(this);
        super.onCreate();
        SoLoader.f(this, false);
        initializeFlipper(this, getReactNativeHost().getReactInstanceManager());
    }
}
