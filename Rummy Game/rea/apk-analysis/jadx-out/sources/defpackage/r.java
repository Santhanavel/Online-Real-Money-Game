package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends q<ag> {
    private static final String d = "r";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f6994e = ag.l;
    private static r f;

    private r(SQLiteDatabase sQLiteDatabase) {
        super(sQLiteDatabase);
    }

    public static synchronized r s(Context context) {
        if (f == null) {
            f = new r(k1.a(context));
        }
        return f;
    }

    @Override // defpackage.q
    public String i() {
        return d;
    }

    @Override // defpackage.q
    public String[] p() {
        return f6994e;
    }

    @Override // defpackage.q
    public String q() {
        return "AppInfo";
    }

    @Override // defpackage.q
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ag f(Cursor cursor) {
        if (cursor != null && cursor.getCount() != 0) {
            try {
                ag agVar = new ag();
                agVar.e(cursor.getLong(b(cursor, ag.a.ROW_ID.f1a)));
                agVar.n(cursor.getString(b(cursor, ag.a.APP_FAMILY_ID.f1a)));
                agVar.s(cursor.getString(b(cursor, ag.a.APP_VARIANT_ID.f1a)));
                agVar.w(cursor.getString(b(cursor, ag.a.PACKAGE_NAME.f1a)));
                agVar.o(k1.g(cursor.getString(b(cursor, ag.a.ALLOWED_SCOPES.f1a)), Constants.ACCEPT_TIME_SEPARATOR_SP));
                agVar.t(k1.g(cursor.getString(b(cursor, ag.a.GRANTED_PERMISSIONS.f1a)), Constants.ACCEPT_TIME_SEPARATOR_SP));
                agVar.z(cursor.getString(b(cursor, ag.a.CLIENT_ID.f1a)));
                agVar.B(cursor.getString(b(cursor, ag.a.AUTHZ_HOST.f1a)));
                agVar.D(cursor.getString(b(cursor, ag.a.EXCHANGE_HOST.f1a)));
                agVar.E(cursor.getString(b(cursor, ag.a.PAYLOAD.f1a)));
                return agVar;
            } catch (Exception e2) {
                q1.e(d, "" + e2.getMessage(), e2);
            }
        }
        return null;
    }
}
