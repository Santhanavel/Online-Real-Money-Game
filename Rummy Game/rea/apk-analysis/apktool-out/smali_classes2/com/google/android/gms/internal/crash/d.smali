.class public final Lcom/google/android/gms/internal/crash/d;
.super Lcom/google/android/gms/internal/crash/c;


# instance fields
.field private final d:Ljava/lang/String;

.field private final e:J

.field private final f:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/google/firebase/crash/FirebaseCrash$a;Ljava/lang/String;JLandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/crash/c;-><init>(Landroid/content/Context;Lcom/google/firebase/crash/FirebaseCrash$a;)V

    .line 2
    iput-object p3, p0, Lcom/google/android/gms/internal/crash/d;->d:Ljava/lang/String;

    .line 3
    iput-wide p4, p0, Lcom/google/android/gms/internal/crash/d;->e:J

    .line 4
    iput-object p6, p0, Lcom/google/android/gms/internal/crash/d;->f:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method protected final a()Ljava/lang/String;
    .locals 1

    const-string v0, "Failed to log analytics event"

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
    iget-object v0, p0, Lcom/google/android/gms/internal/crash/d;->d:Ljava/lang/String;

    iget-wide v1, p0, Lcom/google/android/gms/internal/crash/d;->e:J

    iget-object v3, p0, Lcom/google/android/gms/internal/crash/d;->f:Landroid/os/Bundle;

    invoke-interface {p1, v0, v1, v2, v3}, Lcom/google/android/gms/internal/crash/k;->o1(Ljava/lang/String;JLandroid/os/Bundle;)V

    return-void
.end method

.method protected final d()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
