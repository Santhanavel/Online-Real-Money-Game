package com.clevertap.android.sdk.inapp;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.LruCache;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.j0;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTInAppNotification.java */
/* JADX INFO: loaded from: classes.dex */
public class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new a();
    private String A;
    private String B;
    private char C;
    private boolean S;
    private long T;
    private String U;
    private String V;
    private int W;
    private int X;
    private String Y;
    private boolean Z;
    c a;
    private int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2529b;
    private int b0;
    private JSONObject c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2530e;
    private ArrayList<v> f;
    private String g;
    private JSONObject h;
    private String i;
    private boolean j;
    private String k;
    private boolean l;
    private int m;
    private int n;
    private boolean o;
    private String p;
    private String q;
    private CTInAppType r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2531t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2532u;
    private boolean v;
    private JSONObject w;
    private String x;
    private int y;
    private ArrayList<w> z;

    /* JADX INFO: compiled from: CTInAppNotification.java */
    class a implements Parcelable.Creator<u> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u createFromParcel(Parcel parcel) {
            return new u(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public u[] newArray(int i) {
            return new u[i];
        }
    }

    /* JADX INFO: compiled from: CTInAppNotification.java */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CTInAppType.values().length];
            a = iArr;
            try {
                iArr[CTInAppType.CTInAppTypeFooter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CTInAppType.CTInAppTypeHeader.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CTInAppType.CTInAppTypeCover.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[CTInAppType.CTInAppTypeHalfInterstitial.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[CTInAppType.CTInAppTypeCoverImageOnly.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[CTInAppType.CTInAppTypeHalfInterstitialImageOnly.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[CTInAppType.CTInAppTypeInterstitialImageOnly.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: CTInAppNotification.java */
    interface c {
        void b(u uVar);
    }

    /* JADX INFO: compiled from: CTInAppNotification.java */
    private static class d {
        private static final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f2533b;
        private static LruCache<String, byte[]> c;

        /* JADX INFO: compiled from: CTInAppNotification.java */
        class a extends LruCache<String, byte[]> {
            a(int i) {
                super(i);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int sizeOf(String str, byte[] bArr) {
                int iF = d.f(bArr);
                d0.n("CTInAppNotification.GifCache: have gif of size: " + iF + "KB for key: " + str);
                return iF;
            }
        }

        static {
            int iMaxMemory = ((int) Runtime.getRuntime().maxMemory()) / 1024;
            a = iMaxMemory;
            f2533b = Math.max(iMaxMemory / 32, 5120);
        }

        private d() {
        }

        static boolean b(String str, byte[] bArr) {
            if (c == null) {
                return false;
            }
            if (e(str) != null) {
                return true;
            }
            synchronized (d.class) {
                int iF = f(bArr);
                d0.n("CTInAppNotification.GifCache: gif size: " + iF + "KB. Available mem: " + d() + "KB.");
                if (iF > d()) {
                    d0.n("CTInAppNotification.GifCache: insufficient memory to add gif: " + str);
                    return false;
                }
                c.put(str, bArr);
                d0.n("CTInAppNotification.GifCache: added gif for key: " + str);
                return true;
            }
        }

        private static void c() {
            synchronized (d.class) {
                if (h()) {
                    d0.n("CTInAppNotification.GifCache: cache is empty, removing it");
                    c = null;
                }
            }
        }

        private static int d() {
            int size;
            synchronized (d.class) {
                size = c == null ? 0 : f2533b - c.size();
            }
            return size;
        }

        static byte[] e(String str) {
            byte[] bArr;
            synchronized (d.class) {
                bArr = c == null ? null : c.get(str);
            }
            return bArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int f(byte[] bArr) {
            return bArr.length / 1024;
        }

        static void g() {
            synchronized (d.class) {
                if (c == null) {
                    d0.n("CTInAppNotification.GifCache: init with max device memory: " + a + "KB and allocated cache size: " + f2533b + "KB");
                    try {
                        c = new a(f2533b);
                    } catch (Throwable th) {
                        d0.q("CTInAppNotification.GifCache: unable to initialize cache: ", th.getCause());
                    }
                }
            }
        }

        private static boolean h() {
            boolean z;
            synchronized (d.class) {
                z = c.size() <= 0;
            }
            return z;
        }

        static void i(String str) {
            synchronized (d.class) {
                if (c == null) {
                    return;
                }
                c.remove(str);
                d0.n("CTInAppNotification.GifCache: removed gif for key: " + str);
                c();
            }
        }
    }

    /* synthetic */ u(Parcel parcel, a aVar) {
        this(parcel);
    }

    private boolean N(Bundle bundle, String str, Class<?> cls) {
        return bundle.containsKey(str) && bundle.get(str).getClass().equals(cls);
    }

    private void S(JSONObject jSONObject) {
        if (!V(d(jSONObject))) {
            this.k = "Invalid JSON";
            return;
        }
        try {
            this.q = jSONObject.has("ti") ? jSONObject.getString("ti") : "";
            this.g = jSONObject.has("wzrk_id") ? jSONObject.getString("wzrk_id") : "";
            boolean z = true;
            this.l = jSONObject.has("efc") && jSONObject.getInt("efc") == 1;
            this.X = jSONObject.has("tlc") ? jSONObject.getInt("tlc") : -1;
            this.W = jSONObject.has("tdc") ? jSONObject.getInt("tdc") : -1;
            if (!jSONObject.has("isJsEnabled") || !jSONObject.getBoolean("isJsEnabled")) {
                z = false;
            }
            this.v = z;
            this.T = jSONObject.has("wzrk_ttl") ? jSONObject.getLong("wzrk_ttl") : (System.currentTimeMillis() + 172800000) / 1000;
            JSONObject jSONObject2 = jSONObject.has("d") ? jSONObject.getJSONObject("d") : null;
            if (jSONObject2 != null) {
                this.p = jSONObject2.getString("html");
                this.i = jSONObject2.has(PaymentConstants.URL) ? jSONObject2.getString(PaymentConstants.URL) : "";
                JSONObject jSONObject3 = jSONObject2.has("kv") ? jSONObject2.getJSONObject("kv") : null;
                this.h = jSONObject3;
                if (jSONObject3 == null) {
                    this.h = new JSONObject();
                }
                JSONObject jSONObject4 = jSONObject.getJSONObject("w");
                if (jSONObject4 != null) {
                    this.j = jSONObject4.getBoolean("dk");
                    this.S = jSONObject4.getBoolean("sc");
                    this.C = jSONObject4.getString("pos").charAt(0);
                    this.a0 = jSONObject4.has("xdp") ? jSONObject4.getInt("xdp") : 0;
                    this.b0 = jSONObject4.has("xp") ? jSONObject4.getInt("xp") : 0;
                    this.m = jSONObject4.has("ydp") ? jSONObject4.getInt("ydp") : 0;
                    this.n = jSONObject4.has("yp") ? jSONObject4.getInt("yp") : 0;
                    this.y = jSONObject4.has("mdc") ? jSONObject4.getInt("mdc") : -1;
                }
                if (this.p != null) {
                    if (this.C == 't' && this.b0 == 100 && this.n <= 30) {
                        this.r = CTInAppType.CTInAppTypeHeaderHTML;
                        return;
                    }
                    if (this.C == 'b' && this.b0 == 100 && this.n <= 30) {
                        this.r = CTInAppType.CTInAppTypeFooterHTML;
                        return;
                    }
                    if (this.C == 'c' && this.b0 == 90 && this.n == 85) {
                        this.r = CTInAppType.CTInAppTypeInterstitialHTML;
                        return;
                    }
                    if (this.C == 'c' && this.b0 == 100 && this.n == 100) {
                        this.r = CTInAppType.CTInAppTypeCoverHTML;
                    } else if (this.C == 'c' && this.b0 == 90 && this.n == 50) {
                        this.r = CTInAppType.CTInAppTypeHalfInterstitialHTML;
                    }
                }
            }
        } catch (JSONException unused) {
            this.k = "Invalid JSON";
        }
    }

    private void U() {
        for (w wVar : this.z) {
            if (wVar.c() != null && wVar.a() != null) {
                if (wVar.b().equals("image/gif")) {
                    d.i(wVar.a());
                    d0.n("Deleted GIF - " + wVar.a());
                } else {
                    com.clevertap.android.sdk.p0.c.k(wVar.a(), false);
                    d0.n("Deleted image - " + wVar.a());
                }
            }
        }
    }

    private boolean V(Bundle bundle) {
        try {
            Bundle bundle2 = bundle.getBundle("w");
            Bundle bundle3 = bundle.getBundle("d");
            if (bundle2 == null || bundle3 == null || !(N(bundle2, "xdp", Integer.class) || N(bundle2, "xp", Integer.class))) {
                return false;
            }
            if ((N(bundle2, "ydp", Integer.class) || N(bundle2, "yp", Integer.class)) && N(bundle2, "dk", Boolean.class) && N(bundle2, "sc", Boolean.class) && N(bundle3, "html", String.class) && N(bundle2, "pos", String.class)) {
                char cCharAt = bundle2.getString("pos").charAt(0);
                return cCharAt == 'b' || cCharAt == 'c' || cCharAt == 'l' || cCharAt == 'r' || cCharAt == 't';
            }
            return false;
        } catch (Throwable th) {
            d0.q("Failed to parse in-app notification!", th);
            return false;
        }
    }

    private void a(JSONObject jSONObject) {
        w wVarE;
        w wVarE2;
        try {
            this.q = jSONObject.has("ti") ? jSONObject.getString("ti") : "";
            this.g = jSONObject.has("wzrk_id") ? jSONObject.getString("wzrk_id") : "";
            this.Y = jSONObject.getString("type");
            this.l = jSONObject.has("efc") && jSONObject.getInt("efc") == 1;
            this.X = jSONObject.has("tlc") ? jSONObject.getInt("tlc") : -1;
            this.W = jSONObject.has("tdc") ? jSONObject.getInt("tdc") : -1;
            this.r = CTInAppType.fromString(this.Y);
            this.f2532u = jSONObject.has("tablet") && jSONObject.getBoolean("tablet");
            this.d = jSONObject.has("bg") ? jSONObject.getString("bg") : "#FFFFFF";
            this.f2531t = !jSONObject.has("hasPortrait") || jSONObject.getBoolean("hasPortrait");
            this.s = jSONObject.has("hasLandscape") && jSONObject.getBoolean("hasLandscape");
            this.T = jSONObject.has("wzrk_ttl") ? jSONObject.getLong("wzrk_ttl") : System.currentTimeMillis() + 172800000;
            JSONObject jSONObject2 = jSONObject.has("title") ? jSONObject.getJSONObject("title") : null;
            if (jSONObject2 != null) {
                this.U = jSONObject2.has("text") ? jSONObject2.getString("text") : "";
                this.V = jSONObject2.has("color") ? jSONObject2.getString("color") : "#000000";
            }
            JSONObject jSONObject3 = jSONObject.has("message") ? jSONObject.getJSONObject("message") : null;
            if (jSONObject3 != null) {
                this.A = jSONObject3.has("text") ? jSONObject3.getString("text") : "";
                this.B = jSONObject3.has("color") ? jSONObject3.getString("color") : "#000000";
            }
            this.o = jSONObject.has("close") && jSONObject.getBoolean("close");
            JSONObject jSONObject4 = jSONObject.has("media") ? jSONObject.getJSONObject("media") : null;
            if (jSONObject4 != null && (wVarE2 = new w().e(jSONObject4, 1)) != null) {
                this.z.add(wVarE2);
            }
            JSONObject jSONObject5 = jSONObject.has("mediaLandscape") ? jSONObject.getJSONObject("mediaLandscape") : null;
            if (jSONObject5 != null && (wVarE = new w().e(jSONObject5, 2)) != null) {
                this.z.add(wVarE);
            }
            JSONArray jSONArray = jSONObject.has("buttons") ? jSONObject.getJSONArray("buttons") : null;
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    v vVar = new v();
                    vVar.i(jSONArray.getJSONObject(i));
                    if (vVar.e() == null) {
                        this.f.add(vVar);
                        this.f2530e++;
                    }
                }
            }
            switch (b.a[this.r.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    for (w wVar : this.z) {
                        if (wVar.g() || wVar.f() || wVar.i()) {
                            wVar.j(null);
                            d0.a("Unable to download to media. Wrong media type for template");
                        }
                    }
                    break;
                case 5:
                case 6:
                case 7:
                    if (this.z.isEmpty()) {
                        this.k = "No media type for template";
                    } else {
                        for (w wVar2 : this.z) {
                            if (wVar2.g() || wVar2.f() || wVar2.i() || !wVar2.h()) {
                                this.k = "Wrong media type for template";
                            }
                        }
                    }
                    break;
                default:
                    break;
            }
        } catch (JSONException e2) {
            this.k = "Invalid JSON" + e2.getLocalizedMessage();
        }
    }

    private static Bundle d(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    bundle.putString(next, (String) obj);
                } else if (obj instanceof Character) {
                    bundle.putChar(next, ((Character) obj).charValue());
                } else if (obj instanceof Integer) {
                    bundle.putInt(next, ((Integer) obj).intValue());
                } else if (obj instanceof Float) {
                    bundle.putFloat(next, ((Float) obj).floatValue());
                } else if (obj instanceof Double) {
                    bundle.putDouble(next, ((Double) obj).doubleValue());
                } else if (obj instanceof Long) {
                    bundle.putLong(next, ((Long) obj).longValue());
                } else if (obj instanceof Boolean) {
                    bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                } else if (obj instanceof JSONObject) {
                    bundle.putBundle(next, d((JSONObject) obj));
                }
            } catch (JSONException unused) {
                d0.n("Key had unknown object. Discarding");
            }
        }
        return bundle;
    }

    public String A() {
        return this.U;
    }

    String B() {
        return this.V;
    }

    public int C() {
        return this.W;
    }

    public int D() {
        return this.X;
    }

    String E() {
        return this.Y;
    }

    int F() {
        return this.a0;
    }

    int G() {
        return this.b0;
    }

    u H(JSONObject jSONObject, boolean z) {
        this.Z = z;
        this.w = jSONObject;
        try {
            String string = jSONObject.has("type") ? jSONObject.getString("type") : null;
            this.Y = string;
            if (string == null || string.equals("custom-html")) {
                S(jSONObject);
            } else {
                a(jSONObject);
            }
        } catch (JSONException e2) {
            this.k = "Invalid JSON : " + e2.getLocalizedMessage();
        }
        return this;
    }

    boolean I() {
        return this.j;
    }

    public boolean K() {
        return this.l;
    }

    boolean L() {
        return this.o;
    }

    boolean M() {
        return this.v;
    }

    public boolean O() {
        return this.s;
    }

    public boolean P() {
        return this.f2531t;
    }

    boolean Q() {
        return this.S;
    }

    boolean R() {
        return this.f2532u;
    }

    void T() throws Throwable {
        for (w wVar : this.z) {
            if (wVar.g()) {
                d.g();
                if (k(wVar) != null) {
                    this.a.b(this);
                    return;
                }
                if (wVar.c() != null) {
                    d0.n("CTInAppNotification: downloading GIF :" + wVar.c());
                    byte[] bArrK = j0.k(wVar.c());
                    if (bArrK != null) {
                        d0.n("GIF Downloaded from url: " + wVar.c());
                        if (!d.b(wVar.a(), bArrK)) {
                            this.k = "Error processing GIF";
                        }
                    }
                }
            } else if (wVar.h()) {
                com.clevertap.android.sdk.p0.c.i();
                if (p(wVar) != null) {
                    this.a.b(this);
                    return;
                }
                if (wVar.c() != null) {
                    d0.n("CTInAppNotification: downloading Image :" + wVar.c());
                    Bitmap bitmapJ = j0.j(wVar.c());
                    if (bitmapJ != null) {
                        d0.n("Image Downloaded from url: " + wVar.c());
                        if (!com.clevertap.android.sdk.p0.c.b(wVar.a(), bitmapJ)) {
                            this.k = "Error processing image";
                        }
                    } else {
                        d0.a("Image Bitmap is null");
                        this.k = "Error processing image as bitmap was NULL";
                    }
                }
            } else if (wVar.i() || wVar.f()) {
                if (!this.Z) {
                    this.k = "InApp Video/Audio is not supported";
                }
            }
        }
        this.a.b(this);
    }

    void b() {
        U();
    }

    String c() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    int e() {
        return this.f2530e;
    }

    public ArrayList<v> f() {
        return this.f;
    }

    public String g() {
        return this.g;
    }

    JSONObject h() {
        return this.h;
    }

    String i() {
        return this.i;
    }

    String j() {
        return this.k;
    }

    byte[] k(w wVar) {
        return d.e(wVar.a());
    }

    int l() {
        return this.m;
    }

    int m() {
        return this.n;
    }

    String n() {
        return this.p;
    }

    public String o() {
        return this.q;
    }

    Bitmap p(w wVar) {
        return com.clevertap.android.sdk.p0.c.e(wVar.a());
    }

    w q(int i) {
        for (w wVar : this.z) {
            if (i == wVar.d()) {
                return wVar;
            }
        }
        return null;
    }

    public CTInAppType r() {
        return this.r;
    }

    public JSONObject s() {
        return this.w;
    }

    public int t() {
        return this.y;
    }

    ArrayList<w> u() {
        return this.z;
    }

    public String v() {
        return this.A;
    }

    String w() {
        return this.B;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.q);
        parcel.writeString(this.g);
        parcel.writeValue(this.r);
        parcel.writeString(this.p);
        parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.S ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.y);
        parcel.writeInt(this.X);
        parcel.writeInt(this.W);
        parcel.writeValue(Character.valueOf(this.C));
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.a0);
        parcel.writeInt(this.b0);
        if (this.w == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.w.toString());
        }
        parcel.writeString(this.k);
        if (this.h == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.h.toString());
        }
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeString(this.c.toString());
        }
        parcel.writeString(this.Y);
        parcel.writeString(this.U);
        parcel.writeString(this.V);
        parcel.writeString(this.d);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeTypedList(this.f);
        parcel.writeTypedList(this.z);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f2530e);
        parcel.writeByte(this.f2532u ? (byte) 1 : (byte) 0);
        parcel.writeString(this.i);
        parcel.writeByte(this.v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f2531t ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeString(this.x);
        parcel.writeString(this.f2529b);
        parcel.writeLong(this.T);
    }

    char y() {
        return this.C;
    }

    public long z() {
        return this.T;
    }

    u() {
        this.f = new ArrayList<>();
        this.z = new ArrayList<>();
    }

    private u(Parcel parcel) {
        this.f = new ArrayList<>();
        this.z = new ArrayList<>();
        try {
            this.q = parcel.readString();
            this.g = parcel.readString();
            this.r = (CTInAppType) parcel.readValue(CTInAppType.class.getClassLoader());
            this.p = parcel.readString();
            boolean z = true;
            this.l = parcel.readByte() != 0;
            this.S = parcel.readByte() != 0;
            this.j = parcel.readByte() != 0;
            this.y = parcel.readInt();
            this.X = parcel.readInt();
            this.W = parcel.readInt();
            this.C = ((Character) parcel.readValue(Character.TYPE.getClassLoader())).charValue();
            this.m = parcel.readInt();
            this.n = parcel.readInt();
            this.a0 = parcel.readInt();
            this.b0 = parcel.readInt();
            JSONObject jSONObject = null;
            this.w = parcel.readByte() == 0 ? null : new JSONObject(parcel.readString());
            this.k = parcel.readString();
            this.h = parcel.readByte() == 0 ? null : new JSONObject(parcel.readString());
            if (parcel.readByte() != 0) {
                jSONObject = new JSONObject(parcel.readString());
            }
            this.c = jSONObject;
            this.Y = parcel.readString();
            this.U = parcel.readString();
            this.V = parcel.readString();
            this.d = parcel.readString();
            this.A = parcel.readString();
            this.B = parcel.readString();
            try {
                this.f = parcel.createTypedArrayList(v.CREATOR);
            } catch (Throwable unused) {
            }
            try {
                this.z = parcel.createTypedArrayList(w.CREATOR);
            } catch (Throwable unused2) {
            }
            this.o = parcel.readByte() != 0;
            this.f2530e = parcel.readInt();
            this.f2532u = parcel.readByte() != 0;
            this.i = parcel.readString();
            this.v = parcel.readByte() != 0;
            this.f2531t = parcel.readByte() != 0;
            if (parcel.readByte() == 0) {
                z = false;
            }
            this.s = z;
            this.x = parcel.readString();
            this.f2529b = parcel.readString();
            this.T = parcel.readLong();
        } catch (JSONException unused3) {
        }
    }
}
