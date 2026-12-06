.class public final Llive/hms/video/a/d/j;
.super Ljava/lang/Object;
.source "SubscribeDegradationAnalyticsGenerator.kt"

# interfaces
.implements Llive/hms/video/sdk/managers/local/muteonphonecall/c;


# instance fields
.field private final a:Llive/hms/video/b/f;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Llive/hms/video/a/d/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Llive/hms/video/b/f;)V
    .locals 1

    const-string v0, "report"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/a/d/j;->a:Llive/hms/video/b/f;

    const-string p1, "AnEvent"

    .line 3
    iput-object p1, p0, Llive/hms/video/a/d/j;->b:Ljava/lang/String;

    .line 4
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-direct {p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(Ljava/util/Map;)V

    iput-object p1, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/a/d/j;)Llive/hms/video/b/f;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/j;->a:Llive/hms/video/b/f;

    return-object p0
.end method

.method public static final synthetic b(Llive/hms/video/a/d/j;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/j;->b:Ljava/lang/String;

    return-object p0
.end method

.method private final e(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object v0

    new-instance v1, Llive/hms/video/a/d/j$b;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Llive/hms/video/a/d/j$b;-><init>(Llive/hms/video/a/d/j;Lkotlin/t/d;)V

    invoke-static {v0, v1, p1}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic g(Llive/hms/video/a/d/j;JLkotlin/t/d;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p4, p4, 0x1

    if-eqz p4, :cond_0

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Llive/hms/video/a/d/j;->f(JLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final h(JLjava/lang/String;Z)V
    .locals 10

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p3}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/a/d/e;

    if-eqz v0, :cond_0

    .line 2
    iget-object v1, p0, Llive/hms/video/a/d/j;->a:Llive/hms/video/b/f;

    .line 3
    invoke-virtual {v0}, Llive/hms/video/a/d/e;->d()J

    move-result-wide v5

    .line 4
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0}, Llive/hms/video/a/d/e;->c()J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v7

    move-wide v2, p1

    move-object v4, p3

    move v9, p4

    .line 5
    invoke-interface/range {v1 .. v9}, Llive/hms/video/b/f;->a(JLjava/lang/String;JJZ)V

    :cond_0
    return-void
.end method

.method public static synthetic j(Llive/hms/video/a/d/j;Ljava/lang/String;JILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p2

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Llive/hms/video/a/d/j;->i(Ljava/lang/String;J)V

    return-void
.end method


# virtual methods
.method public final c(JZLjava/lang/String;)V
    .locals 10

    const-string v0, "trackId"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/j;->b:Ljava/lang/String;

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Size: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", KnownTrack: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, p4}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ", isDegraded: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    iget-object v0, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p4}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const-wide/16 v1, 0x1

    if-nez v0, :cond_0

    if-eqz p3, :cond_2

    .line 5
    iget-object p3, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v0, Llive/hms/video/a/d/e;

    invoke-direct {v0, p1, p2, v1, v2}, Llive/hms/video/a/d/e;-><init>(JJ)V

    invoke-interface {p3, p4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object p1, p0, Llive/hms/video/a/d/j;->b:Ljava/lang/String;

    iget-object p2, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const-string p3, "Size after adding: "

    invoke-static {p3, p2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_0
    if-nez p3, :cond_1

    .line 7
    iget-object p3, p0, Llive/hms/video/a/d/j;->b:Ljava/lang/String;

    iget-object v0, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "Size after removing: "

    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p3, 0x0

    .line 8
    invoke-direct {p0, p1, p2, p4, p3}, Llive/hms/video/a/d/j;->h(JLjava/lang/String;Z)V

    goto :goto_0

    .line 9
    :cond_1
    iget-object p1, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1, p4}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v3, p1

    check-cast v3, Llive/hms/video/a/d/e;

    if-eqz v3, :cond_2

    .line 10
    iget-object p1, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    const-wide/16 v4, 0x0

    invoke-virtual {v3}, Llive/hms/video/a/d/e;->c()J

    move-result-wide p2

    add-long v6, p2, v1

    const/4 v8, 0x1

    const/4 v9, 0x0

    invoke-static/range {v3 .. v9}, Llive/hms/video/a/d/e;->b(Llive/hms/video/a/d/e;JJILjava/lang/Object;)Llive/hms/video/a/d/e;

    move-result-object p2

    invoke-interface {p1, p4, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iget-object p1, p0, Llive/hms/video/a/d/j;->b:Ljava/lang/String;

    iget-object p2, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p2}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const-string p3, "Size after updating: "

    invoke-static {p3, p2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    :goto_0
    return-void
.end method

.method public final d()V
    .locals 6

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v3, Llive/hms/video/a/d/j$a;

    const/4 v1, 0x0

    invoke-direct {v3, p0, v1}, Llive/hms/video/a/d/j$a;-><init>(Llive/hms/video/a/d/j;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final f(JLkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/j;->b:Ljava/lang/String;

    const-string v1, "Call ended"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    iget-object v0, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 4
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    const-string v2, "it.key"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/String;

    const/4 v2, 0x1

    invoke-direct {p0, p1, p2, v1, v2}, Llive/hms/video/a/d/j;->h(JLjava/lang/String;Z)V

    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p0, Llive/hms/video/a/d/j;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 6
    invoke-direct {p0, p3}, Llive/hms/video/a/d/j;->e(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_1

    return-object p1

    :cond_1
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final i(Ljava/lang/String;J)V
    .locals 2

    const-string v0, "hmsTrackId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/j;->b:Ljava/lang/String;

    const-string v1, "Track removed "

    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p2, p3, p1, v0}, Llive/hms/video/a/d/j;->h(JLjava/lang/String;Z)V

    return-void
.end method
