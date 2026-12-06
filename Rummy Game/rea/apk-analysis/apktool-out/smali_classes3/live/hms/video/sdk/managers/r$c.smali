.class final Llive/hms/video/sdk/managers/r$c;
.super Lkotlin/t/j/a/k;
.source "TrackDegradationManager.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/r;->w(Llive/hms/video/sdk/models/z/e;)V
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
    c = "live.hms.video.sdk.managers.TrackDegradationManager$executeTrackDegradationParameters$1$1"
    f = "TrackDegradationManager.kt"
    l = {
        0x4e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field final synthetic e:Llive/hms/video/sdk/managers/r;

.field final synthetic f:Llive/hms/video/sdk/models/z/e;

.field final synthetic g:Lkotlinx/coroutines/o0;


# direct methods
.method constructor <init>(Llive/hms/video/sdk/managers/r;Llive/hms/video/sdk/models/z/e;Lkotlinx/coroutines/o0;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/managers/r;",
            "Llive/hms/video/sdk/models/z/e;",
            "Lkotlinx/coroutines/o0;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/sdk/managers/r$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    iput-object p2, p0, Llive/hms/video/sdk/managers/r$c;->f:Llive/hms/video/sdk/models/z/e;

    iput-object p3, p0, Llive/hms/video/sdk/managers/r$c;->g:Lkotlinx/coroutines/o0;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/managers/r$c;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/sdk/managers/r$c;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/sdk/managers/r$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/sdk/managers/r$c;

    iget-object v0, p0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    iget-object v1, p0, Llive/hms/video/sdk/managers/r$c;->f:Llive/hms/video/sdk/models/z/e;

    iget-object v2, p0, Llive/hms/video/sdk/managers/r$c;->g:Lkotlinx/coroutines/o0;

    invoke-direct {p1, v0, v1, v2, p2}, Llive/hms/video/sdk/managers/r$c;-><init>(Llive/hms/video/sdk/managers/r;Llive/hms/video/sdk/models/z/e;Lkotlinx/coroutines/o0;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/sdk/managers/r$c;->d:I

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    iget-object v1, v0, Llive/hms/video/sdk/managers/r$c;->c:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/sdk/managers/r;

    iget-object v2, v0, Llive/hms/video/sdk/managers/r$c;->b:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/a/d/m;

    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_0

    .line 2
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 3
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object v2, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    new-instance v15, Llive/hms/video/a/d/m;

    .line 5
    new-instance v12, Llive/hms/video/a/d/k;

    .line 6
    invoke-static {v2}, Llive/hms/video/sdk/managers/r;->l(Llive/hms/video/sdk/managers/r;)Llive/hms/video/e/p;

    move-result-object v5

    .line 7
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    invoke-static {v4}, Llive/hms/video/sdk/managers/r;->c(Llive/hms/video/sdk/managers/r;)Lkotlin/u/c/l;

    move-result-object v6

    .line 8
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    invoke-static {v4}, Llive/hms/video/sdk/managers/r;->a(Llive/hms/video/sdk/managers/r;)Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    move-result-object v7

    .line 9
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    invoke-static {v4}, Llive/hms/video/sdk/managers/r;->m(Llive/hms/video/sdk/managers/r;)Llive/hms/video/a/d/j;

    move-result-object v8

    const/4 v9, 0x0

    const/16 v10, 0x10

    const/4 v11, 0x0

    move-object v4, v12

    .line 10
    invoke-direct/range {v4 .. v11}, Llive/hms/video/a/d/k;-><init>(Llive/hms/video/e/p;Lkotlin/u/c/l;Llive/hms/video/sdk/managers/local/muteonphonecall/a;Llive/hms/video/a/d/j;Llive/hms/video/a/d/p;ILkotlin/u/d/g;)V

    .line 11
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    invoke-static {v4}, Llive/hms/video/sdk/managers/r;->f(Llive/hms/video/sdk/managers/r;)Lkotlinx/coroutines/flow/x;

    move-result-object v6

    .line 12
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->f:Llive/hms/video/sdk/models/z/e;

    invoke-virtual {v4}, Llive/hms/video/sdk/models/z/e;->b()J

    move-result-wide v7

    const-wide/16 v9, 0x1388

    .line 13
    iget-object v11, v0, Llive/hms/video/sdk/managers/r$c;->g:Lkotlinx/coroutines/o0;

    .line 14
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->f:Llive/hms/video/sdk/models/z/e;

    invoke-virtual {v4}, Llive/hms/video/sdk/models/z/e;->a()J

    move-result-wide v4

    long-to-int v13, v4

    .line 15
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->f:Llive/hms/video/sdk/models/z/e;

    invoke-virtual {v4}, Llive/hms/video/sdk/models/z/e;->c()J

    move-result-wide v4

    long-to-int v14, v4

    const/4 v4, 0x2

    new-array v4, v4, [Lkotlinx/coroutines/flow/e;

    const/4 v5, 0x0

    const/16 v16, 0x0

    .line 16
    invoke-static/range {v16 .. v16}, Lkotlinx/coroutines/flow/g;->o(Ljava/lang/Object;)Lkotlinx/coroutines/flow/e;

    move-result-object v16

    aput-object v16, v4, v5

    iget-object v5, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    invoke-static {v5}, Llive/hms/video/sdk/managers/r;->a(Llive/hms/video/sdk/managers/r;)Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    move-result-object v5

    invoke-virtual {v5}, Llive/hms/video/sdk/managers/local/muteonphonecall/a;->b()Lkotlinx/coroutines/flow/u;

    move-result-object v5

    aput-object v5, v4, v3

    invoke-static {v4}, Lkotlinx/coroutines/flow/g;->s([Lkotlinx/coroutines/flow/e;)Lkotlinx/coroutines/flow/e;

    move-result-object v16

    .line 17
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    invoke-static {v4}, Llive/hms/video/sdk/managers/r;->g(Llive/hms/video/sdk/managers/r;)Lkotlin/u/c/l;

    move-result-object v17

    .line 18
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    invoke-static {v4}, Llive/hms/video/sdk/managers/r;->c(Llive/hms/video/sdk/managers/r;)Lkotlin/u/c/l;

    move-result-object v18

    .line 19
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    invoke-static {v4}, Llive/hms/video/sdk/managers/r;->l(Llive/hms/video/sdk/managers/r;)Llive/hms/video/e/p;

    move-result-object v19

    move-object v4, v15

    move-object v5, v12

    move v12, v13

    move v13, v14

    move-object/from16 v14, v16

    move-object v3, v15

    move-object/from16 v15, v17

    move-object/from16 v16, v18

    move-object/from16 v17, v19

    .line 20
    invoke-direct/range {v4 .. v17}, Llive/hms/video/a/d/m;-><init>(Llive/hms/video/a/d/f;Lkotlinx/coroutines/flow/x;JJLkotlinx/coroutines/o0;IILkotlinx/coroutines/flow/e;Lkotlin/u/c/l;Lkotlin/u/c/l;Llive/hms/video/e/p;)V

    .line 21
    iget-object v4, v0, Llive/hms/video/sdk/managers/r$c;->e:Llive/hms/video/sdk/managers/r;

    const-wide/16 v5, 0x3e8

    .line 22
    new-instance v7, Llive/hms/video/sdk/managers/r$c$a;

    invoke-direct {v7, v4}, Llive/hms/video/sdk/managers/r$c$a;-><init>(Llive/hms/video/sdk/managers/r;)V

    iput-object v3, v0, Llive/hms/video/sdk/managers/r$c;->b:Ljava/lang/Object;

    iput-object v2, v0, Llive/hms/video/sdk/managers/r$c;->c:Ljava/lang/Object;

    const/4 v4, 0x1

    iput v4, v0, Llive/hms/video/sdk/managers/r$c;->d:I

    invoke-virtual {v3, v5, v6, v7, v0}, Llive/hms/video/a/d/m;->W(JLkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_2

    return-object v1

    :cond_2
    move-object v1, v2

    move-object v2, v3

    .line 23
    :goto_0
    sget-object v3, Lkotlin/q;->a:Lkotlin/q;

    .line 24
    invoke-static {v1, v2}, Llive/hms/video/sdk/managers/r;->p(Llive/hms/video/sdk/managers/r;Llive/hms/video/a/d/m;)V

    .line 25
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;

    return-object v1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/managers/r$c;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
