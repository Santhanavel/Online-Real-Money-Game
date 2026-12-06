.class public final Lkotlinx/coroutines/z2;
.super Ljava/lang/Object;
.source "Timeout.kt"


# direct methods
.method public static final a(JLkotlinx/coroutines/z1;)Lkotlinx/coroutines/TimeoutCancellationException;
    .locals 3

    .line 1
    new-instance v0, Lkotlinx/coroutines/TimeoutCancellationException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Timed out waiting for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, " ms"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0, p2}, Lkotlinx/coroutines/TimeoutCancellationException;-><init>(Ljava/lang/String;Lkotlinx/coroutines/z1;)V

    return-object v0
.end method

.method private static final b(Lkotlinx/coroutines/y2;Lkotlin/u/c/p;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "T::TU;>(",
            "Lkotlinx/coroutines/y2<",
            "TU;-TT;>;",
            "Lkotlin/u/c/p<",
            "-",
            "Lkotlinx/coroutines/o0;",
            "-",
            "Lkotlin/t/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/internal/c0;->c:Lkotlin/t/d;

    .line 2
    invoke-interface {v0}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    .line 3
    invoke-static {v0}, Lkotlinx/coroutines/y0;->b(Lkotlin/t/g;)Lkotlinx/coroutines/x0;

    move-result-object v0

    iget-wide v1, p0, Lkotlinx/coroutines/y2;->d:J

    invoke-virtual {p0}, Lkotlinx/coroutines/a;->getContext()Lkotlin/t/g;

    move-result-object v3

    invoke-interface {v0, v1, v2, p0, v3}, Lkotlinx/coroutines/x0;->y(JLjava/lang/Runnable;Lkotlin/t/g;)Lkotlinx/coroutines/f1;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlinx/coroutines/c2;->e(Lkotlinx/coroutines/z1;Lkotlinx/coroutines/f1;)Lkotlinx/coroutines/f1;

    .line 4
    invoke-static {p0, p0, p1}, Lkotlinx/coroutines/f3/b;->d(Lkotlinx/coroutines/internal/c0;Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final c(JLkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(J",
            "Lkotlin/u/c/p<",
            "-",
            "Lkotlinx/coroutines/o0;",
            "-",
            "Lkotlin/t/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/t/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    cmp-long v2, p0, v0

    if-lez v2, :cond_1

    .line 1
    new-instance v0, Lkotlinx/coroutines/y2;

    invoke-direct {v0, p0, p1, p3}, Lkotlinx/coroutines/y2;-><init>(JLkotlin/t/d;)V

    invoke-static {v0, p2}, Lkotlinx/coroutines/z2;->b(Lkotlinx/coroutines/y2;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p0

    .line 2
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p1

    if-ne p0, p1, :cond_0

    invoke-static {p3}, Lkotlin/t/j/a/h;->c(Lkotlin/t/d;)V

    :cond_0
    return-object p0

    .line 3
    :cond_1
    new-instance p0, Lkotlinx/coroutines/TimeoutCancellationException;

    const-string p1, "Timed out immediately"

    invoke-direct {p0, p1}, Lkotlinx/coroutines/TimeoutCancellationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
