.class public abstract Lp1/c/a/c/b/i/e;
.super Lp1/c/a/c/b/i/t;
.source "com.google.android.gms:play-services-location@@18.0.0"

# interfaces
.implements Lp1/c/a/c/b/i/f;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.location.internal.IFusedLocationProviderCallback"

    .line 1
    invoke-direct {p0, v0}, Lp1/c/a/c/b/i/t;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected final j(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    const/4 p3, 0x1

    if-eq p1, p3, :cond_1

    const/4 p2, 0x2

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    return p1

    .line 1
    :cond_0
    invoke-interface {p0}, Lp1/c/a/c/b/i/f;->E()V

    goto :goto_0

    .line 2
    :cond_1
    sget-object p1, Lp1/c/a/c/b/i/b;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lp1/c/a/c/b/i/a0;->b(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lp1/c/a/c/b/i/b;

    .line 3
    invoke-interface {p0, p1}, Lp1/c/a/c/b/i/f;->F1(Lp1/c/a/c/b/i/b;)V

    :goto_0
    return p3
.end method
