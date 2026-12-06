package com.google.android.datatransport.runtime.dagger.internal;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<java.lang.Object>] */
/* JADX INFO: loaded from: classes2.dex */
enum MembersInjectors$NoOpMembersInjector {
    INSTANCE;

    public void injectMembers(Object obj) {
        d.c(obj, "Cannot inject members into a null reference");
    }
}
