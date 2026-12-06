package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 extends n0 implements e1 {
    c1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void beginAdUnitExposure(String str, long j) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeLong(j);
        m(23, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        p0.e(parcelJ, bundle);
        m(9, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void clearMeasurementEnabled(long j) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeLong(j);
        m(43, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void endAdUnitExposure(String str, long j) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeLong(j);
        m(24, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void generateEventId(h1 h1Var) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, h1Var);
        m(22, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void getAppInstanceId(h1 h1Var) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, h1Var);
        m(20, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void getCachedAppInstanceId(h1 h1Var) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, h1Var);
        m(19, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void getConditionalUserProperties(String str, String str2, h1 h1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        p0.f(parcelJ, h1Var);
        m(10, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void getCurrentScreenClass(h1 h1Var) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, h1Var);
        m(17, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void getCurrentScreenName(h1 h1Var) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, h1Var);
        m(16, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void getGmpAppId(h1 h1Var) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, h1Var);
        m(21, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void getMaxUserProperties(String str, h1 h1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        p0.f(parcelJ, h1Var);
        m(6, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void getTestFlag(h1 h1Var, int i) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, h1Var);
        parcelJ.writeInt(i);
        m(38, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void getUserProperties(String str, String str2, boolean z, h1 h1Var) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        p0.d(parcelJ, z);
        p0.f(parcelJ, h1Var);
        m(5, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void initForTests(Map map) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void initialize(com.google.android.gms.dynamic.a aVar, n1 n1Var, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, aVar);
        p0.e(parcelJ, n1Var);
        parcelJ.writeLong(j);
        m(1, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void isDataCollectionEnabled(h1 h1Var) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        p0.e(parcelJ, bundle);
        p0.d(parcelJ, z);
        p0.d(parcelJ, z2);
        parcelJ.writeLong(j);
        m(2, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void logEventAndBundle(String str, String str2, Bundle bundle, h1 h1Var, long j) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void logHealthData(int i, String str, com.google.android.gms.dynamic.a aVar, com.google.android.gms.dynamic.a aVar2, com.google.android.gms.dynamic.a aVar3) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeInt(5);
        parcelJ.writeString(str);
        p0.f(parcelJ, aVar);
        p0.f(parcelJ, aVar2);
        p0.f(parcelJ, aVar3);
        m(33, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void onActivityCreated(com.google.android.gms.dynamic.a aVar, Bundle bundle, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, aVar);
        p0.e(parcelJ, bundle);
        parcelJ.writeLong(j);
        m(27, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void onActivityDestroyed(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, aVar);
        parcelJ.writeLong(j);
        m(28, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void onActivityPaused(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, aVar);
        parcelJ.writeLong(j);
        m(29, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void onActivityResumed(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, aVar);
        parcelJ.writeLong(j);
        m(30, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void onActivitySaveInstanceState(com.google.android.gms.dynamic.a aVar, h1 h1Var, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, aVar);
        p0.f(parcelJ, h1Var);
        parcelJ.writeLong(j);
        m(31, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void onActivityStarted(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, aVar);
        parcelJ.writeLong(j);
        m(25, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void onActivityStopped(com.google.android.gms.dynamic.a aVar, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, aVar);
        parcelJ.writeLong(j);
        m(26, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void performAction(Bundle bundle, h1 h1Var, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.e(parcelJ, bundle);
        p0.f(parcelJ, h1Var);
        parcelJ.writeLong(j);
        m(32, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void registerOnMeasurementEventListener(k1 k1Var) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, k1Var);
        m(35, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void resetAnalyticsData(long j) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeLong(j);
        m(12, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.e(parcelJ, bundle);
        parcelJ.writeLong(j);
        m(8, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setConsent(Bundle bundle, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.e(parcelJ, bundle);
        parcelJ.writeLong(j);
        m(44, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.e(parcelJ, bundle);
        parcelJ.writeLong(j);
        m(45, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setCurrentScreen(com.google.android.gms.dynamic.a aVar, String str, String str2, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, aVar);
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        parcelJ.writeLong(j);
        m(15, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setDataCollectionEnabled(boolean z) throws RemoteException {
        Parcel parcelJ = j();
        p0.d(parcelJ, z);
        m(39, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setDefaultEventParameters(Bundle bundle) throws RemoteException {
        Parcel parcelJ = j();
        p0.e(parcelJ, bundle);
        m(42, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setEventInterceptor(k1 k1Var) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, k1Var);
        m(34, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setInstanceIdProvider(m1 m1Var) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        Parcel parcelJ = j();
        p0.d(parcelJ, z);
        parcelJ.writeLong(j);
        m(11, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setMinimumSessionDuration(long j) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setSessionTimeoutDuration(long j) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeLong(j);
        m(14, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setUserId(String str, long j) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeLong(j);
        m(7, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void setUserProperty(String str, String str2, com.google.android.gms.dynamic.a aVar, boolean z, long j) throws RemoteException {
        Parcel parcelJ = j();
        parcelJ.writeString(str);
        parcelJ.writeString(str2);
        p0.f(parcelJ, aVar);
        p0.d(parcelJ, z);
        parcelJ.writeLong(j);
        m(4, parcelJ);
    }

    @Override // com.google.android.gms.internal.measurement.e1
    public final void unregisterOnMeasurementEventListener(k1 k1Var) throws RemoteException {
        Parcel parcelJ = j();
        p0.f(parcelJ, k1Var);
        m(36, parcelJ);
    }
}
