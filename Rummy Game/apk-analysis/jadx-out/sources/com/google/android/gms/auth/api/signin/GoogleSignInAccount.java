package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class GoogleSignInAccount extends com.google.android.gms.common.internal.safeparcel.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new d();
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3422b;
    private String c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3423e;
    private Uri f;
    private String g;
    private long h;
    private String i;
    List<Scope> j;
    private String k;
    private String l;
    private Set<Scope> m = new HashSet();

    static {
        i.d();
    }

    GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, List<Scope> list, String str7, String str8) {
        this.a = i;
        this.f3422b = str;
        this.c = str2;
        this.d = str3;
        this.f3423e = str4;
        this.f = uri;
        this.g = str5;
        this.h = j;
        this.i = str6;
        this.j = list;
        this.k = str7;
        this.l = str8;
    }

    public static GoogleSignInAccount J0(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l, String str7, Set<Scope> set) {
        long jLongValue = l.longValue();
        r.g(str7);
        r.k(set);
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, jLongValue, str7, new ArrayList(set), str5, str6);
    }

    public static GoogleSignInAccount K0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        GoogleSignInAccount googleSignInAccountJ0 = J0(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountJ0.g = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountJ0;
    }

    public String G() {
        return this.f3423e;
    }

    public String H() {
        return this.d;
    }

    public String L() {
        return this.l;
    }

    public final String L0() {
        return this.i;
    }

    public final String M0() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (a0() != null) {
                jSONObject.put("id", a0());
            }
            if (i0() != null) {
                jSONObject.put("tokenId", i0());
            }
            if (H() != null) {
                jSONObject.put("email", H());
            }
            if (G() != null) {
                jSONObject.put("displayName", G());
            }
            if (T() != null) {
                jSONObject.put("givenName", T());
            }
            if (L() != null) {
                jSONObject.put("familyName", L());
            }
            Uri uriJ0 = j0();
            if (uriJ0 != null) {
                jSONObject.put("photoUrl", uriJ0.toString());
            }
            if (y0() != null) {
                jSONObject.put("serverAuthCode", y0());
            }
            jSONObject.put("expirationTime", this.h);
            jSONObject.put("obfuscatedIdentifier", this.i);
            JSONArray jSONArray = new JSONArray();
            List<Scope> list = this.j;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: com.google.android.gms.auth.api.signin.c
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).G().compareTo(((Scope) obj2).G());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.G());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public String T() {
        return this.k;
    }

    public String a0() {
        return this.f3422b;
    }

    public Account b() {
        String str = this.d;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.i.equals(this.i) && googleSignInAccount.m0().equals(m0());
    }

    public int hashCode() {
        return ((this.i.hashCode() + 527) * 31) + m0().hashCode();
    }

    public String i0() {
        return this.c;
    }

    public Uri j0() {
        return this.f;
    }

    public Set<Scope> m0() {
        HashSet hashSet = new HashSet(this.j);
        hashSet.addAll(this.m);
        return hashSet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, a0(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 3, i0(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 4, H(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 5, G(), false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 6, j0(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 7, y0(), false);
        com.google.android.gms.common.internal.safeparcel.b.m(parcel, 8, this.h);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 9, this.i, false);
        com.google.android.gms.common.internal.safeparcel.b.t(parcel, 10, this.j, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 11, T(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 12, L(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    public String y0() {
        return this.g;
    }
}
