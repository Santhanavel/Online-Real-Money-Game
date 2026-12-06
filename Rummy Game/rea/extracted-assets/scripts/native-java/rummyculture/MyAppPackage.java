package com.gameskraft.rummyculture;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.o;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MyAppPackage implements o {
    @Override // com.facebook.react.o
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RNSystemNavigation(reactApplicationContext));
        arrayList.add(new RNInstalledApps(reactApplicationContext));
        arrayList.add(new NotificationManager(reactApplicationContext));
        arrayList.add(new UpdateManager(reactApplicationContext));
        arrayList.add(new Utilities(reactApplicationContext));
        arrayList.add(new SharedPreferencesManager(reactApplicationContext));
        return arrayList;
    }

    @Override // com.facebook.react.o
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }
}
