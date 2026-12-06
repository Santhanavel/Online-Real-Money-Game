package in.juspay.juspayppsafemode.c;

import android.util.Log;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.juspayppsafemode.GlobalConstants;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class f extends Thread {
    public final WeakReference<a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5673b;
    public final String c;
    public boolean d = false;

    public f(String str, String str2, a aVar) {
        this.a = new WeakReference<>(aVar);
        this.f5673b = str;
        this.c = str2;
    }

    public final b a(String... strArr) {
        try {
            g gVar = new g();
            URL url = new URL(GlobalConstants.getBaseURL() + GlobalConstants.ORDER_STATUS_URL);
            HashMap map = new HashMap();
            map.put(PaymentConstants.ORDER_ID, strArr[0]);
            map.put(PaymentConstants.MERCHANT_ID, strArr[1]);
            return gVar.a(url, map);
        } catch (Exception e2) {
            Log.e("OrderStatusAPIPoller", "Exception while calling OrderStatus API", e2);
            return null;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        boolean z;
        do {
            try {
                Thread.sleep(5000L);
                z = false;
                b bVarA = a(this.f5673b, this.c);
                a aVar = this.a.get();
                if (aVar == null) {
                    this.d = true;
                } else if (aVar.a(bVarA) && !this.d) {
                    z = true;
                }
            } catch (InterruptedException e2) {
                Log.e("OrderStatusAPIPoller", "OrderStatus Poller API is already interrupted", e2);
                return;
            }
        } while (z);
    }
}
