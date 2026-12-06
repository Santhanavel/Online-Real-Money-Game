.class public final Llive/hms/video/e/r;
.super Ljava/lang/Object;
.source "SpeedTestUseCase.kt"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private a:Lkotlinx/coroutines/z1;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/e/r;Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Llive/hms/video/e/r;->b(Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final b(Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/b;",
            "Llive/hms/video/signal/c/d;",
            "Llive/hms/video/e/p;",
            "Llive/hms/video/e/g;",
            "Llive/hms/video/b/c;",
            "Lkotlin/u/c/a<",
            "Lkotlin/q;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p7, Llive/hms/video/e/r$a;

    if-eqz v0, :cond_0

    move-object v0, p7

    check-cast v0, Llive/hms/video/e/r$a;

    iget v1, v0, Llive/hms/video/e/r$a;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/e/r$a;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/e/r$a;

    invoke-direct {v0, p0, p7}, Llive/hms/video/e/r$a;-><init>(Llive/hms/video/e/r;Lkotlin/t/d;)V

    :goto_0
    iget-object p7, v0, Llive/hms/video/e/r$a;->h:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/e/r$a;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget p1, v0, Llive/hms/video/e/r$a;->g:I

    iget-object p2, v0, Llive/hms/video/e/r$a;->b:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Double;

    iget-object p3, v0, Llive/hms/video/e/r$a;->a:Ljava/lang/Object;

    check-cast p3, Llive/hms/video/b/c;

    invoke-static {p7}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_2

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    iget-object p1, v0, Llive/hms/video/e/r$a;->f:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/e/q;

    iget-object p2, v0, Llive/hms/video/e/r$a;->e:Ljava/lang/Object;

    move-object p6, p2

    check-cast p6, Lkotlin/u/c/a;

    iget-object p2, v0, Llive/hms/video/e/r$a;->d:Ljava/lang/Object;

    move-object p5, p2

    check-cast p5, Llive/hms/video/b/c;

    iget-object p2, v0, Llive/hms/video/e/r$a;->c:Ljava/lang/Object;

    move-object p4, p2

    check-cast p4, Llive/hms/video/e/g;

    iget-object p2, v0, Llive/hms/video/e/r$a;->b:Ljava/lang/Object;

    move-object p3, p2

    check-cast p3, Llive/hms/video/e/p;

    iget-object p2, v0, Llive/hms/video/e/r$a;->a:Ljava/lang/Object;

    check-cast p2, Llive/hms/video/signal/c/d;

    invoke-static {p7}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p7}, Lkotlin/m;->b(Ljava/lang/Object;)V

    if-eqz p2, :cond_8

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/b;->b()Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_3

    .line 5
    :cond_4
    new-instance p1, Llive/hms/video/e/q;

    invoke-direct {p1}, Llive/hms/video/e/q;-><init>()V

    .line 6
    iput-object p2, v0, Llive/hms/video/e/r$a;->a:Ljava/lang/Object;

    iput-object p3, v0, Llive/hms/video/e/r$a;->b:Ljava/lang/Object;

    iput-object p4, v0, Llive/hms/video/e/r$a;->c:Ljava/lang/Object;

    iput-object p5, v0, Llive/hms/video/e/r$a;->d:Ljava/lang/Object;

    iput-object p6, v0, Llive/hms/video/e/r$a;->e:Ljava/lang/Object;

    iput-object p1, v0, Llive/hms/video/e/r$a;->f:Ljava/lang/Object;

    iput v4, v0, Llive/hms/video/e/r$a;->j:I

    invoke-virtual {p1, p2, v0}, Llive/hms/video/e/q;->a(Llive/hms/video/signal/c/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p7

    if-ne p7, v1, :cond_5

    return-object v1

    .line 7
    :cond_5
    :goto_1
    check-cast p7, Ljava/lang/Double;

    .line 8
    invoke-interface {p6}, Lkotlin/u/c/a;->c()Ljava/lang/Object;

    .line 9
    invoke-virtual {p2}, Llive/hms/video/signal/c/d;->a()Ljava/util/SortedMap;

    move-result-object p2

    invoke-virtual {p1, p7, p2}, Llive/hms/video/e/q;->b(Ljava/lang/Double;Ljava/util/SortedMap;)I

    move-result p1

    .line 10
    invoke-virtual {p3}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object p2

    if-nez p2, :cond_6

    .line 11
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 12
    :cond_6
    new-instance p3, Llive/hms/video/a/g/j/b;

    invoke-direct {p3, p1}, Llive/hms/video/a/g/j/b;-><init>(I)V

    invoke-virtual {p2, p3}, Llive/hms/video/sdk/models/l;->p(Llive/hms/video/a/g/j/b;)V

    .line 13
    invoke-static {}, Lkotlinx/coroutines/d1;->c()Lkotlinx/coroutines/k2;

    move-result-object p3

    new-instance p6, Llive/hms/video/e/r$b;

    const/4 v2, 0x0

    invoke-direct {p6, p4, p2, v2}, Llive/hms/video/e/r$b;-><init>(Llive/hms/video/e/g;Llive/hms/video/sdk/models/h;Lkotlin/t/d;)V

    iput-object p5, v0, Llive/hms/video/e/r$a;->a:Ljava/lang/Object;

    iput-object p7, v0, Llive/hms/video/e/r$a;->b:Ljava/lang/Object;

    iput-object v2, v0, Llive/hms/video/e/r$a;->c:Ljava/lang/Object;

    iput-object v2, v0, Llive/hms/video/e/r$a;->d:Ljava/lang/Object;

    iput-object v2, v0, Llive/hms/video/e/r$a;->e:Ljava/lang/Object;

    iput-object v2, v0, Llive/hms/video/e/r$a;->f:Ljava/lang/Object;

    iput p1, v0, Llive/hms/video/e/r$a;->g:I

    iput v3, v0, Llive/hms/video/e/r$a;->j:I

    invoke-static {p3, p6, v0}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_7

    return-object v1

    :cond_7
    move-object p3, p5

    move-object p2, p7

    .line 14
    :goto_2
    sget-object p4, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {p4, p1, p2}, Llive/hms/video/b/b;->j(ILjava/lang/Double;)Llive/hms/video/b/a;

    move-result-object p1

    .line 15
    invoke-virtual {p3, p1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    .line 16
    invoke-virtual {p3}, Llive/hms/video/b/c;->d()V

    .line 17
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 18
    :cond_8
    :goto_3
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public static synthetic f(Llive/hms/video/e/r;Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlinx/coroutines/o0;ILjava/lang/Object;)V
    .locals 9

    and-int/lit8 v0, p8, 0x40

    if-eqz v0, :cond_0

    .line 1
    invoke-static {}, Lkotlinx/coroutines/d1;->b()Lkotlinx/coroutines/i0;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v0

    move-object v8, v0

    goto :goto_0

    :cond_0
    move-object/from16 v8, p7

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object v7, p6

    .line 2
    invoke-virtual/range {v1 .. v8}, Llive/hms/video/e/r;->c(Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlinx/coroutines/o0;)V

    return-void
.end method


# virtual methods
.method public final c(Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlinx/coroutines/o0;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/b;",
            "Llive/hms/video/signal/c/d;",
            "Llive/hms/video/e/p;",
            "Llive/hms/video/e/g;",
            "Llive/hms/video/b/c;",
            "Lkotlin/u/c/a<",
            "Lkotlin/q;",
            ">;",
            "Lkotlinx/coroutines/o0;",
            ")V"
        }
    .end annotation

    const-string v0, "hmsConfig"

    move-object v3, p1

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    move-object v5, p3

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsEventsService"

    move-object/from16 v7, p5

    invoke-static {v7, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onComplete"

    move-object/from16 v8, p6

    invoke-static {v8, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    move-object/from16 v10, p7

    invoke-static {v10, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Llive/hms/video/e/r$c;

    const/4 v9, 0x0

    move-object v1, v0

    move-object v2, p0

    move-object v4, p2

    move-object v6, p4

    invoke-direct/range {v1 .. v9}, Llive/hms/video/e/r$c;-><init>(Llive/hms/video/e/r;Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlin/t/d;)V

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x3

    const/4 v4, 0x0

    move-object/from16 p1, p7

    move-object p2, v1

    move-object p3, v2

    move-object p4, v0

    move/from16 p5, v3

    move-object/from16 p6, v4

    invoke-static/range {p1 .. p6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    move-result-object v0

    move-object v1, p0

    iput-object v0, v1, Llive/hms/video/e/r;->a:Lkotlinx/coroutines/z1;

    return-void
.end method

.method public close()V
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/e/r;->a:Lkotlinx/coroutines/z1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {v0, v2, v1, v2}, Lkotlinx/coroutines/z1$a;->a(Lkotlinx/coroutines/z1;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    :goto_0
    return-void
.end method
