.class final synthetic Lkotlinx/coroutines/channels/j;
.super Ljava/lang/Object;
.source "Channels.kt"


# direct methods
.method public static final a(Lkotlinx/coroutines/channels/w;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/channels/w<",
            "-TE;>;TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, Lkotlinx/coroutines/channels/w;->t(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 2
    instance-of v1, v0, Lkotlinx/coroutines/channels/h$c;

    if-nez v1, :cond_0

    check-cast v0, Lkotlin/q;

    .line 3
    sget-object p0, Lkotlinx/coroutines/channels/h;->b:Lkotlinx/coroutines/channels/h$b;

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p0, p1}, Lkotlinx/coroutines/channels/h$b;->c(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1

    .line 4
    :cond_0
    new-instance v0, Lkotlinx/coroutines/channels/j$a;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lkotlinx/coroutines/channels/j$a;-><init>(Lkotlinx/coroutines/channels/w;Ljava/lang/Object;Lkotlin/t/d;)V

    const/4 p0, 0x1

    invoke-static {v1, v0, p0, v1}, Lkotlinx/coroutines/h;->f(Lkotlin/t/g;Lkotlin/u/c/p;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lkotlinx/coroutines/channels/h;

    invoke-virtual {p0}, Lkotlinx/coroutines/channels/h;->k()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
