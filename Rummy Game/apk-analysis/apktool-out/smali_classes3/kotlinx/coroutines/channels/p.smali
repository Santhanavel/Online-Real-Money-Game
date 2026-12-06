.class final Lkotlinx/coroutines/channels/p;
.super Lkotlinx/coroutines/channels/f;
.source "Produce.kt"

# interfaces
.implements Lkotlinx/coroutines/channels/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlinx/coroutines/channels/f<",
        "TE;>;",
        "Lkotlinx/coroutines/channels/q<",
        "TE;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lkotlin/t/g;Lkotlinx/coroutines/channels/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g;",
            "Lkotlinx/coroutines/channels/e<",
            "TE;>;)V"
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lkotlinx/coroutines/channels/f;-><init>(Lkotlin/t/g;Lkotlinx/coroutines/channels/e;ZZ)V

    return-void
.end method


# virtual methods
.method protected N0(Ljava/lang/Throwable;Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/channels/f;->Q0()Lkotlinx/coroutines/channels/e;

    move-result-object v0

    invoke-interface {v0, p1}, Lkotlinx/coroutines/channels/w;->h(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_0

    if-nez p2, :cond_0

    .line 2
    invoke-virtual {p0}, Lkotlinx/coroutines/a;->getContext()Lkotlin/t/g;

    move-result-object p2

    invoke-static {p2, p1}, Lkotlinx/coroutines/l0;->a(Lkotlin/t/g;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic O0(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lkotlin/q;

    invoke-virtual {p0, p1}, Lkotlinx/coroutines/channels/p;->R0(Lkotlin/q;)V

    return-void
.end method

.method protected R0(Lkotlin/q;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/channels/f;->Q0()Lkotlinx/coroutines/channels/e;

    move-result-object p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {p1, v0, v1, v0}, Lkotlinx/coroutines/channels/w$a;->a(Lkotlinx/coroutines/channels/w;Ljava/lang/Throwable;ILjava/lang/Object;)Z

    return-void
.end method

.method public a()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lkotlinx/coroutines/a;->a()Z

    move-result v0

    return v0
.end method
