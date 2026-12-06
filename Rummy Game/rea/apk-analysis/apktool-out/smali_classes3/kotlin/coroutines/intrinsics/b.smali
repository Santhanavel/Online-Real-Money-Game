.class Lkotlin/coroutines/intrinsics/b;
.super Ljava/lang/Object;
.source "IntrinsicsJvm.kt"


# direct methods
.method public static a(Lkotlin/u/c/l;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 2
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
            "-TT;>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "completion"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, Lkotlin/t/j/a/h;->a(Lkotlin/t/d;)Lkotlin/t/d;

    .line 2
    instance-of v0, p0, Lkotlin/t/j/a/a;

    if-eqz v0, :cond_0

    .line 3
    check-cast p0, Lkotlin/t/j/a/a;

    invoke-virtual {p0, p1}, Lkotlin/t/j/a/a;->create(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p0

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p1}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    .line 5
    sget-object v1, Lkotlin/t/h;->a:Lkotlin/t/h;

    if-ne v0, v1, :cond_1

    .line 6
    new-instance v0, Lkotlin/coroutines/intrinsics/b$a;

    invoke-direct {v0, p1, p0}, Lkotlin/coroutines/intrinsics/b$a;-><init>(Lkotlin/t/d;Lkotlin/u/c/l;)V

    move-object p0, v0

    goto :goto_0

    .line 7
    :cond_1
    new-instance v1, Lkotlin/coroutines/intrinsics/b$b;

    invoke-direct {v1, p1, v0, p0}, Lkotlin/coroutines/intrinsics/b$b;-><init>(Lkotlin/t/d;Lkotlin/t/g;Lkotlin/u/c/l;)V

    move-object p0, v1

    :goto_0
    return-object p0
.end method

.method public static b(Lkotlin/u/c/p;Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 2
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
            "-TT;>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "completion"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p2}, Lkotlin/t/j/a/h;->a(Lkotlin/t/d;)Lkotlin/t/d;

    .line 2
    instance-of v0, p0, Lkotlin/t/j/a/a;

    if-eqz v0, :cond_0

    .line 3
    check-cast p0, Lkotlin/t/j/a/a;

    invoke-virtual {p0, p1, p2}, Lkotlin/t/j/a/a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p0

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p2}, Lkotlin/t/d;->getContext()Lkotlin/t/g;

    move-result-object v0

    .line 5
    sget-object v1, Lkotlin/t/h;->a:Lkotlin/t/h;

    if-ne v0, v1, :cond_1

    .line 6
    new-instance v0, Lkotlin/coroutines/intrinsics/b$c;

    invoke-direct {v0, p2, p0, p1}, Lkotlin/coroutines/intrinsics/b$c;-><init>(Lkotlin/t/d;Lkotlin/u/c/p;Ljava/lang/Object;)V

    move-object p0, v0

    goto :goto_0

    .line 7
    :cond_1
    new-instance v1, Lkotlin/coroutines/intrinsics/b$d;

    invoke-direct {v1, p2, v0, p0, p1}, Lkotlin/coroutines/intrinsics/b$d;-><init>(Lkotlin/t/d;Lkotlin/t/g;Lkotlin/u/c/p;Ljava/lang/Object;)V

    move-object p0, v1

    :goto_0
    return-object p0
.end method

.method public static c(Lkotlin/t/d;)Lkotlin/t/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/t/d<",
            "-TT;>;)",
            "Lkotlin/t/d<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    instance-of v0, p0, Lkotlin/t/j/a/d;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Lkotlin/t/j/a/d;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Lkotlin/t/j/a/d;->intercepted()Lkotlin/t/d;

    move-result-object p0

    :goto_1
    return-object p0
.end method
