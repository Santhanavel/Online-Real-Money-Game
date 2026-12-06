.class final Llive/hms/video/g/a$a;
.super Lkotlin/t/j/a/k;
.source "OfflineAnalyticsManager.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/g/a;->c(Landroid/content/Context;)V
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
    c = "live.hms.video.viewModels.OfflineAnalyticsManager$flushExistingLogs$1"
    f = "OfflineAnalyticsManager.kt"
    l = {
        0x28,
        0x2a,
        0x2c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:Ljava/lang/Object;

.field f:Ljava/lang/Object;

.field g:Ljava/lang/Object;

.field h:I

.field final synthetic i:Llive/hms/video/g/a;

.field final synthetic j:Ljava/lang/String;


# direct methods
.method constructor <init>(Llive/hms/video/g/a;Ljava/lang/String;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/g/a;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/g/a$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/g/a$a;->i:Llive/hms/video/g/a;

    iput-object p2, p0, Llive/hms/video/g/a$a;->j:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/g/a$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/g/a$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/g/a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/g/a$a;

    iget-object v0, p0, Llive/hms/video/g/a$a;->i:Llive/hms/video/g/a;

    iget-object v1, p0, Llive/hms/video/g/a$a;->j:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/g/a$a;-><init>(Llive/hms/video/g/a;Ljava/lang/String;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/g/a$a;->h:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Llive/hms/video/g/a$a;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/Collection;

    iget-object v4, p0, Llive/hms/video/g/a$a;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/Iterator;

    iget-object v5, p0, Llive/hms/video/g/a$a;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/Collection;

    iget-object v6, p0, Llive/hms/video/g/a$a;->c:Ljava/lang/Object;

    check-cast v6, Llive/hms/video/g/a;

    iget-object v7, p0, Llive/hms/video/g/a$a;->b:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object v8, p0

    goto/16 :goto_4

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    iget-object v1, p0, Llive/hms/video/g/a$a;->g:Ljava/lang/Object;

    check-cast v1, Ljava/util/Collection;

    iget-object v4, p0, Llive/hms/video/g/a$a;->f:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/database/d/a;

    iget-object v5, p0, Llive/hms/video/g/a$a;->e:Ljava/lang/Object;

    check-cast v5, Ljava/util/Iterator;

    iget-object v6, p0, Llive/hms/video/g/a$a;->d:Ljava/lang/Object;

    check-cast v6, Ljava/util/Collection;

    iget-object v7, p0, Llive/hms/video/g/a$a;->c:Ljava/lang/Object;

    check-cast v7, Llive/hms/video/g/a;

    iget-object v8, p0, Llive/hms/video/g/a$a;->b:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object v9, v8

    move-object v8, p0

    move-object v11, v7

    move-object v7, v4

    move-object v4, v5

    move-object v5, v6

    :goto_0
    move-object v6, v11

    goto :goto_3

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/g/a$a;->i:Llive/hms/video/g/a;

    invoke-static {p1}, Llive/hms/video/g/a;->a(Llive/hms/video/g/a;)Llive/hms/video/database/a;

    move-result-object p1

    iput v4, p0, Llive/hms/video/g/a$a;->h:I

    invoke-virtual {p1, p0}, Llive/hms/video/database/a;->d(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    .line 5
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Iterable;

    iget-object v1, p0, Llive/hms/video/g/a$a;->j:Ljava/lang/String;

    iget-object v4, p0, Llive/hms/video/g/a$a;->i:Llive/hms/video/g/a;

    .line 6
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {p1, v6}, Lkotlin/collections/m;->r(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v6, p0

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 8
    check-cast v7, Llive/hms/video/database/d/a;

    .line 9
    invoke-virtual {v7, v1}, Llive/hms/video/database/d/a;->i(Ljava/lang/String;)V

    .line 10
    invoke-static {v4}, Llive/hms/video/g/a;->a(Llive/hms/video/g/a;)Llive/hms/video/database/a;

    move-result-object v8

    iput-object v1, v6, Llive/hms/video/g/a$a;->b:Ljava/lang/Object;

    iput-object v4, v6, Llive/hms/video/g/a$a;->c:Ljava/lang/Object;

    iput-object v5, v6, Llive/hms/video/g/a$a;->d:Ljava/lang/Object;

    iput-object p1, v6, Llive/hms/video/g/a$a;->e:Ljava/lang/Object;

    iput-object v7, v6, Llive/hms/video/g/a$a;->f:Ljava/lang/Object;

    iput-object v5, v6, Llive/hms/video/g/a$a;->g:Ljava/lang/Object;

    iput v3, v6, Llive/hms/video/g/a$a;->h:I

    invoke-virtual {v8, v7, v6}, Llive/hms/video/database/a;->c(Llive/hms/video/database/d/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v0, :cond_5

    return-object v0

    :cond_5
    move-object v9, v1

    move-object v1, v5

    move-object v11, v4

    move-object v4, p1

    move-object p1, v8

    move-object v8, v6

    goto :goto_0

    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_7

    .line 11
    invoke-static {v6}, Llive/hms/video/g/a;->a(Llive/hms/video/g/a;)Llive/hms/video/database/a;

    move-result-object p1

    iput-object v9, v8, Llive/hms/video/g/a$a;->b:Ljava/lang/Object;

    iput-object v6, v8, Llive/hms/video/g/a$a;->c:Ljava/lang/Object;

    iput-object v5, v8, Llive/hms/video/g/a$a;->d:Ljava/lang/Object;

    iput-object v4, v8, Llive/hms/video/g/a$a;->e:Ljava/lang/Object;

    iput-object v1, v8, Llive/hms/video/g/a$a;->f:Ljava/lang/Object;

    const/4 v10, 0x0

    iput-object v10, v8, Llive/hms/video/g/a$a;->g:Ljava/lang/Object;

    iput v2, v8, Llive/hms/video/g/a$a;->h:I

    invoke-virtual {p1, v7, v8}, Llive/hms/video/database/a;->a(Llive/hms/video/database/d/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    move-object v7, v9

    :goto_4
    move-object p1, v4

    move-object v4, v6

    move-object v6, v8

    goto :goto_5

    :cond_7
    move-object p1, v4

    move-object v4, v6

    move-object v6, v8

    move-object v7, v9

    .line 12
    :goto_5
    sget-object v8, Lkotlin/q;->a:Lkotlin/q;

    invoke-interface {v1, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object v1, v7

    goto :goto_2

    .line 13
    :cond_8
    check-cast v5, Ljava/util/List;

    .line 14
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/g/a$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
