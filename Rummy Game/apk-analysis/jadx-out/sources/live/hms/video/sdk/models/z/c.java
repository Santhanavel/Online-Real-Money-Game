package live.hms.video.sdk.models.z;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: PermissionsParams.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    @SerializedName("endRoom")
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("removeOthers")
    private final boolean f6461b;

    @SerializedName("unmute")
    private final boolean c;

    @SerializedName("mute")
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("changeRole")
    private final boolean f6462e;

    @SerializedName("changeRoleForce")
    private final boolean f;

    @SerializedName("recording")
    private final boolean g;

    @SerializedName("streaming")
    private final boolean h;

    public c() {
        this(false, false, false, false, false, false, false, false, 255, null);
    }

    public c(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.a = z;
        this.f6461b = z2;
        this.c = z3;
        this.d = z4;
        this.f6462e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
    }

    public final boolean a() {
        return this.f6462e;
    }

    public final boolean b() {
        return this.f;
    }

    public final boolean c() {
        return this.a;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.f6461b == cVar.f6461b && this.c == cVar.c && this.d == cVar.d && this.f6462e == cVar.f6462e && this.f == cVar.f && this.g == cVar.g && this.h == cVar.h;
    }

    public final boolean f() {
        return this.f6461b;
    }

    public final boolean g() {
        return this.h;
    }

    public final boolean h() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.f6461b;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i2 = (i + r2) * 31;
        boolean z3 = this.c;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i3 = (i2 + r3) * 31;
        boolean z4 = this.d;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int i4 = (i3 + r4) * 31;
        boolean z5 = this.f6462e;
        ?? r5 = z5;
        if (z5) {
            r5 = 1;
        }
        int i5 = (i4 + r5) * 31;
        boolean z6 = this.f;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i6 = (i5 + r6) * 31;
        boolean z7 = this.g;
        ?? r7 = z7;
        if (z7) {
            r7 = 1;
        }
        int i7 = (i6 + r7) * 31;
        boolean z8 = this.h;
        return i7 + (z8 ? 1 : z8);
    }

    public String toString() {
        return "PermissionsParams(endRoom=" + this.a + ", removeOthers=" + this.f6461b + ", unmute=" + this.c + ", mute=" + this.d + ", changeRole=" + this.f6462e + ", changeRoleForce=" + this.f + ", recording=" + this.g + ", streaming=" + this.h + ')';
    }

    public /* synthetic */ c(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i, kotlin.u.d.g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? false : z6, (i & 64) != 0 ? false : z7, (i & 128) == 0 ? z8 : false);
    }
}
