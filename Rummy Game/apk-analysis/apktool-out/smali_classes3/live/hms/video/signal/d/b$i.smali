.class final Llive/hms/video/signal/d/b$i;
.super Lkotlin/t/j/a/k;
.source "JSONRpcSignal.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/signal/d/b;->y(Lokhttp3/i0;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/p<",
        "Lkotlinx/coroutines/o0;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.signal.jsonrpc.JSONRpcSignal$onMessage$4"
    f = "JSONRpcSignal.kt"
    l = {
        0x197
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/signal/d/b;

.field final synthetic d:Llive/hms/video/signal/d/c/a;


# direct methods
.method constructor <init>(Llive/hms/video/signal/d/b;Llive/hms/video/signal/d/c/a;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/signal/d/b;",
            "Llive/hms/video/signal/d/c/a;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/signal/d/b$i;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/signal/d/b$i;->c:Llive/hms/video/signal/d/b;

    iput-object p2, p0, Llive/hms/video/signal/d/b$i;->d:Llive/hms/video/signal/d/c/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/o0;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/signal/d/b$i;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/signal/d/b$i;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/signal/d/b$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    new-instance p1, Llive/hms/video/signal/d/b$i;

    iget-object v0, p0, Llive/hms/video/signal/d/b$i;->c:Llive/hms/video/signal/d/b;

    iget-object v1, p0, Llive/hms/video/signal/d/b$i;->d:Llive/hms/video/signal/d/c/a;

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/signal/d/b$i;-><init>(Llive/hms/video/signal/d/b;Llive/hms/video/signal/d/c/a;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/signal/d/b$i;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_0

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/signal/d/b$i;->c:Llive/hms/video/signal/d/b;

    invoke-virtual {p1}, Llive/hms/video/signal/d/b;->D()Llive/hms/video/signal/b;

    move-result-object p1

    iget-object v1, p0, Llive/hms/video/signal/d/b$i;->d:Llive/hms/video/signal/d/c/a;

    check-cast v1, Llive/hms/video/signal/d/c/a$i;

    invoke-virtual {v1}, Llive/hms/video/signal/d/c/a$i;->a()Llive/hms/video/connection/models/HMSSessionDescription;

    move-result-object v1

    iput v2, p0, Llive/hms/video/signal/d/b$i;->b:I

    invoke-interface {p1, v1, p0}, Llive/hms/video/signal/b;->e(Llive/hms/video/connection/models/HMSSessionDescription;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 5
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/signal/d/b$i;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
