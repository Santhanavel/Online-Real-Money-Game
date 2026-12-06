package com.appsflyer.internal;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes.dex */
public abstract class dc extends Observable {
    public final Map<String, Object> AFInAppEventParameterName = new HashMap();
    public d AFKeystoreWrapper = d.NOT_STARTED;
    long afErrorLog;
    public final String afRDLog;
    final Runnable valueOf;
    public final String values;

    /* JADX INFO: renamed from: com.appsflyer.internal.dc$1, reason: invalid class name */
    final class AnonymousClass1 implements Observer {
        AnonymousClass1() {
        }

        @Override // java.util.Observer
        public final void update(Observable observable, Object obj) {
            dc.this.valueOf.run();
        }
    }

    public enum d {
        NOT_STARTED,
        STARTED,
        FINISHED
    }

    public dc(String str, String str2, Runnable runnable) {
        this.valueOf = runnable;
        this.values = str2;
        this.afRDLog = str;
    }

    public abstract void AFInAppEventType(Context context);

    public final void values() {
        this.AFInAppEventParameterName.put("source", this.values);
        this.AFInAppEventParameterName.put("type", this.afRDLog);
        this.AFInAppEventParameterName.put("latency", Long.valueOf(System.currentTimeMillis() - this.afErrorLog));
        this.AFKeystoreWrapper = d.FINISHED;
        setChanged();
        notifyObservers();
    }
}
