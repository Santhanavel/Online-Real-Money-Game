package com.facebook.react;

import android.app.Application;
import com.facebook.react.bridge.JSIModulePackage;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.uimanager.l0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ReactNativeHost.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n {
    private final Application mApplication;
    private k mReactInstanceManager;

    protected n(Application application) {
        this.mApplication = application;
    }

    public void clear() {
        k kVar = this.mReactInstanceManager;
        if (kVar != null) {
            kVar.v();
            this.mReactInstanceManager = null;
        }
    }

    protected k createReactInstanceManager() {
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_START);
        l lVarP = k.p();
        lVarP.d(this.mApplication);
        lVarP.j(getJSMainModuleName());
        lVarP.o(getUseDeveloperSupport());
        lVarP.m(getRedBoxHandler());
        lVarP.k(getJavaScriptExecutorFactory());
        lVarP.n(getUIImplementationProvider());
        lVarP.i(getJSIModulePackage());
        lVarP.f(LifecycleState.BEFORE_CREATE);
        lVarP.l(getReactPackageTurboModuleManagerDelegateBuilder());
        Iterator<o> it = getPackages().iterator();
        while (it.hasNext()) {
            lVarP.a(it.next());
        }
        String jSBundleFile = getJSBundleFile();
        if (jSBundleFile != null) {
            lVarP.g(jSBundleFile);
        } else {
            String bundleAssetName = getBundleAssetName();
            com.facebook.infer.annotation.a.c(bundleAssetName);
            lVarP.e(bundleAssetName);
        }
        k kVarB = lVarP.b();
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_END);
        return kVarB;
    }

    protected final Application getApplication() {
        return this.mApplication;
    }

    protected String getBundleAssetName() {
        return "index.android.bundle";
    }

    protected abstract String getJSBundleFile();

    protected JSIModulePackage getJSIModulePackage() {
        return null;
    }

    protected abstract String getJSMainModuleName();

    protected JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        return null;
    }

    protected abstract List<o> getPackages();

    public k getReactInstanceManager() {
        if (this.mReactInstanceManager == null) {
            ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_START);
            this.mReactInstanceManager = createReactInstanceManager();
            ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_END);
        }
        return this.mReactInstanceManager;
    }

    protected r.a getReactPackageTurboModuleManagerDelegateBuilder() {
        return null;
    }

    protected com.facebook.react.devsupport.g getRedBoxHandler() {
        return null;
    }

    protected l0 getUIImplementationProvider() {
        return new l0();
    }

    public abstract boolean getUseDeveloperSupport();

    public boolean hasInstance() {
        return this.mReactInstanceManager != null;
    }
}
