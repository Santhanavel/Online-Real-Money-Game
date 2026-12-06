package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class by {
    final Object AFInAppEventParameterName = new Object();
    ak AFInAppEventType;
    private final au AFKeystoreWrapper;
    private final Executor AFLogger;
    private final ba afErrorLog;
    private final cb afInfoLog;
    private final ce afRDLog;
    private final bx valueOf;
    private final cd values;

    public by(bx bxVar, au auVar, cd cdVar, cb cbVar, ba baVar, ce ceVar, Executor executor, ad adVar) {
        this.valueOf = bxVar;
        this.AFKeystoreWrapper = auVar;
        this.values = cdVar;
        this.afInfoLog = cbVar;
        this.afErrorLog = baVar;
        this.afRDLog = ceVar;
        this.AFLogger = executor;
        adVar.valueOf.add(this);
    }

    public final ak AFInAppEventParameterName() {
        ak akVar;
        synchronized (this.AFInAppEventParameterName) {
            akVar = this.AFInAppEventType;
            this.AFInAppEventType = null;
        }
        return akVar;
    }

    public final void valueOf(final bz bzVar) {
        final bu buVar = new bu(this.valueOf, this.AFKeystoreWrapper, this.values, this.afInfoLog, this.afErrorLog, this.afRDLog, "v1");
        this.AFLogger.execute(new Runnable() { // from class: com.appsflyer.internal.by.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    buVar.call();
                    bu buVar2 = buVar;
                    ca caVar = buVar2.values;
                    if (caVar != ca.USE_CACHED) {
                        by byVar = by.this;
                        ak akVar = buVar2.valueOf;
                        synchronized (byVar.AFInAppEventParameterName) {
                            byVar.AFInAppEventType = akVar;
                        }
                    }
                    if (caVar == null) {
                        AFLogger.afWarnLog("CFG: update RC returned null result, something went wrong!");
                        ca caVar2 = ca.FAILURE;
                    }
                    synchronized (by.this.AFInAppEventParameterName) {
                    }
                } catch (Exception unused) {
                    ca caVar3 = ca.FAILURE;
                    by byVar2 = by.this;
                    ak akVar2 = buVar.valueOf;
                    synchronized (byVar2.AFInAppEventParameterName) {
                        byVar2.AFInAppEventType = akVar2;
                        synchronized (by.this.AFInAppEventParameterName) {
                        }
                    }
                }
            }
        });
    }
}
