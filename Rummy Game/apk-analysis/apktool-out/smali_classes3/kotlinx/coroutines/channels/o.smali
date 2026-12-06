.class public final Lkotlinx/coroutines/channels/o;
.super Ljava/lang/Object;
.source "Produce.kt"


# direct methods
.method public static final a(Lkotlinx/coroutines/channels/q;Lkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/q<",
            "*>;",
            "Lkotlin/u/c/a<",
            "Lkotlin/q;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lkotlinx/coroutines/channels/o$a;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lkotlinx/coroutines/channels/o$a;

    iget v1, v0, Lkotlinx/coroutines/channels/o$a;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lkotlinx/coroutines/channels/o$a;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlinx/coroutines/channels/o$a;

    invoke-direct {v0, p2}, Lkotlinx/coroutines/channels/o$a;-><init>(Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Lkotlinx/coroutines/channels/o$a;->c:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Lkotlinx/coroutines/channels/o$a;->d:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lkotlinx/coroutines/channels/o$a;->b:Ljava/lang/Object;

    move-object p1, p0

    check-cast p1, Lkotlin/u/c/a;

    iget-object p0, v0, Lkotlinx/coroutines/channels/o$a;->a:Ljava/lang/Object;

    check-cast p0, Lkotlinx/coroutines/channels/q;

    :try_start_0
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    goto :goto_3

    .line 2
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 3
    :cond_2
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    invoke-interface {v0}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object p2

    sget-object v2, Lkotlinx/coroutines/z1;->Q:Lkotlinx/coroutines/z1$b;

    invoke-interface {p2, v2}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p2

    if-ne p2, p0, :cond_3

    const/4 p2, 0x1

    goto :goto_1

    :cond_3
    const/4 p2, 0x0

    :goto_1
    if-eqz p2, :cond_6

    .line 5
    :try_start_1
    iput-object p0, v0, Lkotlinx/coroutines/channels/o$a;->a:Ljava/lang/Object;

    iput-object p1, v0, Lkotlinx/coroutines/channels/o$a;->b:Ljava/lang/Object;

    iput v3, v0, Lkotlinx/coroutines/channels/o$a;->d:I

    .line 6
    new-instance p2, Lkotlinx/coroutines/o;

    invoke-static {v0}, Lkotlin/coroutines/intrinsics/a;->c(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object v2

    invoke-direct {p2, v2, v3}, Lkotlinx/coroutines/o;-><init>(Lkotlin/t/d;I)V

    .line 7
    invoke-virtual {p2}, Lkotlinx/coroutines/o;->z()V

    .line 8
    new-instance v2, Lkotlinx/coroutines/channels/o$b;

    invoke-direct {v2, p2}, Lkotlinx/coroutines/channels/o$b;-><init>(Lkotlinx/coroutines/n;)V

    invoke-interface {p0, v2}, Lkotlinx/coroutines/channels/w;->r(Lkotlin/u/c/l;)V

    .line 9
    invoke-virtual {p2}, Lkotlinx/coroutines/o;->v()Ljava/lang/Object;

    move-result-object p0

    .line 10
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p0, p2, :cond_4

    invoke-static {v0}, Lkotlin/t/j/a/h;->c(Lkotlin/t/d;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_4
    if-ne p0, v1, :cond_5

    return-object v1

    .line 11
    :cond_5
    :goto_2
    invoke-interface {p1}, Lkotlin/u/c/a;->c()Ljava/lang/Object;

    .line 12
    sget-object p0, Lkotlin/q;->a:Lkotlin/q;

    return-object p0

    .line 13
    :goto_3
    invoke-interface {p1}, Lkotlin/u/c/a;->c()Ljava/lang/Object;

    throw p0

    .line 14
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "awaitClose() can only be invoked from the producer context"

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final b(Lkotlinx/coroutines/o0;Lkotlin/t/g;ILkotlin/u/c/p;)Lkotlinx/coroutines/channels/s;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/o0;",
            "Lkotlin/t/g;",
            "I",
            "Lkotlin/u/c/p<",
            "-",
            "Lkotlinx/coroutines/channels/q<",
            "-TE;>;-",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lkotlinx/coroutines/channels/s<",
            "TE;>;"
        }
    .end annotation

    .line 1
    sget-object v3, Lkotlinx/coroutines/channels/BufferOverflow;->SUSPEND:Lkotlinx/coroutines/channels/BufferOverflow;

    sget-object v4, Lkotlinx/coroutines/CoroutineStart;->DEFAULT:Lkotlinx/coroutines/CoroutineStart;

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v6, p3

    invoke-static/range {v0 .. v6}, Lkotlinx/coroutines/channels/o;->c(Lkotlinx/coroutines/o0;Lkotlin/t/g;ILkotlinx/coroutines/channels/BufferOverflow;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/l;Lkotlin/u/c/p;)Lkotlinx/coroutines/channels/s;

    move-result-object p0

    return-object p0
.end method

.method public static final c(Lkotlinx/coroutines/o0;Lkotlin/t/g;ILkotlinx/coroutines/channels/BufferOverflow;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/l;Lkotlin/u/c/p;)Lkotlinx/coroutines/channels/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/o0;",
            "Lkotlin/t/g;",
            "I",
            "Lkotlinx/coroutines/channels/BufferOverflow;",
            "Lkotlinx/coroutines/CoroutineStart;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lkotlin/q;",
            ">;",
            "Lkotlin/u/c/p<",
            "-",
            "Lkotlinx/coroutines/channels/q<",
            "-TE;>;-",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lkotlinx/coroutines/channels/s<",
            "TE;>;"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x4

    .line 1
    invoke-static {p2, p3, v0, v1, v0}, Lkotlinx/coroutines/channels/g;->b(ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/u/c/l;ILjava/lang/Object;)Lkotlinx/coroutines/channels/e;

    move-result-object p2

    .line 2
    invoke-static {p0, p1}, Lkotlinx/coroutines/h0;->c(Lkotlinx/coroutines/o0;Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p0

    .line 3
    new-instance p1, Lkotlinx/coroutines/channels/p;

    invoke-direct {p1, p0, p2}, Lkotlinx/coroutines/channels/p;-><init>(Lkotlin/t/g;Lkotlinx/coroutines/channels/e;)V

    if-eqz p5, :cond_0

    .line 4
    invoke-virtual {p1, p5}, Lkotlinx/coroutines/g2;->x(Lkotlin/u/c/l;)Lkotlinx/coroutines/f1;

    .line 5
    :cond_0
    invoke-virtual {p1, p4, p1, p6}, Lkotlinx/coroutines/a;->P0(Lkotlinx/coroutines/CoroutineStart;Ljava/lang/Object;Lkotlin/u/c/p;)V

    return-object p1
.end method

.method public static synthetic d(Lkotlinx/coroutines/o0;Lkotlin/t/g;ILkotlinx/coroutines/channels/BufferOverflow;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/l;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/channels/s;
    .locals 7

    and-int/lit8 p8, p7, 0x1

    if-eqz p8, :cond_0

    .line 1
    sget-object p1, Lkotlin/t/h;->a:Lkotlin/t/h;

    :cond_0
    move-object v1, p1

    and-int/lit8 p1, p7, 0x2

    if-eqz p1, :cond_1

    const/4 p2, 0x0

    const/4 v2, 0x0

    goto :goto_0

    :cond_1
    move v2, p2

    :goto_0
    and-int/lit8 p1, p7, 0x4

    if-eqz p1, :cond_2

    .line 2
    sget-object p3, Lkotlinx/coroutines/channels/BufferOverflow;->SUSPEND:Lkotlinx/coroutines/channels/BufferOverflow;

    :cond_2
    move-object v3, p3

    and-int/lit8 p1, p7, 0x8

    if-eqz p1, :cond_3

    .line 3
    sget-object p4, Lkotlinx/coroutines/CoroutineStart;->DEFAULT:Lkotlinx/coroutines/CoroutineStart;

    :cond_3
    move-object v4, p4

    and-int/lit8 p1, p7, 0x10

    if-eqz p1, :cond_4

    const/4 p5, 0x0

    :cond_4
    move-object v5, p5

    move-object v0, p0

    move-object v6, p6

    .line 4
    invoke-static/range {v0 .. v6}, Lkotlinx/coroutines/channels/o;->c(Lkotlinx/coroutines/o0;Lkotlin/t/g;ILkotlinx/coroutines/channels/BufferOverflow;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/l;Lkotlin/u/c/p;)Lkotlinx/coroutines/channels/s;

    move-result-object p0

    return-object p0
.end method
