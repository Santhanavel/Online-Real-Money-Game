package com.fingerprintjs.android.fingerprint.i;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import kotlin.u.d.l;
import kotlin.u.d.m;

/* JADX INFO: compiled from: GsfIdProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private final ContentResolver a;

    /* JADX INFO: compiled from: GsfIdProvider.kt */
    static final class a extends m implements kotlin.u.c.a<String> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            return b.this.c();
        }
    }

    public b(ContentResolver contentResolver) {
        l.e(contentResolver, "contentResolver");
        this.a = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String c() {
        String str = null;
        try {
            Cursor cursorQuery = this.a.query(Uri.parse("content://com.google.android.gsf.gservices"), null, null, new String[]{"android_id"}, null);
            if (cursorQuery == null) {
                return null;
            }
            if (!cursorQuery.moveToFirst() || cursorQuery.getColumnCount() < 2) {
                cursorQuery.close();
            } else {
                try {
                    String string = cursorQuery.getString(1);
                    l.d(string, "cursor.getString(1)");
                    String hexString = Long.toHexString(Long.parseLong(string));
                    cursorQuery.close();
                    str = hexString;
                } catch (NumberFormatException unused) {
                    cursorQuery.close();
                }
            }
        } catch (Exception unused2) {
        }
        return str;
    }

    public final String b() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new a(), "");
    }
}
