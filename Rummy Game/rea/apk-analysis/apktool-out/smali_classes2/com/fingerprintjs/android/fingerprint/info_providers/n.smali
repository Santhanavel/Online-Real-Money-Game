.class public final Lcom/fingerprintjs/android/fingerprint/info_providers/n;
.super Ljava/lang/Object;
.source "DeviceSecurityInfoProvider.kt"


# direct methods
.method public static final synthetic a(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/n;->b(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static final b(I)Ljava/lang/String;
    .locals 1

    if-eqz p0, :cond_4

    const/4 v0, 0x1

    if-eq p0, v0, :cond_3

    const/4 v0, 0x2

    if-eq p0, v0, :cond_2

    const/4 v0, 0x3

    if-eq p0, v0, :cond_1

    const/4 v0, 0x5

    if-eq p0, v0, :cond_0

    const-string p0, ""

    goto :goto_0

    :cond_0
    const-string p0, "active_per_user"

    goto :goto_0

    :cond_1
    const-string p0, "active"

    goto :goto_0

    :cond_2
    const-string p0, "activating"

    goto :goto_0

    :cond_3
    const-string p0, "inactive"

    goto :goto_0

    :cond_4
    const-string p0, "unsupported"

    :goto_0
    return-object p0
.end method
