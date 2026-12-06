.class final synthetic Lkotlinx/coroutines/flow/r;
.super Ljava/lang/Object;
.source "Share.kt"


# direct methods
.method private static final a(Lkotlinx/coroutines/flow/e;I)Lkotlinx/coroutines/flow/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/flow/e<",
            "+TT;>;I)",
            "Lkotlinx/coroutines/flow/b0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lkotlinx/coroutines/r0;->a()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    if-ltz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    throw p0

    .line 2
    :cond_2
    :goto_1
    sget-object v0, Lkotlinx/coroutines/channels/e;->R:Lkotlinx/coroutines/channels/e$a;

    invoke-virtual {v0}, Lkotlinx/coroutines/channels/e$a;->a()I

    move-result v0

    invoke-static {p1, v0}, Lkotlin/x/g;->b(II)I

    move-result v0

    sub-int/2addr v0, p1

    .line 3
    instance-of v3, p0, Lkotlinx/coroutines/flow/internal/d;

    if-eqz v3, :cond_7

    .line 4
    move-object v3, p0

    check-cast v3, Lkotlinx/coroutines/flow/internal/d;

    invoke-virtual {v3}, Lkotlinx/coroutines/flow/internal/d;->l()Lkotlinx/coroutines/flow/e;

    move-result-object v4

    if-eqz v4, :cond_7

    .line 5
    new-instance p0, Lkotlinx/coroutines/flow/b0;

    .line 6
    iget v5, v3, Lkotlinx/coroutines/flow/internal/d;->b:I

    const/4 v6, -0x3

    if-eq v5, v6, :cond_3

    const/4 v6, -0x2

    if-eq v5, v6, :cond_3

    if-eqz v5, :cond_3

    move v1, v5

    goto :goto_3

    .line 7
    :cond_3
    iget-object v5, v3, Lkotlinx/coroutines/flow/internal/d;->c:Lkotlinx/coroutines/channels/BufferOverflow;

    sget-object v6, Lkotlinx/coroutines/channels/BufferOverflow;->SUSPEND:Lkotlinx/coroutines/channels/BufferOverflow;

    if-ne v5, v6, :cond_5

    .line 8
    iget p1, v3, Lkotlinx/coroutines/flow/internal/d;->b:I

    if-nez p1, :cond_4

    goto :goto_2

    :cond_4
    move v1, v0

    goto :goto_3

    :cond_5
    if-nez p1, :cond_6

    goto :goto_3

    :cond_6
    :goto_2
    const/4 v1, 0x0

    .line 9
    :goto_3
    iget-object p1, v3, Lkotlinx/coroutines/flow/internal/d;->c:Lkotlinx/coroutines/channels/BufferOverflow;

    .line 10
    iget-object v0, v3, Lkotlinx/coroutines/flow/internal/d;->a:Lkotlin/t/g;

    .line 11
    invoke-direct {p0, v4, v1, p1, v0}, Lkotlinx/coroutines/flow/b0;-><init>(Lkotlinx/coroutines/flow/e;ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/t/g;)V

    return-object p0

    .line 12
    :cond_7
    new-instance p1, Lkotlinx/coroutines/flow/b0;

    .line 13
    sget-object v1, Lkotlinx/coroutines/channels/BufferOverflow;->SUSPEND:Lkotlinx/coroutines/channels/BufferOverflow;

    .line 14
    sget-object v2, Lkotlin/t/h;->a:Lkotlin/t/h;

    .line 15
    invoke-direct {p1, p0, v0, v1, v2}, Lkotlinx/coroutines/flow/b0;-><init>(Lkotlinx/coroutines/flow/e;ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/t/g;)V

    return-object p1
.end method

