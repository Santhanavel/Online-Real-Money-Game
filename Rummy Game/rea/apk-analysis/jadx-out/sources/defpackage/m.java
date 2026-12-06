package defpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.workflow.WorkflowActivity;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"Registered"})
public class m extends Activity {
    private static final String a = m.class.getName();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        q1.a(a, "onCreate");
        try {
            WorkflowActivity.c(getIntent().getData(), this, v1.c(getIntent().getData()), a);
        } catch (AuthError e2) {
            q1.c(a, "Could not fetch request ID from the response uri", getIntent().getData().toString(), e2);
        }
        q1.a(a, "finish");
        finish();
    }
}
