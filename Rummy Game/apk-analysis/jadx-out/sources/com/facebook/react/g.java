package com.facebook.react;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.facebook.react.bridge.Callback;

/* JADX INFO: compiled from: ReactActivityDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {
    private final Activity mActivity;
    private final String mMainComponentName;
    private com.facebook.react.modules.core.f mPermissionListener;
    private Callback mPermissionsCallback;
    private j mReactDelegate;

    /* JADX INFO: compiled from: ReactActivityDelegate.java */
    class a extends j {
        a(Activity activity, n nVar, String str, Bundle bundle) {
            super(activity, nVar, str, bundle);
        }

        @Override // com.facebook.react.j
        protected s a() {
            return g.this.createRootView();
        }
    }

    /* JADX INFO: compiled from: ReactActivityDelegate.java */
    class b implements Callback {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f3024b;
        final /* synthetic */ int[] c;

        b(int i, String[] strArr, int[] iArr) {
            this.a = i;
            this.f3024b = strArr;
            this.c = iArr;
        }

        @Override // com.facebook.react.bridge.Callback
        public void invoke(Object... objArr) {
            if (g.this.mPermissionListener == null || !g.this.mPermissionListener.onRequestPermissionsResult(this.a, this.f3024b, this.c)) {
                return;
            }
            g.this.mPermissionListener = null;
        }
    }

    @Deprecated
    public g(Activity activity, String str) {
        this.mActivity = activity;
        this.mMainComponentName = str;
    }

    protected s createRootView() {
        return new s(getContext());
    }

    protected Context getContext() {
        Activity activity = this.mActivity;
        com.facebook.infer.annotation.a.c(activity);
        return activity;
    }

    protected Bundle getLaunchOptions() {
        return null;
    }

    public String getMainComponentName() {
        return this.mMainComponentName;
    }

    protected Activity getPlainActivity() {
        return (Activity) getContext();
    }

    public k getReactInstanceManager() {
        return this.mReactDelegate.b();
    }

    protected n getReactNativeHost() {
        return ((i) getPlainActivity().getApplication()).getReactNativeHost();
    }

    protected void loadApp(String str) {
        this.mReactDelegate.e(str);
        getPlainActivity().setContentView(this.mReactDelegate.d());
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        this.mReactDelegate.f(i, i2, intent, true);
    }

    public boolean onBackPressed() {
        return this.mReactDelegate.g();
    }

    protected void onCreate(Bundle bundle) {
        String mainComponentName = getMainComponentName();
        this.mReactDelegate = new a(getPlainActivity(), getReactNativeHost(), mainComponentName, getLaunchOptions());
        if (this.mMainComponentName != null) {
            loadApp(mainComponentName);
        }
    }

    protected void onDestroy() {
        this.mReactDelegate.h();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!getReactNativeHost().hasInstance() || !getReactNativeHost().getUseDeveloperSupport() || i != 90) {
            return false;
        }
        keyEvent.startTracking();
        return true;
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        if (!getReactNativeHost().hasInstance() || !getReactNativeHost().getUseDeveloperSupport() || i != 90) {
            return false;
        }
        getReactNativeHost().getReactInstanceManager().e0();
        return true;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.mReactDelegate.k(i, keyEvent);
    }

    public boolean onNewIntent(Intent intent) {
        if (!getReactNativeHost().hasInstance()) {
            return false;
        }
        getReactNativeHost().getReactInstanceManager().T(intent);
        return true;
    }

    protected void onPause() {
        this.mReactDelegate.i();
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mPermissionsCallback = new b(i, strArr, iArr);
    }

    protected void onResume() {
        this.mReactDelegate.j();
        Callback callback = this.mPermissionsCallback;
        if (callback != null) {
            callback.invoke(new Object[0]);
            this.mPermissionsCallback = null;
        }
    }

    public void onWindowFocusChanged(boolean z) {
        if (getReactNativeHost().hasInstance()) {
            getReactNativeHost().getReactInstanceManager().U(z);
        }
    }

    @TargetApi(23)
    public void requestPermissions(String[] strArr, int i, com.facebook.react.modules.core.f fVar) {
        this.mPermissionListener = fVar;
        getPlainActivity().requestPermissions(strArr, i);
    }

    public g(ReactActivity reactActivity, String str) {
        this.mActivity = reactActivity;
        this.mMainComponentName = str;
    }
}
