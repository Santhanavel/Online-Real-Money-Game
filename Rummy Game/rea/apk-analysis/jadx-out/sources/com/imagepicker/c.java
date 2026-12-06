package com.imagepicker;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: Metadata.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class c {
    protected String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f5015b;
    protected int c;

    c() {
    }

    protected String a(String str, String str2) {
        try {
            Date date = new SimpleDateFormat(str2, Locale.US).parse(str);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
            if (date != null) {
                return simpleDateFormat.format(date);
            }
            return null;
        } catch (Exception e2) {
            Log.e("RNIP", "Could not parse image datetime to UTC: " + e2.getMessage());
            return null;
        }
    }
}
