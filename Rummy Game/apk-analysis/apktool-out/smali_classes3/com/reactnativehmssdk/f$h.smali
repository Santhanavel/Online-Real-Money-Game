.class final Lcom/reactnativehmssdk/f$h;
.super Lkotlin/t/j/a/k;
.source "HMSRNSDK.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/reactnativehmssdk/f;->y(Lcom/facebook/react/bridge/ReadableMap;)V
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
    c = "com.reactnativehmssdk.HMSRNSDK$join$1"
    f = "HMSRNSDK.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Lcom/reactnativehmssdk/f;

.field final synthetic d:Llive/hms/video/sdk/models/b;


# direct methods
.method constructor <init>(Lcom/reactnativehmssdk/f;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/reactnativehmssdk/f;",
            "Llive/hms/video/sdk/models/b;",
            "Lkotlin/t/d<",
            "-",
            "Lcom/reactnativehmssdk/f$h;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/reactnativehmssdk/f$h;->c:Lcom/reactnativehmssdk/f;

    iput-object p2, p0, Lcom/reactnativehmssdk/f$h;->d:Llive/hms/video/sdk/models/b;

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

    invoke-virtual {p0, p1, p2}, Lcom/reactnativehmssdk/f$h;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Lcom/reactnativehmssdk/f$h;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Lcom/reactnativehmssdk/f$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Lcom/reactnativehmssdk/f$h;

    iget-object v0, p0, Lcom/reactnativehmssdk/f$h;->c:Lcom/reactnativehmssdk/f;

    iget-object v1, p0, Lcom/reactnativehmssdk/f$h;->d:Llive/hms/video/sdk/models/b;

    invoke-direct {p1, v0, v1, p2}, Lcom/reactnativehmssdk/f$h;-><init>(Lcom/reactnativehmssdk/f;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Lcom/reactnativehmssdk/f$h;->b:I

    if-nez v0, :cond_2

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 2
    :try_start_0
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h;->c:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/reactnativehmssdk/f$h;->d:Llive/hms/video/sdk/models/b;

    .line 4
    new-instance v1, Lcom/reactnativehmssdk/f$h$a;

    iget-object v2, p0, Lcom/reactnativehmssdk/f$h;->c:Lcom/reactnativehmssdk/f;

    invoke-direct {v1, v2}, Lcom/reactnativehmssdk/f$h$a;-><init>(Lcom/reactnativehmssdk/f;)V

    .line 5
    invoke-virtual {p1, v0, v1}, Llive/hms/video/e/h;->q(Llive/hms/video/sdk/models/b;Llive/hms/video/e/i;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 6
    iget-object v0, p0, Lcom/reactnativehmssdk/f$h;->c:Lcom/reactnativehmssdk/f;

    invoke-static {v0}, Lcom/reactnativehmssdk/f;->c(Lcom/reactnativehmssdk/f;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    .line 7
    :goto_0
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h;->c:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_1

    .line 8
    :cond_1
    new-instance v0, Lcom/reactnativehmssdk/f$h$b;

    iget-object v1, p0, Lcom/reactnativehmssdk/f$h;->c:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, v1}, Lcom/reactnativehmssdk/f$h$b;-><init>(Lcom/reactnativehmssdk/f;)V

    .line 9
    invoke-virtual {p1, v0}, Llive/hms/video/e/h;->d(Llive/hms/video/e/e;)V

    .line 10
    :goto_1
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativehmssdk/f$h;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