.method private static final b(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/u;Lkotlinx/coroutines/flow/c0;Ljava/lang/Object;)Lkotlinx/coroutines/z1;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/o0;",
            "Lkotlin/t/g;",
            "Lkotlinx/coroutines/flow/e<",
            "+TT;>;",
            "Lkotlinx/coroutines/flow/u<",
            "TT;>;",
            "Lkotlinx/coroutines/flow/c0;",
            "TT;)",
            "Lkotlinx/coroutines/z1;"
        }
    .end annotation

    .line 1
    sget-object v0, Lkotlinx/coroutines/flow/c0;->a:Lkotlinx/coroutines/flow/c0$a;

    invoke-virtual {v0}, Lkotlinx/coroutines/flow/c0$a;->c()Lkotlinx/coroutines/flow/c0;

    move-result-object v0

    invoke-static {p4, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lkotlinx/coroutines/CoroutineStart;->DEFAULT:Lkotlinx/coroutines/CoroutineStart;

    goto :goto_0

    :cond_0
    sget-object v0, Lkotlinx/coroutines/CoroutineStart;->UNDISPATCHED:Lkotlinx/coroutines/CoroutineStart;

    .line 2
    :goto_0
    new-instance v7, Lkotlinx/coroutines/flow/r$a;

    const/4 v6, 0x0

    move-object v1, v7

    move-object v2, p4

    move-object v3, p2

    move-object v4, p3

    move-object v5, p5

    invoke-direct/range {v1 .. v6}, Lkotlinx/coroutines/flow/r$a;-><init>(Lkotlinx/coroutines/flow/c0;Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/u;Ljava/lang/Object;Lkotlin/t/d;)V

    invoke-static {p0, p1, v0, v7}, Lkotlinx/coroutines/h;->c(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;)Lkotlinx/coroutines/z1;

    move-result-object p0

    return-object p0
.end method

.method public static final c(Lkotlinx/coroutines/flow/x;Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/flow/x<",
            "+TT;>;",
            "Lkotlin/u/c/p<",
            "-",
            "Lkotlinx/coroutines/flow/f<",
            "-TT;>;-",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)",
            "Lkotlinx/coroutines/flow/x<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlinx/coroutines/flow/i0;

    invoke-direct {v0, p0, p1}, Lkotlinx/coroutines/flow/i0;-><init>(Lkotlinx/coroutines/flow/x;Lkotlin/u/c/p;)V

    return-object v0
.end method

.method public static final d(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/o0;Lkotlinx/coroutines/flow/c0;I)Lkotlinx/coroutines/flow/x;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/flow/e<",
            "+TT;>;",
            "Lkotlinx/coroutines/o0;",
            "Lkotlinx/coroutines/flow/c0;",
            "I)",
            "Lkotlinx/coroutines/flow/x<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p3}, Lkotlinx/coroutines/flow/r;->a(Lkotlinx/coroutines/flow/e;I)Lkotlinx/coroutines/flow/b0;

    move-result-object p0

    .line 2
    iget v0, p0, Lkotlinx/coroutines/flow/b0;->b:I

    .line 3
    iget-object v1, p0, Lkotlinx/coroutines/flow/b0;->c:Lkotlinx/coroutines/channels/BufferOverflow;

    .line 4
    invoke-static {p3, v0, v1}, Lkotlinx/coroutines/flow/z;->a(IILkotlinx/coroutines/channels/BufferOverflow;)Lkotlinx/coroutines/flow/u;

    move-result-object p3

    .line 5
    iget-object v3, p0, Lkotlinx/coroutines/flow/b0;->d:Lkotlin/t/g;

    iget-object v4, p0, Lkotlinx/coroutines/flow/b0;->a:Lkotlinx/coroutines/flow/e;

    sget-object v7, Lkotlinx/coroutines/flow/z;->a:Lkotlinx/coroutines/internal/e0;

    move-object v2, p1

    move-object v5, p3

    move-object v6, p2

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/flow/r;->b(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/u;Lkotlinx/coroutines/flow/c0;Ljava/lang/Object;)Lkotlinx/coroutines/z1;

    move-result-object p0

    .line 6
    new-instance p1, Lkotlinx/coroutines/flow/v;

    invoke-direct {p1, p3, p0}, Lkotlinx/coroutines/flow/v;-><init>(Lkotlinx/coroutines/flow/x;Lkotlinx/coroutines/z1;)V

    return-object p1
.end method

.method public static synthetic e(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/o0;Lkotlinx/coroutines/flow/c0;IILjava/lang/Object;)Lkotlinx/coroutines/flow/x;
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-static {p0, p1, p2, p3}, Lkotlinx/coroutines/flow/g;->y(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/o0;Lkotlinx/coroutines/flow/c0;I)Lkotlinx/coroutines/flow/x;

    move-result-object p0

    return-object p0
.end method
