package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface e1 extends IInterface {
    void beginAdUnitExposure(String str, long j) throws RemoteException;

    void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException;

    void clearMeasurementEnabled(long j) throws RemoteException;

    void endAdUnitExposure(String str, long j) throws RemoteException;

    void generateEventId(h1 h1Var) throws RemoteException;

    void getAppInstanceId(h1 h1Var) throws RemoteException;

    void getCachedAppInstanceId(h1 h1Var) throws RemoteException;

    void getConditionalUserProperties(String str, String str2, h1 h1Var) throws RemoteException;

    void getCurrentScreenClass(h1 h1Var) throws RemoteException;

    void getCurrentScreenName(h1 h1Var) throws RemoteException;

    void getGmpAppId(h1 h1Var) throws RemoteException;

    void getMaxUserProperties(String str, h1 h1Var) throws RemoteException;

    void getTestFlag(h1 h1Var, int i) throws RemoteException;

    void getUserProperties(String str, String str2, boolean z, h1 h1Var) throws RemoteException;

    void initForTests(Map map) throws RemoteException;

    void initialize(com.google.android.gms.dynamic.a aVar, n1 n1Var, long j) throws RemoteException;

    void isDataCollectionEnabled(h1 h1Var) throws RemoteException;

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException;

    void logEventAndBundle(String str, String str2, Bundle bundle, h1 h1Var, long j) throws RemoteException;

    void logHealthData(int i, String str, com.google.android.gms.dynamic.a aVar, com.google.android.gms.dynamic.a aVar2, com.google.android.gms.dynamic.a aVar3) throws RemoteException;

    void onActivityCreated(com.google.android.gms.dynamic.a aVar, Bundle bundle, long j) throws RemoteException;

    void onActivityDestroyed(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException;

    void onActivityPaused(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException;

    void onActivityResumed(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException;

    void onActivitySaveInstanceState(com.google.android.gms.dynamic.a aVar, h1 h1Var, long j) throws RemoteException;

    void onActivityStarted(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException;

    void onActivityStopped(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException;

    void performAction(Bundle bundle, h1 h1Var, long j) throws RemoteException;

    void registerOnMeasurementEventListener(k1 k1Var) throws RemoteException;

    void resetAnalyticsData(long j) throws RemoteException;

    void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException;

    void setConsent(Bundle bundle, long j) throws RemoteException;

    void setConsentThirdParty(Bundle bundle, long j) throws RemoteException;

    void setCurrentScreen(com.google.android.gms.dynamic.a aVar, String str, String str2, long j) throws RemoteException;

    void setDataCollectionEnabled(boolean z) throws RemoteException;

    void setDefaultEventParameters(Bundle bundle) throws RemoteException;

    void setEventInterceptor(k1 k1Var) throws RemoteException;

    void setInstanceIdProvider(m1 m1Var) throws RemoteException;

    void setMeasurementEnabled(boolean z, long j) throws RemoteException;

    void setMinimumSessionDuration(long j) throws RemoteException;

    void setSessionTimeoutDuration(long j) throws RemoteException;

    void setUserId(String str, long j) throws RemoteException;

    void setUserProperty(String str, String str2, com.google.android.gms.dynamic.a aVar, boolean z, long j) throws RemoteException;

    void unregisterOnMeasurementEventListener(k1 k1Var) throws RemoteException;
}
