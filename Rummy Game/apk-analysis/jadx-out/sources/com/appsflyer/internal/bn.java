package com.appsflyer.internal;

import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.share.LinkGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class bn extends bv<String> {
    private final Map<String, String> AFInAppEventParameterName;
    private final au AFInAppEventType;
    private final String AFKeystoreWrapper;
    private final UUID AFLogger;
    private final String afInfoLog;
    private final CreateOneLinkHttpTask.ResponseListener values;

    public bn(az azVar, UUID uuid, String str, Map<String, String> map, String str2, CreateOneLinkHttpTask.ResponseListener responseListener) {
        super(bo.ONELINK, new bo[]{bo.RC_CDN}, azVar, uuid.toString());
        this.AFInAppEventType = azVar.AFKeystoreWrapper();
        this.AFLogger = uuid;
        this.AFKeystoreWrapper = str;
        this.AFInAppEventParameterName = new HashMap(map);
        this.values = responseListener;
        this.afInfoLog = str2;
    }

    private String afInfoLog() {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.ONELINK_DOMAIN);
        String packageName = this.AFInAppEventType.values.valueOf.getPackageName();
        LinkGenerator linkGeneratorAddParameters = new LinkGenerator("af_app_invites").setBaseURL(this.AFKeystoreWrapper, string, packageName).addParameter("af_siteid", packageName).addParameters(this.AFInAppEventParameterName);
        ab.AFKeystoreWrapper();
        String strAFInAppEventParameterName = ab.AFInAppEventParameterName();
        if (strAFInAppEventParameterName != null) {
            linkGeneratorAddParameters.setReferrerCustomerId(strAFInAppEventParameterName);
        }
        return linkGeneratorAddParameters.generateLink();
    }

    @Override // com.appsflyer.internal.bv, com.appsflyer.internal.bq
    public final void AFKeystoreWrapper() {
        super.AFKeystoreWrapper();
        CreateOneLinkHttpTask.ResponseListener responseListener = this.values;
        if (responseListener != null) {
            if (AFInAppEventType() == bj.SUCCESS && afErrorLog() != null) {
                responseListener.onResponse(afErrorLog().getBody());
                return;
            }
            Throwable thValues = values();
            if (!(thValues instanceof ParsingException)) {
                responseListener.onResponse(afInfoLog());
            } else if (((ParsingException) thValues).getRawResponse().isSuccessful()) {
                responseListener.onResponseError("Can't parse one link data");
            } else {
                responseListener.onResponse(afInfoLog());
            }
        }
    }

    @Override // com.appsflyer.internal.bv
    protected final boolean AFLogger() {
        return false;
    }

    @Override // com.appsflyer.internal.bv
    protected final AppsFlyerRequestListener afRDLog() {
        return null;
    }

    @Override // com.appsflyer.internal.bv
    protected final bb<String> valueOf(String str) {
        return this.valueOf.AFKeystoreWrapper(this.AFKeystoreWrapper, this.AFInAppEventParameterName, this.afInfoLog, this.AFLogger, str);
    }
}
