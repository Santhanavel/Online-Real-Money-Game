package androidx.webkit.internal;

import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: IncompatibleApkWebViewProviderFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements e {
    private static final String[] a = new String[0];

    @Override // androidx.webkit.internal.e
    public String[] a() {
        return a;
    }

    @Override // androidx.webkit.internal.e
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }
}
