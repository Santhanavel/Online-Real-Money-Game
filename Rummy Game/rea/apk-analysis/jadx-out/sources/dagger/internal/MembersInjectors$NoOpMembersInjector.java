package dagger.internal;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<java.lang.Object>] */
/* JADX INFO: loaded from: classes3.dex */
enum MembersInjectors$NoOpMembersInjector {
    INSTANCE;

    public void injectMembers(Object obj) {
        b.c(obj, "Cannot inject members into a null reference");
    }
}
