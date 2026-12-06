.class public Lcom/google/android/gms/tasks/f;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-tasks@@18.0.1"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final a:Lcom/google/android/gms/tasks/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/tasks/g0<",
            "TTResult;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/android/gms/tasks/g0;

    invoke-direct {v0}, Lcom/google/android/gms/tasks/g0;-><init>()V

    iput-object v0, p0, Lcom/google/android/gms/tasks/f;->a:Lcom/google/android/gms/tasks/g0;

    return-void
.end method


# virtual methods
.method public a()Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "TTResult;>;"
        }
    .end annotation

    iget-object v0, p0, Lcom/google/android/gms/tasks/f;->a:Lcom/google/android/gms/tasks/g0;

    return-object v0
.end method

.method public b(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/tasks/f;->a:Lcom/google/android/gms/tasks/g0;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/tasks/g0;->u(Ljava/lang/Exception;)V

    return-void
.end method

.method public c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTResult;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/tasks/f;->a:Lcom/google/android/gms/tasks/g0;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/tasks/g0;->v(Ljava/lang/Object;)V

    return-void
.end method

.method public d(Ljava/lang/Exception;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/tasks/f;->a:Lcom/google/android/gms/tasks/g0;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/tasks/g0;->x(Ljava/lang/Exception;)Z

    move-result p1

    return p1
.end method

.method public e(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTResult;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/tasks/f;->a:Lcom/google/android/gms/tasks/g0;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/tasks/g0;->y(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method
