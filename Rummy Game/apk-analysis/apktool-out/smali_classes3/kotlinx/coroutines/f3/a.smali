.class public final Lkotlinx/coroutines/f3/a;
.super Ljava/lang/Object;
.source "Cancellable.kt"


# direct methods
.method private static final a(Lkotlin/t/d;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "*>;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Lkotlin/l;->a:Lkotlin/l$a;

    invoke-static {p1}, Lkotlin/m;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p0, v0}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    .line 2
    throw p1
.end method

.method public static final b(Lkotlin/t/d;Lkotlin/t/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;",
            "Lkotlin/t/d<",
            "*>;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    :try_start_0
    invoke-static {p0}, Lkotlin/coroutines/intrinsics/a;->c(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p0

    sget-object v1, Lkotlin/l;->a:Lkotlin/l$a;

    sget-object v1, Lkotlin/q;->a:Lkotlin/q;

    invoke-static {v1}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x2

    invoke-static {p0, v1, v0, v2, v0}, Lkotlinx/coroutines/internal/j;->c(Lkotlin/t/d;Ljava/lang/Object;Lkotlin/u/c/l;ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 2
    invoke-static {p1, p0}, Lkotlinx/coroutines/f3/a;->a(Lkotlin/t/d;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static final c(Lkotlin/u/c/l;Lkotlin/t/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/u/c/l<",
            "-",
            "Lkotlin/t/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/t/d<",
            "-TT;>;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    :try_start_0
    invoke-static {p0, p1}, Lkotlin/coroutines/intrinsics/a;->a(Lkotlin/u/c/l;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p0

    invoke-static {p0}, Lkotlin/coroutines/intrinsics/a;->c(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p0

    sget-object v1, Lkotlin/l;->a:Lkotlin/l$a;

    sget-object v1, Lkotlin/q;->a:Lkotlin/q;

    invoke-static {v1}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x2

    invoke-static {p0, v1, v0, v2, v0}, Lkotlinx/coroutines/internal/j;->c(Lkotlin/t/d;Ljava/lang/Object;Lkotlin/u/c/l;ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 2
    invoke-static {p1, p0}, Lkotlinx/coroutines/f3/a;->a(Lkotlin/t/d;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public static final d(Lkotlin/u/c/p;Ljava/lang/Object;Lkotlin/t/d;Lkotlin/u/c/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/u/c/p<",
            "-TR;-",
            "Lkotlin/t/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;TR;",
            "Lkotlin/t/d<",
            "-TT;>;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {p0, p1, p2}, Lkotlin/coroutines/intrinsics/a;->b(Lkotlin/u/c/p;Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p0

    invoke-static {p0}, Lkotlin/coroutines/intrinsics/a;->c(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p0

    sget-object p1, Lkotlin/l;->a:Lkotlin/l$a;

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    invoke-static {p1}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p0, p1, p3}, Lkotlinx/coroutines/internal/j;->b(Lkotlin/t/d;Ljava/lang/Object;Lkotlin/u/c/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 2
    invoke-static {p2, p0}, Lkotlinx/coroutines/f3/a;->a(Lkotlin/t/d;Ljava/lang/Throwable;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static synthetic e(Lkotlin/u/c/p;Ljava/lang/Object;Lkotlin/t/d;Lkotlin/u/c/l;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-static {p0, p1, p2, p3}, Lkotlinx/coroutines/f3/a;->d(Lkotlin/u/c/p;Ljava/lang/Object;Lkotlin/t/d;Lkotlin/u/c/l;)V

    return-void
.end method
