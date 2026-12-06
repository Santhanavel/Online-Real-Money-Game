.class public Lcom/google/android/gms/location/a;
.super Lcom/google/android/gms/common/api/c;
.source "com.google.android.gms:play-services-location@@18.0.0"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/android/gms/common/api/c<",
        "Lcom/google/android/gms/common/api/a$d$c;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param

    .line 1
    sget-object v0, Lcom/google/android/gms/location/d;->a:Lcom/google/android/gms/common/api/a;

    sget-object v1, Lcom/google/android/gms/common/api/a$d;->F:Lcom/google/android/gms/common/api/a$d$c;

    new-instance v2, Lcom/google/android/gms/common/api/internal/a;

    invoke-direct {v2}, Lcom/google/android/gms/common/api/internal/a;-><init>()V

    invoke-direct {p0, p1, v0, v1, v2}, Lcom/google/android/gms/common/api/c;-><init>(Landroid/content/Context;Lcom/google/android/gms/common/api/a;Lcom/google/android/gms/common/api/a$d;Lcom/google/android/gms/common/api/internal/r;)V

    return-void
.end method

.method private final z(Lp1/c/a/c/b/i/u;Lcom/google/android/gms/location/b;Landroid/os/Looper;Lcom/google/android/gms/location/n;I)Lcom/google/android/gms/tasks/Task;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/c/a/c/b/i/u;",
            "Lcom/google/android/gms/location/b;",
            "Landroid/os/Looper;",
            "Lcom/google/android/gms/location/n;",
            "I)",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p3}, Lp1/c/a/c/b/i/z;->a(Landroid/os/Looper;)Landroid/os/Looper;

    move-result-object p3

    const-class v0, Lcom/google/android/gms/location/b;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {p2, p3, v0}, Lcom/google/android/gms/common/api/internal/k;->a(Ljava/lang/Object;Landroid/os/Looper;Ljava/lang/String;)Lcom/google/android/gms/common/api/internal/j;

    move-result-object p3

    .line 3
    new-instance v0, Lcom/google/android/gms/location/k;

    invoke-direct {v0, p0, p3}, Lcom/google/android/gms/location/k;-><init>(Lcom/google/android/gms/location/a;Lcom/google/android/gms/common/api/internal/j;)V

    new-instance v8, Lcom/google/android/gms/location/j;

    move-object v1, v8

    move-object v2, p0

    move-object v3, v0

    move-object v4, p2

    move-object v5, p4

    move-object v6, p1

    move-object v7, p3

    .line 4
    invoke-direct/range {v1 .. v7}, Lcom/google/android/gms/location/j;-><init>(Lcom/google/android/gms/location/a;Lcom/google/android/gms/location/p;Lcom/google/android/gms/location/b;Lcom/google/android/gms/location/n;Lp1/c/a/c/b/i/u;Lcom/google/android/gms/common/api/internal/j;)V

    .line 5
    invoke-static {}, Lcom/google/android/gms/common/api/internal/o;->a()Lcom/google/android/gms/common/api/internal/o$a;

    move-result-object p1

    .line 6
    invoke-virtual {p1, v8}, Lcom/google/android/gms/common/api/internal/o$a;->b(Lcom/google/android/gms/common/api/internal/p;)Lcom/google/android/gms/common/api/internal/o$a;

    .line 7
    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/api/internal/o$a;->d(Lcom/google/android/gms/common/api/internal/p;)Lcom/google/android/gms/common/api/internal/o$a;

    .line 8
    invoke-virtual {p1, p3}, Lcom/google/android/gms/common/api/internal/o$a;->e(Lcom/google/android/gms/common/api/internal/j;)Lcom/google/android/gms/common/api/internal/o$a;

    .line 9
    invoke-virtual {p1, p5}, Lcom/google/android/gms/common/api/internal/o$a;->c(I)Lcom/google/android/gms/common/api/internal/o$a;

    .line 10
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/internal/o$a;->a()Lcom/google/android/gms/common/api/internal/o;

    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/google/android/gms/common/api/c;->g(Lcom/google/android/gms/common/api/internal/o;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public u()Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Landroid/location/Location;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/google/android/gms/common/api/internal/t;->a()Lcom/google/android/gms/common/api/internal/t$a;

    move-result-object v0

    new-instance v1, Lcom/google/android/gms/location/p0;

    invoke-direct {v1, p0}, Lcom/google/android/gms/location/p0;-><init>(Lcom/google/android/gms/location/a;)V

    .line 2
    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/t$a;->b(Lcom/google/android/gms/common/api/internal/p;)Lcom/google/android/gms/common/api/internal/t$a;

    const/16 v1, 0x96e

    .line 3
    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/t$a;->e(I)Lcom/google/android/gms/common/api/internal/t$a;

    .line 4
    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/t$a;->a()Lcom/google/android/gms/common/api/internal/t;

    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/google/android/gms/common/api/c;->f(Lcom/google/android/gms/common/api/internal/t;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    return-object v0
.end method

.method public v(Lcom/google/android/gms/location/b;)Lcom/google/android/gms/tasks/Task;
    .locals 1
    .param p1    # Lcom/google/android/gms/location/b;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/location/b;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    const-class v0, Lcom/google/android/gms/location/b;

    .line 1
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/google/android/gms/common/api/internal/k;->b(Ljava/lang/Object;Ljava/lang/String;)Lcom/google/android/gms/common/api/internal/j$a;

    move-result-object p1

    .line 2
    invoke-virtual {p0, p1}, Lcom/google/android/gms/common/api/c;->h(Lcom/google/android/gms/common/api/internal/j$a;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    .line 3
    invoke-static {p1}, Lcom/google/android/gms/common/api/internal/u;->c(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method public w(Lcom/google/android/gms/location/LocationRequest;Lcom/google/android/gms/location/b;Landroid/os/Looper;)Lcom/google/android/gms/tasks/Task;
    .locals 7
    .param p1    # Lcom/google/android/gms/location/LocationRequest;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/gms/location/b;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .param p3    # Landroid/os/Looper;
        .annotation build Landroidx/annotation/RecentlyNonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/RecentlyNonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/location/LocationRequest;",
            "Lcom/google/android/gms/location/b;",
            "Landroid/os/Looper;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-static {v0, p1}, Lp1/c/a/c/b/i/u;->G(Ljava/lang/String;Lcom/google/android/gms/location/LocationRequest;)Lp1/c/a/c/b/i/u;

    move-result-object v2

    const/4 v5, 0x0

    const/16 v6, 0x984

    move-object v1, p0

    move-object v3, p2

    move-object v4, p3

    .line 2
    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/location/a;->z(Lp1/c/a/c/b/i/u;Lcom/google/android/gms/location/b;Landroid/os/Looper;Lcom/google/android/gms/location/n;I)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method final synthetic x(Lcom/google/android/gms/location/p;Lcom/google/android/gms/location/b;Lcom/google/android/gms/location/n;Lp1/c/a/c/b/i/u;Lcom/google/android/gms/common/api/internal/j;Lp1/c/a/c/b/i/s;Lcom/google/android/gms/tasks/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lcom/google/android/gms/location/m;

    new-instance v1, Lcom/google/android/gms/location/q0;

    .line 1
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/google/android/gms/location/q0;-><init>(Lcom/google/android/gms/location/a;Lcom/google/android/gms/location/p;Lcom/google/android/gms/location/b;Lcom/google/android/gms/location/n;)V

    invoke-direct {v0, p7, v1}, Lcom/google/android/gms/location/m;-><init>(Lcom/google/android/gms/tasks/f;Lcom/google/android/gms/location/n;)V

    .line 2
    invoke-virtual {p0}, Lcom/google/android/gms/common/api/c;->n()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Lp1/c/a/c/b/i/u;->H(Ljava/lang/String;)Lp1/c/a/c/b/i/u;

    .line 3
    invoke-virtual {p6, p4, p5, v0}, Lp1/c/a/c/b/i/s;->r0(Lp1/c/a/c/b/i/u;Lcom/google/android/gms/common/api/internal/j;Lp1/c/a/c/b/i/f;)V

    return-void
.end method

.method final synthetic y(Lp1/c/a/c/b/i/s;Lcom/google/android/gms/tasks/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/common/api/c;->n()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lp1/c/a/c/b/i/s;->u0(Ljava/lang/String;)Landroid/location/Location;

    move-result-object p1

    .line 2
    invoke-virtual {p2, p1}, Lcom/google/android/gms/tasks/f;->c(Ljava/lang/Object;)V

    return-void
.end method
