package in.juspay.hypersdk.data;

import android.os.Bundle;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public interface JuspayResponseHandler extends Runnable {
    void onError(String str);

    void onResponse(Bundle bundle);

    void onResponse(String str);
}
