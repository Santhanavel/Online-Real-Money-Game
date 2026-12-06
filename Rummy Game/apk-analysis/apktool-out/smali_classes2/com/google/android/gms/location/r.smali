.class public Lcom/google/android/gms/location/r;
.super Lp1/c/a/c/b/i/t;
.source "com.google.android.gms:play-services-location@@18.0.0"

# interfaces
.implements Lcom/google/android/gms/location/s;


# direct methods
.method public static k(Landroid/os/IBinder;)Lcom/google/android/gms/location/s;
    .locals 2

    const-string v0, "com.google.android.gms.location.IDeviceOrientationListener"

    .line 1
    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lcom/google/android/gms/location/s;

    if-eqz v1, :cond_0

    .line 3
    check-cast v0, Lcom/google/android/gms/location/s;

    return-object v0

    :cond_0
    new-instance v0, Lcom/google/android/gms/location/q;

    .line 4
    invoke-direct {v0, p0}, Lcom/google/android/gms/location/q;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method


# virtual methods
.method protected final j(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    const/4 p1, 0x0

    throw p1
.end method
