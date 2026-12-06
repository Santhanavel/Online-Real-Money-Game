package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class d1 {
    private static final g0 a = new g0();

    public static void a(Context context) throws RuntimeException {
        b(a.a(context), a.c(context));
    }

    static void b(boolean z, boolean z2) {
        if (z && z2) {
            throw new RuntimeException("Both AuthorizationActivity and WorkflowActivity are declared in your AndroidManifest.xml. This will cause your users to have to pick from the Android activity chooser when they are redirected back from the browser, and the SDK may not behave as expected. Please remove the deprecated AuthorizationActivity from the manifest.");
        }
        if (!z && !z2) {
            throw new RuntimeException("WorkflowActivity is not declared in your app's AndroidManifest.xml Enable manifest merging or refer to the integration guide to manually add WorkflowActivity to your manifest.");
        }
    }
}
