.class final Lkotlinx/coroutines/flow/internal/j$a;
.super Lkotlin/t/j/a/k;
.source "Combine.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/internal/j;->a(Lkotlinx/coroutines/flow/f;[Lkotlinx/coroutines/flow/e;Lkotlin/u/c/a;Lkotlin/u/c/q;Lkotlin/t/d;)Ljava/lang/Object;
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
    c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2"
    f = "Combine.kt"
    l = {
        0x39,
        0x4f,
        0x52
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field e:I

.field f:I

.field private synthetic g:Ljava/lang/Object;

.field final synthetic h:[Lkotlinx/coroutines/flow/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlinx/coroutines/flow/e<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic i:Lkotlin/u/c/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/a<",
            "[TT;>;"
        }
    .end annotation
.end field

.field final synthetic j:Lkotlin/u/c/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/q<",
            "Lkotlinx/coroutines/flow/f<",
            "-TR;>;[TT;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic k:Lkotlinx/coroutines/flow/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/f<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>([Lkotlinx/coroutines/flow/e;Lkotlin/u/c/a;Lkotlin/u/c/q;Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lkotlinx/coroutines/flow/e<",
            "+TT;>;",
            "Lkotlin/u/c/a<",
            "[TT;>;",
            "Lkotlin/u/c/q<",
            "-",
            "Lkotlinx/coroutines/flow/f<",
            "-TR;>;-[TT;-",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlinx/coroutines/flow/f<",
            "-TR;>;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlinx/coroutines/flow/internal/j$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lkotlinx/coroutines/flow/internal/j$a;->h:[Lkotlinx/coroutines/flow/e;

    iput-object p2, p0, Lkotlinx/coroutines/flow/internal/j$a;->i:Lkotlin/u/c/a;

    iput-object p3, p0, Lkotlinx/coroutines/flow/internal/j$a;->j:Lkotlin/u/c/q;

    iput-object p4, p0, Lkotlinx/coroutines/flow/internal/j$a;->k:Lkotlinx/coroutines/flow/f;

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

    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/flow/internal/j$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Lkotlinx/coroutines/flow/internal/j$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Lkotlinx/coroutines/flow/internal/j$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 7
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

    new-instance v6, Lkotlinx/coroutines/flow/internal/j$a;

    iget-object v1, p0, Lkotlinx/coroutines/flow/internal/j$a;->h:[Lkotlinx/coroutines/flow/e;

    iget-object v2, p0, Lkotlinx/coroutines/flow/internal/j$a;->i:Lkotlin/u/c/a;

    iget-object v3, p0, Lkotlinx/coroutines/flow/internal/j$a;->j:Lkotlin/u/c/q;

    iget-object v4, p0, Lkotlinx/coroutines/flow/internal/j$a;->k:Lkotlinx/coroutines/flow/f;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lkotlinx/coroutines/flow/internal/j$a;-><init>([Lkotlinx/coroutines/flow/e;Lkotlin/u/c/a;Lkotlin/u/c/q;Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)V

    iput-object p1, v6, Lkotlinx/coroutines/flow/internal/j$a;->g:Ljava/lang/Object;

    return-object v6
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Lkotlinx/coroutines/flow/internal/j$a;->f:I

    const/4 v3, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v6, :cond_2

    if-eq v2, v5, :cond_1

    if-ne v2, v4, :cond_0

    iget v2, v0, Lkotlinx/coroutines/flow/internal/j$a;->e:I

    iget v3, v0, Lkotlinx/coroutines/flow/internal/j$a;->d:I

    iget-object v7, v0, Lkotlinx/coroutines/flow/internal/j$a;->c:Ljava/lang/Object;

    check-cast v7, [B

    iget-object v8, v0, Lkotlinx/coroutines/flow/internal/j$a;->b:Ljava/lang/Object;

    check-cast v8, Lkotlinx/coroutines/channels/e;

    iget-object v9, v0, Lkotlinx/coroutines/flow/internal/j$a;->g:Ljava/lang/Object;

    check-cast v9, [Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move v13, v3

    move-object v14, v9

    move v3, v2

    move-object v2, v7

    move-object v7, v8

    move-object v8, v0

    goto/16 :goto_4

    .line 2
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 3
    :cond_1
    iget v2, v0, Lkotlinx/coroutines/flow/internal/j$a;->e:I

    iget v3, v0, Lkotlinx/coroutines/flow/internal/j$a;->d:I

    iget-object v7, v0, Lkotlinx/coroutines/flow/internal/j$a;->c:Ljava/lang/Object;

    check-cast v7, [B

    iget-object v8, v0, Lkotlinx/coroutines/flow/internal/j$a;->b:Ljava/lang/Object;

    check-cast v8, Lkotlinx/coroutines/channels/e;

    iget-object v9, v0, Lkotlinx/coroutines/flow/internal/j$a;->g:Ljava/lang/Object;

    check-cast v9, [Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move v13, v3

    move-object v14, v9

    move v3, v2

    move-object v2, v7

    move-object v7, v8

    move-object v8, v0

    goto/16 :goto_1

    :cond_2
    iget v2, v0, Lkotlinx/coroutines/flow/internal/j$a;->e:I

    iget v3, v0, Lkotlinx/coroutines/flow/internal/j$a;->d:I

    iget-object v7, v0, Lkotlinx/coroutines/flow/internal/j$a;->c:Ljava/lang/Object;

    check-cast v7, [B

    iget-object v8, v0, Lkotlinx/coroutines/flow/internal/j$a;->b:Ljava/lang/Object;

    check-cast v8, Lkotlinx/coroutines/channels/e;

    iget-object v9, v0, Lkotlinx/coroutines/flow/internal/j$a;->g:Ljava/lang/Object;

    check-cast v9, [Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object/from16 v10, p1

    check-cast v10, Lkotlinx/coroutines/channels/h;

    invoke-virtual {v10}, Lkotlinx/coroutines/channels/h;->k()Ljava/lang/Object;

    move-result-object v10

    move-object v15, v9

    move-object v9, v0

    move-object/from16 v23, v7

    move v7, v2

    move-object/from16 v2, v23

    goto/16 :goto_2

    :cond_3
    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object v2, v0, Lkotlinx/coroutines/flow/internal/j$a;->g:Ljava/lang/Object;

    check-cast v2, Lkotlinx/coroutines/o0;

    .line 4
    iget-object v7, v0, Lkotlinx/coroutines/flow/internal/j$a;->h:[Lkotlinx/coroutines/flow/e;

    array-length v13, v7

    if-nez v13, :cond_4

    .line 5
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;

    return-object v1

    .line 6
    :cond_4
    new-array v14, v13, [Ljava/lang/Object;

    .line 7
    sget-object v8, Lkotlinx/coroutines/flow/internal/r;->b:Lkotlinx/coroutines/internal/e0;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x6

    const/4 v12, 0x0

    move-object v7, v14

    invoke-static/range {v7 .. v12}, Lkotlin/collections/f;->j([Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;)V

    const/4 v7, 0x6

    const/4 v8, 0x0

    .line 8
    invoke-static {v13, v8, v8, v7, v8}, Lkotlinx/coroutines/channels/g;->b(ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/u/c/l;ILjava/lang/Object;)Lkotlinx/coroutines/channels/e;

    move-result-object v21

    .line 9
    new-instance v12, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v12, v13}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v13, :cond_5

    add-int/lit8 v22, v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x0

    .line 10
    new-instance v10, Lkotlinx/coroutines/flow/internal/j$a$a;

    iget-object v11, v0, Lkotlinx/coroutines/flow/internal/j$a;->h:[Lkotlinx/coroutines/flow/e;

    const/16 v20, 0x0

    move-object v15, v10

    move-object/from16 v16, v11

    move/from16 v17, v7

    move-object/from16 v18, v12

    move-object/from16 v19, v21

    invoke-direct/range {v15 .. v20}, Lkotlinx/coroutines/flow/internal/j$a$a;-><init>([Lkotlinx/coroutines/flow/e;ILjava/util/concurrent/atomic/AtomicInteger;Lkotlinx/coroutines/channels/e;Lkotlin/t/d;)V

    const/4 v11, 0x3

    const/4 v15, 0x0

    move-object v7, v2

    move-object/from16 v16, v12

    move-object v12, v15

    invoke-static/range {v7 .. v12}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    move-object/from16 v12, v16

    move/from16 v7, v22

    goto :goto_0

    .line 11
    :cond_5
    new-array v2, v13, [B

    move-object v8, v0

    move-object/from16 v7, v21

    :goto_1
    add-int/2addr v3, v6

    int-to-byte v3, v3

    .line 12
    iput-object v14, v8, Lkotlinx/coroutines/flow/internal/j$a;->g:Ljava/lang/Object;

    iput-object v7, v8, Lkotlinx/coroutines/flow/internal/j$a;->b:Ljava/lang/Object;

    iput-object v2, v8, Lkotlinx/coroutines/flow/internal/j$a;->c:Ljava/lang/Object;

    iput v13, v8, Lkotlinx/coroutines/flow/internal/j$a;->d:I

    iput v3, v8, Lkotlinx/coroutines/flow/internal/j$a;->e:I

    iput v6, v8, Lkotlinx/coroutines/flow/internal/j$a;->f:I

    invoke-interface {v7, v8}, Lkotlinx/coroutines/channels/s;->g(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v1, :cond_6

    return-object v1

    :cond_6
    move-object v9, v8

    move-object v15, v14

    move-object v8, v7

    move v7, v3

    move v3, v13

    :goto_2
    invoke-static {v10}, Lkotlinx/coroutines/channels/h;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lkotlin/collections/b0;

    if-nez v10, :cond_7

    .line 13
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;

    return-object v1

    .line 14
    :cond_7
    invoke-virtual {v10}, Lkotlin/collections/b0;->a()I

    move-result v11

    .line 15
    aget-object v12, v15, v11

    .line 16
    invoke-virtual {v10}, Lkotlin/collections/b0;->b()Ljava/lang/Object;

    move-result-object v10

    aput-object v10, v15, v11

    .line 17
    sget-object v10, Lkotlinx/coroutines/flow/internal/r;->b:Lkotlinx/coroutines/internal/e0;

    if-ne v12, v10, :cond_8

    add-int/lit8 v3, v3, -0x1

    .line 18
    :cond_8
    aget-byte v10, v2, v11

    if-ne v10, v7, :cond_9

    goto :goto_3

    :cond_9
    int-to-byte v10, v7

    .line 19
    aput-byte v10, v2, v11

    .line 20
    invoke-interface {v8}, Lkotlinx/coroutines/channels/s;->e()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v10}, Lkotlinx/coroutines/channels/h;->f(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lkotlin/collections/b0;

    if-nez v10, :cond_7

    :goto_3
    if-nez v3, :cond_c

    .line 21
    iget-object v10, v9, Lkotlinx/coroutines/flow/internal/j$a;->i:Lkotlin/u/c/a;

    invoke-interface {v10}, Lkotlin/u/c/a;->c()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, [Ljava/lang/Object;

    if-nez v10, :cond_b

    .line 22
    iget-object v10, v9, Lkotlinx/coroutines/flow/internal/j$a;->j:Lkotlin/u/c/q;

    iget-object v11, v9, Lkotlinx/coroutines/flow/internal/j$a;->k:Lkotlinx/coroutines/flow/f;

    iput-object v15, v9, Lkotlinx/coroutines/flow/internal/j$a;->g:Ljava/lang/Object;

    iput-object v8, v9, Lkotlinx/coroutines/flow/internal/j$a;->b:Ljava/lang/Object;

    iput-object v2, v9, Lkotlinx/coroutines/flow/internal/j$a;->c:Ljava/lang/Object;

    iput v3, v9, Lkotlinx/coroutines/flow/internal/j$a;->d:I

    iput v7, v9, Lkotlinx/coroutines/flow/internal/j$a;->e:I

    iput v5, v9, Lkotlinx/coroutines/flow/internal/j$a;->f:I

    invoke-interface {v10, v11, v15, v9}, Lkotlin/u/c/q;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v1, :cond_a

    return-object v1

    :cond_a
    move v13, v3

    move v3, v7

    move-object v7, v8

    move-object v8, v9

    move-object v14, v15

    goto :goto_1

    :cond_b
    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0xe

    const/16 v18, 0x0

    move-object v11, v15

    move-object v12, v10

    move-object v5, v15

    move/from16 v15, v16

    move/from16 v16, v17

    move-object/from16 v17, v18

    .line 23
    invoke-static/range {v11 .. v17}, Lkotlin/collections/f;->f([Ljava/lang/Object;[Ljava/lang/Object;IIIILjava/lang/Object;)[Ljava/lang/Object;

    .line 24
    iget-object v11, v9, Lkotlinx/coroutines/flow/internal/j$a;->j:Lkotlin/u/c/q;

    iget-object v12, v9, Lkotlinx/coroutines/flow/internal/j$a;->k:Lkotlinx/coroutines/flow/f;

    iput-object v5, v9, Lkotlinx/coroutines/flow/internal/j$a;->g:Ljava/lang/Object;

    iput-object v8, v9, Lkotlinx/coroutines/flow/internal/j$a;->b:Ljava/lang/Object;

    iput-object v2, v9, Lkotlinx/coroutines/flow/internal/j$a;->c:Ljava/lang/Object;

    iput v3, v9, Lkotlinx/coroutines/flow/internal/j$a;->d:I

    iput v7, v9, Lkotlinx/coroutines/flow/internal/j$a;->e:I

    iput v4, v9, Lkotlinx/coroutines/flow/internal/j$a;->f:I

    invoke-interface {v11, v12, v10, v9}, Lkotlin/u/c/q;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v1, :cond_d

    return-object v1

    :goto_4
    const/4 v5, 0x2

    goto/16 :goto_1

    :cond_c
    move-object v5, v15

    :cond_d
    move v13, v3

    move-object v14, v5

    move v3, v7

    move-object v7, v8

    move-object v8, v9

    goto :goto_4
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Lkotlinx/coroutines/flow/internal/j$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
