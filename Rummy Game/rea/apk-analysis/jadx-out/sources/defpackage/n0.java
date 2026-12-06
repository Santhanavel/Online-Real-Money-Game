package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class n0 {
    private final Uri a;

    public n0(Uri uri) {
        this.a = uri;
    }

    public Map<String, String> a() throws AuthError {
        String queryParameter = this.a.getQueryParameter("state");
        if (queryParameter == null) {
            throw new AuthError(String.format("Response does not have a state parameter: %s", this.a.toString()), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        HashMap map = new HashMap();
        for (String str : TextUtils.split(queryParameter, "&")) {
            String[] strArrSplit = TextUtils.split(str, "=");
            if (strArrSplit != null && strArrSplit.length == 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            }
        }
        return map;
    }
}
