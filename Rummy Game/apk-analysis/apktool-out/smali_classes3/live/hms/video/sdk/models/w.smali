.class public final Llive/hms/video/sdk/models/w;
.super Ljava/lang/Object;
.source "PerformanceMeasurement.kt"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private a:Llive/hms/video/b/c;

.field private final b:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private c:J

.field private d:Z


# direct methods
.method public constructor <init>(Llive/hms/video/b/c;)V
    .locals 1

    const-string v0, "analyticsEventsService"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llive/hms/video/sdk/models/w;->a:Llive/hms/video/b/c;

    .line 2
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object p1, p0, Llive/hms/video/sdk/models/w;->b:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/sdk/models/w;)Llive/hms/video/b/c;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/models/w;->a:Llive/hms/video/b/c;

    return-object p0
.end method

.method public static final synthetic b(Llive/hms/video/sdk/models/w;)Ljava/util/concurrent/ConcurrentHashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/models/w;->b:Ljava/util/concurrent/ConcurrentHashMap;

    return-object p0
.end method

.method public static final synthetic c(Llive/hms/video/sdk/models/w;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Llive/hms/video/sdk/models/w;->d:Z

    return p0
.end method


# virtual methods
.method public close()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Llive/hms/video/sdk/models/w;->d:Z

    .line 2
    iget-object v0, p0, Llive/hms/video/sdk/models/w;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    return-void
.end method

.method public final f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;
    .locals 5

    const-string v0, "eventType"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/EVENT_TYPE;->getValue()Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 3
    :try_start_0
    iget-object v3, p0, Llive/hms/video/sdk/models/w;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v3, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_0

    .line 4
    iget-object p1, p0, Llive/hms/video/sdk/models/w;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    sub-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_0
    const-string v0, "Error recording ending "

    .line 5
    invoke-static {v0, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "PerformanceJoinEvents"

    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    return-object p0
.end method

.method public final g(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/w;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iget-wide v3, p0, Llive/hms/video/sdk/models/w;->c:J

    sub-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v2, "time"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v0, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    .line 3
    iget-object v1, p0, Llive/hms/video/sdk/models/w;->b:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    invoke-static {v1, v2}, Lkotlin/collections/d0;->n(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    check-cast v2, Ljava/util/HashMap;

    .line 4
    invoke-virtual {v0, p1, v2}, Llive/hms/video/b/b;->k(ZLjava/util/HashMap;)Llive/hms/video/b/a;

    move-result-object p1

    .line 5
    iget-object v0, p0, Llive/hms/video/sdk/models/w;->a:Llive/hms/video/b/c;

    invoke-virtual {v0, p1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    invoke-virtual {v0}, Llive/hms/video/b/c;->d()V

    const-string v0, "Fire preview measurement: "

    .line 6
    invoke-static {v0, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "PerformanceJoinEvents"

    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final l(ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    invoke-virtual {v0}, Llive/hms/video/utils/j;->j()Lkotlin/t/g;

    move-result-object v0

    new-instance v1, Llive/hms/video/sdk/models/w$a;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, Llive/hms/video/sdk/models/w$a;-><init>(Llive/hms/video/sdk/models/w;ZLkotlin/t/d;)V

    invoke-static {v0, v1, p2}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final m(Llive/hms/video/sdk/models/EVENT_TYPE;)V
    .locals 3

    const-string v0, "eventType"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/EVENT_TYPE;->getValue()Ljava/lang/String;

    move-result-object p1

    .line 2
    iget-object v0, p0, Llive/hms/video/sdk/models/w;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final p()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Llive/hms/video/sdk/models/w;->c:J

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Llive/hms/video/sdk/models/w;->d:Z

    return-void
.end method
