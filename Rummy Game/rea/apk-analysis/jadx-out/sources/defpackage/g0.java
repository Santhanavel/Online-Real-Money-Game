package defpackage;

import android.content.Context;
import android.content.Intent;
import com.amazon.identity.auth.device.workflow.WorkflowActivity;

/* JADX INFO: loaded from: classes2.dex */
final class g0 {
    private Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f5632b;

    g0() {
    }

    public boolean a(Context context) {
        if (this.a == null) {
            this.a = Boolean.valueOf(b(context, new Intent(context, (Class<?>) m.class)));
        }
        return this.a.booleanValue();
    }

    boolean b(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 65536).isEmpty();
    }

    public boolean c(Context context) {
        if (this.f5632b == null) {
            this.f5632b = Boolean.valueOf(b(context, new Intent(context, (Class<?>) WorkflowActivity.class)));
        }
        return this.f5632b.booleanValue();
    }
}
