package in.juspay.juspayppsafemode.c;

import android.os.AsyncTask;
import android.util.Log;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.juspayppsafemode.JuspaySafeModeActivity;
import in.juspay.juspayppsafemode.R;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class e extends AsyncTask<String, Integer, b> {
    public WeakReference<c> a;

    public e(c cVar) {
        this.a = new WeakReference<>(cVar);
    }

    @Override // android.os.AsyncTask
    public b doInBackground(String[] strArr) {
        String[] strArr2 = strArr;
        try {
            g gVar = new g();
            URL url = new URL(strArr2[0]);
            HashMap map = new HashMap();
            map.put(PaymentConstants.ORDER_DETAILS, strArr2[1]);
            map.put(PaymentConstants.SIGNATURE, strArr2[2]);
            map.put(PaymentConstants.MERCHANT_KEY_ID, strArr2[3]);
            b bVarA = gVar.a(url, map);
            Log.w("RestClient", "Rest Client Post JSON done successfully");
            Log.d("OrderCreateAPI", "OrderCreateAPI Response:: " + new JSONObject(bVarA.toString()).toString(4));
            return bVarA;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(b bVar) {
        b bVar2 = bVar;
        super.onPostExecute(bVar2);
        WeakReference<c> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        JuspaySafeModeActivity.a aVar = (JuspaySafeModeActivity.a) this.a.get();
        JuspaySafeModeActivity.this.findViewById(R.id.loader_root).setVisibility(8);
        JuspaySafeModeActivity.this.a(bVar2);
    }
}
