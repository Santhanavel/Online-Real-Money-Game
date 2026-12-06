package app.notifee.core.event;

import android.os.Bundle;
import app.notifee.core.KeepForSdk;
import app.notifee.core.interfaces.MethodCallResult;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class BlockStateEvent {

    @KeepForSdk
    public static final int TYPE_APP_BLOCKED = 4;

    @KeepForSdk
    public static final int TYPE_CHANNEL_BLOCKED = 5;

    @KeepForSdk
    public static final int TYPE_CHANNEL_GROUP_BLOCKED = 6;
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1893b;
    public Bundle c;
    public MethodCallResult<Void> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1894e = false;

    public BlockStateEvent(int i, Bundle bundle, boolean z, MethodCallResult<Void> methodCallResult) {
        this.a = i;
        this.d = methodCallResult;
        this.f1893b = z;
        this.c = bundle;
    }

    @KeepForSdk
    public Bundle getChannelOrGroupBundle() {
        return this.c;
    }

    @KeepForSdk
    public int getType() {
        return this.a;
    }

    @KeepForSdk
    public boolean isBlocked() {
        return this.f1893b;
    }

    @KeepForSdk
    public void setCompletionResult() {
        if (this.f1894e) {
            return;
        }
        this.f1894e = true;
        this.d.onComplete(null, null);
    }
}
