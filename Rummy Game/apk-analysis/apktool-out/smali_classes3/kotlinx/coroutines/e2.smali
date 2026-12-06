.class final synthetic Lkotlinx/coroutines/e2;
.super Ljava/lang/Object;
.source "Job.kt"


# direct methods
.method public static final a(Lkotlinx/coroutines/z1;)Lkotlinx/coroutines/z;
    .locals 1

    .line 1
    new-instance v0, Lkotlinx/coroutines/b2;

    invoke-direct {v0, p0}, Lkotlinx/coroutines/b2;-><init>(Lkotlinx/coroutines/z1;)V

    return-object v0
.end method

.method public static synthetic b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/z;
    .locals 0

    and-int/lit8 p1, p1, 0x1

    if-eqz p1, :cond_0

    const/4 p0, 0x0

    .line 1
    :cond_0
    invoke-static {p0}, Lkotlinx/coroutines/c2;->a(Lkotlinx/coroutines/z1;)Lkotlinx/coroutines/z;

    move-result-object p0

    return-object p0
.end method

.method public static final c(Lkotlin/t/g;Ljava/util/concurrent/CancellationException;)V
    .locals 1

    .line 1
    sget-object v0, Lkotlinx/coroutines/z1;->Q:Lkotlinx/coroutines/z1$b;

    invoke-interface {p0, v0}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p0

    check-cast p0, Lkotlinx/coroutines/z1;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0, p1}, Lkotlinx/coroutines/z1;->b(Ljava/util/concurrent/CancellationException;)V

    :goto_0
    return-void
.end method

.method public static final d(Lkotlinx/coroutines/z1;Lkotlinx/coroutines/f1;)Lkotlinx/coroutines/f1;
    .locals 1

    .line 1
    new-instance v0, Lkotlinx/coroutines/h1;

    invoke-direct {v0, p1}, Lkotlinx/coroutines/h1;-><init>(Lkotlinx/coroutines/f1;)V

    invoke-interface {p0, v0}, Lkotlinx/coroutines/z1;->x(Lkotlin/u/c/l;)Lkotlinx/coroutines/f1;

    move-result-object p0

    return-object p0
.end method

.method public static final e(Lkotlin/t/g;)V
    .locals 1

    .line 1
    sget-object v0, Lkotlinx/coroutines/z1;->Q:Lkotlinx/coroutines/z1$b;

    invoke-interface {p0, v0}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p0

    check-cast p0, Lkotlinx/coroutines/z1;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lkotlinx/coroutines/c2;->g(Lkotlinx/coroutines/z1;)V

    :goto_0
    return-void
.end method

.method public static final f(Lkotlinx/coroutines/z1;)V
    .locals 1

    .line 1
    invoke-interface {p0}, Lkotlinx/coroutines/z1;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-interface {p0}, Lkotlinx/coroutines/z1;->p()Ljava/util/concurrent/CancellationException;

    move-result-object p0

    throw p0
.end method
