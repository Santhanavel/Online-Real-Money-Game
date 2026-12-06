package com.xiaomi.push;

import android.text.TextUtils;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class at {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f105a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f106a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public String f108b;
    public String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5357e;
    public String f;
    public String g;
    protected String h;
    private String i;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<bc> f107a = new ArrayList<>();
    private double a = 0.1d;
    private String j = "s.mi1.cc";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5356b = 86400000;

    public at(String str) {
        this.f106a = "";
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f105a = System.currentTimeMillis();
        this.f107a.add(new bc(str, -1));
        this.f106a = ax.m108a();
        this.f108b = str;
    }

    private synchronized void c(String str) {
        Iterator<bc> it = this.f107a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f126a, str)) {
                it.remove();
            }
        }
    }

    public synchronized at a(JSONObject jSONObject) {
        this.f106a = jSONObject.optString("net");
        this.f5356b = jSONObject.getLong("ttl");
        this.a = jSONObject.getDouble("pct");
        this.f105a = jSONObject.getLong("ts");
        this.d = jSONObject.optString("city");
        this.c = jSONObject.optString("prv");
        this.g = jSONObject.optString("cty");
        this.f5357e = jSONObject.optString("isp");
        this.f = jSONObject.optString("ip");
        this.f108b = jSONObject.optString("host");
        this.h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            a(new bc().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public synchronized String a() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        if (TextUtils.isEmpty(this.f5357e)) {
            return "hardcode_isp";
        }
        String strA = aq.a(new String[]{this.f5357e, this.c, this.d, this.g, this.f}, "_");
        this.i = strA;
        return strA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<String> m99a() {
        return a(false);
    }

    public ArrayList<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty.");
        }
        URL url = new URL(str);
        if (!TextUtils.equals(url.getHost(), this.f108b)) {
            throw new IllegalArgumentException("the url is not supported by the fallback");
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = a(true).iterator();
        while (it.hasNext()) {
            av avVarA = av.a(it.next(), url.getPort());
            arrayList.add(new URL(url.getProtocol(), avVarA.m107a(), avVarA.a(), url.getFile()).toString());
        }
        return arrayList;
    }

    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        int iIndexOf;
        int size = this.f107a.size();
        bc[] bcVarArr = new bc[size];
        this.f107a.toArray(bcVarArr);
        Arrays.sort(bcVarArr);
        arrayList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            bc bcVar = bcVarArr[i];
            String strSubstring = (z || (iIndexOf = bcVar.f126a.indexOf(Constants.COLON_SEPARATOR)) == -1) ? bcVar.f126a : bcVar.f126a.substring(0, iIndexOf);
            arrayList.add(strSubstring);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m100a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("net", this.f106a);
        jSONObject.put("ttl", this.f5356b);
        jSONObject.put("pct", this.a);
        jSONObject.put("ts", this.f105a);
        jSONObject.put("city", this.d);
        jSONObject.put("prv", this.c);
        jSONObject.put("cty", this.g);
        jSONObject.put("isp", this.f5357e);
        jSONObject.put("ip", this.f);
        jSONObject.put("host", this.f108b);
        jSONObject.put("xf", this.h);
        JSONArray jSONArray = new JSONArray();
        Iterator<bc> it = this.f107a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public void a(double d) {
        this.a = d;
    }

    public void a(long j) {
        if (j > 0) {
            this.f5356b = j;
            return;
        }
        throw new IllegalArgumentException("the duration is invalid " + j);
    }

    synchronized void a(bc bcVar) {
        c(bcVar.f126a);
        this.f107a.add(bcVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m101a(String str) {
        a(new bc(str));
    }

    public void a(String str, int i, long j, long j2, Exception exc) {
        a(str, new as(i, j, j2, exc));
    }

    public void a(String str, long j, long j2) {
        try {
            b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    public void a(String str, long j, long j2, Exception exc) {
        try {
            b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    public synchronized void a(String str, as asVar) {
        for (bc bcVar : this.f107a) {
            if (TextUtils.equals(str, bcVar.f126a)) {
                bcVar.a(asVar);
                break;
            }
        }
    }

    public synchronized void a(String[] strArr) {
        int i;
        int size = this.f107a.size() - 1;
        while (true) {
            i = 0;
            if (size < 0) {
                break;
            }
            int length = strArr.length;
            while (i < length) {
                if (TextUtils.equals(this.f107a.get(size).f126a, strArr[i])) {
                    this.f107a.remove(size);
                    break;
                }
                i++;
            }
            size--;
        }
        int i2 = 0;
        for (bc bcVar : this.f107a) {
            if (bcVar.a > i2) {
                i2 = bcVar.a;
            }
        }
        while (i < strArr.length) {
            a(new bc(strArr[i], (strArr.length + i2) - i));
            i++;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m102a() {
        return TextUtils.equals(this.f106a, ax.m108a());
    }

    public boolean a(at atVar) {
        return TextUtils.equals(this.f106a, atVar.f106a);
    }

    public void b(String str) {
        this.j = str;
    }

    public void b(String str, long j, long j2) {
        a(str, 0, j, j2, null);
    }

    public void b(String str, long j, long j2, Exception exc) {
        a(str, -1, j, j2, exc);
    }

    public boolean b() {
        return System.currentTimeMillis() - this.f105a < this.f5356b;
    }

    boolean c() {
        long j = this.f5356b;
        if (864000000 >= j) {
            j = 864000000;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f105a;
        return jCurrentTimeMillis - j2 > j || (jCurrentTimeMillis - j2 > this.f5356b && this.f106a.startsWith("WIFI-"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f106a);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb.append(a());
        for (bc bcVar : this.f107a) {
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb.append(bcVar.toString());
        }
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        return sb.toString();
    }
}
