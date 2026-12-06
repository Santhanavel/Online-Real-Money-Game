package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import android.content.Intent;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class c extends a {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4414b;
    private final int c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4415e;
    private final List<String> f;
    private final List<String> g;
    private final PendingIntent h;
    private final List<Intent> i;

    c(int i, int i2, int i3, long j, long j2, List<String> list, List<String> list2, PendingIntent pendingIntent, List<Intent> list3) {
        this.a = i;
        this.f4414b = i2;
        this.c = i3;
        this.d = j;
        this.f4415e = j2;
        this.f = list;
        this.g = list2;
        this.h = pendingIntent;
        this.i = list3;
    }

    @Override // com.google.android.play.core.splitinstall.a
    final List<String> a() {
        return this.f;
    }

    @Override // com.google.android.play.core.splitinstall.a
    final List<String> b() {
        return this.g;
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final long c() {
        return this.d;
    }

    @Override // com.google.android.play.core.splitinstall.a
    final List<Intent> d() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        List<String> list;
        List<String> list2;
        PendingIntent pendingIntent;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.a == aVar.h() && this.f4414b == aVar.i() && this.c == aVar.f() && this.d == aVar.c() && this.f4415e == aVar.j() && ((list = this.f) != null ? list.equals(aVar.a()) : aVar.a() == null) && ((list2 = this.g) != null ? list2.equals(aVar.b()) : aVar.b() == null) && ((pendingIntent = this.h) != null ? pendingIntent.equals(aVar.g()) : aVar.g() == null)) {
                List<Intent> list3 = this.i;
                List<Intent> listD = aVar.d();
                if (list3 != null ? list3.equals(listD) : listD == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final int f() {
        return this.c;
    }

    @Override // com.google.android.play.core.splitinstall.a
    @Deprecated
    public final PendingIntent g() {
        return this.h;
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final int h() {
        return this.a;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = this.f4414b;
        int i3 = this.c;
        long j = this.d;
        long j2 = this.f4415e;
        int i4 = (((((((((i ^ 1000003) * 1000003) ^ i2) * 1000003) ^ i3) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        List<String> list = this.f;
        int iHashCode = (i4 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List<String> list2 = this.g;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PendingIntent pendingIntent = this.h;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 1000003;
        List<Intent> list3 = this.i;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final int i() {
        return this.f4414b;
    }

    @Override // com.google.android.play.core.splitinstall.a
    public final long j() {
        return this.f4415e;
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.f4414b;
        int i3 = this.c;
        long j = this.d;
        long j2 = this.f4415e;
        String strValueOf = String.valueOf(this.f);
        String strValueOf2 = String.valueOf(this.g);
        String strValueOf3 = String.valueOf(this.h);
        String strValueOf4 = String.valueOf(this.i);
        int length = String.valueOf(strValueOf).length();
        int length2 = String.valueOf(strValueOf2).length();
        StringBuilder sb = new StringBuilder(length + 251 + length2 + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length());
        sb.append("SplitInstallSessionState{sessionId=");
        sb.append(i);
        sb.append(", status=");
        sb.append(i2);
        sb.append(", errorCode=");
        sb.append(i3);
        sb.append(", bytesDownloaded=");
        sb.append(j);
        sb.append(", totalBytesToDownload=");
        sb.append(j2);
        sb.append(", moduleNamesNullable=");
        sb.append(strValueOf);
        sb.append(", languagesNullable=");
        sb.append(strValueOf2);
        sb.append(", resolutionIntent=");
        sb.append(strValueOf3);
        sb.append(", splitFileIntents=");
        sb.append(strValueOf4);
        sb.append("}");
        return sb.toString();
    }
}
