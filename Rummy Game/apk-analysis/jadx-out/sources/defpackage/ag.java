package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ag extends o {
    private static final String k = "ag";
    public static final String[] l = {"rowid", "AppFamilyId", "PackageName", "AllowedScopes", "GrantedPermissions", "ClientId", "AppVariantId", "AuthzHost", "ExchangeHost", "Payload"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f817b;
    private String c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f818e;
    private String f;
    private String g;
    private String[] h;
    private String[] i;
    private JSONObject j;

    public enum a {
        ROW_ID(0),
        APP_FAMILY_ID(1),
        PACKAGE_NAME(2),
        ALLOWED_SCOPES(3),
        GRANTED_PERMISSIONS(4),
        CLIENT_ID(5),
        APP_VARIANT_ID(6),
        AUTHZ_HOST(7),
        EXCHANGE_HOST(8),
        PAYLOAD(9);


        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final int f1a;

        a(int i) {
            this.f1a = i;
        }
    }

    public ag() {
    }

    private ag(long j, String str, String str2, String str3, String[] strArr, String[] strArr2, String str4, String str5, String str6, JSONObject jSONObject) {
        this(str, str2, str3, strArr, strArr2, str4, str5, str6, jSONObject);
        e(j);
    }

    public ag(String str, String str2, String str3, String[] strArr, String[] strArr2, String str4, String str5, String str6, JSONObject jSONObject) {
        this.f817b = str;
        this.c = str2;
        this.d = str3;
        this.h = strArr;
        this.i = strArr2;
        this.f818e = str4;
        this.j = jSONObject;
        this.f = str5;
        this.g = str6;
    }

    private JSONObject m() {
        return this.j;
    }

    private boolean p(ag agVar) {
        String str;
        String str2;
        JSONObject jSONObjectM = agVar.m();
        JSONObject jSONObject = this.j;
        if (jSONObject == null) {
            return jSONObjectM == null;
        }
        if (jSONObjectM == null) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                if (!this.j.getString(next).equals(jSONObjectM.getString(next))) {
                    q1.h(k, "APIKeys not equal: key " + next + " not equal");
                    return false;
                }
            } catch (ClassCastException e2) {
                e = e2;
                str = k;
                str2 = "APIKeys not equal: ClassCastExceptionException";
                q1.e(str, str2, e);
                return false;
            } catch (JSONException e3) {
                e = e3;
                str = k;
                str2 = "APIKeys not equal: JSONException";
                q1.e(str, str2, e);
                return false;
            }
        }
        return true;
    }

    public String A() {
        return this.f;
    }

    public void B(String str) {
        this.f = str;
    }

    public String C() {
        return this.g;
    }

    public void D(String str) {
        this.g = str;
    }

    public void E(String str) {
        try {
            this.j = new JSONObject(str);
        } catch (JSONException e2) {
            q1.e(k, "Payload String not correct JSON.  Setting payload to null", e2);
        }
    }

    @Override // defpackage.o
    public ContentValues d() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(l[a.APP_FAMILY_ID.f1a], this.f817b);
        contentValues.put(l[a.PACKAGE_NAME.f1a], this.d);
        contentValues.put(l[a.ALLOWED_SCOPES.f1a], k1.e(this.h, Constants.ACCEPT_TIME_SEPARATOR_SP));
        contentValues.put(l[a.GRANTED_PERMISSIONS.f1a], k1.e(this.i, Constants.ACCEPT_TIME_SEPARATOR_SP));
        contentValues.put(l[a.CLIENT_ID.f1a], this.f818e);
        contentValues.put(l[a.APP_VARIANT_ID.f1a], this.c);
        contentValues.put(l[a.AUTHZ_HOST.f1a], this.f);
        contentValues.put(l[a.EXCHANGE_HOST.f1a], this.g);
        String str = l[a.PAYLOAD.f1a];
        JSONObject jSONObject = this.j;
        contentValues.put(str, jSONObject != null ? jSONObject.toString() : null);
        return contentValues;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ag)) {
            return false;
        }
        ag agVar = (ag) obj;
        return TextUtils.equals(this.f817b, agVar.l()) && TextUtils.equals(this.c, agVar.r()) && TextUtils.equals(this.d, agVar.v()) && Arrays.equals(this.h, agVar.q()) && Arrays.equals(this.i, agVar.u()) && TextUtils.equals(this.f818e, agVar.y()) && TextUtils.equals(this.f, agVar.A()) && TextUtils.equals(this.g, agVar.C()) && p(agVar);
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public ag clone() {
        return new ag(a(), this.f817b, this.c, this.d, this.h, this.i, this.f818e, this.f, this.g, this.j);
    }

    @Override // defpackage.o
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public r c(Context context) {
        return r.s(context);
    }

    public String l() {
        return this.f817b;
    }

    public void n(String str) {
        this.f817b = str;
    }

    public void o(String[] strArr) {
        this.h = strArr;
    }

    public String[] q() {
        return this.h;
    }

    public String r() {
        return this.c;
    }

    public void s(String str) {
        this.c = str;
    }

    public void t(String[] strArr) {
        this.i = strArr;
    }

    public String toString() {
        try {
            return this.j.toString(4);
        } catch (Exception unused) {
            return "{ rowid=" + a() + ", appFamilyId=" + this.f817b + ", appVariantId=" + this.c + ", packageName=" + this.d + ", allowedScopes=" + Arrays.toString(this.h) + ", grantedPermissions=" + Arrays.toString(this.i) + ", clientId=" + this.f818e + ", AuthzHost=" + this.f + ", ExchangeHost=" + this.g + " }";
        }
    }

    public String[] u() {
        return this.i;
    }

    public String v() {
        return this.d;
    }

    public void w(String str) {
        this.d = str;
    }

    public String y() {
        return this.f818e;
    }

    public void z(String str) {
        this.f818e = str;
    }
}
