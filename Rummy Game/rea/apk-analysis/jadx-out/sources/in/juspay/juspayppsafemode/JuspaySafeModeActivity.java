package in.juspay.juspayppsafemode;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.juspayppsafemode.c.e;
import in.juspay.juspayppsafemode.c.f;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JuspaySafeModeActivity extends AppCompatActivity implements DialogInterface.OnClickListener {
    public final Activity a = this;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5668b = null;
    public String c = null;
    public String d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5669e = null;
    public String f = null;
    public String g = null;
    public AlertDialog h = null;
    public f i = null;
    public JSONArray j = null;
    public String k = null;

    public class a implements in.juspay.juspayppsafemode.c.c {
        public a() {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JuspaySafeModeActivity juspaySafeModeActivity = JuspaySafeModeActivity.this;
            juspaySafeModeActivity.a(juspaySafeModeActivity.g);
        }
    }

    public class c implements in.juspay.juspayppsafemode.c.a {
        public final /* synthetic */ GlobalConstants.ErrorCode a;

        public class a implements Runnable {
            public final /* synthetic */ in.juspay.juspayppsafemode.c.b a;

            public a(in.juspay.juspayppsafemode.c.b bVar) {
                this.a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c cVar;
                JuspaySafeModeActivity juspaySafeModeActivity;
                String str;
                try {
                    try {
                        JuspaySafeModeActivity.this.findViewById(R.id.loader_root).setVisibility(8);
                        String strOptString = new JSONObject(new String(this.a.c)).optString("status", null);
                        if (strOptString != null) {
                            JuspaySafeModeActivity.this.g = strOptString;
                        }
                        cVar = c.this;
                        juspaySafeModeActivity = JuspaySafeModeActivity.this;
                        str = juspaySafeModeActivity.g;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        cVar = c.this;
                        juspaySafeModeActivity = JuspaySafeModeActivity.this;
                        str = juspaySafeModeActivity.g;
                    }
                    juspaySafeModeActivity.a(str, cVar.a);
                } catch (Throwable th) {
                    c cVar2 = c.this;
                    JuspaySafeModeActivity juspaySafeModeActivity2 = JuspaySafeModeActivity.this;
                    juspaySafeModeActivity2.a(juspaySafeModeActivity2.g, cVar2.a);
                    throw th;
                }
            }
        }

        public c(GlobalConstants.ErrorCode errorCode) {
            this.a = errorCode;
        }

        @Override // in.juspay.juspayppsafemode.c.a
        public boolean a(in.juspay.juspayppsafemode.c.b bVar) {
            JuspaySafeModeActivity.this.runOnUiThread(new a(bVar));
            return false;
        }
    }

    public void a(GlobalConstants.ErrorCode errorCode) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("error", true);
                jSONObject.put("errorCode", errorCode.name());
                jSONObject.put("errorMessage", errorCode.a());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("status", errorCode.b());
                jSONObject2.put(PaymentConstants.LogCategory.ACTION, PaymentConstants.WIDGET_PAYMENT_PAGE);
                jSONObject.put(PaymentConstants.PAYLOAD, jSONObject2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        } finally {
            a(jSONObject);
            finish();
        }
    }

    public final void a(in.juspay.juspayppsafemode.c.b bVar) {
        byte[] bArr;
        WebView webView;
        if (bVar != null) {
            Log.d("JuspaySafeModeActivity", "Order Create Response:: " + bVar.toString());
            if (bVar.a != 200 || (bArr = bVar.c) == null) {
                a(GlobalConstants.ErrorCode.API_FAILURE);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String string = jSONObject.getString("status");
                this.g = string;
                if (string.equalsIgnoreCase("CHARGED")) {
                    a(this.g);
                    return;
                }
                String string2 = jSONObject.getJSONObject("payment_links").getString("mobile");
                FrameLayout frameLayout = (FrameLayout) findViewById(R.id.safemode_root_view);
                Activity activity = this.a;
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = this.j;
                if (jSONArray != null) {
                    jSONObject2.put("regexes", jSONArray);
                }
                String str = this.k;
                if (str != null) {
                    jSONObject2.put(PaymentConstants.URL, str);
                }
                f fVar = new f(this.c, this.d, new in.juspay.juspayppsafemode.a(this));
                this.i = fVar;
                fVar.start();
                WebView webView2 = null;
                boolean z = true;
                try {
                    webView = new WebView(activity);
                    try {
                        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        if (Build.VERSION.SDK_INT >= 19) {
                            WebView.setWebContentsDebuggingEnabled(true);
                        }
                        webView.getSettings().setJavaScriptEnabled(true);
                        webView.setWebViewClient(new in.juspay.juspayppsafemode.d.a(activity, jSONObject2));
                        frameLayout.addView(webView);
                    } catch (Throwable unused) {
                        webView2 = webView;
                        z = false;
                        webView = webView2;
                    }
                } catch (Throwable unused2) {
                }
                if (!z) {
                    activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string2)));
                } else if (webView != null) {
                    webView.loadUrl(string2);
                }
            } catch (JSONException e2) {
                a(GlobalConstants.ErrorCode.SOMETHING_WENT_WRONG);
                e2.printStackTrace();
            }
        }
    }

    public void a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("error", false);
                jSONObject.put("errorCode", "");
                jSONObject.put("errorMessage", "");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("status", str.toLowerCase());
                jSONObject2.put(PaymentConstants.LogCategory.ACTION, PaymentConstants.WIDGET_PAYMENT_PAGE);
                jSONObject2.put("paymentInstrumentGroup", "NA");
                jSONObject2.put("paymentInstrument", "NA");
                jSONObject.put(PaymentConstants.PAYLOAD, jSONObject2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        } finally {
            a(jSONObject);
            finish();
        }
    }

    public final void a(String str, GlobalConstants.ErrorCode errorCode) {
        if (str == null || Arrays.asList(GlobalConstants.NON_TERMINAL_STATUS).contains(str)) {
            a(errorCode);
        } else {
            a(str);
        }
    }

    public final void a(JSONObject jSONObject) {
        in.juspay.juspayppsafemode.b.a(this, "ended", "safemode", jSONObject);
        Intent intent = new Intent(GlobalConstants.INTENT_RESULT_ACTION);
        intent.putExtra("response", jSONObject.toString());
        u.f.a.a.b(this).d(intent);
    }

    public void b(GlobalConstants.ErrorCode errorCode) {
        findViewById(R.id.loader_root).setVisibility(0);
        new f(this.c, this.d, new c(errorCode)).start();
    }

    public final boolean b(in.juspay.juspayppsafemode.c.b bVar) {
        int i;
        if (bVar == null || bVar.a != 200 || bVar.c == null) {
            return bVar == null || (i = bVar.a) == 200 || i == -1;
        }
        Log.d("JuspaySafeModeActivity", "Order Status Response:: " + bVar.toString());
        try {
            String strOptString = new JSONObject(new String(bVar.c)).optString("status", null);
            if (strOptString != null) {
                this.g = strOptString;
                if (Arrays.asList(GlobalConstants.NON_TERMINAL_STATUS).contains(strOptString)) {
                    return true;
                }
                runOnUiThread(new b());
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.h == null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setCancelable(true);
            builder.setMessage("This would cancel your ongoing transaction.").setTitle("Cancel Transaction?");
            builder.setPositiveButton("OK", this);
            builder.setNegativeButton("CANCEL", (DialogInterface.OnClickListener) null);
            this.h = builder.create();
        }
        if (this.h.isShowing()) {
            return;
        }
        this.h.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        b(GlobalConstants.ErrorCode.USER_ABORTED);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_juspay_safe_mode);
        ImageView imageView = (ImageView) findViewById(R.id.loader);
        RotateAnimation rotateAnimation = new RotateAnimation(-360.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(2000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        imageView.setAnimation(rotateAnimation);
        findViewById(R.id.loader_root).setVisibility(0);
        in.juspay.juspayppsafemode.b.a(this, "created", "safemode", new JSONObject());
        try {
            JSONObject jSONObject = new JSONObject(getIntent().getStringExtra(PaymentConstants.PAYLOAD));
            this.f5668b = jSONObject.getString("orderDetails");
            JSONObject jSONObject2 = new JSONObject(this.f5668b);
            this.c = jSONObject2.getString(PaymentConstants.ORDER_ID);
            this.d = jSONObject2.getString(PaymentConstants.MERCHANT_ID);
            this.f5669e = jSONObject.getString(PaymentConstants.SIGNATURE);
            this.f = jSONObject.getString("merchantKeyId");
            String strOptString = jSONObject.optString(PaymentConstants.END_URLS, null);
            if (strOptString != null) {
                this.j = new JSONArray(strOptString);
            }
            this.k = jSONObject2.optString("return_url", null);
            GlobalConstants.setEnv(jSONObject.optString(PaymentConstants.ENV, PaymentConstants.ENVIRONMENT.PRODUCTION));
            in.juspay.juspayppsafemode.b.a(this, "started", "safemode", jSONObject);
        } catch (Exception e2) {
            e2.printStackTrace();
            a(GlobalConstants.ErrorCode.INVALID_REQUEST);
        }
        new e(new a()).execute(GlobalConstants.getBaseURL() + GlobalConstants.ORDER_CREATE_URL_V2, this.f5668b, this.f5669e, this.f);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Log.d("JuspaySafeModeActivity", "onDestroy called");
        try {
            if (this.i != null) {
                try {
                    this.i.d = true;
                    this.i = null;
                } catch (Exception unused) {
                }
            }
            if (this.h != null) {
                if (this.h.isShowing()) {
                    this.h.dismiss();
                }
                this.h = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Log.d("JuspaySafeModeActivity", "onPause Called");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Log.d("JuspaySafeModeActivity", "onResume Called");
    }
}
