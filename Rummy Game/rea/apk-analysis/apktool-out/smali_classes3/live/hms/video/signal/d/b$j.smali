.class final Llive/hms/video/signal/d/b$j;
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
    c = "live.hms.video.signal.jsonrpc.JSONRpcSignal$onMessage$5"
    f = "JSONRpcSignal.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/signal/d/c/a;

.field final synthetic d:Llive/hms/video/signal/d/b;

.field final synthetic e:Llive/hms/video/signal/HMSSignalMethod;


# direct methods
.method constructor <init>(Llive/hms/video/signal/d/c/a;Llive/hms/video/signal/d/b;Llive/hms/video/signal/HMSSignalMethod;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/signal/d/c/a;",
            "Llive/hms/video/signal/d/b;",
            "Llive/hms/video/signal/HMSSignalMethod;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/signal/d/b$j;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/signal/d/b$j;->c:Llive/hms/video/signal/d/c/a;

    iput-object p2, p0, Llive/hms/video/signal/d/b$j;->d:Llive/hms/video/signal/d/b;

    iput-object p3, p0, Llive/hms/video/signal/d/b$j;->e:Llive/hms/video/signal/HMSSignalMethod;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/signal/d/b$j;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/signal/d/b$j;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/signal/d/b$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 3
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

    new-instance p1, Llive/hms/video/signal/d/b$j;

    iget-object v0, p0, Llive/hms/video/signal/d/b$j;->c:Llive/hms/video/signal/d/c/a;

    iget-object v1, p0, Llive/hms/video/signal/d/b$j;->d:Llive/hms/video/signal/d/b;

    iget-object v2, p0, Llive/hms/video/signal/d/b$j;->e:Llive/hms/video/signal/HMSSignalMethod;

    invoke-direct {p1, v0, v1, v2, p2}, Llive/hms/video/signal/d/b$j;-><init>(Llive/hms/video/signal/d/c/a;Llive/hms/video/signal/d/b;Llive/hms/video/signal/HMSSignalMethod;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/signal/d/b$j;->b:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 2
    iget-object p1, p0, Llive/hms/video/signal/d/b$j;->c:Llive/hms/video/signal/d/c/a;

    check-cast p1, Llive/hms/video/signal/d/c/a$j;

    .line 3
    iget-object p1, p0, Llive/hms/video/signal/d/b$j;->d:Llive/hms/video/signal/d/b;

    invoke-virtual {p1}, Llive/hms/video/signal/d/b;->D()Llive/hms/video/signal/b;

    move-result-object p1

    sget-object v0, Llive/hms/video/error/ErrorFactory$e;->a:Llive/hms/video/error/ErrorFactory$e;

    .line 4
    iget-object v1, p0, Llive/hms/video/signal/d/b$j;->c:Llive/hms/video/signal/d/c/a;

    check-cast v1, Llive/hms/video/signal/d/c/a$j;

    invoke-virtual {v1}, Llive/hms/video/signal/d/c/a$j;->a()I

    move-result v1

    .line 5
    iget-object v2, p0, Llive/hms/video/signal/d/b$j;->e:Llive/hms/video/signal/HMSSignalMethod;

    invoke-virtual {v2}, Llive/hms/video/signal/HMSSignalMethod;->toErrorAction()Llive/hms/video/error/ErrorFactory$Action;

    move-result-object v2

    .line 6
    iget-object v3, p0, Llive/hms/video/signal/d/b$j;->c:Llive/hms/video/signal/d/c/a;

    check-cast v3, Llive/hms/video/signal/d/c/a$j;

    invoke-virtual {v3}, Llive/hms/video/signal/d/c/a$j;->b()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x18

    const/4 v7, 0x0

    .line 7
    invoke-static/range {v0 .. v7}, Llive/hms/video/error/ErrorFactory$e;->f(Llive/hms/video/error/ErrorFactory$e;ILlive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v0

    invoke-interface {p1, v0}, Llive/hms/video/signal/b;->b(Llive/hms/video/error/HMSException;)V

    .line 8
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/signal/d/b$j;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
