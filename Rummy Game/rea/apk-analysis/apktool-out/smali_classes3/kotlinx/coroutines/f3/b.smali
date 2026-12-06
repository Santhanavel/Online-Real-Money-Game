.class public final Lkotlinx/coroutines/f3/b;
.super Ljava/lang/Object;
.source "Undispatched.kt"


# direct methods
.method public static final a(Lkotlin/u/c/l;Lkotlin/t/d;)V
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

    .line 1
    invoke-static {p1}, Lkotlin/t/j/a/h;->a(Lkotlin/t/d;)Lkotlin/t/d;

    .line 2
    :try_start_0
    invoke-interface {p1}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    const/4 v1, 0x0

    .line 3
    invoke-static {v0, v1}, Lkotlinx/coroutines/internal/i0;->c(Lkotlin/t/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v2, 0x1

    .line 4
    :try_start_1
    invoke-static {p0, v2}, Lkotlin/u/d/b0;->c(Ljava/lang/Object;I)Ljava/lang/Object;

    check-cast p0, Lkotlin/u/c/l;

    invoke-interface {p0, p1}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 5
    :try_start_2
    invoke-static {v0, v1}, Lkotlinx/coroutines/internal/i0;->a(Lkotlin/t/g;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 6
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    if-eq p0, v0, :cond_0

    .line 7
    sget-object v0, Lkotlin/l;->a:Lkotlin/l$a;

    invoke-static {p0}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1, p0}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p0

    .line 8
    :try_start_3
    invoke-static {v0, v1}, Lkotlinx/coroutines/internal/i0;->a(Lkotlin/t/g;Ljava/lang/Object;)V

    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p0

    .line 9
    sget-object v0, Lkotlin/l;->a:Lkotlin/l$a;

    invoke-static {p0}, Lkotlin/m;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p1, p0}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    :goto_0
    return-void
.end method

