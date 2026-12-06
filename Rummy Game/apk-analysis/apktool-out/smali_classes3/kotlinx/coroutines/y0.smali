.class public final Lkotlinx/coroutines/y0;
.super Ljava/lang/Object;
.source "Delay.kt"


# direct methods
.method public static final a(JLkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    cmp-long v2, p0, v0

    if-gtz v2, :cond_0

    .line 1
    sget-object p0, Lkotlin/q;->a:Lkotlin/q;

    return-object p0

    .line 2
    :cond_0
    new-instance v0, Lkotlinx/coroutines/o;

    invoke-static {p2}, Lkotlin/coroutines/intrinsics/a;->c(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lkotlinx/coroutines/o;-><init>(Lkotlin/t/d;I)V

    .line 3
    invoke-virtual {v0}, Lkotlinx/coroutines/o;->z()V

    const-wide v1, 0x7fffffffffffffffL

    cmp-long v3, p0, v1

    if-gez v3, :cond_1

    .line 4
    invoke-interface {v0}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v1

    invoke-static {v1}, Lkotlinx/coroutines/y0;->b(Lkotlin/t/g;)Lkotlinx/coroutines/x0;

    move-result-object v1

    invoke-interface {v1, p0, p1, v0}, Lkotlinx/coroutines/x0;->g(JLkotlinx/coroutines/n;)V

    .line 5
    :cond_1
    invoke-virtual {v0}, Lkotlinx/coroutines/o;->v()Ljava/lang/Object;

    move-result-object p0

    .line 6
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_2

    invoke-static {p2}, Lkotlin/t/j/a/h;->c(Lkotlin/t/d;)V

    .line 7
    :cond_2
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_3

    return-object p0

    :cond_3
    sget-object p0, Lkotlin/q;->a:Lkotlin/q;

    return-object p0
.end method

.method public static final b(Lkotlin/t/g;)Lkotlinx/coroutines/x0;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    invoke-interface {p0, v0}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p0

    instance-of v0, p0, Lkotlinx/coroutines/x0;

    if-eqz v0, :cond_0

    check-cast p0, Lkotlinx/coroutines/x0;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-nez p0, :cond_1

    invoke-static {}, Lkotlinx/coroutines/u0;->a()Lkotlinx/coroutines/x0;

    move-result-object p0

    :cond_1
    return-object p0
.end method
