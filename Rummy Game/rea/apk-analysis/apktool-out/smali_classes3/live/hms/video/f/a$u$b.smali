.class final Llive/hms/video/f/a$u$b;
.super Lkotlin/t/j/a/k;
.source "HMSTransport.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a$u;->d(Llive/hms/video/error/HMSException;)V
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
    c = "live.hms.video.transport.HMSTransport$signalObserver$1$onFailure$1"
    f = "HMSTransport.kt"
    l = {
        0x131
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/f/a;

.field final synthetic d:Llive/hms/video/error/HMSException;


# direct methods
.method constructor <init>(Llive/hms/video/f/a;Llive/hms/video/error/HMSException;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/f/a;",
            "Llive/hms/video/error/HMSException;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/f/a$u$b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/a$u$b;->c:Llive/hms/video/f/a;

    iput-object p2, p0, Llive/hms/video/f/a$u$b;->d:Llive/hms/video/error/HMSException;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/f/a$u$b;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/f/a$u$b;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/f/a$u$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/f/a$u$b;

    iget-object v0, p0, Llive/hms/video/f/a$u$b;->c:Llive/hms/video/f/a;

    iget-object v1, p0, Llive/hms/video/f/a$u$b;->d:Llive/hms/video/error/HMSException;

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/f/a$u$b;-><init>(Llive/hms/video/f/a;Llive/hms/video/error/HMSException;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/f/a$u$b;->b:I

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
    iget-object p1, p0, Llive/hms/video/f/a$u$b;->c:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->G(Llive/hms/video/f/a;)Llive/hms/video/f/d;

    move-result-object v3

    sget-object v4, Llive/hms/video/transport/models/TransportFailureCategory;->SignalDisconnect:Llive/hms/video/transport/models/TransportFailureCategory;

    .line 5
    iget-object v5, p0, Llive/hms/video/f/a$u$b;->d:Llive/hms/video/error/HMSException;

    const/4 v6, 0x1

    .line 6
    iget-object p1, p0, Llive/hms/video/f/a$u$b;->c:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->H(Llive/hms/video/f/a;)Lkotlin/u/c/l;

    move-result-object v7

    const-wide/16 v8, 0x0

    const/16 v11, 0x10

    const/4 v12, 0x0

    .line 7
    iput v2, p0, Llive/hms/video/f/a$u$b;->b:I

    move-object v10, p0

    invoke-static/range {v3 .. v12}, Llive/hms/video/f/d;->g(Llive/hms/video/f/d;Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JLkotlin/t/d;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 8
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/f/a$u$b;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
