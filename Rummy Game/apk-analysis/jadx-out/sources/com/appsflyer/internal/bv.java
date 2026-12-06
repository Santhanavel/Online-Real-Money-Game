package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.attribution.RequestError;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class bv<Result> extends bq<bl<Result>> {
    private o AFInAppEventParameterName;
    private cd AFInAppEventType;
    private aj AFKeystoreWrapper;
    private String AFLogger;
    protected final ba valueOf;
    private bl<Result> values;

    private bv(bo boVar, bo[] boVarArr, ba baVar, cd cdVar, aj ajVar, o oVar, String str) {
        super(boVar, boVarArr, str);
        this.valueOf = baVar;
        this.AFInAppEventType = cdVar;
        this.AFKeystoreWrapper = ajVar;
        this.AFInAppEventParameterName = oVar;
    }

    private boolean afInfoLog() {
        if (values() instanceof bp) {
            return false;
        }
        if (AFInAppEventType() == bj.TIMEOUT) {
            return true;
        }
        Throwable thValues = values();
        return (thValues instanceof IOException) && !(thValues instanceof ParsingException);
    }

    @Override // com.appsflyer.internal.bq
    public final bj AFInAppEventParameterName() throws Exception {
        if (AFLogger() && this.AFInAppEventType.AFInAppEventParameterName()) {
            throw new bp();
        }
        String str = this.AFInAppEventType.AFKeystoreWrapper;
        if (str == null || str.trim().isEmpty()) {
            AppsFlyerRequestListener appsFlyerRequestListenerAfRDLog = afRDLog();
            if (appsFlyerRequestListenerAfRDLog != null) {
                appsFlyerRequestListenerAfRDLog.onError(RequestError.NO_DEV_KEY, av.AFKeystoreWrapper);
            }
            throw new br();
        }
        bb<Result> bbVarValueOf = valueOf(str);
        bl<Result> blVarAFInAppEventParameterName = bbVarValueOf.AFInAppEventParameterName();
        this.values = blVarAFInAppEventParameterName;
        this.AFKeystoreWrapper.AFKeystoreWrapper(bbVarValueOf.AFKeystoreWrapper.AFKeystoreWrapper, blVarAFInAppEventParameterName.getStatusCode(), blVarAFInAppEventParameterName.getBody().toString());
        AppsFlyerRequestListener appsFlyerRequestListenerAfRDLog2 = afRDLog();
        if (appsFlyerRequestListenerAfRDLog2 != null) {
            if (blVarAFInAppEventParameterName.isSuccessful()) {
                appsFlyerRequestListenerAfRDLog2.onSuccess();
            } else {
                int i = RequestError.RESPONSE_CODE_FAILURE;
                StringBuilder sb = new StringBuilder();
                sb.append(av.valueOf);
                sb.append(" ");
                sb.append(blVarAFInAppEventParameterName.getStatusCode());
                appsFlyerRequestListenerAfRDLog2.onError(i, sb.toString());
            }
        }
        return blVarAFInAppEventParameterName.isSuccessful() ? bj.SUCCESS : bj.FAILURE;
    }

    @Override // com.appsflyer.internal.bq
    public void AFKeystoreWrapper() {
        String str;
        if (AFInAppEventType() == bj.SUCCESS) {
            String str2 = this.AFLogger;
            if (str2 != null) {
                this.AFInAppEventParameterName.AFInAppEventParameterName(str2);
                return;
            }
            return;
        }
        if (afInfoLog() || (str = this.AFLogger) == null) {
            return;
        }
        this.AFInAppEventParameterName.AFInAppEventParameterName(str);
    }

    protected boolean AFLogger() {
        return true;
    }

    public final bl<Result> afErrorLog() {
        return this.values;
    }

    protected abstract AppsFlyerRequestListener afRDLog();

    protected abstract bb<Result> valueOf(String str);

    public bv(bo boVar, bo[] boVarArr, az azVar, String str) {
        this(boVar, boVarArr, azVar.AFInAppEventParameterName(), azVar.afRDLog(), azVar.afErrorLog(), azVar.init(), str);
    }

    @Override // com.appsflyer.internal.bq
    public final void AFInAppEventParameterName(Throwable th) {
        AFLogger.afErrorLog("Error while sending request to server: ".concat(String.valueOf(th)), th);
        AppsFlyerRequestListener appsFlyerRequestListenerAfRDLog = afRDLog();
        if (appsFlyerRequestListenerAfRDLog != null) {
            String message = th.getMessage();
            int i = RequestError.NETWORK_FAILURE;
            if (message == null) {
                message = "";
            }
            appsFlyerRequestListenerAfRDLog.onError(i, message);
        }
    }
}
