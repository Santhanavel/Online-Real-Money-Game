.class public Lcom/google/android/gms/common/internal/q;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-base@@18.0.1"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/gms/common/internal/q$a;
    }
.end annotation


# static fields
.field private static final a:Lcom/google/android/gms/common/internal/u0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/gms/common/internal/q0;

    invoke-direct {v0}, Lcom/google/android/gms/common/internal/q0;-><init>()V

    sput-object v0, Lcom/google/android/gms/common/internal/q;->a:Lcom/google/android/gms/common/internal/u0;

    return-void
.end method

.method public static a(Lcom/google/android/gms/common/api/e;Lcom/google/android/gms/common/api/h;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Lcom/google/android/gms/common/api/i;",
            "T:",
            "Lcom/google/android/gms/common/api/h<",
            "TR;>;>(",
            "Lcom/google/android/gms/common/api/e<",
            "TR;>;TT;)",
            "Lcom/google/android/gms/tasks/Task<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/gms/common/internal/s0;

    invoke-direct {v0, p1}, Lcom/google/android/gms/common/internal/s0;-><init>(Lcom/google/android/gms/common/api/h;)V

    invoke-static {p0, v0}, Lcom/google/android/gms/common/internal/q;->b(Lcom/google/android/gms/common/api/e;Lcom/google/android/gms/common/internal/q$a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method

.method public static b(Lcom/google/android/gms/common/api/e;Lcom/google/android/gms/common/internal/q$a;)Lcom/google/android/gms/tasks/Task;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Lcom/google/android/gms/common/api/i;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/android/gms/common/api/e<",
            "TR;>;",
            "Lcom/google/android/gms/common/internal/q$a<",
            "TR;TT;>;)",
            "Lcom/google/android/gms/tasks/Task<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/google/android/gms/common/internal/q;->a:Lcom/google/android/gms/common/internal/u0;

    new-instance v1, Lcom/google/android/gms/tasks/f;

    invoke-direct {v1}, Lcom/google/android/gms/tasks/f;-><init>()V

    new-instance v2, Lcom/google/android/gms/common/internal/r0;

    invoke-direct {v2, p0, v1, p1, v0}, Lcom/google/android/gms/common/internal/r0;-><init>(Lcom/google/android/gms/common/api/e;Lcom/google/android/gms/tasks/f;Lcom/google/android/gms/common/internal/q$a;Lcom/google/android/gms/common/internal/u0;)V

    .line 2
    invoke-virtual {p0, v2}, Lcom/google/android/gms/common/api/e;->b(Lcom/google/android/gms/common/api/e$a;)V

    .line 3
    invoke-virtual {v1}, Lcom/google/android/gms/tasks/f;->a()Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method

.method public static c(Lcom/google/android/gms/common/api/e;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R::",
            "Lcom/google/android/gms/common/api/i;",
            ">(",
            "Lcom/google/android/gms/common/api/e<",
            "TR;>;)",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/gms/common/internal/t0;

    invoke-direct {v0}, Lcom/google/android/gms/common/internal/t0;-><init>()V

    invoke-static {p0, v0}, Lcom/google/android/gms/common/internal/q;->b(Lcom/google/android/gms/common/api/e;Lcom/google/android/gms/common/internal/q$a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method
