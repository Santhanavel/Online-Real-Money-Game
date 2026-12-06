package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.logging.type.LogSeverity;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class cb extends l6 {
    private static final String[] g = {"firebase_", "google_", "ga_"};
    private static final String[] h = {"_err"};
    private SecureRandom c;
    private final AtomicLong d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3866e;
    private Integer f;

    cb(q5 q5Var) {
        super(q5Var);
        this.f = null;
        this.d = new AtomicLong(0L);
    }

    static boolean W(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    static boolean X(String str) {
        com.google.android.gms.common.internal.r.g(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    static boolean Y(Context context) {
        ActivityInfo receiverInfo;
        com.google.android.gms.common.internal.r.k(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null || !receiverInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    static boolean Z(Context context, boolean z) {
        com.google.android.gms.common.internal.r.k(context);
        return Build.VERSION.SDK_INT >= 24 ? i0(context, "com.google.android.gms.measurement.AppMeasurementJobService") : i0(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static boolean a0(String str) {
        return !h[0].equals(str);
    }

    static final boolean d0(Bundle bundle, int i) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    static final boolean e0(String str) {
        com.google.android.gms.common.internal.r.k(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    private final int f0(String str) {
        if ("_ldl".equals(str)) {
            this.a.z();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.a.z();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            this.a.z();
            return 100;
        }
        this.a.z();
        return 36;
    }

    private final Object g0(int i, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return r(obj.toString(), i, z);
        }
        if (!z2 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleU0 = u0((Bundle) parcelable);
                if (!bundleU0.isEmpty()) {
                    arrayList.add(bundleU0);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private static boolean h0(String str, String[] strArr) {
        com.google.android.gms.common.internal.r.k(strArr);
        for (String str2 : strArr) {
            if (ab.a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean i0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null || !serviceInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    static long q0(byte[] bArr) {
        com.google.android.gms.common.internal.r.k(bArr);
        int length = bArr.length;
        int i = 0;
        com.google.android.gms.common.internal.r.n(length > 0);
        long j = 0;
        for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
            j += (((long) bArr[i2]) & 255) << i;
            i += 8;
        }
        return j;
    }

    static MessageDigest t() {
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static ArrayList v(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            Bundle bundle = new Bundle();
            bundle.putString(Constants.APP_ID, dVar.a);
            bundle.putString("origin", dVar.f3867b);
            bundle.putLong("creation_timestamp", dVar.d);
            bundle.putString("name", dVar.c.f4042b);
            Object objG = dVar.c.G();
            com.google.android.gms.common.internal.r.k(objG);
            n6.b(bundle, objG);
            bundle.putBoolean(AppStateModule.APP_STATE_ACTIVE, dVar.f3868e);
            String str = dVar.f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            w wVar = dVar.g;
            if (wVar != null) {
                bundle.putString("timed_out_event_name", wVar.a);
                u uVar = wVar.f4032b;
                if (uVar != null) {
                    bundle.putBundle("timed_out_event_params", uVar.L());
                }
            }
            bundle.putLong("trigger_timeout", dVar.h);
            w wVar2 = dVar.i;
            if (wVar2 != null) {
                bundle.putString("triggered_event_name", wVar2.a);
                u uVar2 = wVar2.f4032b;
                if (uVar2 != null) {
                    bundle.putBundle("triggered_event_params", uVar2.L());
                }
            }
            bundle.putLong("triggered_timestamp", dVar.c.c);
            bundle.putLong("time_to_live", dVar.j);
            w wVar3 = dVar.k;
            if (wVar3 != null) {
                bundle.putString("expired_event_name", wVar3.a);
                u uVar3 = wVar3.f4032b;
                if (uVar3 != null) {
                    bundle.putBundle("expired_event_params", uVar3.L());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static void y(d8 d8Var, Bundle bundle, boolean z) {
        if (bundle != null && d8Var != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = d8Var.a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = d8Var.f3871b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", d8Var.c);
                return;
            }
            z = false;
        }
        if (bundle != null && d8Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    final void A(g4 g4Var, int i) {
        int i2 = 0;
        for (String str : new TreeSet(g4Var.d.keySet())) {
            if (X(str) && (i2 = i2 + 1) > i) {
                this.a.b().s().c("Event can't contain more than " + i + " params", this.a.D().d(g4Var.a), this.a.D().b(g4Var.d));
                d0(g4Var.d, 5);
                g4Var.d.remove(str);
            }
        }
    }

    final void B(bb bbVar, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        d0(bundle, i);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        bbVar.a(str, "_err", bundle);
    }

    final void C(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            this.a.b().x().c("Not putting event parameter. Invalid value type. name, type", this.a.D().e(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public final void D(com.google.android.gms.internal.measurement.h1 h1Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            h1Var.g(bundle);
        } catch (RemoteException e2) {
            this.a.b().w().b("Error returning boolean value to wrapper", e2);
        }
    }

    public final void E(com.google.android.gms.internal.measurement.h1 h1Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            h1Var.g(bundle);
        } catch (RemoteException e2) {
            this.a.b().w().b("Error returning bundle list to wrapper", e2);
        }
    }

    public final void F(com.google.android.gms.internal.measurement.h1 h1Var, Bundle bundle) {
        try {
            h1Var.g(bundle);
        } catch (RemoteException e2) {
            this.a.b().w().b("Error returning bundle value to wrapper", e2);
        }
    }

    public final void G(com.google.android.gms.internal.measurement.h1 h1Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            h1Var.g(bundle);
        } catch (RemoteException e2) {
            this.a.b().w().b("Error returning byte array to wrapper", e2);
        }
    }

    public final void H(com.google.android.gms.internal.measurement.h1 h1Var, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            h1Var.g(bundle);
        } catch (RemoteException e2) {
            this.a.b().w().b("Error returning int value to wrapper", e2);
        }
    }

    public final void I(com.google.android.gms.internal.measurement.h1 h1Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            h1Var.g(bundle);
        } catch (RemoteException e2) {
            this.a.b().w().b("Error returning long value to wrapper", e2);
        }
    }

    public final void J(com.google.android.gms.internal.measurement.h1 h1Var, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            h1Var.g(bundle);
        } catch (RemoteException e2) {
            this.a.b().w().b("Error returning string value to wrapper", e2);
        }
    }

    final void K(String str, String str2, String str3, Bundle bundle, List list, boolean z) {
        int i;
        int iO;
        if (bundle == null) {
            return;
        }
        this.a.z();
        int i2 = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str4)) {
                int iM0 = !z ? m0(str4) : 0;
                if (iM0 == 0) {
                    iM0 = l0(str4);
                }
                i = iM0;
            } else {
                i = 0;
            }
            if (i != 0) {
                x(bundle, i, str4, str4, i == 3 ? str4 : null);
                bundle.remove(str4);
            } else {
                if (U(bundle.get(str4))) {
                    this.a.b().x().d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str4);
                    iO = 22;
                } else {
                    iO = O(str, str2, str4, bundle.get(str4), bundle, list, z, false);
                }
                if (iO != 0 && !"_ev".equals(str4)) {
                    x(bundle, iO, str4, str4, bundle.get(str4));
                    bundle.remove(str4);
                } else if (X(str4) && !h0(str4, p6.d) && (i2 = i2 + 1) > 0) {
                    this.a.b().s().c("Item cannot contain custom parameters", this.a.D().d(str2), this.a.D().b(bundle));
                    d0(bundle, 23);
                    bundle.remove(str4);
                }
            }
        }
    }

    final boolean L(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (e0(str)) {
                return true;
            }
            if (this.a.q()) {
                this.a.b().s().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", f4.z(str));
            }
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (this.a.q()) {
                this.a.b().s().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        if (e0(str2)) {
            return true;
        }
        this.a.b().s().b("Invalid admob_app_id. Analytics disabled.", f4.z(str2));
        return false;
    }

    final boolean M(String str, int i, String str2) {
        if (str2 == null) {
            this.a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        }
        this.a.b().s().d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    final boolean N(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        com.google.android.gms.common.internal.r.k(str2);
        String[] strArr3 = g;
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(strArr3[i])) {
                this.a.b().s().c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !h0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && h0(str2, strArr2)) {
            return true;
        }
        this.a.b().s().c("Name is reserved. Type, name", str, str2);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    final int O(String str, String str2, String str3, Object obj, Bundle bundle, List list, boolean z, boolean z2) {
        int i;
        int i2;
        int size;
        h();
        if (!U(obj)) {
            i = 0;
        } else {
            if (!z2) {
                return 21;
            }
            if (!h0(str3, p6.c)) {
                return 20;
            }
            m9 m9VarL = this.a.L();
            m9VarL.h();
            m9VarL.i();
            if (m9VarL.B() && m9VarL.a.N().o0() < 200900) {
                return 25;
            }
            this.a.z();
            boolean z3 = obj instanceof Parcelable[];
            if (z3) {
                size = ((Parcelable[]) obj).length;
            } else if (obj instanceof ArrayList) {
                size = ((ArrayList) obj).size();
            } else {
                i = 0;
            }
            if (size > 200) {
                this.a.b().x().d("Parameter array is too long; discarded. Value kind, name, array length", "param", str3, Integer.valueOf(size));
                this.a.z();
                if (z3) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    if (parcelableArr.length > 200) {
                        bundle.putParcelableArray(str3, (Parcelable[]) Arrays.copyOf(parcelableArr, LogSeverity.INFO_VALUE));
                    }
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 200) {
                        bundle.putParcelableArrayList(str3, new ArrayList<>(arrayList.subList(0, LogSeverity.INFO_VALUE)));
                    }
                }
                i = 17;
            } else {
                i = 0;
            }
        }
        if ((this.a.z().B(str, r3.T) && W(str2)) || W(str3)) {
            this.a.z();
            i2 = 256;
        } else {
            this.a.z();
            i2 = 100;
        }
        if (P("param", str3, i2, obj)) {
            return i;
        }
        if (!z2) {
            return 4;
        }
        if (obj instanceof Bundle) {
            K(str, str2, str3, (Bundle) obj, list, z);
        } else if (obj instanceof Parcelable[]) {
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (!(parcelable instanceof Bundle)) {
                    this.a.b().x().c("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str3);
                    return 4;
                }
                K(str, str2, str3, (Bundle) parcelable, list, z);
            }
        } else {
            if (!(obj instanceof ArrayList)) {
                return 4;
            }
            ArrayList arrayList2 = (ArrayList) obj;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                Object obj2 = arrayList2.get(i3);
                if (!(obj2 instanceof Bundle)) {
                    this.a.b().x().c("All ArrayList elements must be of type Bundle. Value type, name", obj2 != null ? obj2.getClass() : "null", str3);
                    return 4;
                }
                K(str, str2, str3, (Bundle) obj2, list, z);
            }
        }
        return i;
    }

    final boolean P(String str, String str2, int i, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String string = obj.toString();
            if (string.codePointCount(0, string.length()) > i) {
                this.a.b().x().d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(string.length()));
                return false;
            }
        }
        return true;
    }

    final boolean Q(String str, String str2) {
        if (str2 == null) {
            this.a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                this.a.b().s().c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    final boolean R(String str, String str2) {
        if (str2 == null) {
            this.a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            this.a.b().s().c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    final boolean S(String str) {
        h();
        if (com.google.android.gms.common.l.c.a(this.a.f()).a(str) == 0) {
            return true;
        }
        this.a.b().q().b("Permission not granted", str);
        return false;
    }

    final boolean T(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strU = this.a.z().u();
        this.a.d();
        return strU.equals(str);
    }

    final boolean U(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    final boolean V(Context context, String str) {
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoE = com.google.android.gms.common.l.c.a(context).e(str, 64);
            if (packageInfoE == null || packageInfoE.signatures == null || packageInfoE.signatures.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(packageInfoE.signatures[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e2) {
            this.a.b().r().b("Package name not found", e2);
            return true;
        } catch (CertificateException e3) {
            this.a.b().r().b("Error obtaining certificate", e3);
            return true;
        }
    }

    final boolean b0(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            com.google.android.gms.common.internal.r.k(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return !TextUtils.isEmpty(str4);
            }
            return !str3.equals(str4);
        }
        if (zIsEmpty) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    final byte[] c0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.google.android.gms.measurement.internal.l6
    protected final void i() {
        h();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                this.a.b().w().a("Utils falling back to Random for random id");
            }
        }
        this.d.set(jNextLong);
    }

    @Override // com.google.android.gms.measurement.internal.l6
    protected final boolean j() {
        return true;
    }

    final int j0(String str, Object obj) {
        return "_ldl".equals(str) ? P("user property referrer", str, f0(str), obj) : P("user property", str, f0(str), obj) ? 0 : 7;
    }

    final int k0(String str) {
        if (!Q("event", str)) {
            return 2;
        }
        if (!N("event", o6.a, o6.f3959b, str)) {
            return 13;
        }
        this.a.z();
        return !M("event", 40, str) ? 2 : 0;
    }

    final int l0(String str) {
        if (!Q("event param", str)) {
            return 3;
        }
        if (!N("event param", null, null, str)) {
            return 14;
        }
        this.a.z();
        return !M("event param", 40, str) ? 3 : 0;
    }

    final int m0(String str) {
        if (!R("event param", str)) {
            return 3;
        }
        if (!N("event param", null, null, str)) {
            return 14;
        }
        this.a.z();
        return !M("event param", 40, str) ? 3 : 0;
    }

    final int n0(String str) {
        if (!Q("user property", str)) {
            return 6;
        }
        if (!N("user property", q6.a, null, str)) {
            return 15;
        }
        this.a.z();
        return !M("user property", 24, str) ? 6 : 0;
    }

    final Object o(String str, Object obj) {
        int i = 256;
        if ("_ev".equals(str)) {
            this.a.z();
            return g0(256, obj, true, true);
        }
        if (W(str)) {
            this.a.z();
        } else {
            this.a.z();
            i = 100;
        }
        return g0(i, obj, false, true);
    }

    @EnsuresNonNull({"this.apkVersion"})
    public final int o0() {
        if (this.f == null) {
            this.f = Integer.valueOf(com.google.android.gms.common.f.h().b(this.a.f()) / RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
        }
        return this.f.intValue();
    }

    final Object p(String str, Object obj) {
        return "_ldl".equals(str) ? g0(f0(str), obj, true, false) : g0(f0(str), obj, false, false);
    }

    public final int p0(int i) {
        return com.google.android.gms.common.f.h().j(this.a.f(), 12451000);
    }

    final String q() {
        byte[] bArr = new byte[16];
        u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final String r(String str, int i, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i))).concat("...");
        }
        return null;
    }

    public final long r0() {
        long andIncrement;
        long j;
        if (this.d.get() != 0) {
            synchronized (this.d) {
                this.d.compareAndSet(-1L, 1L);
                andIncrement = this.d.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.d) {
            long jNextLong = new Random(System.nanoTime() ^ this.a.c().a()).nextLong();
            int i = this.f3866e + 1;
            this.f3866e = i;
            j = jNextLong + ((long) i);
        }
        return j;
    }

    public final URL s(long j, String str, String str2, long j2) {
        try {
            com.google.android.gms.common.internal.r.g(str2);
            com.google.android.gms.common.internal.r.g(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 64000L, Integer.valueOf(o0())), str2, str, Long.valueOf(j2));
            if (str.equals(this.a.z().v())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException | MalformedURLException e2) {
            this.a.b().r().b("Failed to create BOW URL for Deferred Deep Link. exception", e2.getMessage());
            return null;
        }
    }

    public final long s0(long j, long j2) {
        return (j + (j2 * 60000)) / 86400000;
    }

    final Bundle t0(Uri uri, boolean z, boolean z2) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("utm_campaign");
                    queryParameter2 = uri.getQueryParameter("utm_source");
                    queryParameter3 = uri.getQueryParameter("utm_medium");
                    queryParameter4 = uri.getQueryParameter("gclid");
                    if (z) {
                        queryParameter5 = uri.getQueryParameter("utm_id");
                        queryParameter6 = uri.getQueryParameter("dclid");
                    } else {
                        queryParameter5 = null;
                        queryParameter6 = null;
                    }
                    queryParameter7 = z2 ? uri.getQueryParameter("srsltid") : null;
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                    queryParameter5 = null;
                    queryParameter6 = null;
                    queryParameter7 = null;
                }
                if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4) && ((!z || (TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6))) && (!z2 || TextUtils.isEmpty(queryParameter7)))) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("campaign", queryParameter);
                }
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("source", queryParameter2);
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("medium", queryParameter3);
                }
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("gclid", queryParameter4);
                }
                String queryParameter8 = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("term", queryParameter8);
                }
                String queryParameter9 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString("content", queryParameter9);
                }
                String queryParameter10 = uri.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter10)) {
                    bundle.putString("aclid", queryParameter10);
                }
                String queryParameter11 = uri.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter11)) {
                    bundle.putString("cp1", queryParameter11);
                }
                String queryParameter12 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter12)) {
                    bundle.putString("anid", queryParameter12);
                }
                if (z) {
                    if (!TextUtils.isEmpty(queryParameter5)) {
                        bundle.putString("campaign_id", queryParameter5);
                    }
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("dclid", queryParameter6);
                    }
                    String queryParameter13 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter13)) {
                        bundle.putString("source_platform", queryParameter13);
                    }
                    String queryParameter14 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter14)) {
                        bundle.putString("creative_format", queryParameter14);
                    }
                    String queryParameter15 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter15)) {
                        bundle.putString("marketing_tactic", queryParameter15);
                    }
                }
                if (z2 && !TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("srsltid", queryParameter7);
                }
                return bundle;
            } catch (UnsupportedOperationException e2) {
                this.a.b().w().b("Install referrer url isn't a hierarchical URI", e2);
            }
        }
        return null;
    }

    @EnsuresNonNull({"this.secureRandom"})
    final SecureRandom u() {
        h();
        if (this.c == null) {
            this.c = new SecureRandom();
        }
        return this.c;
    }

    final Bundle u0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objO = o(str, bundle.get(str));
                if (objO == null) {
                    this.a.b().x().b("Param value can't be null", this.a.D().e(str));
                } else {
                    C(bundle2, str, objO);
                }
            }
        }
        return bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00c6, please report this as an issue */
    final Bundle v0(String str, String str2, Bundle bundle, List list, boolean z) {
        int i;
        int i2;
        String str3;
        int i3;
        boolean zH0 = h0(str2, o6.d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        int iM = this.a.z().m();
        int i4 = 0;
        for (String str4 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str4)) {
                int iM0 = !z ? m0(str4) : 0;
                if (iM0 == 0) {
                    iM0 = l0(str4);
                }
                i = iM0;
            } else {
                i = 0;
            }
            if (i != 0) {
                x(bundle2, i, str4, str4, i == 3 ? str4 : null);
                bundle2.remove(str4);
                i2 = iM;
            } else {
                i2 = iM;
                int iO = O(str, str2, str4, bundle.get(str4), bundle2, list, z, zH0);
                if (iO == 17) {
                    x(bundle2, 17, str4, str4, Boolean.FALSE);
                } else {
                    if (iO != 0) {
                        str3 = str4;
                        if (!"_ev".equals(str3)) {
                            x(bundle2, iO, iO == 21 ? str2 : str3, str3, bundle.get(str3));
                            bundle2.remove(str3);
                        }
                    }
                    if (!X(str3)) {
                        i3 = i4 + 1;
                        if (i3 > i2) {
                            this.a.b().s().c("Event can't contain more than " + i2 + " params", this.a.D().d(str2), this.a.D().b(bundle));
                            d0(bundle2, 5);
                            bundle2.remove(str3);
                        }
                        i4 = i3;
                    }
                }
                str3 = str4;
                if (!X(str3)) {
                    i3 = i4 + 1;
                    if (i3 > i2) {
                        this.a.b().s().c("Event can't contain more than " + i2 + " params", this.a.D().d(str2), this.a.D().b(bundle));
                        d0(bundle2, 5);
                        bundle2.remove(str3);
                    }
                    i4 = i3;
                }
            }
            iM = i2;
        }
        return bundle2;
    }

    final void w(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            this.a.b().w().b("Params already contained engagement", Long.valueOf(j2));
        } else {
            j2 = 0;
        }
        bundle.putLong("_et", j + j2);
    }

    final w w0(String str, String str2, Bundle bundle, String str3, long j, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (k0(str2) != 0) {
            this.a.b().r().b("Invalid conditional property event name", this.a.D().f(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleV0 = v0(str, str2, bundle2, com.google.android.gms.common.util.g.b("_o"), true);
        if (z) {
            bundleV0 = u0(bundleV0);
        }
        com.google.android.gms.common.internal.r.k(bundleV0);
        return new w(str2, new u(bundleV0), str3, j);
    }

    final void x(Bundle bundle, int i, String str, String str2, Object obj) {
        if (d0(bundle, i)) {
            this.a.z();
            bundle.putString("_ev", r(str, 40, true));
            if (obj != null) {
                com.google.android.gms.common.internal.r.k(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    final void z(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.a.N().C(bundle, str, bundle2.get(str));
            }
        }
    }
}