.method public static final b(Lkotlin/u/c/p;Ljava/lang/Object;Lkotlin/t/d;)V
    .locals 3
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
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lkotlin/t/j/a/h;->a(Lkotlin/t/d;)Lkotlin/t/d;

    .line 2
    :try_start_0
    invoke-interface {p2}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    const/4 v1, 0x0

    .line 3
    invoke-static {v0, v1}, Lkotlinx/coroutines/internal/i0;->c(Lkotlin/t/g;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v2, 0x2

    .line 4
    :try_start_1
    invoke-static {p0, v2}, Lkotlin/u/d/b0;->c(Ljava/lang/Object;I)Ljava/lang/Object;

    check-cast p0, Lkotlin/u/c/p;

    invoke-interface {p0, p1, p2}, Lkotlin/u/c/p;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 5
    :try_start_2
    invoke-static {v0, v1}, Lkotlinx/coroutines/internal/i0;->a(Lkotlin/t/g;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 6
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p1

    if-eq p0, p1, :cond_0

    .line 7
    sget-object p1, Lkotlin/l;->a:Lkotlin/l$a;

    invoke-static {p0}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p2, p0}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p0

    .line 8
    :try_start_3
    invoke-static {v0, v1}, Lkotlinx/coroutines/internal/i0;->a(Lkotlin/t/g;Ljava/lang/Object;)V

    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p0

    .line 9
    sget-object p1, Lkotlin/l;->a:Lkotlin/l$a;

    invoke-static {p0}, Lkotlin/m;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lkotlin/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {p2, p0}, Lkotlin/t/d;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    :goto_0
    return-void
.end method

.method public static final c(Lkotlinx/coroutines/internal/c0;Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/internal/c0<",
            "-TT;>;TR;",
            "Lkotlin/u/c/p<",
            "-TR;-",
            "Lkotlin/t/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    const/4 v0, 0x2

    .line 1
    :try_start_0
    invoke-static {p2, v0}, Lkotlin/u/d/b0;->c(Ljava/lang/Object;I)Ljava/lang/Object;

    invoke-interface {p2, p1, p0}, Lkotlin/u/c/p;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 2
    new-instance p2, Lkotlinx/coroutines/b0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p2, p1, v1, v0, v2}, Lkotlinx/coroutines/b0;-><init>(Ljava/lang/Throwable;ZILkotlin/u/d/g;)V

    move-object p1, p2

    .line 3
    :goto_0
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p0

    goto :goto_2

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Lkotlinx/coroutines/g2;->p0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 5
    sget-object p2, Lkotlinx/coroutines/h2;->b:Lkotlinx/coroutines/internal/e0;

    if-ne p1, p2, :cond_1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p0

    goto :goto_2

    .line 6
    :cond_1
    instance-of p2, p1, Lkotlinx/coroutines/b0;

    if-eqz p2, :cond_4

    .line 7
    check-cast p1, Lkotlinx/coroutines/b0;

    iget-object p1, p1, Lkotlinx/coroutines/b0;->a:Ljava/lang/Throwable;

    .line 8
    iget-object p0, p0, Lkotlinx/coroutines/internal/c0;->c:Lkotlin/t/d;

    .line 9
    invoke-static {}, Lkotlinx/coroutines/r0;->d()Z

    move-result p2

    if-eqz p2, :cond_3

    instance-of p2, p0, Lkotlin/t/j/a/e;

    if-nez p2, :cond_2

    goto :goto_1

    .line 10
    :cond_2
    check-cast p0, Lkotlin/t/j/a/e;

    invoke-static {p1, p0}, Lkotlinx/coroutines/internal/d0;->a(Ljava/lang/Throwable;Lkotlin/t/j/a/e;)Ljava/lang/Throwable;

    move-result-object p1

    :cond_3
    :goto_1
    throw p1

    .line 11
    :cond_4
    invoke-static {p1}, Lkotlinx/coroutines/h2;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    :goto_2
    return-object p0
.end method

.method public static final d(Lkotlinx/coroutines/internal/c0;Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/internal/c0<",
            "-TT;>;TR;",
            "Lkotlin/u/c/p<",
            "-TR;-",
            "Lkotlin/t/d<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x2

    .line 1
    :try_start_0
    invoke-static {p2, v1}, Lkotlin/u/d/b0;->c(Ljava/lang/Object;I)Ljava/lang/Object;

    check-cast p2, Lkotlin/u/c/p;

    invoke-interface {p2, p1, p0}, Lkotlin/u/c/p;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 2
    new-instance p2, Lkotlinx/coroutines/b0;

    const/4 v2, 0x0

    invoke-direct {p2, p1, v0, v1, v2}, Lkotlinx/coroutines/b0;-><init>(Ljava/lang/Throwable;ZILkotlin/u/d/g;)V

    move-object p1, p2

    .line 3
    :goto_0
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p0

    goto :goto_3

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Lkotlinx/coroutines/g2;->p0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    .line 5
    sget-object v1, Lkotlinx/coroutines/h2;->b:Lkotlinx/coroutines/internal/e0;

    if-ne p2, v1, :cond_1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p0

    goto :goto_3

    .line 6
    :cond_1
    instance-of v1, p2, Lkotlinx/coroutines/b0;

    if-eqz v1, :cond_9

    .line 7
    check-cast p2, Lkotlinx/coroutines/b0;

    iget-object v1, p2, Lkotlinx/coroutines/b0;->a:Ljava/lang/Throwable;

    .line 8
    instance-of v2, v1, Lkotlinx/coroutines/TimeoutCancellationException;

    if-eqz v2, :cond_2

    check-cast v1, Lkotlinx/coroutines/TimeoutCancellationException;

    iget-object v1, v1, Lkotlinx/coroutines/TimeoutCancellationException;->a:Lkotlinx/coroutines/z1;

    if-eq v1, p0, :cond_3

    :cond_2
    const/4 v0, 0x1

    :cond_3
    if-eqz v0, :cond_6

    iget-object p1, p2, Lkotlinx/coroutines/b0;->a:Ljava/lang/Throwable;

    iget-object p0, p0, Lkotlinx/coroutines/internal/c0;->c:Lkotlin/t/d;

    .line 9
    invoke-static {}, Lkotlinx/coroutines/r0;->d()Z

    move-result p2

    if-eqz p2, :cond_5

    instance-of p2, p0, Lkotlin/t/j/a/e;

    if-nez p2, :cond_4

    goto :goto_1

    .line 10
    :cond_4
    check-cast p0, Lkotlin/t/j/a/e;

    invoke-static {p1, p0}, Lkotlinx/coroutines/internal/d0;->a(Ljava/lang/Throwable;Lkotlin/t/j/a/e;)Ljava/lang/Throwable;

    move-result-object p1

    :cond_5
    :goto_1
    throw p1

    .line 11
    :cond_6
    instance-of p2, p1, Lkotlinx/coroutines/b0;

    if-eqz p2, :cond_a

    check-cast p1, Lkotlinx/coroutines/b0;

    iget-object p1, p1, Lkotlinx/coroutines/b0;->a:Ljava/lang/Throwable;

    iget-object p0, p0, Lkotlinx/coroutines/internal/c0;->c:Lkotlin/t/d;

    .line 12
    invoke-static {}, Lkotlinx/coroutines/r0;->d()Z

    move-result p2

    if-eqz p2, :cond_8

    instance-of p2, p0, Lkotlin/t/j/a/e;

    if-nez p2, :cond_7

    goto :goto_2

    .line 13
    :cond_7
    check-cast p0, Lkotlin/t/j/a/e;

    invoke-static {p1, p0}, Lkotlinx/coroutines/internal/d0;->a(Ljava/lang/Throwable;Lkotlin/t/j/a/e;)Ljava/lang/Throwable;

    move-result-object p1

    :cond_8
    :goto_2
    throw p1

    .line 14
    :cond_9
    invoke-static {p2}, Lkotlinx/coroutines/h2;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :cond_a
    move-object p0, p1

    :goto_3
    return-object p0
.end method
