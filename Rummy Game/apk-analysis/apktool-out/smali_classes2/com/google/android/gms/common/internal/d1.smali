.class public abstract Lcom/google/android/gms/common/internal/d1;
.super Lp1/c/a/c/b/f/b;
.source "com.google.android.gms:play-services-basement@@18.0.0"

# interfaces
.implements Lcom/google/android/gms/common/internal/e1;


# direct methods
.method public static k(Landroid/os/IBinder;)Lcom/google/android/gms/common/internal/e1;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    const-string v0, "com.google.android.gms.common.internal.IGoogleCertificatesApi"

    .line 1
    invoke-interface {p0, v0}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lcom/google/android/gms/common/internal/e1;

    if-eqz v1, :cond_1

    .line 3
    check-cast v0, Lcom/google/android/gms/common/internal/e1;

    return-object v0

    :cond_1
    new-instance v0, Lcom/google/android/gms/common/internal/c1;

    invoke-direct {v0, p0}, Lcom/google/android/gms/common/internal/c1;-><init>(Landroid/os/IBinder;)V

    return-object v0
.end method
