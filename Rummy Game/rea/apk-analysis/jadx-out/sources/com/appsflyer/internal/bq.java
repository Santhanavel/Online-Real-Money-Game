package com.appsflyer.internal;

import android.net.TrafficStats;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class bq<Result> implements Comparable<bq<?>>, Callable<bj> {
    private static final AtomicInteger valueOf = new AtomicInteger();
    private final int AFInAppEventParameterName;
    private final String AFInAppEventType;
    private final bo AFKeystoreWrapper;
    private bj afInfoLog;
    private Throwable afRDLog;
    private final Set<bo> values = new HashSet();

    public bq(bo boVar, bo[] boVarArr, String str) {
        new HashSet();
        this.AFInAppEventParameterName = valueOf.incrementAndGet();
        this.AFKeystoreWrapper = boVar;
        Collections.addAll(this.values, boVarArr);
        if (str != null) {
            this.AFInAppEventType = str;
        } else {
            this.AFInAppEventType = String.valueOf(this.AFInAppEventParameterName);
        }
    }

    protected abstract bj AFInAppEventParameterName() throws Exception;

    protected void AFInAppEventParameterName(Throwable th) {
    }

    public final bj AFInAppEventType() {
        return this.afInfoLog;
    }

    protected void AFKeystoreWrapper() {
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(bq<?> bqVar) {
        bq<?> bqVar2 = bqVar;
        int i = this.AFKeystoreWrapper.values - bqVar2.AFKeystoreWrapper.values;
        if (i != 0) {
            return i;
        }
        if (this.AFInAppEventType.equals(bqVar2.AFInAppEventType)) {
            return 0;
        }
        return this.AFInAppEventParameterName - bqVar2.AFInAppEventParameterName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        bq bqVar = (bq) obj;
        if (this.AFKeystoreWrapper != bqVar.AFKeystoreWrapper) {
            return false;
        }
        return this.AFInAppEventType.equals(bqVar.AFInAppEventType);
    }

    public final int hashCode() {
        return (this.AFKeystoreWrapper.hashCode() * 31) + this.AFInAppEventType.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.AFKeystoreWrapper);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(this.AFInAppEventType);
        String string = sb.toString();
        if (String.valueOf(this.AFInAppEventParameterName).equals(this.AFInAppEventType)) {
            return string;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(this.AFInAppEventParameterName);
        return sb2.toString();
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: valueOf, reason: merged with bridge method [inline-methods] */
    public final bj call() throws Exception {
        TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
        this.afInfoLog = null;
        this.afRDLog = null;
        try {
            bj bjVarAFInAppEventParameterName = AFInAppEventParameterName();
            this.afInfoLog = bjVarAFInAppEventParameterName;
            AFKeystoreWrapper();
            return bjVarAFInAppEventParameterName;
        } catch (Throwable th) {
            try {
                this.afRDLog = th;
                this.afInfoLog = bj.FAILURE;
                AFInAppEventParameterName(th);
                throw th;
            } catch (Throwable th2) {
                AFKeystoreWrapper();
                throw th2;
            }
        }
    }

    public final Throwable values() {
        return this.afRDLog;
    }
}
