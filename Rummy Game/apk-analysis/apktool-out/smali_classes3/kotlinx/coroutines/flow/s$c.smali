.class final Lkotlinx/coroutines/flow/s$c;
.super Ljava/lang/Object;
.source "Transform.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/s;->b(Lkotlinx/coroutines/flow/e;Ljava/lang/Object;Lkotlin/u/c/q;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/f;",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/u/d/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/d/x<",
            "TR;>;"
        }
    .end annotation
.end field

.field final synthetic b:Lkotlin/u/c/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/q<",
            "TR;TT;",
            "Lkotlin/t/d<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Lkotlinx/coroutines/flow/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/f<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/u/d/x;Lkotlin/u/c/q;Lkotlinx/coroutines/flow/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/d/x<",
            "TR;>;",
            "Lkotlin/u/c/q<",
            "-TR;-TT;-",
            "Lkotlin/t/d<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlinx/coroutines/flow/f<",
            "-TR;>;)V"
        }
    .end annotation

    iput-object p1, p0, Lkotlinx/coroutines/flow/s$c;->a:Lkotlin/u/d/x;

    iput-object p2, p0, Lkotlinx/coroutines/flow/s$c;->b:Lkotlin/u/c/q;

    iput-object p3, p0, Lkotlinx/coroutines/flow/s$c;->c:Lkotlinx/coroutines/flow/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Lkotlinx/coroutines/flow/s$c$a;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lkotlinx/coroutines/flow/s$c$a;

    iget v1, v0, Lkotlinx/coroutines/flow/s$c$a;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lkotlinx/coroutines/flow/s$c$a;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlinx/coroutines/flow/s$c$a;

    invoke-direct {v0, p0, p2}, Lkotlinx/coroutines/flow/s$c$a;-><init>(Lkotlinx/coroutines/flow/s$c;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Lkotlinx/coroutines/flow/s$c$a;->c:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Lkotlinx/coroutines/flow/s$c$a;->e:I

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
    iget-object p1, v0, Lkotlinx/coroutines/flow/s$c$a;->b:Ljava/lang/Object;

    check-cast p1, Lkotlin/u/d/x;

    iget-object v2, v0, Lkotlinx/coroutines/flow/s$c$a;->a:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/flow/s$c;

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p2, p0, Lkotlinx/coroutines/flow/s$c;->a:Lkotlin/u/d/x;

    iget-object v2, p0, Lkotlinx/coroutines/flow/s$c;->b:Lkotlin/u/c/q;

    iget-object v5, p2, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    iput-object p0, v0, Lkotlinx/coroutines/flow/s$c$a;->a:Ljava/lang/Object;

    iput-object p2, v0, Lkotlinx/coroutines/flow/s$c$a;->b:Ljava/lang/Object;

    iput v4, v0, Lkotlinx/coroutines/flow/s$c$a;->e:I

    invoke-interface {v2, v5, p1, v0}, Lkotlin/u/c/q;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v2, p0

    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    .line 5
    :goto_1
    iput-object p2, p1, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 6
    iget-object p1, v2, Lkotlinx/coroutines/flow/s$c;->c:Lkotlinx/coroutines/flow/f;

    iget-object p2, v2, Lkotlinx/coroutines/flow/s$c;->a:Lkotlin/u/d/x;

    iget-object p2, p2, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, v0, Lkotlinx/coroutines/flow/s$c$a;->a:Ljava/lang/Object;

    iput-object v2, v0, Lkotlinx/coroutines/flow/s$c$a;->b:Ljava/lang/Object;

    iput v3, v0, Lkotlinx/coroutines/flow/s$c$a;->e:I

    invoke-interface {p1, p2, v0}, Lkotlinx/coroutines/flow/f;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    .line 7
    :cond_5
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
