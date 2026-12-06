package com.google.android.play.core.assetpacks;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class g0 extends b {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, AssetPackState> f4308b;

    g0(long j, Map<String, AssetPackState> map) {
        this.a = j;
        this.f4308b = map;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final Map<String, AssetPackState> e() {
        return this.f4308b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.a == bVar.f() && this.f4308b.equals(bVar.e())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.assetpacks.b
    public final long f() {
        return this.a;
    }

    public final int hashCode() {
        long j = this.a;
        return this.f4308b.hashCode() ^ ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003);
    }

    public final String toString() {
        long j = this.a;
        String strValueOf = String.valueOf(this.f4308b);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 61);
        sb.append("AssetPackStates{totalBytes=");
        sb.append(j);
        sb.append(", packStates=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }
}
