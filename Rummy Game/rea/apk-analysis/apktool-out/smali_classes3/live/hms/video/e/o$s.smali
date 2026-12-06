.class final Llive/hms/video/e/o$s;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->E0()V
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
    c = "live.hms.video.sdk.SDKDelegate$onPolicyChangeHandled$1"
    f = "SDKDelegate.kt"
    l = {
        0x189,
        0x18d,
        0x18e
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
            "Llive/hms/video/e/o$s;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$s;->e:Llive/hms/video/e/o;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$s;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$s;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/e/o$s;

    iget-object v0, p0, Llive/hms/video/e/o$s;->e:Llive/hms/video/e/o;

    invoke-direct {p1, v0, p2}, Llive/hms/video/e/o$s;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$s;->d:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_2

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    iget-object v1, p0, Llive/hms/video/e/o$s;->c:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/sdk/models/h;

    iget-object v3, p0, Llive/hms/video/e/o$s;->b:Ljava/lang/Object;

    check-cast v3, Llive/hms/video/e/o;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/e/o$s;->e:Llive/hms/video/e/o;

    iput v4, p0, Llive/hms/video/e/o$s;->d:I

    invoke-static {p1, p0}, Llive/hms/video/e/o;->p(Llive/hms/video/e/o;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    .line 5
    :cond_4
    :goto_0
    iget-object p1, p0, Llive/hms/video/e/o$s;->e:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->h(Llive/hms/video/e/o;)Z

    move-result p1

    if-eqz p1, :cond_7

    .line 6
    iget-object p1, p0, Llive/hms/video/e/o$s;->e:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v1

    if-nez v1, :cond_5

    goto :goto_2

    :cond_5
    iget-object p1, p0, Llive/hms/video/e/o$s;->e:Llive/hms/video/e/o;

    .line 7
    iput-object p1, p0, Llive/hms/video/e/o$s;->b:Ljava/lang/Object;

    iput-object v1, p0, Llive/hms/video/e/o$s;->c:Ljava/lang/Object;

    iput v3, p0, Llive/hms/video/e/o$s;->d:I

    invoke-static {p1, v1, p0}, Llive/hms/video/e/o;->k0(Llive/hms/video/e/o;Llive/hms/video/sdk/models/h;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_6

    return-object v0

    :cond_6
    move-object v3, p1

    :goto_1
    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Llive/hms/video/e/o$s;->b:Ljava/lang/Object;

    iput-object p1, p0, Llive/hms/video/e/o$s;->c:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/e/o$s;->d:I

    invoke-static {v3, v1, p0}, Llive/hms/video/e/o;->X(Llive/hms/video/e/o;Llive/hms/video/sdk/models/h;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    return-object v0

    .line 9
    :cond_7
    :goto_2
    iget-object p1, p0, Llive/hms/video/e/o$s;->e:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v0

    invoke-static {p1, v0}, Llive/hms/video/e/o;->Z(Llive/hms/video/e/o;Llive/hms/video/sdk/models/h;)V

    .line 10
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$s;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
