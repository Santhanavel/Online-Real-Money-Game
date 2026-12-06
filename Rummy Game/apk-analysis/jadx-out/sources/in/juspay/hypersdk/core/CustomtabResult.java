package in.juspay.hypersdk.core;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import u.f.a.a;

/* JADX INFO: loaded from: classes3.dex */
public class CustomtabResult extends Activity {
    public static final String CUSTOMTAB_RESULT = "customtab-result";
    private static final String LOG_TAG = "CustomtabResult";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent("customtab-result");
        try {
            intent.putExtra("response", getIntent().getDataString());
        } catch (Exception e2) {
            JuspayLogger.e(LOG_TAG, "Couldn't find data from url", e2);
        }
        intent.putExtra("status", "SUCCESS");
        a.b(this).d(intent);
        startActivity(new Intent(this, (Class<?>) CustomtabActivity.class));
        finish();
    }
}
