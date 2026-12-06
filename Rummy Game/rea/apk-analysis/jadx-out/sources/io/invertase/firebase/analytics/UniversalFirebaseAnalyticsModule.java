package io.invertase.firebase.analytics;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.invertase.firebase.common.UniversalFirebaseModule;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public class UniversalFirebaseAnalyticsModule extends UniversalFirebaseModule {
    UniversalFirebaseAnalyticsModule(Context context, String str) {
        super(context, str);
    }

    public /* synthetic */ Void a(String str, Bundle bundle) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).b(str, bundle);
        return null;
    }

    public /* synthetic */ Void b() throws Exception {
        FirebaseAnalytics.getInstance(getContext()).c();
        return null;
    }

    public /* synthetic */ Void c(Boolean bool) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).d(bool.booleanValue());
        return null;
    }

    public /* synthetic */ Void d(Bundle bundle) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).e(bundle);
        return null;
    }

    public /* synthetic */ Void e(long j) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).f(j);
        return null;
    }

    public /* synthetic */ Void f(String str) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).g(str);
        return null;
    }

    public /* synthetic */ Void g(Bundle bundle) throws Exception {
        Set<String> setKeySet = bundle.keySet();
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(getContext());
        for (String str : setKeySet) {
            firebaseAnalytics.h(str, (String) bundle.get(str));
        }
        return null;
    }

    Task<String> getAppInstanceId() {
        return FirebaseAnalytics.getInstance(getContext()).a();
    }

    public /* synthetic */ Void h(String str, String str2) throws Exception {
        FirebaseAnalytics.getInstance(getContext()).h(str, str2);
        return null;
    }

    Task<Void> logEvent(final String str, final Bundle bundle) {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: io.invertase.firebase.analytics.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(str, bundle);
            }
        });
    }

    Task<Void> resetAnalyticsData() {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: io.invertase.firebase.analytics.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b();
            }
        });
    }

    Task<Void> setAnalyticsCollectionEnabled(final Boolean bool) {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: io.invertase.firebase.analytics.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c(bool);
            }
        });
    }

    Task<Void> setDefaultEventParameters(final Bundle bundle) {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: io.invertase.firebase.analytics.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.d(bundle);
            }
        });
    }

    Task<Void> setSessionTimeoutDuration(final long j) {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: io.invertase.firebase.analytics.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.e(j);
            }
        });
    }

    Task<Void> setUserId(final String str) {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: io.invertase.firebase.analytics.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.f(str);
            }
        });
    }

    Task<Void> setUserProperties(final Bundle bundle) {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: io.invertase.firebase.analytics.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.g(bundle);
            }
        });
    }

    Task<Void> setUserProperty(final String str, final String str2) {
        return com.google.android.gms.tasks.h.c(new Callable() { // from class: io.invertase.firebase.analytics.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.h(str, str2);
            }
        });
    }
}
