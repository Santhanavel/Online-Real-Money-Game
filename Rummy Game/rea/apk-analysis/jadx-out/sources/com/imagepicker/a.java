package com.imagepicker;

import android.content.Context;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: compiled from: ImageMetadata.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends c {
    public a(Uri uri, Context context) {
        try {
            String strJ = new u.d.a.a(context.getContentResolver().openInputStream(uri)).j("DateTime");
            if (strJ != null) {
                this.a = a(strJ, "yyyy:MM:dd HH:mm:ss");
            }
        } catch (Exception e2) {
            Log.e("RNIP", "Could not load image metadata: " + e2.getMessage());
        }
    }

    public String b() {
        return this.a;
    }
}
