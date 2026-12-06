package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class bu extends bq<ca> {
    private final bx AFInAppEventParameterName;
    private final cd AFInAppEventType;
    private final au AFKeystoreWrapper;
    private final ba AFLogger;
    private final cb afDebugLog;
    private final String afErrorLog;
    private final ce afInfoLog;
    public ak valueOf;
    public ca values;

    public bu(bx bxVar, au auVar, cd cdVar, cb cbVar, ba baVar, ce ceVar, String str) {
        super(bo.RC_CDN, new bo[0], "UpdateRemoteConfiguration");
        this.values = null;
        this.AFInAppEventParameterName = bxVar;
        this.AFKeystoreWrapper = auVar;
        this.AFInAppEventType = cdVar;
        this.afDebugLog = cbVar;
        this.AFLogger = baVar;
        this.afInfoLog = ceVar;
        this.afErrorLog = str;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:17:0x005d A[Catch: all -> 0x0165, IOException -> 0x0198, TryCatch #2 {IOException -> 0x0198, all -> 0x0165, blocks: (B:15:0x0055, B:17:0x005d, B:19:0x007a, B:21:0x008c, B:24:0x0098, B:26:0x00a4, B:28:0x0114, B:30:0x012e, B:32:0x0134, B:34:0x015d), top: B:54:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x007a A[Catch: all -> 0x0165, IOException -> 0x0198, TryCatch #2 {IOException -> 0x0198, all -> 0x0165, blocks: (B:15:0x0055, B:17:0x005d, B:19:0x007a, B:21:0x008c, B:24:0x0098, B:26:0x00a4, B:28:0x0114, B:30:0x012e, B:32:0x0134, B:34:0x015d), top: B:54:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a4 A[Catch: all -> 0x0165, IOException -> 0x0198, TryCatch #2 {IOException -> 0x0198, all -> 0x0165, blocks: (B:15:0x0055, B:17:0x005d, B:19:0x007a, B:21:0x008c, B:24:0x0098, B:26:0x00a4, B:28:0x0114, B:30:0x012e, B:32:0x0134, B:34:0x015d), top: B:54:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0114 A[Catch: all -> 0x0165, IOException -> 0x0198, TryCatch #2 {IOException -> 0x0198, all -> 0x0165, blocks: (B:15:0x0055, B:17:0x005d, B:19:0x007a, B:21:0x008c, B:24:0x0098, B:26:0x00a4, B:28:0x0114, B:30:0x012e, B:32:0x0134, B:34:0x015d), top: B:54:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0134 A[Catch: all -> 0x0165, IOException -> 0x0198, TryCatch #2 {IOException -> 0x0198, all -> 0x0165, blocks: (B:15:0x0055, B:17:0x005d, B:19:0x007a, B:21:0x008c, B:24:0x0098, B:26:0x00a4, B:28:0x0114, B:30:0x012e, B:32:0x0134, B:34:0x015d), top: B:54:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x015d A[Catch: all -> 0x0165, IOException -> 0x0198, TRY_LEAVE, TryCatch #2 {IOException -> 0x0198, all -> 0x0165, blocks: (B:15:0x0055, B:17:0x005d, B:19:0x007a, B:21:0x008c, B:24:0x0098, B:26:0x00a4, B:28:0x0114, B:30:0x012e, B:32:0x0134, B:34:0x015d), top: B:54:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private ca afRDLog() throws InterruptedException, InterruptedIOException {
        String strValues;
        bl<ae> blVarAFInAppEventParameterName;
        ae body;
        String strValues2;
        String str;
        am amVarAFInAppEventType;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = this.afErrorLog;
        String str3 = this.AFInAppEventType.AFKeystoreWrapper;
        if (str3 != null && str3.trim().length() != 0) {
            if (str2 == null) {
                AFLogger.afWarnLog("CFG: Can't create CDN token, domain or version is not provided.");
            } else {
                strValues = ai.values(ai.valueOf("appsflyersdk.com", str2, this.AFKeystoreWrapper.values.valueOf.getPackageName()), str3);
            }
            if (strValues == null) {
                AFLogger.afRDLog("CFG: can't create CDN token, skipping fetch config");
                return ca.FAILURE;
            }
            try {
                if (this.afInfoLog.AFInAppEventType()) {
                    AFLogger.afDebugLog("CFG: active config is valid, skipping fetch");
                    return ca.USE_CACHED;
                }
                AFLogger.afInfoLog("CFG: Cached config is expired, updating...");
                blVarAFInAppEventParameterName = this.AFLogger.AFInAppEventType(this.afInfoLog.AFInAppEventParameterName(), strValues, 1500).AFInAppEventParameterName();
                if (blVarAFInAppEventParameterName.isSuccessful()) {
                    valueOf(strValues, jCurrentTimeMillis, blVarAFInAppEventParameterName, blVarAFInAppEventParameterName.getBody(), null, null);
                    StringBuilder sb = new StringBuilder("CFG: failed to fetch remote config from CDN with status code: ");
                    sb.append(blVarAFInAppEventParameterName.getStatusCode());
                    AFLogger.afWarnLog(sb.toString());
                    return ca.FAILURE;
                }
                body = blVarAFInAppEventParameterName.getBody();
                strValues2 = blVarAFInAppEventParameterName.values("x-amz-meta-af-auth-v1");
                str = this.AFInAppEventType.AFKeystoreWrapper;
                if (str != null && str.trim().length() != 0) {
                    amVarAFInAppEventType = this.AFInAppEventParameterName.AFInAppEventType(body, strValues2, strValues, str);
                    if (amVarAFInAppEventType.AFInAppEventType()) {
                        valueOf(strValues, jCurrentTimeMillis, blVarAFInAppEventParameterName, blVarAFInAppEventParameterName.getBody(), amVarAFInAppEventType.AFKeystoreWrapper, null);
                        AFLogger.afWarnLog("CFG: fetched config is not valid (MITM?) refuse to use it.");
                        return ca.FAILURE;
                    }
                    long jValueOf = this.afInfoLog.valueOf();
                    StringBuilder sb2 = new StringBuilder("CFG: using max-age fallback: ");
                    sb2.append(jValueOf);
                    sb2.append(" seconds");
                    AFLogger.afRDLog(sb2.toString());
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    cb cbVar = this.afDebugLog;
                    cbVar.valueOf.AFInAppEventType("af_remote_config", Base64.encodeToString(body.AFInAppEventParameterName.getBytes(cb.AFInAppEventParameterName), 2));
                    cbVar.valueOf.AFKeystoreWrapper("af_rc_timestamp", jCurrentTimeMillis2);
                    cbVar.valueOf.AFKeystoreWrapper("af_rc_max_age", jValueOf);
                    cbVar.AFInAppEventType = body;
                    cbVar.values = jCurrentTimeMillis2;
                    cbVar.AFKeystoreWrapper = jValueOf;
                    StringBuilder sb3 = new StringBuilder("CFG: Config successfully updated, timeToLive: ");
                    sb3.append(jValueOf);
                    sb3.append(" seconds");
                    AFLogger.afDebugLog(sb3.toString());
                    valueOf(strValues, jCurrentTimeMillis, blVarAFInAppEventParameterName, blVarAFInAppEventParameterName.getBody(), amVarAFInAppEventType.AFKeystoreWrapper, null);
                    return ca.SUCCESS;
                }
                AFLogger.afWarnLog("CFG: Dev key is not set, SDK is not started.");
                return ca.FAILURE;
            } catch (IOException e2) {
                StringBuilder sb4 = new StringBuilder("CFG: failed to fetch remote config: ");
                sb4.append(e2.getMessage());
                AFLogger.afErrorLog(sb4.toString(), e2);
                valueOf(strValues, jCurrentTimeMillis, e2 instanceof ParsingException ? ((ParsingException) e2).getRawResponse() : null, null, null, e2);
                if (e2.getCause() instanceof InterruptedIOException) {
                    throw ((InterruptedIOException) e2.getCause());
                }
                return ca.FAILURE;
            } catch (Throwable th) {
                StringBuilder sb5 = new StringBuilder("CFG: failed to update remote config: ");
                sb5.append(th.getMessage());
                AFLogger.afErrorLog(sb5.toString(), th);
                valueOf(strValues, jCurrentTimeMillis, null, null, null, th);
                if (th.getCause() instanceof InterruptedException) {
                    throw ((InterruptedException) th.getCause());
                }
                return ca.FAILURE;
            }
        }
        AFLogger.afWarnLog("CFG: Dev key is not set, SDK is not started.");
        strValues = null;
        if (strValues == null) {
            AFLogger.afRDLog("CFG: can't create CDN token, skipping fetch config");
            return ca.FAILURE;
        }
        if (this.afInfoLog.AFInAppEventType()) {
            AFLogger.afDebugLog("CFG: active config is valid, skipping fetch");
            return ca.USE_CACHED;
        }
        AFLogger.afInfoLog("CFG: Cached config is expired, updating...");
        blVarAFInAppEventParameterName = this.AFLogger.AFInAppEventType(this.afInfoLog.AFInAppEventParameterName(), strValues, 1500).AFInAppEventParameterName();
        if (blVarAFInAppEventParameterName.isSuccessful()) {
            valueOf(strValues, jCurrentTimeMillis, blVarAFInAppEventParameterName, blVarAFInAppEventParameterName.getBody(), null, null);
            StringBuilder sb6 = new StringBuilder("CFG: failed to fetch remote config from CDN with status code: ");
            sb6.append(blVarAFInAppEventParameterName.getStatusCode());
            AFLogger.afWarnLog(sb6.toString());
            return ca.FAILURE;
        }
        body = blVarAFInAppEventParameterName.getBody();
        strValues2 = blVarAFInAppEventParameterName.values("x-amz-meta-af-auth-v1");
        str = this.AFInAppEventType.AFKeystoreWrapper;
        if (str != null) {
            amVarAFInAppEventType = this.AFInAppEventParameterName.AFInAppEventType(body, strValues2, strValues, str);
            if (amVarAFInAppEventType.AFInAppEventType()) {
                valueOf(strValues, jCurrentTimeMillis, blVarAFInAppEventParameterName, blVarAFInAppEventParameterName.getBody(), amVarAFInAppEventType.AFKeystoreWrapper, null);
                AFLogger.afWarnLog("CFG: fetched config is not valid (MITM?) refuse to use it.");
                return ca.FAILURE;
            }
            long jValueOf2 = this.afInfoLog.valueOf();
            StringBuilder sb7 = new StringBuilder("CFG: using max-age fallback: ");
            sb7.append(jValueOf2);
            sb7.append(" seconds");
            AFLogger.afRDLog(sb7.toString());
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            cb cbVar2 = this.afDebugLog;
            cbVar2.valueOf.AFInAppEventType("af_remote_config", Base64.encodeToString(body.AFInAppEventParameterName.getBytes(cb.AFInAppEventParameterName), 2));
            cbVar2.valueOf.AFKeystoreWrapper("af_rc_timestamp", jCurrentTimeMillis3);
            cbVar2.valueOf.AFKeystoreWrapper("af_rc_max_age", jValueOf2);
            cbVar2.AFInAppEventType = body;
            cbVar2.values = jCurrentTimeMillis3;
            cbVar2.AFKeystoreWrapper = jValueOf2;
            StringBuilder sb8 = new StringBuilder("CFG: Config successfully updated, timeToLive: ");
            sb8.append(jValueOf2);
            sb8.append(" seconds");
            AFLogger.afDebugLog(sb8.toString());
            valueOf(strValues, jCurrentTimeMillis, blVarAFInAppEventParameterName, blVarAFInAppEventParameterName.getBody(), amVarAFInAppEventType.AFKeystoreWrapper, null);
            return ca.SUCCESS;
        }
        AFLogger.afWarnLog("CFG: Dev key is not set, SDK is not started.");
        return ca.FAILURE;
    }

    private void valueOf(String str, long j, bl<?> blVar, ae aeVar, da daVar, Throwable th) {
        long j2;
        int statusCode;
        Throwable cause;
        long j3;
        if (blVar != null) {
            j2 = blVar.AFKeystoreWrapper.AFInAppEventParameterName;
            statusCode = blVar.getStatusCode();
        } else {
            j2 = 0;
            statusCode = 0;
        }
        if (th instanceof HttpException) {
            cause = th.getCause();
            j3 = ((HttpException) th).getMetrics().AFInAppEventParameterName;
        } else {
            cause = th;
            j3 = j2;
        }
        this.valueOf = new ak(aeVar != null ? aeVar.valueOf : null, str, j3, System.currentTimeMillis() - j, statusCode, daVar, cause);
    }

    @Override // com.appsflyer.internal.bq
    public final bj AFInAppEventParameterName() throws Exception {
        try {
            ca caVarAfRDLog = afRDLog();
            this.values = caVarAfRDLog;
            return caVarAfRDLog == ca.FAILURE ? bj.FAILURE : bj.SUCCESS;
        } catch (InterruptedIOException | InterruptedException unused) {
            this.values = ca.FAILURE;
            return bj.TIMEOUT;
        }
    }
}
