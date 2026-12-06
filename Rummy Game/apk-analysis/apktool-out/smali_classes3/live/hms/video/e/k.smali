.class public final Llive/hms/video/e/k;
.super Ljava/lang/Object;
.source "InconsistencyDetector.kt"


# instance fields
.field private final a:Llive/hms/video/b/c;

.field private final b:Llive/hms/video/e/p;

.field private c:Ljava/util/concurrent/ScheduledFuture;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ScheduledFuture<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Llive/hms/video/b/c;Llive/hms/video/e/p;)V
    .locals 1

    const-string v0, "analyticsService"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/e/k;->a:Llive/hms/video/b/c;

    .line 3
    iput-object p2, p0, Llive/hms/video/e/k;->b:Llive/hms/video/e/p;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/e/k;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/e/k;->e()Z

    move-result p0

    return p0
.end method

.method public static final synthetic b(Llive/hms/video/e/k;)Ljava/util/HashMap;
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/e/k;->g()Ljava/util/HashMap;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic c(Llive/hms/video/e/k;)Llive/hms/video/e/p;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/k;->b:Llive/hms/video/e/p;

    return-object p0
.end method

.method public static final synthetic d(Llive/hms/video/e/k;)Ljava/util/concurrent/ScheduledFuture;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/k;->c:Ljava/util/concurrent/ScheduledFuture;

    return-object p0
.end method

.method private final e()Z
    .locals 6

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 2
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 3
    iget-object v3, p0, Llive/hms/video/e/k;->b:Llive/hms/video/e/p;

    new-instance v4, Llive/hms/video/e/k$a;

    invoke-direct {v4, p0, v0, v1, v2}, Llive/hms/video/e/k$a;-><init>(Llive/hms/video/e/k;JLjava/util/ArrayList;)V

    invoke-virtual {v3, v4}, Llive/hms/video/e/p;->h(Lkotlin/u/c/p;)V

    .line 4
    iget-object v3, p0, Llive/hms/video/e/k;->b:Llive/hms/video/e/p;

    new-instance v4, Llive/hms/video/e/k$b;

    invoke-direct {v4, p0, v0, v1, v2}, Llive/hms/video/e/k$b;-><init>(Llive/hms/video/e/k;JLjava/util/ArrayList;)V

    invoke-virtual {v3, v4}, Llive/hms/video/e/p;->g(Lkotlin/u/c/q;)V

    .line 5
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "checkForInconsistency: inconsistencies="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " stats="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-direct {p0}, Llive/hms/video/e/k;->g()Ljava/util/HashMap;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "InconsistencyDetector"

    .line 7
    invoke-virtual {v0, v3, v1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/error/HMSException;

    .line 9
    sget-object v4, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    invoke-virtual {v1}, Llive/hms/video/error/HMSException;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v3, v5}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0, v1}, Llive/hms/video/e/k;->f(Llive/hms/video/error/HMSException;)V

    goto :goto_0

    .line 11
    :cond_0
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method private final f(Llive/hms/video/error/HMSException;)V
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {v0, p1}, Llive/hms/video/b/b;->d(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object p1

    .line 2
    iget-object v0, p0, Llive/hms/video/e/k;->a:Llive/hms/video/b/c;

    invoke-virtual {v0, p1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    invoke-virtual {v0}, Llive/hms/video/b/c;->d()V

    return-void
.end method

.method private final g()Ljava/util/HashMap;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x3

    new-array v0, v0, [Lkotlin/k;

    .line 1
    iget-object v1, p0, Llive/hms/video/e/k;->b:Llive/hms/video/e/p;

    invoke-virtual {v1}, Llive/hms/video/e/p;->k()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "trackStatesInfo.count"

    invoke-static {v2, v1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 2
    iget-object v1, p0, Llive/hms/video/e/k;->b:Llive/hms/video/e/p;

    invoke-virtual {v1}, Llive/hms/video/e/p;->j()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "tracksToProcess.count"

    invoke-static {v2, v1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 3
    iget-object v1, p0, Llive/hms/video/e/k;->b:Llive/hms/video/e/p;

    invoke-virtual {v1}, Llive/hms/video/e/p;->i()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "room.peers.count"

    invoke-static {v2, v1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 4
    invoke-static {v0}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic i(Llive/hms/video/e/k;ZILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 1
    :cond_0
    invoke-virtual {p0, p1}, Llive/hms/video/e/k;->h(Z)V

    return-void
.end method


# virtual methods
.method public final h(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Llive/hms/video/e/k;->c:Ljava/util/concurrent/ScheduledFuture;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 2
    sget-object p1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const-wide/16 v2, 0x3e8

    .line 3
    invoke-static {}, Llive/hms/video/utils/i;->a()Ljava/util/concurrent/TimeUnit;

    move-result-object v0

    .line 4
    new-instance v4, Llive/hms/video/e/k$c;

    invoke-direct {v4, p0, v1}, Llive/hms/video/e/k$c;-><init>(Llive/hms/video/e/k;Lkotlin/t/d;)V

    .line 5
    invoke-virtual {p1, v2, v3, v0, v4}, Llive/hms/video/utils/j;->e(JLjava/util/concurrent/TimeUnit;Lkotlin/u/c/l;)Ljava/util/concurrent/ScheduledFuture;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/e/k;->c:Ljava/util/concurrent/ScheduledFuture;

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    .line 6
    invoke-virtual {p0}, Llive/hms/video/e/k;->j()V

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 7
    invoke-static {p0, p1, v0, v1}, Llive/hms/video/e/k;->i(Llive/hms/video/e/k;ZILjava/lang/Object;)V

    goto :goto_0

    .line 8
    :cond_1
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v0, "InconsistencyDetector"

    const-string v1, "start: Ignoring this call as already an old task running"

    invoke-virtual {p1, v0, v1}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final j()V
    .locals 2

    .line 1
    iget-object v0, p0, Llive/hms/video/e/k;->c:Ljava/util/concurrent/ScheduledFuture;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    :goto_0
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Llive/hms/video/e/k;->c:Ljava/util/concurrent/ScheduledFuture;

    return-void
.end method
