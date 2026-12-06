package com.clevertap.android.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: CTInboxStyleConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new a();
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2506b;
    private String c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2507e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String[] l;
    private String m;

    /* JADX INFO: compiled from: CTInboxStyleConfig.java */
    class a implements Parcelable.Creator<i> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i createFromParcel(Parcel parcel) {
            return new i(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i[] newArray(int i) {
            return new i[i];
        }
    }

    public i() {
        this.d = "#FFFFFF";
        this.f2507e = "App Inbox";
        this.f = "#333333";
        this.c = "#D3D4DA";
        this.a = "#333333";
        this.i = "#1C84FE";
        this.m = "#808080";
        this.j = "#1C84FE";
        this.k = "#FFFFFF";
        this.l = new String[0];
        this.g = "No Message(s) to show";
        this.h = "#000000";
        this.f2506b = "ALL";
    }

    public void A(String str) {
        this.m = str;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.f2506b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f2507e;
    }

    public String f() {
        return this.f;
    }

    public String g() {
        return this.g;
    }

    public String h() {
        return this.h;
    }

    public String i() {
        return this.i;
    }

    public String j() {
        return this.j;
    }

    public String k() {
        return this.k;
    }

    public ArrayList<String> l() {
        return this.l == null ? new ArrayList<>() : new ArrayList<>(Arrays.asList(this.l));
    }

    public String m() {
        return this.m;
    }

    public boolean n() {
        String[] strArr = this.l;
        return strArr != null && strArr.length > 0;
    }

    public void o(String str) {
        this.a = str;
    }

    public void p(String str) {
        this.c = str;
    }

    public void q(String str) {
        this.d = str;
    }

    public void r(String str) {
        this.f2507e = str;
    }

    public void s(String str) {
        this.f = str;
    }

    public void t(String str) {
        this.g = str;
    }

    public void u(String str) {
        this.h = str;
    }

    public void v(String str) {
        this.i = str;
    }

    public void w(String str) {
        this.j = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.d);
        parcel.writeString(this.f2507e);
        parcel.writeString(this.f);
        parcel.writeString(this.c);
        parcel.writeStringArray(this.l);
        parcel.writeString(this.a);
        parcel.writeString(this.i);
        parcel.writeString(this.m);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.f2506b);
    }

    public void y(String str) {
        this.k = str;
    }

    public void z(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        if (arrayList.size() > 2) {
            arrayList = new ArrayList<>(arrayList.subList(0, 2));
        }
        this.l = (String[]) arrayList.toArray(new String[0]);
    }

    i(i iVar) {
        this.d = iVar.d;
        this.f2507e = iVar.f2507e;
        this.f = iVar.f;
        this.c = iVar.c;
        this.a = iVar.a;
        this.i = iVar.i;
        this.m = iVar.m;
        this.j = iVar.j;
        this.k = iVar.k;
        String[] strArr = iVar.l;
        this.l = strArr == null ? new String[0] : (String[]) Arrays.copyOf(strArr, strArr.length);
        this.g = iVar.g;
        this.h = iVar.h;
        this.f2506b = iVar.f2506b;
    }

    protected i(Parcel parcel) {
        this.d = parcel.readString();
        this.f2507e = parcel.readString();
        this.f = parcel.readString();
        this.c = parcel.readString();
        this.l = parcel.createStringArray();
        this.a = parcel.readString();
        this.i = parcel.readString();
        this.m = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.f2506b = parcel.readString();
    }
}
