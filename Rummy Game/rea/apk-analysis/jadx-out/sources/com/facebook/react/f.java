package com.facebook.react;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import com.appsflyer.reactnative.RNAppsFlyerPackage;
import com.dylanvann.fastimage.FastImageViewPackage;
import com.gameskraft.rummyculturelite.R;
import com.horcrux.svg.SvgPackage;
import in.juspay.hypersdkreact.HyperSdkReactPackage;
import io.invertase.firebase.analytics.ReactNativeFirebaseAnalyticsPackage;
import io.invertase.firebase.app.ReactNativeFirebaseAppPackage;
import io.invertase.firebase.config.ReactNativeFirebaseConfigPackage;
import io.invertase.firebase.crashlytics.ReactNativeFirebaseCrashlyticsPackage;
import io.invertase.firebase.dynamiclinks.ReactNativeFirebaseDynamicLinksPackage;
import io.invertase.firebase.messaging.ReactNativeFirebaseMessagingPackage;
import io.invertase.notifee.NotifeePackage;
import io.sentry.react.RNSentryPackage;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: PackageList.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    private Application a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f3021b;
    private com.facebook.react.y.a c;

    public f(n nVar) {
        this(nVar, null);
    }

    private Application a() {
        n nVar = this.f3021b;
        return nVar == null ? this.a : nVar.getApplication();
    }

    private Context b() {
        return a().getApplicationContext();
    }

    private Resources d() {
        return a().getResources();
    }

    public ArrayList<o> c() {
        return new ArrayList<>(Arrays.asList(new com.facebook.react.y.b(this.c), new com.reactnativehmssdk.h(), new NotifeePackage(), new com.reactnativecommunity.asyncstorage.d(), new com.reactnativecommunity.clipboard.a(), new org.reactnative.maskedview.b(), new com.reactnativecommunity.netinfo.e(), new com.reactnativecommunity.cookies.a(), new ReactNativeFirebaseAnalyticsPackage(), new ReactNativeFirebaseAppPackage(), new ReactNativeFirebaseCrashlyticsPackage(), new ReactNativeFirebaseDynamicLinksPackage(), new ReactNativeFirebaseMessagingPackage(), new ReactNativeFirebaseConfigPackage(), new RNSentryPackage(), new com.sparkfabrikreactnativeidfaaaid.a(), new com.clevertap.react.a(), new HyperSdkReactPackage(), new com.gantix.JailMonkey.d(), new com.airbnb.android.react.lottie.b(), new com.mixpanel.reactnative.b(), new RNAppsFlyerPackage(), new com.ismaeld.RNBuildConfig.a(com.gameskraft.rummyculture.BuildConfig.class), new com.calendarevents.a(), new com.microsoft.codepush.react.a(d().getString(R.string.CodePushDeploymentKey), b(), false), new com.learnium.RNDeviceInfo.a(), new com.reactnativedocumentpicker.a(), new com.dropShadow.a(), new FastImageViewPackage(), new com.vinzscam.reactnativefileviewer.a(), new com.rnfs.e(), new com.agontuk.RNFusedLocation.g(), new com.swmansion.gesturehandler.s(), new org.linusu.a(), new fr.snapp.imagebase64.a(), new com.reactnative.ivpusic.imagepicker.d(), new com.imagepicker.b(), new codes.simen.IMEI.a(), new com.rnimmersive.a(), new com.ibits.react_native_in_app_review.c(), new com.corbt.keepawake.a(), new com.BV.LinearGradient.a(), new org.wonday.orientation.c(), new com.reactnativepagerview.f(), new com.zoontek.rnpermissions.a(), new com.swmansion.reanimated.c(), new com.th3rdwave.safeareacontext.d(), new com.swmansion.rnscreens.e(), new cl.json.a(), new me.furtado.smsretriever.c(), new com.zmxv.RNSound.a(), new com.gaspardbruno.staticsafeareainsets.a(), new SvgPackage(), new com.reactnativecommunity.webview.c(), new com.RNFetchBlob.e(), new tech.bam.rnperformance.flipper.b(), new com.facebook.flipper.reactnative.a()));
    }

    public f(n nVar, com.facebook.react.y.a aVar) {
        this.f3021b = nVar;
        this.c = aVar;
    }
}
