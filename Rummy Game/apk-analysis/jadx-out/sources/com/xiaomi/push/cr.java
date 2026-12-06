package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class cr implements cv {
    private String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<cr> f275a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String[] f276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5400b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String[] f277b;
    private String c;

    public cr(String str, String str2, String[] strArr, String[] strArr2) {
        this.f276a = null;
        this.f277b = null;
        this.f275a = null;
        this.a = str;
        this.f5400b = str2;
        this.f276a = strArr;
        this.f277b = strArr2;
    }

    public cr(String str, String str2, String[] strArr, String[] strArr2, String str3, List<cr> list) {
        this.f276a = null;
        this.f277b = null;
        this.f275a = null;
        this.a = str;
        this.f5400b = str2;
        this.f276a = strArr;
        this.f277b = strArr2;
        this.c = str3;
        this.f275a = list;
    }

    public static cr a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> setKeySet = bundle2.keySet();
        String[] strArr = new String[setKeySet.size()];
        String[] strArr2 = new String[setKeySet.size()];
        int i = 0;
        for (String str : setKeySet) {
            strArr[i] = str;
            strArr2[i] = bundle2.getString(str);
            i++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            ArrayList arrayList2 = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList2.add(a((Bundle) parcelable));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new cr(string, string2, strArr, strArr2, string3, arrayList);
    }

    public static Parcelable[] a(List<cr> list) {
        return a((cr[]) list.toArray(new cr[list.size()]));
    }

    public static Parcelable[] a(cr[] crVarArr) {
        if (crVarArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[crVarArr.length];
        for (int i = 0; i < crVarArr.length; i++) {
            parcelableArr[i] = crVarArr[i].m268a();
        }
        return parcelableArr;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.a);
        bundle.putString("ext_ns", this.f5400b);
        bundle.putString("ext_text", this.c);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f276a;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.f276a;
                if (i >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i], this.f277b[i]);
                i++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<cr> list = this.f275a;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", a(this.f275a));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Parcelable m268a() {
        return a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m269a() {
        return this.a;
    }

    public String a(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (this.f276a == null) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = this.f276a;
            if (i >= strArr.length) {
                return null;
            }
            if (str.equals(strArr[i])) {
                return this.f277b[i];
            }
            i++;
        }
    }

    public void a(cr crVar) {
        if (this.f275a == null) {
            this.f275a = new ArrayList();
        }
        if (this.f275a.contains(crVar)) {
            return;
        }
        this.f275a.add(crVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m270a(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = df.a(str);
        }
        this.c = str;
    }

    public String b() {
        return this.f5400b;
    }

    public String c() {
        return !TextUtils.isEmpty(this.c) ? df.b(this.c) : this.c;
    }

    @Override // com.xiaomi.push.cv
    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.a);
        if (!TextUtils.isEmpty(this.f5400b)) {
            sb.append(" ");
            sb.append("xmlns=");
            sb.append("\"");
            sb.append(this.f5400b);
            sb.append("\"");
        }
        String[] strArr = this.f276a;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < this.f276a.length; i++) {
                if (!TextUtils.isEmpty(this.f277b[i])) {
                    sb.append(" ");
                    sb.append(this.f276a[i]);
                    sb.append("=\"");
                    sb.append(df.a(this.f277b[i]));
                    sb.append("\"");
                }
            }
        }
        if (TextUtils.isEmpty(this.c)) {
            List<cr> list = this.f275a;
            if (list == null || list.size() <= 0) {
                sb.append("/>");
            } else {
                sb.append(">");
                Iterator<cr> it = this.f275a.iterator();
                while (it.hasNext()) {
                    sb.append(it.next().d());
                }
            }
            return sb.toString();
        }
        sb.append(">");
        sb.append(this.c);
        sb.append("</");
        sb.append(this.a);
        sb.append(">");
        return sb.toString();
    }

    public String toString() {
        return d();
    }
}
