.class final Llive/hms/video/sdk/models/w$a;
.super Lkotlin/t/j/a/k;
.source "PerformanceMeasurement.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/models/w;->l(ZLkotlin/t/d;)Ljava/lang/Object;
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
    c = "live.hms.video.sdk.models.PerformanceMeasurement$flushJoin$2"
    f = "PerformanceMeasurement.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/sdk/models/w;

.field final synthetic d:Z


# direct methods
.method constructor <init>(Llive/hms/video/sdk/models/w;ZLkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/w;",
            "Z",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/sdk/models/w$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/sdk/models/w$a;->c:Llive/hms/video/sdk/models/w;

    iput-boolean p2, p0, Llive/hms/video/sdk/models/w$a;->d:Z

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/models/w$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/sdk/models/w$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/sdk/models/w$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance p1, Llive/hms/video/sdk/models/w$a;

    iget-object v0, p0, Llive/hms/video/sdk/models/w$a;->c:Llive/hms/video/sdk/models/w;

    iget-boolean v1, p0, Llive/hms/video/sdk/models/w$a;->d:Z

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/sdk/models/w$a;-><init>(Llive/hms/video/sdk/models/w;ZLkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/sdk/models/w$a;->b:I

    if-nez v0, :cond_1

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 2
    sget-object p1, Llive/hms/video/sdk/models/EVENT_TYPE;->JOIN_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    .line 3
    :try_start_0
    iget-object v0, p0, Llive/hms/video/sdk/models/w$a;->c:Llive/hms/video/sdk/models/w;

    invoke-static {v0}, Llive/hms/video/sdk/models/w;->b(Llive/hms/video/sdk/models/w;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    invoke-virtual {p1}, Llive/hms/video/sdk/models/EVENT_TYPE;->getValue()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 p1, 0x0

    .line 4
    :goto_0
    iget-object v0, p0, Llive/hms/video/sdk/models/w$a;->c:Llive/hms/video/sdk/models/w;

    invoke-static {v0}, Llive/hms/video/sdk/models/w;->c(Llive/hms/video/sdk/models/w;)Z

    move-result v0

    const-string v1, "PerformanceJoinEvents"

    if-eqz p1, :cond_0

    .line 5
    iget-object v2, p0, Llive/hms/video/sdk/models/w$a;->c:Llive/hms/video/sdk/models/w;

    invoke-static {v2}, Llive/hms/video/sdk/models/w;->b(Llive/hms/video/sdk/models/w;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    invoke-static {v2, v3}, Lkotlin/collections/d0;->n(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    .line 6
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "time"

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    invoke-static {v0}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v2, "is_preview_called"

    invoke-interface {v3, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Sending event: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p1, 0x20

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    iget-object p1, p0, Llive/hms/video/sdk/models/w$a;->c:Llive/hms/video/sdk/models/w;

    invoke-static {p1}, Llive/hms/video/sdk/models/w;->a(Llive/hms/video/sdk/models/w;)Llive/hms/video/b/c;

    move-result-object p1

    .line 10
    sget-object v0, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    .line 11
    iget-boolean v1, p0, Llive/hms/video/sdk/models/w$a;->d:Z

    .line 12
    invoke-virtual {v0, v1, v3}, Llive/hms/video/b/b;->h(ZLjava/util/HashMap;)Llive/hms/video/b/a;

    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    .line 14
    invoke-virtual {p1}, Llive/hms/video/b/c;->d()V

    goto :goto_1

    :cond_0
    const-string p1, "Throwing away a flush since the measurement was wrong by not having a time at all"

    .line 15
    invoke-static {v1, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    :goto_1
    iget-object p1, p0, Llive/hms/video/sdk/models/w$a;->c:Llive/hms/video/sdk/models/w;

    invoke-static {p1}, Llive/hms/video/sdk/models/w;->b(Llive/hms/video/sdk/models/w;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 17
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/models/w$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
