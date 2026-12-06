package com.appsflyer.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import io.sentry.protocol.App;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class bt extends bv<Map<String, String>> {
    private String AFInAppEventParameterName;
    public e AFInAppEventType;
    private String AFKeystoreWrapper;
    private final boolean afDebugLog;
    private String afInfoLog;
    private final UUID afRDLog;
    private final ba values;

    public interface e {
        void AFInAppEventParameterName(Map<String, String> map);

        void AFInAppEventType(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt(az azVar, UUID uuid, Uri uri) {
        super(bo.ONELINK, new bo[]{bo.RC_CDN}, azVar, uuid.toString());
        boolean z = false;
        z = false;
        z = false;
        this.values = azVar.AFInAppEventParameterName();
        this.afRDLog = uuid;
        if (!TextUtils.isEmpty(uri.getHost()) && !TextUtils.isEmpty(uri.getPath())) {
            String[] strArr = {"onelink.me", "onelnk.com", "app.aflink.com"};
            boolean z2 = false;
            for (int i = 0; i < 3; i++) {
                if (uri.getHost().contains(strArr[i])) {
                    z2 = true;
                }
            }
            if (i.valueOf != null) {
                StringBuilder sb = new StringBuilder("Validate if link ");
                sb.append(uri);
                sb.append(" belongs to custom domains: ");
                sb.append(Arrays.asList(i.valueOf));
                AFLogger.afRDLog(sb.toString());
                boolean z3 = false;
                for (String str : i.valueOf) {
                    if (uri.getHost().contains(str) && !TextUtils.isEmpty(str)) {
                        AFLogger.afDebugLog("Link matches custom domain: ".concat(String.valueOf(str)));
                        z2 = true;
                        z3 = true;
                    }
                }
                z = z3;
            }
            String[] strArrSplit = uri.getPath().split("/");
            if (z2 && strArrSplit.length == 3) {
                this.AFKeystoreWrapper = strArrSplit[1];
                this.AFInAppEventParameterName = strArrSplit[2];
                this.afInfoLog = uri.toString();
            }
        }
        this.afDebugLog = z;
    }

    @Override // com.appsflyer.internal.bv, com.appsflyer.internal.bq
    public final void AFKeystoreWrapper() {
        super.AFKeystoreWrapper();
        e eVar = this.AFInAppEventType;
        if (eVar != null) {
            if (AFInAppEventType() == bj.SUCCESS && afErrorLog() != null) {
                eVar.AFInAppEventParameterName(afErrorLog().getBody());
                return;
            }
            Throwable thValues = values();
            if (!(thValues instanceof ParsingException)) {
                String str = this.afInfoLog;
                eVar.AFInAppEventType(str != null ? str : "Can't get OneLink data");
            } else if (((ParsingException) thValues).getRawResponse().isSuccessful()) {
                eVar.AFInAppEventType("Can't parse one link data");
            } else {
                String str2 = this.afInfoLog;
                eVar.AFInAppEventType(str2 != null ? str2 : "Can't get OneLink data");
            }
        }
    }

    @Override // com.appsflyer.internal.bv
    protected final boolean AFLogger() {
        return false;
    }

    public final boolean afDebugLog() {
        return this.afDebugLog;
    }

    public final boolean afInfoLog() {
        return (TextUtils.isEmpty(this.AFKeystoreWrapper) || TextUtils.isEmpty(this.AFInAppEventParameterName) || this.AFKeystoreWrapper.equals(App.TYPE)) ? false : true;
    }

    @Override // com.appsflyer.internal.bv
    protected final AppsFlyerRequestListener afRDLog() {
        return null;
    }

    @Override // com.appsflyer.internal.bv
    protected final bb<Map<String, String>> valueOf(String str) {
        return this.values.valueOf(this.AFKeystoreWrapper, this.AFInAppEventParameterName, this.afRDLog, str);
    }
}
