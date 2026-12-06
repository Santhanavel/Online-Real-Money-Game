.class public final Lkotlinx/coroutines/h0;
.super Ljava/lang/Object;
.source "CoroutineContext.kt"


# direct methods
.method private static final a(Lkotlin/t/g;)Lkotlin/t/g;
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, Lkotlinx/coroutines/h0$b;->a:Lkotlinx/coroutines/h0$b;

    invoke-interface {p0, v0, v1}, Lkotlin/t/g;->fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    return-object p0

    .line 2
    :cond_0
    sget-object v0, Lkotlin/t/h;->a:Lkotlin/t/h;

    sget-object v1, Lkotlinx/coroutines/h0$a;->a:Lkotlinx/coroutines/h0$a;

    invoke-interface {p0, v0, v1}, Lkotlin/t/g;->fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lkotlin/t/g;

    return-object p0
.end method

.method public static final b(Lkotlin/t/g;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lkotlinx/coroutines/r0;->c()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 2
    :cond_0
    sget-object v0, Lkotlinx/coroutines/m0;->b:Lkotlinx/coroutines/m0$a;

    invoke-interface {p0, v0}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v0

    check-cast v0, Lkotlinx/coroutines/m0;

    if-nez v0, :cond_1

    return-object v1

    .line 3
    :cond_1
    sget-object v1, Lkotlinx/coroutines/n0;->b:Lkotlinx/coroutines/n0$a;

    invoke-interface {p0, v1}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p0

    check-cast p0, Lkotlinx/coroutines/n0;

    const-string v1, "coroutine"

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lkotlinx/coroutines/n0;->N()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_3

    goto :goto_0

    :cond_3
    move-object v1, p0

    .line 4
    :goto_0
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x23

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lkotlinx/coroutines/m0;->N()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final c(Lkotlinx/coroutines/o0;Lkotlin/t/g;)Lkotlin/t/g;
    .locals 2

    .line 1
    invoke-interface {p0}, Lkotlinx/coroutines/o0;->j()Lkotlin/t/g;

    move-result-object p0

    invoke-static {p0}, Lkotlinx/coroutines/h0;->a(Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p0

    invoke-interface {p0, p1}, Lkotlin/t/g;->plus(Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p0

    .line 2
    invoke-static {}, Lkotlinx/coroutines/r0;->c()Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Lkotlinx/coroutines/m0;

    invoke-static {}, Lkotlinx/coroutines/r0;->b()Ljava/util/concurrent/atomic/AtomicLong;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    move-result-wide v0

    invoke-direct {p1, v0, v1}, Lkotlinx/coroutines/m0;-><init>(J)V

    invoke-interface {p0, p1}, Lkotlin/t/g;->plus(Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, p0

    .line 3
    :goto_0
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object v0

    if-eq p0, v0, :cond_1

    sget-object v0, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    invoke-interface {p0, v0}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p0

    if-nez p0, :cond_1

    .line 4
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object p0

    invoke-interface {p1, p0}, Lkotlin/t/g;->plus(Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p1

    :cond_1
    return-object p1
.end method

.method public static final d(Lkotlin/t/j/a/e;)Lkotlinx/coroutines/b3;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/j/a/e;",
            ")",
            "Lkotlinx/coroutines/b3<",
            "*>;"
        }
    .end annotation

    .line 1
    :cond_0
    instance-of v0, p0, Lkotlinx/coroutines/z0;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    return-object v1

    .line 2
    :cond_1
    invoke-interface {p0}, Lkotlin/t/j/a/e;->getCallerFrame()Lkotlin/t/j/a/e;

    move-result-object p0

    if-nez p0, :cond_2

    return-object v1

    .line 3
    :cond_2
    instance-of v0, p0, Lkotlinx/coroutines/b3;

    if-eqz v0, :cond_0

    check-cast p0, Lkotlinx/coroutines/b3;

    return-object p0
.end method

.method public static final e(Lkotlin/t/d;Lkotlin/t/g;Ljava/lang/Object;)Lkotlinx/coroutines/b3;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "*>;",
            "Lkotlin/t/g;",
            "Ljava/lang/Object;",
            ")",
            "Lkotlinx/coroutines/b3<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lkotlin/t/j/a/e;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 2
    :cond_0
    sget-object v0, Lkotlinx/coroutines/c3;->a:Lkotlinx/coroutines/c3;

    invoke-interface {p1, v0}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    return-object v1

    .line 3
    :cond_2
    check-cast p0, Lkotlin/t/j/a/e;

    invoke-static {p0}, Lkotlinx/coroutines/h0;->d(Lkotlin/t/j/a/e;)Lkotlinx/coroutines/b3;

    move-result-object p0

    if-nez p0, :cond_3

    goto :goto_1

    .line 4
    :cond_3
    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/b3;->S0(Lkotlin/t/g;Ljava/lang/Object;)V

    :goto_1
    return-object p0
.end method
