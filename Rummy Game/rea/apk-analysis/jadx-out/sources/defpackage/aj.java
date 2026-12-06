package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class aj extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f826e = "aj";
    public static final String[] f = {"Id", "ExpirationTime", "AppId", "Data"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f827b;
    protected String c;
    protected Date d;

    public enum a {
        ID(0),
        EXPIRATION_TIME(1),
        APP_ID(2),
        DATA(3);


        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final int f7a;

        a(int i) {
            this.f7a = i;
        }
    }

    public aj() {
    }

    public aj(String str, String str2) {
        this(str, str2, new Date(Calendar.getInstance().getTime().getTime() + 3600000));
    }

    aj(String str, String str2, Date date) {
        this.f827b = str;
        this.c = str2;
        this.d = date;
    }

    private boolean q(aj ajVar) {
        try {
            JSONObject jSONObject = new JSONObject(this.c);
            JSONObject jSONObject2 = new JSONObject(ajVar.t());
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.getString(next).equals(jSONObject2.getString(next))) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return TextUtils.equals(this.c, ajVar.t());
        }
    }

    private Bundle s() throws AuthError {
        Bundle bundle = new Bundle();
        if (this.c != null) {
            try {
                JSONObject jSONObject = new JSONObject(this.c);
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        bundle.putString(next, jSONObject.getString(next));
                    }
                } catch (JSONException e2) {
                    q1.h(f826e, "Unable to parse profile data in database " + e2.getMessage());
                }
            } catch (JSONException e3) {
                q1.e(f826e, "JSONException while parsing profile information in database", e3);
                throw new AuthError("JSONException while parsing profile information in database", e3, AuthError.ERROR_TYPE.ERROR_JSON);
            }
        }
        return bundle;
    }

    @Override // defpackage.o
    public ContentValues d() {
        String str;
        String str2;
        ContentValues contentValues = new ContentValues();
        contentValues.put(f[a.APP_ID.f7a], this.f827b);
        if (this.d != null) {
            str = f[a.EXPIRATION_TIME.f7a];
            str2 = v.a().format(this.d);
        } else {
            str = f[a.EXPIRATION_TIME.f7a];
            str2 = null;
        }
        contentValues.put(str, str2);
        contentValues.put(f[a.DATA.f7a], this.c);
        return contentValues;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof aj)) {
            try {
                aj ajVar = (aj) obj;
                return TextUtils.equals(this.f827b, ajVar.l()) && g(this.d, ajVar.m()) && q(ajVar);
            } catch (NullPointerException e2) {
                q1.h(f826e, "" + e2.toString());
            }
        }
        return false;
    }

    public Bundle j() throws AuthError {
        return s();
    }

    @Override // defpackage.o
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public w c(Context context) {
        return w.t(context);
    }

    public String l() {
        return this.f827b;
    }

    public Date m() {
        return this.d;
    }

    public void n(String str) {
        this.f827b = str;
    }

    public void o(Date date) {
        this.d = v.c(date);
    }

    public boolean p() {
        Date date = this.d;
        if (date != null) {
            return date.before(Calendar.getInstance().getTime());
        }
        return true;
    }

    public long r() {
        return a();
    }

    public String t() {
        return this.c;
    }

    public String toString() {
        return w();
    }

    public void u(long j) {
        e(j);
    }

    public void v(String str) {
        this.c = str;
    }

    public String w() {
        return "{ rowid=" + r() + ", appId=" + this.f827b + ", expirationTime=" + v.a().format(this.d) + ", data=" + this.c + " }";
    }
}
