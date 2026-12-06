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
public final class dk extends de {
    private final az AFInAppEventType;

    public dk(Runnable runnable, az azVar) {
        super("store", "samsung", runnable);
        this.AFInAppEventType = azVar;
    }

    @Override // com.appsflyer.internal.dc
    public final void AFInAppEventType(Context context) {
        values(context, new as<Map<String, Object>>(context, this.AFInAppEventType, "com.sec.android.app.samsungapps.referrer", "FBA3AF4E7757D9016E953FB3EE4671CA2BD9AF725F9A53D52ED4A38EAAA08901") { // from class: com.appsflyer.internal.dk.3
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:24:0x00d3 A[PHI: r2
  0x00d3: PHI (r2v1 android.database.Cursor) = (r2v0 android.database.Cursor), (r2v8 android.database.Cursor) binds: [B:23:0x00d1, B:17:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.appsflyer.internal.as
            /* JADX INFO: renamed from: AFInAppEventType, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> valueOf() {
                String string;
                Cursor cursorQuery = null;
                try {
                    try {
                        ContentResolver contentResolver = this.AFInAppEventType.getContentResolver();
                        StringBuilder sb = new StringBuilder("content://");
                        sb.append(this.values);
                        cursorQuery = contentResolver.query(Uri.parse(sb.toString()), null, null, null, null);
                        if (cursorQuery == null) {
                            dk.this.AFInAppEventParameterName.put("response", "SERVICE_UNAVAILABLE");
                        } else if (cursorQuery.moveToFirst()) {
                            dk.this.AFInAppEventParameterName.put("response", "OK");
                            valueOf("referrer", dk.this.AFInAppEventParameterName, cursorQuery);
                            AFKeystoreWrapper("click_ts", dk.this.AFInAppEventParameterName, cursorQuery);
                            AFKeystoreWrapper("install_begin_ts", dk.this.AFInAppEventParameterName, cursorQuery);
                            AFKeystoreWrapper("install_end_ts", dk.this.AFInAppEventParameterName, cursorQuery);
                            valueOf("organic_keywords", dk.this.AFInAppEventParameterName, cursorQuery);
                            valueOf("attr_type", dk.this.AFInAppEventParameterName, cursorQuery);
                            HashMap map = new HashMap();
                            int columnIndex = cursorQuery.getColumnIndex("instant");
                            if (columnIndex != -1 && (string = cursorQuery.getString(columnIndex)) != null) {
                                map.put("instant", Boolean.valueOf(Boolean.parseBoolean(string)));
                            }
                            AFKeystoreWrapper("click_server_ts", map, cursorQuery);
                            AFKeystoreWrapper("install_begin_server_ts", map, cursorQuery);
                            valueOf("install_version", map, cursorQuery);
                            if (!map.isEmpty()) {
                                dk.this.AFInAppEventParameterName.put("custom", map);
                            }
                        } else {
                            dk.this.AFInAppEventParameterName.put("response", "FEATURE_NOT_SUPPORTED");
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e2) {
                        dk.this.AFInAppEventParameterName.put("response", "FEATURE_NOT_SUPPORTED");
                        AFLogger.afErrorLog(e2.getMessage(), e2);
                        if (0 != 0) {
                            cursorQuery.close();
                        }
                    }
                    String str = ((PackageItemInfo) this.AFInAppEventType.getPackageManager().resolveContentProvider(this.values, 128)).packageName;
                    dk.this.AFInAppEventParameterName.put("api_ver", Long.valueOf(ad.AFInAppEventType(this.AFInAppEventType, str)));
                    dk.this.AFInAppEventParameterName.put("api_ver_name", ad.AFKeystoreWrapper(this.AFInAppEventType, str));
                    dk.this.values();
                    return dk.this.AFInAppEventParameterName;
                } catch (Throwable th) {
                    if (0 != 0) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }

            private static void AFKeystoreWrapper(String str, Map<String, Object> map, Cursor cursor) {
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1) {
                    return;
                }
                long j = cursor.getLong(columnIndex);
                if (j == 0) {
                    return;
                }
                map.put(str, Long.valueOf(j));
            }

            private static void valueOf(String str, Map<String, Object> map, Cursor cursor) {
                String string;
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex == -1 || (string = cursor.getString(columnIndex)) == null) {
                    return;
                }
                map.put(str, string);
            }
        });
    }
}
