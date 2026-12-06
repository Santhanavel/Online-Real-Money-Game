.class final synthetic Lkotlinx/coroutines/i;
.super Ljava/lang/Object;
.source "Builders.kt"


# direct methods
.method public static final a(Lkotlin/t/g;Lkotlin/u/c/p;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/t/g;",
            "Lkotlin/u/c/p<",
            "-",
            "Lkotlinx/coroutines/o0;",
            "-",
            "Lkotlin/t/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    .line 2
    sget-object v1, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    invoke-interface {p0, v1}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v1

    check-cast v1, Lkotlin/t/e;

    if-nez v1, :cond_0

    .line 3
    sget-object v1, Lkotlinx/coroutines/x2;->a:Lkotlinx/coroutines/x2;

    invoke-virtual {v1}, Lkotlinx/coroutines/x2;->b()Lkotlinx/coroutines/j1;

    move-result-object v1

    .line 4
    sget-object v2, Lkotlinx/coroutines/s1;->a:Lkotlinx/coroutines/s1;

    invoke-interface {p0, v1}, Lkotlin/t/g;->plus(Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p0

    invoke-static {v2, p0}, Lkotlinx/coroutines/h0;->c(Lkotlinx/coroutines/o0;Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p0

    goto :goto_3

    .line 5
    :cond_0
    instance-of v2, v1, Lkotlinx/coroutines/j1;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    check-cast v1, Lkotlinx/coroutines/j1;

    goto :goto_0

    :cond_1
    move-object v1, v3

    :goto_0
    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Lkotlinx/coroutines/j1;->K0()Z

    move-result v2

    if-eqz v2, :cond_3

    move-object v3, v1

    :cond_3
    :goto_1
    if-nez v3, :cond_4

    .line 6
    sget-object v1, Lkotlinx/coroutines/x2;->a:Lkotlinx/coroutines/x2;

    invoke-virtual {v1}, Lkotlinx/coroutines/x2;->a()Lkotlinx/coroutines/j1;

    move-result-object v1

    goto :goto_2

    :cond_4
    move-object v1, v3

    .line 7
    :goto_2
    sget-object v2, Lkotlinx/coroutines/s1;->a:Lkotlinx/coroutines/s1;

    invoke-static {v2, p0}, Lkotlinx/coroutines/h0;->c(Lkotlinx/coroutines/o0;Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p0

    .line 8
    :goto_3
    new-instance v2, Lkotlinx/coroutines/f;

    invoke-direct {v2, p0, v0, v1}, Lkotlinx/coroutines/f;-><init>(Lkotlin/t/g;Ljava/lang/Thread;Lkotlinx/coroutines/j1;)V

    .line 9
    sget-object p0, Lkotlinx/coroutines/CoroutineStart;->DEFAULT:Lkotlinx/coroutines/CoroutineStart;

    invoke-virtual {v2, p0, v2, p1}, Lkotlinx/coroutines/a;->P0(Lkotlinx/coroutines/CoroutineStart;Ljava/lang/Object;Lkotlin/u/c/p;)V

    .line 10
    invoke-virtual {v2}, Lkotlinx/coroutines/f;->Q0()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Lkotlin/t/g;Lkotlin/u/c/p;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 1
    sget-object p0, Lkotlin/t/h;->a:Lkotlin/t/h;

    .line 2
    :cond_0
    invoke-static {p0, p1}, Lkotlinx/coroutines/h;->e(Lkotlin/t/g;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
