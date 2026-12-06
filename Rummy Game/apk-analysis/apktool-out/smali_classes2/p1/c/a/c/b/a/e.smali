.class public abstract Lp1/c/a/c/b/a/e;
.super Lp1/c/a/c/b/a/b;
.source "com.google.android.gms:play-services-ads-identifier@@17.1.0"

# interfaces
.implements Lp1/c/a/c/b/a/f;


# direct methods
.method public static j(Landroid/os/IBinder;)Lp1/c/a/c/b/a/f;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    const-string v0, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService"

    .line 1
    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lp1/c/a/c/b/a/f;

    if-eqz v1, :cond_1

    .line 3
    check-cast v0, Lp1/c/a/c/b/a/f;

    return-object v0

    :cond_1
    new-instance v0, Lp1/c/a/c/b/a/d;

    .line 4
    invoke-direct {v0, p0}, Lp1/c/a/c/b/a/d;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method
