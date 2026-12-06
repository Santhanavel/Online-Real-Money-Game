.class final Llive/hms/video/e/o$r;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->D0()Lkotlinx/coroutines/z1;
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
    c = "live.hms.video.sdk.SDKDelegate$onPeerListNotificationHandled$1"
    f = "SDKDelegate.kt"
    l = {
        0x2a3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field final synthetic e:Llive/hms/video/e/o;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$r;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$r;->e:Llive/hms/video/e/o;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$r;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$r;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/e/o$r;

    iget-object v0, p0, Llive/hms/video/e/o$r;->e:Llive/hms/video/e/o;

    invoke-direct {p1, v0, p2}, Llive/hms/video/e/o$r;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$r;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Llive/hms/video/e/o$r;->c:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/sdk/models/q;

    iget-object v1, p0, Llive/hms/video/e/o$r;->b:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/e/o;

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
    iget-object p1, p0, Llive/hms/video/e/o$r;->e:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, Llive/hms/video/e/o$r;->e:Llive/hms/video/e/o;

    .line 5
    invoke-static {v1}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object v3

    sget-object v4, Llive/hms/video/sdk/models/EVENT_TYPE;->JOIN_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v3, v4}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    iput-object v1, p0, Llive/hms/video/e/o$r;->b:Ljava/lang/Object;

    iput-object p1, p0, Llive/hms/video/e/o$r;->c:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/e/o$r;->d:I

    invoke-virtual {v3, v2, p0}, Llive/hms/video/sdk/models/w;->l(ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_3

    return-object v0

    :cond_3
    move-object v0, p1

    .line 6
    :goto_0
    invoke-static {v1}, Llive/hms/video/e/o;->l(Llive/hms/video/e/o;)Llive/hms/video/e/i;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_1

    :cond_4
    invoke-interface {p1, v0}, Llive/hms/video/e/i;->h(Llive/hms/video/sdk/models/q;)V

    .line 7
    :goto_1
    iget-object p1, p0, Llive/hms/video/e/o$r;->e:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->N(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/r;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/r;->y()V

    .line 8
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$r;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
