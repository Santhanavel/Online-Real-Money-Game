.class final Llive/hms/video/e/h$d;
.super Lkotlin/t/j/a/k;
.source "HMSSDK.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/h;->s(Llive/hms/video/sdk/models/b;Llive/hms/video/e/g;)V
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
    c = "live.hms.video.sdk.HMSSDK$preview$1"
    f = "HMSSDK.kt"
    l = {
        0x19a,
        0x3f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:Ljava/lang/Object;

.field f:I

.field final synthetic g:Llive/hms/video/e/h;

.field final synthetic h:Llive/hms/video/sdk/models/b;

.field final synthetic i:Llive/hms/video/e/g;


# direct methods
.method constructor <init>(Llive/hms/video/e/h;Llive/hms/video/sdk/models/b;Llive/hms/video/e/g;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/h;",
            "Llive/hms/video/sdk/models/b;",
            "Llive/hms/video/e/g;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/h$d;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/h$d;->g:Llive/hms/video/e/h;

    iput-object p2, p0, Llive/hms/video/e/h$d;->h:Llive/hms/video/sdk/models/b;

    iput-object p3, p0, Llive/hms/video/e/h$d;->i:Llive/hms/video/e/g;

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/h$d;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/h$d;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/h$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/e/h$d;

    iget-object v0, p0, Llive/hms/video/e/h$d;->g:Llive/hms/video/e/h;

    iget-object v1, p0, Llive/hms/video/e/h$d;->h:Llive/hms/video/sdk/models/b;

    iget-object v2, p0, Llive/hms/video/e/h$d;->i:Llive/hms/video/e/g;

    invoke-direct {p1, v0, v1, v2, p2}, Llive/hms/video/e/h$d;-><init>(Llive/hms/video/e/h;Llive/hms/video/sdk/models/b;Llive/hms/video/e/g;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/h$d;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Llive/hms/video/e/h$d;->b:Ljava/lang/Object;

    check-cast v0, Lkotlinx/coroutines/g3/b;

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    iget-object v1, p0, Llive/hms/video/e/h$d;->e:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/e/g;

    iget-object v3, p0, Llive/hms/video/e/h$d;->d:Ljava/lang/Object;

    check-cast v3, Llive/hms/video/sdk/models/b;

    iget-object v5, p0, Llive/hms/video/e/h$d;->c:Ljava/lang/Object;

    check-cast v5, Llive/hms/video/e/h;

    iget-object v6, p0, Llive/hms/video/e/h$d;->b:Ljava/lang/Object;

    check-cast v6, Lkotlinx/coroutines/g3/b;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object p1, v6

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/e/h$d;->g:Llive/hms/video/e/h;

    invoke-static {p1}, Llive/hms/video/e/h;->c(Llive/hms/video/e/h;)Lkotlinx/coroutines/g3/b;

    move-result-object p1

    iget-object v5, p0, Llive/hms/video/e/h$d;->g:Llive/hms/video/e/h;

    iget-object v1, p0, Llive/hms/video/e/h$d;->h:Llive/hms/video/sdk/models/b;

    iget-object v6, p0, Llive/hms/video/e/h$d;->i:Llive/hms/video/e/g;

    .line 5
    iput-object p1, p0, Llive/hms/video/e/h$d;->b:Ljava/lang/Object;

    iput-object v5, p0, Llive/hms/video/e/h$d;->c:Ljava/lang/Object;

    iput-object v1, p0, Llive/hms/video/e/h$d;->d:Ljava/lang/Object;

    iput-object v6, p0, Llive/hms/video/e/h$d;->e:Ljava/lang/Object;

    iput v3, p0, Llive/hms/video/e/h$d;->f:I

    invoke-interface {p1, v4, p0}, Lkotlinx/coroutines/g3/b;->a(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_3

    return-object v0

    :cond_3
    move-object v3, v1

    move-object v1, v6

    .line 6
    :goto_0
    :try_start_1
    invoke-static {v5}, Llive/hms/video/e/h;->b(Llive/hms/video/e/h;)Llive/hms/video/e/o;

    move-result-object v5

    iput-object p1, p0, Llive/hms/video/e/h$d;->b:Ljava/lang/Object;

    iput-object v4, p0, Llive/hms/video/e/h$d;->c:Ljava/lang/Object;

    iput-object v4, p0, Llive/hms/video/e/h$d;->d:Ljava/lang/Object;

    iput-object v4, p0, Llive/hms/video/e/h$d;->e:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/e/h$d;->f:I

    invoke-virtual {v5, v3, v1, p0}, Llive/hms/video/e/o;->F0(Llive/hms/video/sdk/models/b;Llive/hms/video/e/g;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v0, p1

    .line 7
    :goto_1
    :try_start_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 8
    invoke-interface {v0, v4}, Lkotlinx/coroutines/g3/b;->b(Ljava/lang/Object;)V

    .line 9
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :catchall_1
    move-exception v0

    move-object v7, v0

    move-object v0, p1

    move-object p1, v7

    .line 10
    :goto_2
    invoke-interface {v0, v4}, Lkotlinx/coroutines/g3/b;->b(Ljava/lang/Object;)V

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/h$d;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
