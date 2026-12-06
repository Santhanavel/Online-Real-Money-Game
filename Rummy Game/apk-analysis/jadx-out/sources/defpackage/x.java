package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends q<ak> {
    private static final String d = "x";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f7060e = ak.h;
    private static x f;

    private x(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public static synchronized x t(Context context) {
        if (f == null) {
            f = new x(k1.a(context));
        }
        return f;
    }

    @Override // defpackage.q
    public String i() {
        return d;
    }

    @Override // defpackage.q
    public String[] p() {
        return f7060e;
    }

    @Override // defpackage.q
    public String q() {
        return "RequestedScope";
    }

    @Override // defpackage.q
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ak f(Cursor cursor) {
        if (cursor != null && cursor.getCount() != 0) {
            try {
                ak akVar = new ak();
                akVar.e(cursor.getLong(b(cursor, ak.a.ROW_ID.f9a)));
                akVar.m(cursor.getString(b(cursor, ak.a.SCOPE.f9a)));
                akVar.q(cursor.getString(b(cursor, ak.a.APP_FAMILY_ID.f9a)));
                akVar.u(cursor.getString(b(cursor, ak.a.DIRECTED_ID.f9a)));
                akVar.p(cursor.getLong(b(cursor, ak.a.AUTHORIZATION_ACCESS_TOKEN_ID.f9a)));
                akVar.t(cursor.getLong(b(cursor, ak.a.AUTHORIZATION_REFRESH_TOKEN_ID.f9a)));
                return akVar;
            } catch (Exception e2) {
                q1.e(d, "" + e2.getMessage(), e2);
            }
        }
        return null;
    }

    public ak s(String str, String str2, String str3) {
        return h(new String[]{f7060e[ak.a.SCOPE.f9a], f7060e[ak.a.APP_FAMILY_ID.f9a], f7060e[ak.a.DIRECTED_ID.f9a]}, new String[]{str, str2, str3});
    }

    public List<ak> u(String str) {
        return l(f7060e[ak.a.APP_FAMILY_ID.f9a], str);
    }
}
