package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d1 extends o0 implements e1 {
    public d1() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static e1 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof e1 ? (e1) iInterfaceQueryLocalInterface : new c1(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.o0
    protected final boolean j(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        h1 f1Var;
        h1 f1Var2 = null;
        h1 f1Var3 = null;
        h1 f1Var4 = null;
        k1 i1Var = null;
        k1 i1Var2 = null;
        k1 i1Var3 = null;
        h1 f1Var5 = null;
        h1 f1Var6 = null;
        h1 f1Var7 = null;
        h1 f1Var8 = null;
        h1 f1Var9 = null;
        h1 f1Var10 = null;
        m1 l1Var = null;
        h1 f1Var11 = null;
        h1 f1Var12 = null;
        h1 f1Var13 = null;
        h1 f1Var14 = null;
        switch (i) {
            case 1:
                com.google.android.gms.dynamic.a aVarK = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                n1 n1Var = (n1) p0.a(parcel, n1.CREATOR);
                long j = parcel.readLong();
                p0.c(parcel);
                initialize(aVarK, n1Var, j);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) p0.a(parcel, Bundle.CREATOR);
                boolean zG = p0.g(parcel);
                boolean zG2 = p0.g(parcel);
                long j2 = parcel.readLong();
                p0.c(parcel);
                logEvent(string, string2, bundle, zG, zG2, j2);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) p0.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    f1Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var = iInterfaceQueryLocalInterface instanceof h1 ? (h1) iInterfaceQueryLocalInterface : new f1(strongBinder);
                }
                long j3 = parcel.readLong();
                p0.c(parcel);
                logEventAndBundle(string3, string4, bundle2, f1Var, j3);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                com.google.android.gms.dynamic.a aVarK2 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                boolean zG3 = p0.g(parcel);
                long j4 = parcel.readLong();
                p0.c(parcel);
                setUserProperty(string5, string6, aVarK2, zG3, j4);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zG4 = p0.g(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var2 = iInterfaceQueryLocalInterface2 instanceof h1 ? (h1) iInterfaceQueryLocalInterface2 : new f1(strongBinder2);
                }
                p0.c(parcel);
                getUserProperties(string7, string8, zG4, f1Var2);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var14 = iInterfaceQueryLocalInterface3 instanceof h1 ? (h1) iInterfaceQueryLocalInterface3 : new f1(strongBinder3);
                }
                p0.c(parcel);
                getMaxUserProperties(string9, f1Var14);
                break;
            case 7:
                String string10 = parcel.readString();
                long j5 = parcel.readLong();
                p0.c(parcel);
                setUserId(string10, j5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) p0.a(parcel, Bundle.CREATOR);
                long j6 = parcel.readLong();
                p0.c(parcel);
                setConditionalUserProperty(bundle3, j6);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) p0.a(parcel, Bundle.CREATOR);
                p0.c(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var13 = iInterfaceQueryLocalInterface4 instanceof h1 ? (h1) iInterfaceQueryLocalInterface4 : new f1(strongBinder4);
                }
                p0.c(parcel);
                getConditionalUserProperties(string13, string14, f1Var13);
                break;
            case 11:
                boolean zG5 = p0.g(parcel);
                long j7 = parcel.readLong();
                p0.c(parcel);
                setMeasurementEnabled(zG5, j7);
                break;
            case 12:
                long j8 = parcel.readLong();
                p0.c(parcel);
                resetAnalyticsData(j8);
                break;
            case 13:
                long j9 = parcel.readLong();
                p0.c(parcel);
                setMinimumSessionDuration(j9);
                break;
            case 14:
                long j10 = parcel.readLong();
                p0.c(parcel);
                setSessionTimeoutDuration(j10);
                break;
            case 15:
                com.google.android.gms.dynamic.a aVarK3 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j11 = parcel.readLong();
                p0.c(parcel);
                setCurrentScreen(aVarK3, string15, string16, j11);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var12 = iInterfaceQueryLocalInterface5 instanceof h1 ? (h1) iInterfaceQueryLocalInterface5 : new f1(strongBinder5);
                }
                p0.c(parcel);
                getCurrentScreenName(f1Var12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var11 = iInterfaceQueryLocalInterface6 instanceof h1 ? (h1) iInterfaceQueryLocalInterface6 : new f1(strongBinder6);
                }
                p0.c(parcel);
                getCurrentScreenClass(f1Var11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    l1Var = iInterfaceQueryLocalInterface7 instanceof m1 ? (m1) iInterfaceQueryLocalInterface7 : new l1(strongBinder7);
                }
                p0.c(parcel);
                setInstanceIdProvider(l1Var);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var10 = iInterfaceQueryLocalInterface8 instanceof h1 ? (h1) iInterfaceQueryLocalInterface8 : new f1(strongBinder8);
                }
                p0.c(parcel);
                getCachedAppInstanceId(f1Var10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var9 = iInterfaceQueryLocalInterface9 instanceof h1 ? (h1) iInterfaceQueryLocalInterface9 : new f1(strongBinder9);
                }
                p0.c(parcel);
                getAppInstanceId(f1Var9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var8 = iInterfaceQueryLocalInterface10 instanceof h1 ? (h1) iInterfaceQueryLocalInterface10 : new f1(strongBinder10);
                }
                p0.c(parcel);
                getGmpAppId(f1Var8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var7 = iInterfaceQueryLocalInterface11 instanceof h1 ? (h1) iInterfaceQueryLocalInterface11 : new f1(strongBinder11);
                }
                p0.c(parcel);
                generateEventId(f1Var7);
                break;
            case 23:
                String string17 = parcel.readString();
                long j12 = parcel.readLong();
                p0.c(parcel);
                beginAdUnitExposure(string17, j12);
                break;
            case 24:
                String string18 = parcel.readString();
                long j13 = parcel.readLong();
                p0.c(parcel);
                endAdUnitExposure(string18, j13);
                break;
            case 25:
                com.google.android.gms.dynamic.a aVarK4 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                long j14 = parcel.readLong();
                p0.c(parcel);
                onActivityStarted(aVarK4, j14);
                break;
            case 26:
                com.google.android.gms.dynamic.a aVarK5 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                long j15 = parcel.readLong();
                p0.c(parcel);
                onActivityStopped(aVarK5, j15);
                break;
            case 27:
                com.google.android.gms.dynamic.a aVarK6 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) p0.a(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                p0.c(parcel);
                onActivityCreated(aVarK6, bundle5, j16);
                break;
            case 28:
                com.google.android.gms.dynamic.a aVarK7 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                long j17 = parcel.readLong();
                p0.c(parcel);
                onActivityDestroyed(aVarK7, j17);
                break;
            case 29:
                com.google.android.gms.dynamic.a aVarK8 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                long j18 = parcel.readLong();
                p0.c(parcel);
                onActivityPaused(aVarK8, j18);
                break;
            case 30:
                com.google.android.gms.dynamic.a aVarK9 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                p0.c(parcel);
                onActivityResumed(aVarK9, j19);
                break;
            case 31:
                com.google.android.gms.dynamic.a aVarK10 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var6 = iInterfaceQueryLocalInterface12 instanceof h1 ? (h1) iInterfaceQueryLocalInterface12 : new f1(strongBinder12);
                }
                long j20 = parcel.readLong();
                p0.c(parcel);
                onActivitySaveInstanceState(aVarK10, f1Var6, j20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) p0.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var5 = iInterfaceQueryLocalInterface13 instanceof h1 ? (h1) iInterfaceQueryLocalInterface13 : new f1(strongBinder13);
                }
                long j21 = parcel.readLong();
                p0.c(parcel);
                performAction(bundle6, f1Var5, j21);
                break;
            case 33:
                int i3 = parcel.readInt();
                String string19 = parcel.readString();
                com.google.android.gms.dynamic.a aVarK11 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                com.google.android.gms.dynamic.a aVarK12 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                com.google.android.gms.dynamic.a aVarK13 = com.google.android.gms.dynamic.a.AbstractBinderC0225a.k(parcel.readStrongBinder());
                p0.c(parcel);
                logHealthData(i3, string19, aVarK11, aVarK12, aVarK13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    i1Var3 = iInterfaceQueryLocalInterface14 instanceof k1 ? (k1) iInterfaceQueryLocalInterface14 : new i1(strongBinder14);
                }
                p0.c(parcel);
                setEventInterceptor(i1Var3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    i1Var2 = iInterfaceQueryLocalInterface15 instanceof k1 ? (k1) iInterfaceQueryLocalInterface15 : new i1(strongBinder15);
                }
                p0.c(parcel);
                registerOnMeasurementEventListener(i1Var2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    i1Var = iInterfaceQueryLocalInterface16 instanceof k1 ? (k1) iInterfaceQueryLocalInterface16 : new i1(strongBinder16);
                }
                p0.c(parcel);
                unregisterOnMeasurementEventListener(i1Var);
                break;
            case 37:
                HashMap mapB = p0.b(parcel);
                p0.c(parcel);
                initForTests(mapB);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var4 = iInterfaceQueryLocalInterface17 instanceof h1 ? (h1) iInterfaceQueryLocalInterface17 : new f1(strongBinder17);
                }
                int i4 = parcel.readInt();
                p0.c(parcel);
                getTestFlag(f1Var4, i4);
                break;
            case 39:
                boolean zG6 = p0.g(parcel);
                p0.c(parcel);
                setDataCollectionEnabled(zG6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    f1Var3 = iInterfaceQueryLocalInterface18 instanceof h1 ? (h1) iInterfaceQueryLocalInterface18 : new f1(strongBinder18);
                }
                p0.c(parcel);
                isDataCollectionEnabled(f1Var3);
                break;
            case 41:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) p0.a(parcel, Bundle.CREATOR);
                p0.c(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j22 = parcel.readLong();
                p0.c(parcel);
                clearMeasurementEnabled(j22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) p0.a(parcel, Bundle.CREATOR);
                long j23 = parcel.readLong();
                p0.c(parcel);
                setConsent(bundle8, j23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) p0.a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                p0.c(parcel);
                setConsentThirdParty(bundle9, j24);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
