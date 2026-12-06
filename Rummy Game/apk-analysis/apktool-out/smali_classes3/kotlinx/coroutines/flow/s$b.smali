.class public final Lkotlinx/coroutines/flow/s$b;
.super Ljava/lang/Object;
.source "SafeCollector.common.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/s;->b(Lkotlinx/coroutines/flow/e;Ljava/lang/Object;Lkotlin/u/c/q;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/e<",
        "TR;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Lkotlinx/coroutines/flow/e;

.field final synthetic c:Lkotlin/u/c/q;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lkotlinx/coroutines/flow/e;Lkotlin/u/c/q;)V
    .locals 0

    iput-object p1, p0, Lkotlinx/coroutines/flow/s$b;->a:Ljava/lang/Object;

    iput-object p2, p0, Lkotlinx/coroutines/flow/s$b;->b:Lkotlinx/coroutines/flow/e;

    iput-object p3, p0, Lkotlinx/coroutines/flow/s$b;->c:Lkotlin/u/c/q;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f<",
            "-TR;>;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lkotlinx/coroutines/flow/s$b$a;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lkotlinx/coroutines/flow/s$b$a;

    iget v1, v0, Lkotlinx/coroutines/flow/s$b$a;->b:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lkotlinx/coroutines/flow/s$b$a;->b:I

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlinx/coroutines/flow/s$b$a;

    invoke-direct {v0, p0, p2}, Lkotlinx/coroutines/flow/s$b$a;-><init>(Lkotlinx/coroutines/flow/s$b;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Lkotlinx/coroutines/flow/s$b$a;->a:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Lkotlinx/coroutines/flow/s$b$a;->b:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_2

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    iget-object p1, v0, Lkotlinx/coroutines/flow/s$b$a;->f:Ljava/lang/Object;

    check-cast p1, Lkotlin/u/d/x;

    iget-object v2, v0, Lkotlinx/coroutines/flow/s$b$a;->e:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/flow/f;

    iget-object v4, v0, Lkotlinx/coroutines/flow/s$b$a;->d:Ljava/lang/Object;

    check-cast v4, Lkotlinx/coroutines/flow/s$b;

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    new-instance p2, Lkotlin/u/d/x;

    invoke-direct {p2}, Lkotlin/u/d/x;-><init>()V

    iget-object v2, p0, Lkotlinx/coroutines/flow/s$b;->a:Ljava/lang/Object;

    iput-object v2, p2, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 5
    iput-object p0, v0, Lkotlinx/coroutines/flow/s$b$a;->d:Ljava/lang/Object;

    iput-object p1, v0, Lkotlinx/coroutines/flow/s$b$a;->e:Ljava/lang/Object;

    iput-object p2, v0, Lkotlinx/coroutines/flow/s$b$a;->f:Ljava/lang/Object;

    iput v4, v0, Lkotlinx/coroutines/flow/s$b$a;->b:I

    invoke-interface {p1, v2, v0}, Lkotlinx/coroutines/flow/f;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_4

    return-object v1

    :cond_4
    move-object v4, p0

    move-object v2, p1

    move-object p1, p2

    .line 6
    :goto_1
    iget-object p2, v4, Lkotlinx/coroutines/flow/s$b;->b:Lkotlinx/coroutines/flow/e;

    new-instance v5, Lkotlinx/coroutines/flow/s$c;

    iget-object v4, v4, Lkotlinx/coroutines/flow/s$b;->c:Lkotlin/u/c/q;

    invoke-direct {v5, p1, v4, v2}, Lkotlinx/coroutines/flow/s$c;-><init>(Lkotlin/u/d/x;Lkotlin/u/c/q;Lkotlinx/coroutines/flow/f;)V

    const/4 p1, 0x0

    iput-object p1, v0, Lkotlinx/coroutines/flow/s$b$a;->d:Ljava/lang/Object;

    iput-object p1, v0, Lkotlinx/coroutines/flow/s$b$a;->e:Ljava/lang/Object;

    iput-object p1, v0, Lkotlinx/coroutines/flow/s$b$a;->f:Ljava/lang/Object;

    iput v3, v0, Lkotlinx/coroutines/flow/s$b$a;->b:I

    invoke-interface {p2, v5, v0}, Lkotlinx/coroutines/flow/e;->a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    .line 7
    :cond_5
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
