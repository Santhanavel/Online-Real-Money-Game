package com.google.android.gms.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class InstanceIDListenerService extends zze {
    static void e(Context context, h hVar) {
        hVar.d();
        Intent intent = new Intent("com.google.android.gms.iid.InstanceID");
        intent.putExtra("CMD", "RST");
        intent.setClassName(context, "com.google.android.gms.gcm.GcmReceiver");
        context.sendBroadcast(intent);
    }

    @Override // com.google.android.gms.iid.zze
    public void a(Intent intent) {
        if ("com.google.android.gms.iid.InstanceID".equals(intent.getAction())) {
            Bundle bundle = null;
            String stringExtra = intent.getStringExtra("subtype");
            if (stringExtra != null) {
                bundle = new Bundle();
                bundle.putString("subtype", stringExtra);
            }
            a aVarA = a.a(this, bundle);
            String stringExtra2 = intent.getStringExtra("CMD");
            if (Log.isLoggable("InstanceID", 3)) {
                StringBuilder sb = new StringBuilder(String.valueOf(stringExtra).length() + 34 + String.valueOf(stringExtra2).length());
                sb.append("Service command. subtype:");
                sb.append(stringExtra);
                sb.append(" command:");
                sb.append(stringExtra2);
                Log.d("InstanceID", sb.toString());
            }
            if ("RST".equals(stringExtra2)) {
                aVarA.c();
                d();
                return;
            }
            if ("RST_FULL".equals(stringExtra2)) {
                if (a.d().a()) {
                    return;
                }
                a.d().d();
                d();
                return;
            }
            if ("SYNC".equals(stringExtra2)) {
                h hVarD = a.d();
                String strValueOf = String.valueOf(stringExtra);
                hVarD.b("|T|".length() != 0 ? strValueOf.concat("|T|") : new String(strValueOf));
                String strValueOf2 = String.valueOf(stringExtra);
                hVarD.b("|T-timestamp|".length() != 0 ? strValueOf2.concat("|T-timestamp|") : new String(strValueOf2));
                d();
            }
        }
    }

    public void d() {
    }
}
