.class final Llive/hms/video/e/o$c;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->m0(Ljava/lang/String;Llive/hms/video/e/d;)V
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
    c = "live.hms.video.sdk.SDKDelegate$changeMetadata$1"
    f = "SDKDelegate.kt"
    l = {
        0x4d3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/e/o;

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:Llive/hms/video/e/d;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Ljava/lang/String;Llive/hms/video/e/d;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Ljava/lang/String;",
            "Llive/hms/video/e/d;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$c;->c:Llive/hms/video/e/o;

    iput-object p2, p0, Llive/hms/video/e/o$c;->d:Ljava/lang/String;

    iput-object p3, p0, Llive/hms/video/e/o$c;->e:Llive/hms/video/e/d;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$c;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$c;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/e/o$c;

    iget-object v0, p0, Llive/hms/video/e/o$c;->c:Llive/hms/video/e/o;

    iget-object v1, p0, Llive/hms/video/e/o$c;->d:Ljava/lang/String;

    iget-object v2, p0, Llive/hms/video/e/o$c;->e:Llive/hms/video/e/d;

    invoke-direct {p1, v0, v1, v2, p2}, Llive/hms/video/e/o$c;-><init>(Llive/hms/video/e/o;Ljava/lang/String;Llive/hms/video/e/d;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$c;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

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
    :try_start_1
    iget-object p1, p0, Llive/hms/video/e/o$c;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object p1

    iget-object v1, p0, Llive/hms/video/e/o$c;->d:Ljava/lang/String;

    iput v2, p0, Llive/hms/video/e/o$c;->b:I

    invoke-interface {p1, v1, p0}, Llive/hms/video/f/b;->j(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 5
    :cond_2
    :goto_0
    iget-object p1, p0, Llive/hms/video/e/o$c;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 6
    iget-object v0, p0, Llive/hms/video/e/o$c;->d:Ljava/lang/String;

    invoke-virtual {p1, v0}, Llive/hms/video/sdk/models/l;->n(Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Llive/hms/video/e/o$c;->c:Llive/hms/video/e/o;

    new-instance v1, Llive/hms/video/sdk/models/x$f;

    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->METADATA_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    invoke-direct {v1, v2, p1}, Llive/hms/video/sdk/models/x$f;-><init>(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    invoke-static {v1}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-static {v0, p1}, Llive/hms/video/e/o;->b(Llive/hms/video/e/o;Ljava/util/List;)V

    .line 8
    :cond_3
    iget-object p1, p0, Llive/hms/video/e/o$c;->e:Llive/hms/video/e/d;

    invoke-interface {p1}, Llive/hms/video/e/d;->onSuccess()V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    .line 9
    :goto_1
    iget-object v0, p0, Llive/hms/video/e/o$c;->e:Llive/hms/video/e/d;

    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 10
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$c;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
