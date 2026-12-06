.class public Lcom/google/firebase/dynamiclinks/internal/f;
.super Lcom/google/android/gms/common/internal/h;
.source "DynamicLinksClient.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/common/internal/h<",
        "Lcom/google/firebase/dynamiclinks/internal/i;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lcom/google/android/gms/common/internal/e;Lcom/google/android/gms/common/api/d$b;Lcom/google/android/gms/common/api/d$c;)V
    .locals 7

    const/16 v3, 0x83

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/google/android/gms/common/internal/h;-><init>(Landroid/content/Context;Landroid/os/Looper;ILcom/google/android/gms/common/internal/e;Lcom/google/android/gms/common/api/d$b;Lcom/google/android/gms/common/api/d$c;)V

    return-void
.end method


# virtual methods
.method protected I()Ljava/lang/String;
    .locals 1

    const-string v0, "com.google.firebase.dynamiclinks.internal.IDynamicLinksService"

    return-object v0
.end method

.method protected J()Ljava/lang/String;
    .locals 1

    const-string v0, "com.google.firebase.dynamiclinks.service.START"

    return-object v0
.end method

.method public W()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public m()I
    .locals 1

    const v0, 0xbdfcb8

    return v0
.end method

.method protected q0(Landroid/os/IBinder;)Lcom/google/firebase/dynamiclinks/internal/i;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/google/firebase/dynamiclinks/internal/i$a;->j(Landroid/os/IBinder;)Lcom/google/firebase/dynamiclinks/internal/i;

    move-result-object p1

    return-object p1
.end method

.method r0(Lcom/google/firebase/dynamiclinks/internal/h$a;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/google/android/gms/common/internal/c;->H()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/google/firebase/dynamiclinks/internal/i;

    invoke-interface {v0, p1, p2}, Lcom/google/firebase/dynamiclinks/internal/i;->v(Lcom/google/firebase/dynamiclinks/internal/h;Landroid/os/Bundle;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method s0(Lcom/google/firebase/dynamiclinks/internal/h$a;Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/google/android/gms/common/internal/c;->H()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lcom/google/firebase/dynamiclinks/internal/i;

    invoke-interface {v0, p1, p2}, Lcom/google/firebase/dynamiclinks/internal/i;->Z0(Lcom/google/firebase/dynamiclinks/internal/h;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method protected bridge synthetic w(Landroid/os/IBinder;)Landroid/os/IInterface;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/firebase/dynamiclinks/internal/f;->q0(Landroid/os/IBinder;)Lcom/google/firebase/dynamiclinks/internal/i;

    move-result-object p1

    return-object p1
.end method
