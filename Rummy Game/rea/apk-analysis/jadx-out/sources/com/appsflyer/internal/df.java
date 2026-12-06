package com.appsflyer.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.database.Cursor;
import android.net.Uri;
import com.appsflyer.AFLogger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class df extends de {
    private final az AFInAppEventType;

    public df(Runnable runnable, az azVar) {
        super("store", "huawei", runnable);
        this.AFInAppEventType = azVar;
    }

    @Override // com.appsflyer.internal.dc
    public final void AFInAppEventType(Context context) {
        values(context, new as<Map<String, Object>>(context, this.AFInAppEventType, "com.huawei.appmarket.commondata", "FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212", "3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F") { // from class: com.appsflyer.internal.df.5
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:22:0x010e A[PHI: r2
  0x010e: PHI (r2v6 android.database.Cursor) = (r2v5 android.database.Cursor), (r2v7 android.database.Cursor) binds: [B:21:0x010c, B:15:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.appsflyer.internal.as
            /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> valueOf() {
                String str = ((PackageItemInfo) this.AFInAppEventType.getPackageManager().resolveContentProvider(this.values, 128)).packageName;
                df.this.AFInAppEventParameterName.put("api_ver", Long.valueOf(ad.AFInAppEventType(this.AFInAppEventType, str)));
                df.this.AFInAppEventParameterName.put("api_ver_name", ad.AFKeystoreWrapper(this.AFInAppEventType, str));
                Cursor cursorQuery = null;
                try {
                    try {
                        ContentResolver contentResolver = this.AFInAppEventType.getContentResolver();
                        StringBuilder sb = new StringBuilder("content://");
                        sb.append(this.values);
                        sb.append("/item/5");
                        cursorQuery = contentResolver.query(Uri.parse(sb.toString()), null, null, new String[]{this.AFInAppEventType.getPackageName()}, null);
                        if (cursorQuery == null) {
                            df.this.AFInAppEventParameterName.put("response", "SERVICE_UNAVAILABLE");
                        } else if (cursorQuery.moveToFirst()) {
                            df.this.AFInAppEventParameterName.put("response", "OK");
                            df.this.AFInAppEventParameterName.put("referrer", cursorQuery.getString(0));
                            df.this.AFInAppEventParameterName.put("click_ts", Long.valueOf(cursorQuery.getLong(1)));
                            df.this.AFInAppEventParameterName.put("install_end_ts", Long.valueOf(cursorQuery.getLong(2)));
                            if (cursorQuery.getColumnCount() > 3) {
                                df.this.AFInAppEventParameterName.put("install_begin_ts", Long.valueOf(cursorQuery.getLong(3)));
                                HashMap map = new HashMap();
                                String string = cursorQuery.getString(4);
                                if (string != null) {
                                    map.put("track_id", string);
                                }
                                map.put("referrer_ex", cursorQuery.getString(5));
                                df.this.AFInAppEventParameterName.put("huawei_custom", map);
                            }
                        } else {
                            df.this.AFInAppEventParameterName.put("response", "FEATURE_NOT_SUPPORTED");
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e2) {
                        df.this.AFInAppEventParameterName.put("response", "FEATURE_NOT_SUPPORTED");
                        AFLogger.afErrorLog(e2.getMessage(), e2);
                        if (0 != 0) {
                            cursorQuery.close();
                        }
                    }
                    df.this.values();
                    return df.this.AFInAppEventParameterName;
                } catch (Throwable th) {
                    if (0 != 0) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
        });
    }
}
