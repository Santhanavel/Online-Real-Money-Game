.class public final Llive/hms/video/g/a;
.super Ljava/lang/Object;
.source "OfflineAnalyticsManager.kt"


# instance fields
.field private a:Llive/hms/video/database/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Llive/hms/video/database/EventsDatabase;->n:Llive/hms/video/database/EventsDatabase$a;

    invoke-virtual {v0, p1}, Llive/hms/video/database/EventsDatabase$a;->a(Landroid/content/Context;)Llive/hms/video/database/EventsDatabase;

    move-result-object p1

    .line 3
    new-instance v0, Llive/hms/video/database/a;

    invoke-virtual {p1}, Llive/hms/video/database/EventsDatabase;->C()Llive/hms/video/database/c/a;

    move-result-object p1

    invoke-direct {v0, p1}, Llive/hms/video/database/a;-><init>(Llive/hms/video/database/c/a;)V

    iput-object v0, p0, Llive/hms/video/g/a;->a:Llive/hms/video/database/a;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/g/a;)Llive/hms/video/database/a;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/g/a;->a:Llive/hms/video/database/a;

    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/g/a;->a:Llive/hms/video/database/a;

    invoke-virtual {v0, p1, p2}, Llive/hms/video/database/a;->b(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final c(Landroid/content/Context;)V
    .locals 7

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    invoke-virtual {v0, p1}, Llive/hms/video/utils/l;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    .line 2
    invoke-static {}, Lkotlinx/coroutines/d1;->b()Lkotlinx/coroutines/i0;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v1

    new-instance v4, Llive/hms/video/g/a$a;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, v0}, Llive/hms/video/g/a$a;-><init>(Llive/hms/video/g/a;Ljava/lang/String;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final d(Llive/hms/video/database/d/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/database/d/a;",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/g/a$b;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/g/a$b;

    iget v1, v0, Llive/hms/video/g/a$b;->c:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/g/a$b;->c:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/g/a$b;

    invoke-direct {v0, p0, p2}, Llive/hms/video/g/a$b;-><init>(Llive/hms/video/g/a;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/g/a$b;->a:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/g/a$b;->c:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    :try_start_0
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    :try_start_1
    iget-object p2, p0, Llive/hms/video/g/a;->a:Llive/hms/video/database/a;

    iput v3, v0, Llive/hms/video/g/a$b;->c:I

    invoke-virtual {p2, p1, v0}, Llive/hms/video/database/a;->c(Llive/hms/video/database/d/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    const/4 p1, 0x0

    .line 5
    :goto_2
    invoke-static {p1}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final e(Llive/hms/video/database/d/a;)V
    .locals 7

    const-string v0, "analyticsEntityModel"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lkotlinx/coroutines/d1;->b()Lkotlinx/coroutines/i0;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v1

    new-instance v4, Llive/hms/video/g/a$c;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, v0}, Llive/hms/video/g/a$c;-><init>(Llive/hms/video/g/a;Llive/hms/video/database/d/a;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method
