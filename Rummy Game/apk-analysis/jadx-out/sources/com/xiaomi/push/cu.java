package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cu {
    private static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final DateFormat f282a;
    private static String c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cy f283a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<cr> f284a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Map<String, Object> f285a;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f5406e;
    private String f;
    private String g;
    private String h;
    private String i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected static final String f281a = Locale.getDefault().getLanguage().toLowerCase();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f5405b = null;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        f282a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        c = df.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        a = 0L;
    }

    public cu() {
        this.d = f5405b;
        this.f5406e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f284a = new CopyOnWriteArrayList();
        this.f285a = new HashMap();
        this.f283a = null;
    }

    public cu(Bundle bundle) {
        this.d = f5405b;
        this.f5406e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f284a = new CopyOnWriteArrayList();
        this.f285a = new HashMap();
        this.f283a = null;
        this.f = bundle.getString("ext_to");
        this.g = bundle.getString("ext_from");
        this.h = bundle.getString("ext_chid");
        this.f5406e = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f284a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                cr crVarA = cr.a((Bundle) parcelable);
                if (crVarA != null) {
                    this.f284a.add(crVarA);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f283a = new cy(bundle2);
        }
    }

    public static synchronized String i() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(c);
        long j = a;
        a = 1 + j;
        sb.append(Long.toString(j));
        return sb.toString();
    }

    public static String q() {
        return f281a;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.d)) {
            bundle.putString("ext_ns", this.d);
        }
        if (!TextUtils.isEmpty(this.g)) {
            bundle.putString("ext_from", this.g);
        }
        if (!TextUtils.isEmpty(this.f)) {
            bundle.putString("ext_to", this.f);
        }
        if (!TextUtils.isEmpty(this.f5406e)) {
            bundle.putString("ext_pkt_id", this.f5406e);
        }
        if (!TextUtils.isEmpty(this.h)) {
            bundle.putString("ext_chid", this.h);
        }
        cy cyVar = this.f283a;
        if (cyVar != null) {
            bundle.putBundle("ext_ERROR", cyVar.a());
        }
        List<cr> list = this.f284a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i = 0;
            Iterator<cr> it = this.f284a.iterator();
            while (it.hasNext()) {
                Bundle bundleA = it.next().a();
                if (bundleA != null) {
                    bundleArr[i] = bundleA;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    public cr a(String str) {
        return a(str, null);
    }

    public cr a(String str, String str2) {
        for (cr crVar : this.f284a) {
            if (str2 == null || str2.equals(crVar.b())) {
                if (str.equals(crVar.m269a())) {
                    return crVar;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public cy m273a() {
        return this.f283a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Object m274a(String str) {
        if (this.f285a == null) {
            return null;
        }
        return this.f285a.get(str);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo272a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Collection<cr> m275a() {
        if (this.f284a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f284a));
    }

    public void a(cr crVar) {
        this.f284a.add(crVar);
    }

    public void a(cy cyVar) {
        this.f283a = cyVar;
    }

    public synchronized Collection<String> b() {
        if (this.f285a == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f285a.keySet()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        cu cuVar = (cu) obj;
        cy cyVar = this.f283a;
        if (cyVar == null ? cuVar.f283a != null : !cyVar.equals(cuVar.f283a)) {
            return false;
        }
        String str = this.g;
        if (str == null ? cuVar.g != null : !str.equals(cuVar.g)) {
            return false;
        }
        if (!this.f284a.equals(cuVar.f284a)) {
            return false;
        }
        String str2 = this.f5406e;
        if (str2 == null ? cuVar.f5406e != null : !str2.equals(cuVar.f5406e)) {
            return false;
        }
        String str3 = this.h;
        if (str3 == null ? cuVar.h != null : !str3.equals(cuVar.h)) {
            return false;
        }
        Map<String, Object> map = this.f285a;
        if (map == null ? cuVar.f285a != null : !map.equals(cuVar.f285a)) {
            return false;
        }
        String str4 = this.f;
        if (str4 == null ? cuVar.f != null : !str4.equals(cuVar.f)) {
            return false;
        }
        String str5 = this.d;
        String str6 = cuVar.d;
        if (str5 != null) {
            if (str5.equals(str6)) {
                return true;
            }
        } else if (str6 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.d;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f5406e;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.h;
        int iHashCode5 = (((((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f284a.hashCode()) * 31) + this.f285a.hashCode()) * 31;
        cy cyVar = this.f283a;
        return iHashCode5 + (cyVar != null ? cyVar.hashCode() : 0);
    }

    public String j() {
        if ("ID_NOT_AVAILABLE".equals(this.f5406e)) {
            return null;
        }
        if (this.f5406e == null) {
            this.f5406e = i();
        }
        return this.f5406e;
    }

    public String k() {
        return this.h;
    }

    public void k(String str) {
        this.f5406e = str;
    }

    public String l() {
        return this.f;
    }

    public void l(String str) {
        this.h = str;
    }

    public String m() {
        return this.g;
    }

    public void m(String str) {
        this.f = str;
    }

    public String n() {
        return this.i;
    }

    public void n(String str) {
        this.g = str;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    protected synchronized String o() {
        StringBuilder sb;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        Exception e2;
        String str;
        sb = new StringBuilder();
        Iterator<cr> it = m275a().iterator();
        while (it.hasNext()) {
            sb.append(it.next().d());
        }
        if (this.f285a != null && !this.f285a.isEmpty()) {
            sb.append("<properties xmlns=\"http://www.jivesoftware.com/xmlns/xmpp/properties\">");
            for (String str2 : b()) {
                Object objM274a = m274a(str2);
                sb.append("<property>");
                sb.append("<name>");
                sb.append(df.a(str2));
                sb.append("</name>");
                sb.append("<value type=\"");
                if (objM274a instanceof Integer) {
                    sb.append("integer\">");
                    sb.append(objM274a);
                    str = "</value>";
                } else if (objM274a instanceof Long) {
                    sb.append("long\">");
                    sb.append(objM274a);
                    str = "</value>";
                } else if (objM274a instanceof Float) {
                    sb.append("float\">");
                    sb.append(objM274a);
                    str = "</value>";
                } else if (objM274a instanceof Double) {
                    sb.append("double\">");
                    sb.append(objM274a);
                    str = "</value>";
                } else if (objM274a instanceof Boolean) {
                    sb.append("boolean\">");
                    sb.append(objM274a);
                    str = "</value>";
                } else {
                    if (objM274a instanceof String) {
                        sb.append("string\">");
                        sb.append(df.a((String) objM274a));
                        str = "</value>";
                    } else {
                        ObjectOutputStream objectOutputStream2 = null;
                        try {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                    try {
                                        try {
                                            objectOutputStream.writeObject(objM274a);
                                            sb.append("java-object\">");
                                            sb.append(df.a(byteArrayOutputStream.toByteArray()));
                                            sb.append("</value>");
                                            try {
                                                objectOutputStream.close();
                                            } catch (Exception unused) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            objectOutputStream2 = objectOutputStream;
                                            if (objectOutputStream2 != null) {
                                                try {
                                                    objectOutputStream2.close();
                                                } catch (Exception unused2) {
                                                }
                                            }
                                            if (byteArrayOutputStream == null) {
                                                throw th;
                                            }
                                            try {
                                                byteArrayOutputStream.close();
                                                throw th;
                                            } catch (Exception unused3) {
                                                throw th;
                                            }
                                        }
                                    } catch (Exception e3) {
                                        e2 = e3;
                                        e2.printStackTrace();
                                        if (objectOutputStream != null) {
                                            try {
                                                objectOutputStream.close();
                                            } catch (Exception unused4) {
                                            }
                                        }
                                        if (byteArrayOutputStream != null) {
                                        }
                                        sb.append("</property>");
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    objectOutputStream = null;
                                    e2 = e;
                                    e2.printStackTrace();
                                    if (objectOutputStream != null) {
                                        objectOutputStream.close();
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    sb.append("</property>");
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                byteArrayOutputStream = null;
                                objectOutputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                byteArrayOutputStream = null;
                            }
                            byteArrayOutputStream.close();
                        } catch (Exception unused5) {
                        }
                    }
                    sb.append("</property>");
                }
                sb.append(str);
                sb.append("</property>");
            }
            sb.append("</properties>");
        }
        return sb.toString();
    }

    public void o(String str) {
        this.i = str;
    }

    public String p() {
        return this.d;
    }
}
