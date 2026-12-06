package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class GoogleSignInOptions extends com.google.android.gms.common.internal.safeparcel.a implements com.google.android.gms.common.api.a.d, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;
    public static final GoogleSignInOptions k;
    public static final GoogleSignInOptions l;
    public static final Scope m = new Scope("profile");
    public static final Scope n;
    public static final Scope o;
    public static final Scope p;
    private static Comparator<Scope> q;
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<Scope> f3424b;
    private Account c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3425e;
    private final boolean f;
    private String g;
    private String h;
    private ArrayList<com.google.android.gms.auth.api.signin.internal.a> i;
    private String j;

    static {
        new Scope("email");
        n = new Scope("openid");
        o = new Scope("https://www.googleapis.com/auth/games_lite");
        p = new Scope("https://www.googleapis.com/auth/games");
        a aVar = new a();
        aVar.b();
        aVar.c();
        k = aVar.a();
        a aVar2 = new a();
        aVar2.d(o, new Scope[0]);
        l = aVar2.a();
        CREATOR = new g();
        q = new e();
    }

    GoogleSignInOptions(int i, ArrayList<Scope> arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, ArrayList<com.google.android.gms.auth.api.signin.internal.a> arrayList2, String str3) {
        this(i, arrayList, account, z, z2, z3, str, str2, T0(arrayList2), str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<Integer, com.google.android.gms.auth.api.signin.internal.a> T0(List<com.google.android.gms.auth.api.signin.internal.a> list) {
        HashMap map = new HashMap();
        if (list == null) {
            return map;
        }
        for (com.google.android.gms.auth.api.signin.internal.a aVar : list) {
            map.put(Integer.valueOf(aVar.G()), aVar);
        }
        return map;
    }

    public static GoogleSignInOptions y0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, (ArrayList<Scope>) new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    public ArrayList<com.google.android.gms.auth.api.signin.internal.a> G() {
        return this.i;
    }

    public String H() {
        return this.j;
    }

    public ArrayList<Scope> L() {
        return new ArrayList<>(this.f3424b);
    }

    public final String M0() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f3424b, q);
            Iterator<Scope> it = this.f3424b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().G());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.c;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.d);
            jSONObject.put("forceCodeForRefreshToken", this.f);
            jSONObject.put("serverAuthRequested", this.f3425e);
            if (!TextUtils.isEmpty(this.g)) {
                jSONObject.put("serverClientId", this.g);
            }
            if (!TextUtils.isEmpty(this.h)) {
                jSONObject.put("hostedDomain", this.h);
            }
            return jSONObject.toString();
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public String T() {
        return this.g;
    }

    public boolean a0() {
        return this.f;
    }

    public Account b() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.i.size() <= 0 && googleSignInOptions.i.size() <= 0 && this.f3424b.size() == googleSignInOptions.L().size() && this.f3424b.containsAll(googleSignInOptions.L())) {
                Account account = this.c;
                if (account == null) {
                    if (googleSignInOptions.b() == null) {
                        if (TextUtils.isEmpty(this.g)) {
                            if (TextUtils.isEmpty(googleSignInOptions.T())) {
                                if (this.f != googleSignInOptions.a0() && this.d == googleSignInOptions.i0() && this.f3425e == googleSignInOptions.j0() && TextUtils.equals(this.j, googleSignInOptions.H())) {
                                    return true;
                                }
                            }
                        } else if (!this.g.equals(googleSignInOptions.T())) {
                            if (this.f != googleSignInOptions.a0()) {
                            }
                        }
                    }
                } else if (account.equals(googleSignInOptions.b())) {
                    if (TextUtils.isEmpty(this.g)) {
                        if (TextUtils.isEmpty(googleSignInOptions.T())) {
                            if (this.f != googleSignInOptions.a0()) {
                            }
                        }
                    } else if (!this.g.equals(googleSignInOptions.T())) {
                        if (this.f != googleSignInOptions.a0()) {
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Scope> arrayList2 = this.f3424b;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(arrayList2.get(i).G());
        }
        Collections.sort(arrayList);
        com.google.android.gms.auth.api.signin.internal.b bVar = new com.google.android.gms.auth.api.signin.internal.b();
        bVar.a(arrayList);
        bVar.a(this.c);
        bVar.a(this.g);
        bVar.c(this.f);
        bVar.c(this.d);
        bVar.c(this.f3425e);
        bVar.a(this.j);
        return bVar.b();
    }

    public boolean i0() {
        return this.d;
    }

    public boolean j0() {
        return this.f3425e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.t(parcel, 2, L(), false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 3, b(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 4, i0());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 5, j0());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 6, a0());
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 7, T(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 8, this.h, false);
        com.google.android.gms.common.internal.safeparcel.b.t(parcel, 9, G(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 10, H(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static final class a {
        private Set<Scope> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3426b;
        private boolean c;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3427e;
        private Account f;
        private String g;
        private Map<Integer, com.google.android.gms.auth.api.signin.internal.a> h;
        private String i;

        public a() {
            this.a = new HashSet();
            this.h = new HashMap();
        }

        public GoogleSignInOptions a() {
            if (this.a.contains(GoogleSignInOptions.p) && this.a.contains(GoogleSignInOptions.o)) {
                this.a.remove(GoogleSignInOptions.o);
            }
            if (this.d && (this.f == null || !this.a.isEmpty())) {
                b();
            }
            return new GoogleSignInOptions(new ArrayList(this.a), this.f, this.d, this.f3426b, this.c, this.f3427e, this.g, this.h, this.i);
        }

        public a b() {
            this.a.add(GoogleSignInOptions.n);
            return this;
        }

        public a c() {
            this.a.add(GoogleSignInOptions.m);
            return this;
        }

        public a d(Scope scope, Scope... scopeArr) {
            this.a.add(scope);
            this.a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        public a e(String str) {
            this.i = str;
            return this;
        }

        public a(GoogleSignInOptions googleSignInOptions) {
            this.a = new HashSet();
            this.h = new HashMap();
            r.k(googleSignInOptions);
            this.a = new HashSet(googleSignInOptions.f3424b);
            this.f3426b = googleSignInOptions.f3425e;
            this.c = googleSignInOptions.f;
            this.d = googleSignInOptions.d;
            this.f3427e = googleSignInOptions.g;
            this.f = googleSignInOptions.c;
            this.g = googleSignInOptions.h;
            this.h = GoogleSignInOptions.T0(googleSignInOptions.i);
            this.i = googleSignInOptions.j;
        }
    }

    private GoogleSignInOptions(int i, ArrayList<Scope> arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map<Integer, com.google.android.gms.auth.api.signin.internal.a> map, String str3) {
        this.a = i;
        this.f3424b = arrayList;
        this.c = account;
        this.d = z;
        this.f3425e = z2;
        this.f = z3;
        this.g = str;
        this.h = str2;
        this.i = new ArrayList<>(map.values());
        this.j = str3;
    }
}
