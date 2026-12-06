package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: loaded from: classes.dex */
public final class dd extends dc {
    final ProviderInfo AFInAppEventType;
    private final az afInfoLog;

    public dd(ProviderInfo providerInfo, Runnable runnable, az azVar) {
        super("af_referrer", providerInfo.authority, runnable);
        this.afInfoLog = azVar;
        this.AFInAppEventType = providerInfo;
    }

    @Override // com.appsflyer.internal.dc
    public final void AFInAppEventType(final Context context) {
        this.afInfoLog.AFInAppEventType().execute(new Runnable() { // from class: com.appsflyer.internal.dd.4
            @Override // java.lang.Runnable
            public final void run() {
                dd ddVar = dd.this;
                ddVar.afErrorLog = System.currentTimeMillis();
                ddVar.AFKeystoreWrapper = dc.d.STARTED;
                ddVar.addObserver(new dc.AnonymousClass1());
                StringBuilder sb = new StringBuilder("content://");
                sb.append(dd.this.AFInAppEventType.authority);
                sb.append("/transaction_id");
                Uri uri = Uri.parse(sb.toString());
                ContentResolver contentResolver = context.getContentResolver();
                StringBuilder sb2 = new StringBuilder("app_id=");
                sb2.append(context.getPackageName());
                Cursor cursorQuery = contentResolver.query(uri, null, sb2.toString(), null, null);
                if (cursorQuery != null) {
                    int columnIndex = cursorQuery.getColumnIndex(PaymentConstants.TRANSACTION_ID);
                    if (columnIndex == -1) {
                        AFLogger.afWarnLog("[Preinstall]: Wrong column name");
                        dd.this.AFInAppEventParameterName.put("response", "FEATURE_NOT_SUPPORTED");
                    } else {
                        dd.this.AFInAppEventParameterName.put("response", "OK");
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(columnIndex);
                            cursorQuery.close();
                            if (string != null && !string.isEmpty()) {
                                dd.this.AFInAppEventParameterName.put("referrer", string);
                            }
                        }
                    }
                } else {
                    AFLogger.afWarnLog("[Preinstall]: ContentProvider query failed, got null Cursor");
                    dd.this.AFInAppEventParameterName.put("response", "SERVICE_UNAVAILABLE");
                }
                dd ddVar2 = dd.this;
                ddVar2.AFInAppEventParameterName.put("api_ver", Long.valueOf(ad.AFInAppEventType(context, ((PackageItemInfo) ddVar2.AFInAppEventType).packageName)));
                dd ddVar3 = dd.this;
                ddVar3.AFInAppEventParameterName.put("api_ver_name", ad.AFKeystoreWrapper(context, ((PackageItemInfo) ddVar3.AFInAppEventType).packageName));
                dd.this.values();
            }
        });
    }
}
