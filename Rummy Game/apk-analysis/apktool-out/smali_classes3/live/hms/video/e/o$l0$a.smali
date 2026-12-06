.class final Llive/hms/video/e/o$l0$a;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o$l0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "live.hms.video.sdk.SDKDelegate$tearDownSDKDelegate$2$1"
    f = "SDKDelegate.kt"
    l = {
        0x393
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/e/o;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$l0$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$l0$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$l0$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$l0$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 1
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

    new-instance p1, Llive/hms/video/e/o$l0$a;

    iget-object v0, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-direct {p1, v0, p2}, Llive/hms/video/e/o$l0$a;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$l0$a;->b:I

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

    const-string p1, "SDKDelegate"

    const-string v1, "tearDownSDKDelegate"

    .line 4
    invoke-static {p1, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->s(Llive/hms/video/e/o;)Llive/hms/video/e/l;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/l;->close()V

    .line 6
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->K(Llive/hms/video/e/o;)Llive/hms/video/e/n;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/n;->close()V

    .line 7
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->N(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/r;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/r;->close()V

    .line 8
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->M(Llive/hms/video/e/o;)Llive/hms/video/a/d/j;

    move-result-object v3

    const-wide/16 v4, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    iput v2, p0, Llive/hms/video/e/o$l0$a;->b:I

    move-object v6, p0

    invoke-static/range {v3 .. v8}, Llive/hms/video/a/d/j;->g(Llive/hms/video/a/d/j;JLkotlin/t/d;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 9
    :cond_2
    :goto_0
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->m(Llive/hms/video/e/o;)Llive/hms/video/e/k;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/k;->j()V

    .line 10
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->e()V

    .line 11
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->i(Llive/hms/video/e/o;)Llive/hms/video/audio/HMSAudioManager;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/audio/HMSAudioManager;->o()V

    .line 12
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->c(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/a;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/a;->close()V

    .line 13
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Llive/hms/video/e/o;->b0(Llive/hms/video/e/o;Z)V

    .line 14
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1, v0}, Llive/hms/video/e/o;->h0(Llive/hms/video/e/o;Z)V

    .line 15
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1, v0}, Llive/hms/video/e/o;->g0(Llive/hms/video/e/o;Z)V

    .line 16
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    const/4 v1, 0x0

    invoke-static {p1, v1}, Llive/hms/video/e/o;->d0(Llive/hms/video/e/o;Llive/hms/video/e/i;)V

    .line 17
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1, v1}, Llive/hms/video/e/o;->c0(Llive/hms/video/e/o;Llive/hms/video/e/g;)V

    .line 18
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1, v1}, Llive/hms/video/e/o;->a0(Llive/hms/video/e/o;Llive/hms/video/e/j;)V

    .line 19
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-virtual {p1, v1}, Llive/hms/video/e/o;->R0(Llive/hms/video/e/e;)V

    .line 20
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1, v1}, Llive/hms/video/e/o;->e0(Llive/hms/video/e/o;Llive/hms/video/signal/c/b;)V

    .line 21
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->f(Llive/hms/video/e/o;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 22
    iget-object p1, p0, Llive/hms/video/e/o$l0$a;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/w;->close()V

    .line 23
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$l0$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
