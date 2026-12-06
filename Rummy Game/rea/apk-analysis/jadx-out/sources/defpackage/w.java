package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public class w extends q<aj> {
    private static final String d = "w";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f7058e = aj.f;
    private static w f;

    public w(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public static synchronized w t(Context context) {
        if (f == null) {
            f = new w(k1.a(context));
        }
        return f;
    }

    @Override // defpackage.q
    public String i() {
        return d;
    }

    @Override // defpackage.q
    public String[] p() {
        return f7058e;
    }

    @Override // defpackage.q
    public String q() {
        return "Profile";
    }

    @Override // defpackage.q
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public aj f(Cursor cursor) {
        if (cursor != null && cursor.getCount() != 0) {
            try {
                aj ajVar = new aj();
                ajVar.u(cursor.getLong(b(cursor, aj.a.ID.f7a)));
                ajVar.n(cursor.getString(b(cursor, aj.a.APP_ID.f7a)));
                ajVar.o(v.b(cursor.getString(b(cursor, aj.a.EXPIRATION_TIME.f7a))));
                ajVar.v(cursor.getString(b(cursor, aj.a.DATA.f7a)));
                return ajVar;
            } catch (Exception e2) {
                q1.e(d, "" + e2.getMessage(), e2);
            }
        }
        return null;
    }

    public aj s(String str) {
        return g("AppId", str);
    }
}
