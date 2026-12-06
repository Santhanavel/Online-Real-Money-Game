package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends q<ah> {
    private static final String d = "s";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f6997e = ah.j;
    private static s f;

    private s(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public static synchronized s t(Context context) {
        if (f == null) {
            f = new s(k1.a(context));
        }
        return f;
    }

    @Override // defpackage.q
    public String i() {
        return d;
    }

    @Override // defpackage.q
    public String[] p() {
        return f6997e;
    }

    @Override // defpackage.q
    public String q() {
        return "AuthorizationToken";
    }

    public ah r(long j) {
        return e(j);
    }

    @Override // defpackage.q
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ah f(Cursor cursor) {
        if (cursor != null && cursor.getCount() != 0) {
            try {
                ah ahVarA = p.a(ah.a.values()[cursor.getInt(b(cursor, ah.b.TYPE.f5a))]);
                ahVarA.s(cursor.getLong(b(cursor, ah.b.ID.f5a)));
                ahVarA.m(cursor.getString(b(cursor, ah.b.APP_FAMILY_ID.f5a)));
                ahVarA.t(cursor.getString(b(cursor, ah.b.TOKEN.f5a)));
                ahVarA.n(v.b(cursor.getString(b(cursor, ah.b.CREATION_TIME.f5a))));
                ahVarA.u(v.b(cursor.getString(b(cursor, ah.b.EXPIRATION_TIME.f5a))));
                ahVarA.o(cursor.getBlob(b(cursor, ah.b.MISC_DATA.f5a)));
                ahVarA.w(cursor.getString(b(cursor, ah.b.DIRECTED_ID.f5a)));
                return ahVarA;
            } catch (Exception e2) {
                q1.e(d, "" + e2.getMessage(), e2);
            }
        }
        return null;
    }
}
