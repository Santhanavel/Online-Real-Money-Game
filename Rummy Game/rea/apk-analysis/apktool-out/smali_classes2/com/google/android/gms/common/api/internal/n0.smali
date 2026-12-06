.class final Lcom/google/android/gms/common/api/internal/n0;
.super Lp1/c/a/c/e/b/d;
.source "com.google.android.gms:play-services-base@@18.0.1"


# instance fields
.field private final a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/google/android/gms/common/api/internal/s0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/android/gms/common/api/internal/s0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lp1/c/a/c/e/b/d;-><init>()V

    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 2
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/google/android/gms/common/api/internal/n0;->a:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method public final U(Lp1/c/a/c/e/b/l;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/n0;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/common/api/internal/s0;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {v0}, Lcom/google/android/gms/common/api/internal/s0;->u(Lcom/google/android/gms/common/api/internal/s0;)Lcom/google/android/gms/common/api/internal/b1;

    move-result-object v1

    new-instance v2, Lcom/google/android/gms/common/api/internal/m0;

    invoke-direct {v2, p0, v0, v0, p1}, Lcom/google/android/gms/common/api/internal/m0;-><init>(Lcom/google/android/gms/common/api/internal/n0;Lcom/google/android/gms/common/api/internal/y0;Lcom/google/android/gms/common/api/internal/s0;Lp1/c/a/c/e/b/l;)V

    .line 2
    invoke-virtual {v1, v2}, Lcom/google/android/gms/common/api/internal/b1;->q(Lcom/google/android/gms/common/api/internal/z0;)V

    return-void
.end method
