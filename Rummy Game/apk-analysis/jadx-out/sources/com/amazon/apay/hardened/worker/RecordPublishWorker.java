package com.amazon.apay.hardened.worker;

import android.content.Context;
import android.os.Build;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import c1.c;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t1.a;
import timber.log.Timber;
import u1.b;

/* JADX INFO: loaded from: classes.dex */
public class RecordPublishWorker extends Worker {
    public c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2150b;
    public boolean c;

    public RecordPublishWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = new c(context.getSharedPreferences("APAY_RECORDS", 0));
        this.f2150b = workerParameters.d().m("STACK_TRACE");
        this.c = workerParameters.d().i("UNCAUGHT_EXCEPTION", false);
    }

    public final a a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        map.put("x-amz-client-id", this.a.a(PaymentConstants.CLIENT_ID_CAMEL));
        map.put("x-amz-source", "Android");
        map.put("x-amz-user-ip", b.a(true));
        map.put("x-amz-user-agent", "Android/H.1.0.3");
        map.put("x-amz-algorithm", "AWS4-HMAC-SHA384");
        map.put("x-amz-expires", "900");
        map.put("x-amz-date", simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())));
        a aVar = new a();
        aVar.a = "POST";
        aVar.f7003b = "amazonpay.amazon.in";
        aVar.c = "/v2/sdk/records";
        aVar.d = map;
        aVar.f7004e = jSONObject;
        return aVar;
    }

    public final JSONObject c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("events", new JSONArray(this.a.a("events")));
        jSONObject2.put("id", this.a.a("operationId"));
        jSONObject2.put("name", this.a.a("operation"));
        jSONObject.put("operation", jSONObject2);
        jSONObject.put(PaymentConstants.MERCHANT_ID_CAMEL, this.a.a(PaymentConstants.CLIENT_ID_CAMEL));
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("appId", this.a.a("appId"));
        jSONObject3.put(Constants.PHONE_BRAND, Build.BRAND);
        jSONObject3.put("device", Build.DEVICE);
        jSONObject3.put("id", Build.ID);
        jSONObject3.put("kuberSdkVersion", "H.1.0.3");
        jSONObject3.put("mShopAppVersion", this.a.a("amazonShoppingIndiaAppVersion"));
        jSONObject3.put("model", Build.MODEL);
        jSONObject3.put("product", Build.PRODUCT);
        jSONObject3.put("releaseVersion", Build.VERSION.RELEASE);
        jSONObject3.put(PaymentConstants.SDK_VERSION, Build.VERSION.SDK);
        jSONObject.put("fingerprintInfo", jSONObject3);
        String str = this.f2150b;
        jSONObject.put("error", (str == null || str.length() <= 0) ? null : this.f2150b);
        jSONObject.put("isCrashLog", this.c);
        Timber.d("Payload: %s", new Object[]{jSONObject});
        return jSONObject;
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        try {
            JSONObject jSONObjectC = c();
            a aVarA = a(jSONObjectC);
            String strA = u1.a.a("ZVFaSkpzenM4SXEyTlVuSjhsakRvSXYwWkdock5VcUNkdnplYkJGWQ", aVarA);
            aVarA.d.put("Authorization", "AMZ QXMAIU6QMPRBNQPL:" + strA);
            if (u1.c.i("https://amazonpay.amazon.in/v2/postRecords", jSONObjectC.toString(), aVarA.d).getData().getInt("responseCode") == 200) {
                return ListenableWorker.a.c();
            }
            Timber.e("Failed to publish records. Clearing all records...", new Object[0]);
            this.a.b();
            return ListenableWorker.a.a();
        } catch (JSONException unused) {
            Timber.e("Failed to publish records. Clearing all records...", new Object[0]);
            this.a.b();
            return ListenableWorker.a.a();
        }
    }
}
