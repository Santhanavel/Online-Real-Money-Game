package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes2.dex */
final class e0 extends a {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4296b;
    private final String c;

    e0(int i, String str, String str2) {
        this.a = i;
        this.f4296b = str;
        this.c = str2;
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final String a() {
        return this.c;
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final int c() {
        return this.a;
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final String d() {
        return this.f4296b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.a == aVar.c() && ((str = this.f4296b) != null ? str.equals(aVar.d()) : aVar.d() == null)) {
                String str2 = this.c;
                String strA = aVar.a();
                if (str2 != null ? str2.equals(strA) : strA == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (this.a ^ 1000003) * 1000003;
        String str = this.f4296b;
        int iHashCode = (i ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        int i = this.a;
        String str = this.f4296b;
        String str2 = this.c;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str2).length());
        sb.append("AssetPackLocation{packStorageMethod=");
        sb.append(i);
        sb.append(", path=");
        sb.append(str);
        sb.append(", assetsPath=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }
}
