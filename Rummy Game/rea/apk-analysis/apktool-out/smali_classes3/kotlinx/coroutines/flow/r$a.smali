.class final Lkotlinx/coroutines/flow/r$a;
.super Lkotlin/t/j/a/k;
.source "Share.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/r;->b(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/u;Lkotlinx/coroutines/flow/c0;Ljava/lang/Object;)Lkotlinx/coroutines/z1;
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
    c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1"
    f = "Share.kt"
    l = {
        0xd6,
        0xda,
        0xdb,
        0xe1
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Lkotlinx/coroutines/flow/c0;

.field final synthetic d:Lkotlinx/coroutines/flow/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/e<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlinx/coroutines/flow/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/u<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic f:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlinx/coroutines/flow/c0;Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/u;Ljava/lang/Object;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/c0;",
            "Lkotlinx/coroutines/flow/e<",
            "+TT;>;",
            "Lkotlinx/coroutines/flow/u<",
            "TT;>;TT;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlinx/coroutines/flow/r$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lkotlinx/coroutines/flow/r$a;->c:Lkotlinx/coroutines/flow/c0;

    iput-object p2, p0, Lkotlinx/coroutines/flow/r$a;->d:Lkotlinx/coroutines/flow/e;

    iput-object p3, p0, Lkotlinx/coroutines/flow/r$a;->e:Lkotlinx/coroutines/flow/u;

    iput-object p4, p0, Lkotlinx/coroutines/flow/r$a;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/flow/r$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Lkotlinx/coroutines/flow/r$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Lkotlinx/coroutines/flow/r$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 6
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

    new-instance p1, Lkotlinx/coroutines/flow/r$a;

    iget-object v1, p0, Lkotlinx/coroutines/flow/r$a;->c:Lkotlinx/coroutines/flow/c0;

    iget-object v2, p0, Lkotlinx/coroutines/flow/r$a;->d:Lkotlinx/coroutines/flow/e;

    iget-object v3, p0, Lkotlinx/coroutines/flow/r$a;->e:Lkotlinx/coroutines/flow/u;

    iget-object v4, p0, Lkotlinx/coroutines/flow/r$a;->f:Ljava/lang/Object;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lkotlinx/coroutines/flow/r$a;-><init>(Lkotlinx/coroutines/flow/c0;Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/u;Ljava/lang/Object;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Lkotlinx/coroutines/flow/r$a;->b:I

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-eq v1, v3, :cond_2

    if-ne v1, v2, :cond_0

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

    goto :goto_1

    :cond_2
    :goto_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Lkotlinx/coroutines/flow/r$a;->c:Lkotlinx/coroutines/flow/c0;

    sget-object v1, Lkotlinx/coroutines/flow/c0;->a:Lkotlinx/coroutines/flow/c0$a;

    invoke-virtual {v1}, Lkotlinx/coroutines/flow/c0$a;->c()Lkotlinx/coroutines/flow/c0;

    move-result-object v1

    if-ne p1, v1, :cond_4

    .line 5
    iget-object p1, p0, Lkotlinx/coroutines/flow/r$a;->d:Lkotlinx/coroutines/flow/e;

    iget-object v1, p0, Lkotlinx/coroutines/flow/r$a;->e:Lkotlinx/coroutines/flow/u;

    iput v5, p0, Lkotlinx/coroutines/flow/r$a;->b:I

    invoke-interface {p1, v1, p0}, Lkotlinx/coroutines/flow/e;->a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    return-object v0

    .line 6
    :cond_4
    iget-object p1, p0, Lkotlinx/coroutines/flow/r$a;->c:Lkotlinx/coroutines/flow/c0;

    sget-object v1, Lkotlinx/coroutines/flow/c0;->a:Lkotlinx/coroutines/flow/c0$a;

    invoke-virtual {v1}, Lkotlinx/coroutines/flow/c0$a;->d()Lkotlinx/coroutines/flow/c0;

    move-result-object v1

    const/4 v5, 0x0

    if-ne p1, v1, :cond_6

    .line 7
    iget-object p1, p0, Lkotlinx/coroutines/flow/r$a;->e:Lkotlinx/coroutines/flow/u;

    invoke-interface {p1}, Lkotlinx/coroutines/flow/u;->j()Lkotlinx/coroutines/flow/g0;

    move-result-object p1

    new-instance v1, Lkotlinx/coroutines/flow/r$a$a;

    invoke-direct {v1, v5}, Lkotlinx/coroutines/flow/r$a$a;-><init>(Lkotlin/t/d;)V

    iput v4, p0, Lkotlinx/coroutines/flow/r$a;->b:I

    invoke-static {p1, v1, p0}, Lkotlinx/coroutines/flow/g;->l(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    .line 8
    :cond_5
    :goto_1
    iget-object p1, p0, Lkotlinx/coroutines/flow/r$a;->d:Lkotlinx/coroutines/flow/e;

    iget-object v1, p0, Lkotlinx/coroutines/flow/r$a;->e:Lkotlinx/coroutines/flow/u;

    iput v3, p0, Lkotlinx/coroutines/flow/r$a;->b:I

    invoke-interface {p1, v1, p0}, Lkotlinx/coroutines/flow/e;->a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    return-object v0

    .line 9
    :cond_6
    iget-object p1, p0, Lkotlinx/coroutines/flow/r$a;->c:Lkotlinx/coroutines/flow/c0;

    iget-object v1, p0, Lkotlinx/coroutines/flow/r$a;->e:Lkotlinx/coroutines/flow/u;

    invoke-interface {v1}, Lkotlinx/coroutines/flow/u;->j()Lkotlinx/coroutines/flow/g0;

    move-result-object v1

    invoke-interface {p1, v1}, Lkotlinx/coroutines/flow/c0;->a(Lkotlinx/coroutines/flow/g0;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 10
    invoke-static {p1}, Lkotlinx/coroutines/flow/g;->h(Lkotlinx/coroutines/flow/e;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 11
    new-instance v1, Lkotlinx/coroutines/flow/r$a$b;

    iget-object v3, p0, Lkotlinx/coroutines/flow/r$a;->d:Lkotlinx/coroutines/flow/e;

    iget-object v4, p0, Lkotlinx/coroutines/flow/r$a;->e:Lkotlinx/coroutines/flow/u;

    iget-object v6, p0, Lkotlinx/coroutines/flow/r$a;->f:Ljava/lang/Object;

    invoke-direct {v1, v3, v4, v6, v5}, Lkotlinx/coroutines/flow/r$a$b;-><init>(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/flow/u;Ljava/lang/Object;Lkotlin/t/d;)V

    iput v2, p0, Lkotlinx/coroutines/flow/r$a;->b:I

    invoke-static {p1, v1, p0}, Lkotlinx/coroutines/flow/g;->g(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    return-object v0

    .line 12
    :cond_7
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/flow/r$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
