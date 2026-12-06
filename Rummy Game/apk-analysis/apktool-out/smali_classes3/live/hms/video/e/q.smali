.class public final Llive/hms/video/e/q;
.super Ljava/lang/Object;
.source "SpeedTest.kt"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final c(Llive/hms/video/signal/c/d;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/signal/c/d;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/k<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p2, Lokhttp3/d0$a;

    invoke-direct {p2}, Lokhttp3/d0$a;-><init>()V

    .line 2
    invoke-virtual {p1}, Llive/hms/video/signal/c/d;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    .line 3
    invoke-virtual {p2}, Lokhttp3/d0$a;->d()Lokhttp3/d0$a;

    .line 4
    invoke-virtual {p2}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object p2

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    .line 5
    :try_start_0
    sget-object v3, Llive/hms/video/c/h;->a:Llive/hms/video/c/h;

    .line 6
    invoke-virtual {v3}, Llive/hms/video/c/h;->a()Lokhttp3/c0;

    move-result-object v3

    .line 7
    invoke-virtual {v3, p2}, Lokhttp3/c0;->a(Lokhttp3/d0;)Lokhttp3/f;

    move-result-object p2

    .line 8
    invoke-static {p2}, Lcom/google/firebase/perf/network/FirebasePerfOkHttpClient;->execute(Lokhttp3/f;)Lokhttp3/f0;

    move-result-object p2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 9
    :try_start_1
    invoke-virtual {p2}, Lokhttp3/f0;->y()Z

    move-result v3

    if-eqz v3, :cond_4

    .line 10
    invoke-virtual {p2}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v3

    if-nez v3, :cond_0

    move-object v3, v0

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, Lokhttp3/g0;->m()Lf2/h;

    move-result-object v3

    :goto_0
    if-nez v3, :cond_1

    move-object p1, v0

    move-object v5, p1

    goto :goto_1

    .line 11
    :cond_1
    new-instance v4, Lf2/f;

    invoke-direct {v4}, Lf2/f;-><init>()V

    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-static {v5, v6}, Lkotlin/t/j/a/b;->d(J)Ljava/lang/Long;

    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 13
    :cond_2
    :try_start_2
    invoke-interface {v3}, Lf2/h;->I()Z

    move-result v6

    if-nez v6, :cond_3

    const-wide/16 v6, 0x2000

    .line 14
    invoke-interface {v3, v4, v6, v7}, Lf2/c0;->u0(Lf2/f;J)J

    move-result-wide v6

    add-long/2addr v1, v6

    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-static {v5}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    move-result-wide v8

    sub-long/2addr v6, v8

    invoke-virtual {p1}, Llive/hms/video/signal/c/d;->b()J

    move-result-wide v8

    cmp-long v10, v6, v8

    if-lez v10, :cond_2

    .line 16
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-static {v3, v4}, Lkotlin/t/j/a/b;->d(J)Ljava/lang/Long;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 17
    :goto_1
    :try_start_3
    sget-object v3, Lkotlin/q;->a:Lkotlin/q;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 18
    :try_start_4
    invoke-static {p2, v0}, Lkotlin/io/a;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_6

    if-eqz v5, :cond_5

    if-eqz p1, :cond_5

    .line 19
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide p1

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    sub-long/2addr p1, v3

    invoke-static {p1, p2}, Lkotlin/t/j/a/b;->d(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_5

    :catchall_0
    move-exception v3

    move-wide v11, v1

    move-object v1, p1

    move-object p1, v3

    move-wide v2, v11

    goto :goto_3

    :catchall_1
    move-exception p1

    move-wide v2, v1

    move-object v1, v0

    goto :goto_3

    .line 20
    :cond_4
    :try_start_5
    new-instance p1, Ljava/io/IOException;

    const-string v3, "Unexpected code"

    invoke-direct {p1, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception p1

    move-object v5, v0

    move-wide v2, v1

    move-object v1, v5

    .line 21
    :goto_3
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :catchall_3
    move-exception v4

    :try_start_7
    invoke-static {p2, p1}, Lkotlin/io/a;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v4
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :catchall_4
    move-exception p2

    move-object p1, v1

    goto :goto_6

    :catch_0
    move-object p1, v1

    move-wide v1, v2

    goto :goto_4

    :catchall_5
    move-exception p2

    move-object p1, v0

    goto :goto_7

    :catch_1
    move-object p1, v0

    move-object v5, p1

    .line 22
    :catch_2
    :goto_4
    :try_start_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-static {v3, v4}, Lkotlin/t/j/a/b;->d(J)Ljava/lang/Long;

    move-result-object p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    if-eqz v5, :cond_5

    if-eqz p1, :cond_5

    goto :goto_2

    .line 23
    :cond_5
    :goto_5
    new-instance p1, Lkotlin/k;

    invoke-static {v1, v2}, Lkotlin/t/j/a/b;->d(J)Ljava/lang/Long;

    move-result-object p2

    invoke-direct {p1, v0, p2}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :catchall_6
    move-exception p2

    :goto_6
    move-object v0, v5

    :goto_7
    if-eqz v0, :cond_6

    if-eqz p1, :cond_6

    .line 24
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    sub-long/2addr v1, v3

    invoke-static {v1, v2}, Lkotlin/t/j/a/b;->d(J)Ljava/lang/Long;

    :cond_6
    throw p2
.end method


# virtual methods
.method public final a(Llive/hms/video/signal/c/d;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/signal/c/d;",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Double;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/e/q$a;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/e/q$a;

    iget v1, v0, Llive/hms/video/e/q$a;->c:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/e/q$a;->c:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/e/q$a;

    invoke-direct {v0, p0, p2}, Llive/hms/video/e/q$a;-><init>(Llive/hms/video/e/q;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/e/q$a;->a:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/e/q$a;->c:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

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
    iput v3, v0, Llive/hms/video/e/q$a;->c:I

    invoke-direct {p0, p1, v0}, Llive/hms/video/e/q;->c(Llive/hms/video/signal/c/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p2, Lkotlin/k;

    invoke-virtual {p2}, Lkotlin/k;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p2}, Lkotlin/k;->b()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    if-eqz p1, :cond_5

    const-wide/16 v2, 0x0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    cmp-long p2, v4, v2

    if-nez p2, :cond_4

    const-wide/16 p1, 0x1

    goto :goto_2

    :cond_4
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide p1

    :goto_2
    long-to-double v0, v0

    const-wide/high16 v2, 0x4090000000000000L    # 1024.0

    div-double/2addr v0, v2

    long-to-double p1, p1

    const-wide v2, 0x408f400000000000L    # 1000.0

    div-double/2addr p1, v2

    div-double/2addr v0, p1

    .line 6
    invoke-static {v0, v1}, Lkotlin/t/j/a/b;->b(D)Ljava/lang/Double;

    move-result-object p1

    goto :goto_3

    :cond_5
    const/4 p1, 0x0

    :goto_3
    return-object p1
.end method

.method public final b(Ljava/lang/Double;Ljava/util/SortedMap;)I
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Double;",
            "Ljava/util/SortedMap<",
            "Ljava/lang/Integer;",
            "Llive/hms/video/signal/c/e;",
            ">;)I"
        }
    .end annotation

    const-string v0, "scoreMap"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const/4 v0, -0x1

    goto :goto_2

    .line 1
    :cond_0
    invoke-interface {p2}, Ljava/util/SortedMap;->entrySet()Ljava/util/Set;

    move-result-object p2

    const-string v1, "scoreMap.entries"

    invoke-static {p2, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/util/Map$Entry;

    const-string v3, "(_, range)"

    .line 3
    invoke-static {v2, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/signal/c/e;

    .line 4
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    invoke-virtual {v2}, Llive/hms/video/signal/c/e;->b()J

    move-result-wide v5

    long-to-double v5, v5

    cmpl-double v7, v3, v5

    if-ltz v7, :cond_3

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    invoke-virtual {v2}, Llive/hms/video/signal/c/e;->a()J

    move-result-wide v5

    long-to-double v5, v5

    cmpg-double v7, v3, v5

    if-ltz v7, :cond_2

    invoke-virtual {v2}, Llive/hms/video/signal/c/e;->a()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-nez v6, :cond_3

    :cond_2
    const/4 v2, 0x1

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_1

    goto :goto_1

    :cond_4
    const/4 v1, 0x0

    .line 5
    :goto_1
    check-cast v1, Ljava/util/Map$Entry;

    if-nez v1, :cond_5

    goto :goto_2

    .line 6
    :cond_5
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-nez p1, :cond_6

    goto :goto_2

    .line 7
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    :goto_2
    return v0
.end method
