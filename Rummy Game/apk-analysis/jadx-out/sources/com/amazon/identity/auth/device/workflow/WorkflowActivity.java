package com.amazon.identity.auth.device.workflow;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.a.b.a;
import defpackage.q1;
import defpackage.v1;
import defpackage.x1;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"Registered"})
public final class WorkflowActivity extends Activity {
    private static final String a = WorkflowActivity.class.getName();

    private a a(String str) throws AuthError {
        return v1.b(this).a(str);
    }

    private void b(Intent intent) {
        if (intent != null) {
            intent.setFlags(603979776);
            startActivity(intent);
        }
    }

    public static void c(Uri uri, Activity activity, String str, String str2) {
        if (uri == null) {
            q1.i(str2, "uri is null onCreate - closing activity");
            return;
        }
        try {
            if (v1.f(uri)) {
                q1.a(str2, "Receiving response for interactive request");
                q1.a(str2, "Receiving response for request " + str);
                x1.c().d(str, uri);
            } else {
                q1.a(str2, "Receiving response for auth request");
                if (!v1.b(activity.getApplicationContext()).g(uri, activity.getApplicationContext())) {
                    q1.b(str2, "Could not find active request for redirect URI", uri.toString());
                }
            }
        } catch (AuthError e2) {
            q1.c(str2, "Could not handle response URI", uri.toString(), e2);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        q1.a(a, "onCreate");
        try {
            String strC = v1.c(getIntent().getData());
            c(getIntent().getData(), this, strC, a);
            b(a(strC).j());
        } catch (AuthError e2) {
            q1.c(a, "Could not fetch request ID from the response uri", getIntent().getData().toString(), e2);
        }
        q1.a(a, "finish");
        finish();
    }
}
