package io.sentry;

/* JADX INFO: compiled from: IHub.java */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 {
    public static void $default$addBreadcrumb(IHub _this, String str, String str2) {
        Breadcrumb breadcrumb = new Breadcrumb(str);
        breadcrumb.setCategory(str2);
        _this.addBreadcrumb(breadcrumb);
    }
}
