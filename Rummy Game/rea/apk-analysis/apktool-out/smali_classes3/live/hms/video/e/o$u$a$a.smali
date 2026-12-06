.class final Llive/hms/video/e/o$u$a$a;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o$u$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "live.hms.video.sdk.SDKDelegate$preview$2$1$1$1"
    f = "SDKDelegate.kt"
    l = {
        0x2c6
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Llive/hms/video/e/o;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$u$a$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$u$a$a;->d:Llive/hms/video/e/o;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$u$a$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$u$a$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$u$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance v0, Llive/hms/video/e/o$u$a$a;

    iget-object v1, p0, Llive/hms/video/e/o$u$a$a;->d:Llive/hms/video/e/o;

    invoke-direct {v0, v1, p2}, Llive/hms/video/e/o$u$a$a;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    iput-object p1, v0, Llive/hms/video/e/o$u$a$a;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$u$a$a;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Llive/hms/video/e/o$u$a$a;->c:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/o0;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object v2, v0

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

    iget-object p1, p0, Llive/hms/video/e/o$u$a$a;->c:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/o0;

    const-wide/16 v3, 0xbb8

    .line 4
    iput-object p1, p0, Llive/hms/video/e/o$u$a$a;->c:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/e/o$u$a$a;->b:I

    invoke-static {v3, v4, p0}, Lkotlinx/coroutines/y0;->a(JLkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v2, p1

    .line 5
    :goto_0
    iget-object p1, p0, Llive/hms/video/e/o$u$a$a;->d:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    iget-object v1, p0, Llive/hms/video/e/o$u$a$a;->d:Llive/hms/video/e/o;

    .line 6
    new-instance v3, Llive/hms/video/a/g/j/b;

    const/4 v4, -0x1

    invoke-direct {v3, v4}, Llive/hms/video/a/g/j/b;-><init>(I)V

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/models/l;->p(Llive/hms/video/a/g/j/b;)V

    .line 7
    invoke-static {}, Lkotlinx/coroutines/d1;->c()Lkotlinx/coroutines/k2;

    move-result-object v3

    const/4 v4, 0x0

    new-instance v5, Llive/hms/video/e/o$u$a$a$a;

    invoke-direct {v5, v1, p1, v0}, Llive/hms/video/e/o$u$a$a$a;-><init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/h;Lkotlin/t/d;)V

    const/4 v6, 0x2

    const/4 v7, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    .line 8
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    :goto_1
    return-object v0
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$u$a$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
