.class public final Lcom/google/android/gms/internal/crash/e;
.super Lcom/google/android/gms/internal/crash/c;


# instance fields
.field private final d:Ljava/lang/Throwable;

.field private final e:Lcom/google/android/gms/internal/crash/n;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/google/firebase/crash/FirebaseCrash$a;Ljava/lang/Throwable;Lcom/google/android/gms/internal/crash/n;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/crash/c;-><init>(Landroid/content/Context;Lcom/google/firebase/crash/FirebaseCrash$a;)V

    .line 2
    iput-object p3, p0, Lcom/google/android/gms/internal/crash/e;->d:Ljava/lang/Throwable;

    .line 3
    iput-object p4, p0, Lcom/google/android/gms/internal/crash/e;->e:Lcom/google/android/gms/internal/crash/n;

    return-void
.end method


# virtual methods
.method protected final a()Ljava/lang/String;
    .locals 1

    const-string v0, "Failed to report uncaught exception"

    return-object v0
.end method

.method protected final c(Lcom/google/android/gms/internal/crash/k;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/crash/e;->e:Lcom/google/android/gms/internal/crash/n;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    .line 2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {v0, v1, v2, v3}, Lcom/google/android/gms/internal/crash/n;->b(ZJ)V

    const-wide/16 v0, 0xc8

    .line 3
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 4
    :catch_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Failed to wait for analytics event to be logged"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 5
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/google/android/gms/internal/crash/e;->d:Ljava/lang/Throwable;

    invoke-static {v0}, Lcom/google/android/gms/dynamic/b;->x(Ljava/lang/Object;)Lcom/google/android/gms/dynamic/a;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/crash/k;->J0(Lcom/google/android/gms/dynamic/a;)V

    return-void
.end method

.method protected final d()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
