.class public final Lcom/google/android/gms/internal/crash/n;
.super Ljava/lang/Object;


# instance fields
.field private final a:Lcom/google/firebase/analytics/a/a;


# direct methods
.method public constructor <init>(Lcom/google/firebase/analytics/a/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/android/gms/internal/crash/n;->a:Lcom/google/firebase/analytics/a/a;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/util/concurrent/ExecutorService;Lcom/google/firebase/crash/FirebaseCrash$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/crash/n;->a:Lcom/google/firebase/analytics/a/a;

    new-instance v1, Lcom/google/android/gms/internal/crash/o;

    invoke-direct {v1, p1, p2, p3}, Lcom/google/android/gms/internal/crash/o;-><init>(Landroid/content/Context;Ljava/util/concurrent/ExecutorService;Lcom/google/firebase/crash/FirebaseCrash$a;)V

    const-string p1, "crash"

    invoke-interface {v0, p1, v1}, Lcom/google/firebase/analytics/a/a;->g(Ljava/lang/String;Lcom/google/firebase/analytics/a/a$b;)Lcom/google/firebase/analytics/a/a$a;

    return-void
.end method

.method public final b(ZJ)V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "fatal"

    .line 2
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    const-string p1, "timestamp"

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Landroid/os/Bundle;->putLong(Ljava/lang/String;J)V

    .line 4
    iget-object p1, p0, Lcom/google/android/gms/internal/crash/n;->a:Lcom/google/firebase/analytics/a/a;

    const-string p2, "crash"

    const-string p3, "_ae"

    invoke-interface {p1, p2, p3, v0}, Lcom/google/firebase/analytics/a/a;->c(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method
