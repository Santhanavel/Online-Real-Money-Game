.class public final Llive/hms/video/a/d/q;
.super Ljava/lang/Object;
.source "WebRtcStatsMonitor.kt"


# instance fields
.field private final a:Llive/hms/video/f/b;

.field private final b:J

.field private final c:Lkotlinx/coroutines/o0;

.field private final d:Ljava/lang/String;

.field private final e:I

.field private f:Z

.field private final g:Lkotlinx/coroutines/flow/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Llive/hms/video/f/b;JLkotlinx/coroutines/o0;)V
    .locals 7

    const-string v0, "transport"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "coroutineScope"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/a/d/q;->a:Llive/hms/video/f/b;

    .line 3
    iput-wide p2, p0, Llive/hms/video/a/d/q;->b:J

    .line 4
    iput-object p4, p0, Llive/hms/video/a/d/q;->c:Lkotlinx/coroutines/o0;

    const-string p1, "HMSWebrtcStatsMonitor"

    .line 5
    iput-object p1, p0, Llive/hms/video/a/d/q;->d:Ljava/lang/String;

    const/4 p1, 0x1

    .line 6
    iput p1, p0, Llive/hms/video/a/d/q;->e:I

    .line 7
    new-instance p1, Llive/hms/video/a/d/q$b;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Llive/hms/video/a/d/q$b;-><init>(Llive/hms/video/a/d/q;Lkotlin/t/d;)V

    invoke-static {p1}, Lkotlinx/coroutines/flow/g;->m(Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 8
    iget-object p2, p0, Llive/hms/video/a/d/q;->c:Lkotlinx/coroutines/o0;

    sget-object v0, Lkotlinx/coroutines/flow/c0;->a:Lkotlinx/coroutines/flow/c0$a;

    const-wide/16 v1, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Lkotlinx/coroutines/flow/c0$a;->b(Lkotlinx/coroutines/flow/c0$a;JJILjava/lang/Object;)Lkotlinx/coroutines/flow/c0;

    move-result-object p3

    iget p4, p0, Llive/hms/video/a/d/q;->e:I

    invoke-static {p1, p2, p3, p4}, Lkotlinx/coroutines/flow/g;->y(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/o0;Lkotlinx/coroutines/flow/c0;I)Lkotlinx/coroutines/flow/x;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/a/d/q;->g:Lkotlinx/coroutines/flow/x;

    return-void
.end method

.method public synthetic constructor <init>(Llive/hms/video/f/b;JLkotlinx/coroutines/o0;ILkotlin/u/d/g;)V
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const-wide/16 p2, 0x3e8

    :cond_0
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_1

    .line 9
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object p4

    invoke-static {p4}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object p4

    .line 10
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Llive/hms/video/a/d/q;-><init>(Llive/hms/video/f/b;JLkotlinx/coroutines/o0;)V

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/a/d/q;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Llive/hms/video/a/d/q;->b:J

    return-wide v0
.end method

.method public static final synthetic b(Llive/hms/video/a/d/q;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/a/d/q;->o(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final d(Ljava/util/Map$Entry;Ljava/util/Map;)Llive/hms/video/a/d/b;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;)",
            "Llive/hms/video/a/d/b;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/m1;

    invoke-virtual {v0}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    .line 2
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/webrtc/m1;

    invoke-virtual {v1}, Lorg/webrtc/m1;->c()D

    move-result-wide v1

    .line 3
    invoke-direct {p0, p1, p2}, Llive/hms/video/a/d/q;->n(Ljava/util/Map$Entry;Ljava/util/Map;)Lorg/webrtc/m1;

    move-result-object p1

    .line 4
    sget-object p2, Llive/hms/video/a/d/b;->C:Llive/hms/video/a/d/b$a;

    const-string v3, "primaryEntry"

    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v0, p1, v1, v2}, Llive/hms/video/a/d/b$a;->a(Ljava/util/Map;Lorg/webrtc/m1;D)Llive/hms/video/a/d/b;

    move-result-object p1

    return-object p1
.end method

.method private final e(Ljava/util/Map$Entry;Ljava/util/Map;Lorg/webrtc/m1;)Llive/hms/video/a/d/l$a$a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;",
            "Lorg/webrtc/m1;",
            ")",
            "Llive/hms/video/a/d/l$a$a;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/m1;

    invoke-virtual {v0}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    .line 2
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/webrtc/m1;

    invoke-virtual {v1}, Lorg/webrtc/m1;->c()D

    move-result-wide v1

    .line 3
    invoke-direct {p0, p1, p2}, Llive/hms/video/a/d/q;->n(Ljava/util/Map$Entry;Ljava/util/Map;)Lorg/webrtc/m1;

    move-result-object p1

    .line 4
    sget-object p2, Llive/hms/video/a/d/l$a$a;->f:Llive/hms/video/a/d/l$a$a$a;

    const-string v3, "primaryEntry"

    .line 5
    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    .line 7
    invoke-virtual {p2, v0, p1, p3, v1}, Llive/hms/video/a/d/l$a$a$a;->a(Ljava/util/Map;Lorg/webrtc/m1;Lorg/webrtc/m1;Ljava/lang/Double;)Llive/hms/video/a/d/l$a$a;

    move-result-object p1

    return-object p1
.end method

.method private final f(Ljava/util/Map$Entry;Ljava/util/Map;Lorg/webrtc/m1;)Llive/hms/video/a/d/l$a$b;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;",
            "Lorg/webrtc/m1;",
            ")",
            "Llive/hms/video/a/d/l$a$b;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/m1;

    invoke-virtual {v0}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    .line 2
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/webrtc/m1;

    invoke-virtual {v1}, Lorg/webrtc/m1;->c()D

    move-result-wide v1

    .line 3
    invoke-direct {p0, p1, p2}, Llive/hms/video/a/d/q;->n(Ljava/util/Map$Entry;Ljava/util/Map;)Lorg/webrtc/m1;

    move-result-object p1

    .line 4
    sget-object p2, Llive/hms/video/a/d/l$a$b;->h:Llive/hms/video/a/d/l$a$b$a;

    const-string v3, "primaryEntry"

    .line 5
    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    .line 7
    invoke-virtual {p2, v0, p1, p3, v1}, Llive/hms/video/a/d/l$a$b$a;->a(Ljava/util/Map;Lorg/webrtc/m1;Lorg/webrtc/m1;Ljava/lang/Double;)Llive/hms/video/a/d/l$a$b;

    move-result-object p1

    return-object p1
.end method

.method private final g(Ljava/util/Map;)Llive/hms/video/a/d/g;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lorg/webrtc/m1;",
            ">;)",
            "Llive/hms/video/a/d/g;"
        }
    .end annotation

    const-string v0, "RTCTransport_0_1"

    .line 1
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/m1;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    :goto_0
    move-object v2, v1

    goto :goto_1

    .line 2
    :cond_0
    invoke-virtual {v0}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    const-string v3, "selectedCandidatePairId"

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 3
    :goto_1
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/webrtc/m1;

    if-eqz v0, :cond_2

    if-eqz p1, :cond_2

    .line 4
    sget-object v1, Llive/hms/video/a/d/g;->j:Llive/hms/video/a/d/g$a;

    invoke-virtual {v1, v0, p1}, Llive/hms/video/a/d/g$a;->a(Lorg/webrtc/m1;Lorg/webrtc/m1;)Llive/hms/video/a/d/g;

    move-result-object v1

    :cond_2
    return-object v1
.end method

.method private final h(Ljava/util/Map$Entry;Ljava/util/Map;)Llive/hms/video/a/d/o;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;)",
            "Llive/hms/video/a/d/o;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/m1;

    invoke-virtual {v0}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    .line 2
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/webrtc/m1;

    invoke-virtual {v1}, Lorg/webrtc/m1;->c()D

    move-result-wide v1

    .line 3
    invoke-direct {p0, p1, p2}, Llive/hms/video/a/d/q;->n(Ljava/util/Map$Entry;Ljava/util/Map;)Lorg/webrtc/m1;

    move-result-object p1

    .line 4
    sget-object p2, Llive/hms/video/a/d/o;->z:Llive/hms/video/a/d/o$a;

    const-string v3, "primaryEntry"

    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v0, p1, v1, v2}, Llive/hms/video/a/d/o$a;->a(Ljava/util/Map;Lorg/webrtc/m1;D)Llive/hms/video/a/d/o;

    move-result-object p1

    return-object p1
.end method

.method private final i(Ljava/lang/String;Ljava/util/Map$Entry;Ljava/lang/String;)Ljava/lang/Number;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Number;"
        }
    .end annotation

    if-nez p3, :cond_0

    const/4 p3, 0x1

    goto :goto_0

    .line 1
    :cond_0
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/m1;

    invoke-virtual {v0}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    const-string v1, "kind"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, p3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    :goto_0
    if-eqz p3, :cond_1

    .line 2
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lorg/webrtc/m1;

    invoke-virtual {p3}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object p3

    invoke-interface {p3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    .line 3
    instance-of v0, p3, Ljava/lang/Number;

    if-eqz v0, :cond_1

    .line 4
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v1, p0, Llive/hms/video/a/d/q;->d:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Got "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " from id "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    check-cast p3, Ljava/lang/Number;

    return-object p3

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method static synthetic j(Llive/hms/video/a/d/q;Ljava/lang/String;Ljava/util/Map$Entry;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Number;
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Llive/hms/video/a/d/q;->i(Ljava/lang/String;Ljava/util/Map$Entry;Ljava/lang/String;)Ljava/lang/Number;

    move-result-object p0

    return-object p0
.end method

.method private final k(Ljava/util/Map$Entry;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/webrtc/m1;

    invoke-virtual {p1}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object p1

    const-string v0, "kind"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private final m(Ljava/util/Map;)Lorg/webrtc/m1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lorg/webrtc/m1;",
            ">;)",
            "Lorg/webrtc/m1;"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p1, :cond_0

    :goto_0
    move-object v1, v0

    goto :goto_1

    :cond_0
    const-string v1, "RTCTransport_0_1"

    .line 1
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/webrtc/m1;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    const-string v2, "selectedCandidatePairId"

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    :goto_1
    if-eqz v1, :cond_3

    .line 2
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Lorg/webrtc/m1;

    :cond_3
    return-object v0
.end method

.method private final n(Ljava/util/Map$Entry;Ljava/util/Map;)Lorg/webrtc/m1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/webrtc/m1;",
            ">;)",
            "Lorg/webrtc/m1;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/webrtc/m1;

    invoke-virtual {p1}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object p1

    const-string v0, "trackId"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 2
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/webrtc/m1;

    return-object p1
.end method

.method private final o(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/i;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    instance-of v2, v1, Llive/hms/video/a/d/q$a;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Llive/hms/video/a/d/q$a;

    iget v3, v2, Llive/hms/video/a/d/q$a;->e:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Llive/hms/video/a/d/q$a;->e:I

    goto :goto_0

    :cond_0
    new-instance v2, Llive/hms/video/a/d/q$a;

    invoke-direct {v2, v0, v1}, Llive/hms/video/a/d/q$a;-><init>(Llive/hms/video/a/d/q;Lkotlin/t/d;)V

    :goto_0
    iget-object v1, v2, Llive/hms/video/a/d/q$a;->c:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v3

    .line 1
    iget v4, v2, Llive/hms/video/a/d/q$a;->e:I

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    iget-object v3, v2, Llive/hms/video/a/d/q$a;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/Map;

    iget-object v2, v2, Llive/hms/video/a/d/q$a;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/a/d/q;

    invoke-static {v1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object v8, v2

    move-object v9, v3

    goto :goto_2

    .line 2
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 3
    :cond_2
    iget-object v4, v2, Llive/hms/video/a/d/q$a;->a:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/a/d/q;

    invoke-static {v1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {v1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v4, v0, Llive/hms/video/a/d/q;->d:Ljava/lang/String;

    const-string v7, "Start"

    invoke-virtual {v1, v4, v7}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object v1, v0, Llive/hms/video/a/d/q;->a:Llive/hms/video/f/b;

    iput-object v0, v2, Llive/hms/video/a/d/q$a;->a:Ljava/lang/Object;

    iput v6, v2, Llive/hms/video/a/d/q$a;->e:I

    invoke-interface {v1, v2}, Llive/hms/video/f/b;->n(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_4

    return-object v3

    :cond_4
    move-object v4, v0

    :goto_1
    check-cast v1, Lorg/webrtc/n1;

    invoke-virtual {v1}, Lorg/webrtc/n1;->a()Ljava/util/Map;

    move-result-object v1

    .line 6
    iget-object v6, v4, Llive/hms/video/a/d/q;->a:Llive/hms/video/f/b;

    iput-object v4, v2, Llive/hms/video/a/d/q$a;->a:Ljava/lang/Object;

    iput-object v1, v2, Llive/hms/video/a/d/q$a;->b:Ljava/lang/Object;

    iput v5, v2, Llive/hms/video/a/d/q$a;->e:I

    invoke-interface {v6, v2}, Llive/hms/video/f/b;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_5

    return-object v3

    :cond_5
    move-object v9, v1

    move-object v1, v2

    move-object v8, v4

    :goto_2
    check-cast v1, Lorg/webrtc/n1;

    invoke-virtual {v1}, Lorg/webrtc/n1;->a()Ljava/util/Map;

    move-result-object v1

    .line 7
    new-instance v10, Ljava/util/LinkedHashMap;

    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    const-string v2, "allPublishStats"

    .line 8
    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v8, v1}, Llive/hms/video/a/d/q;->m(Ljava/util/Map;)Lorg/webrtc/m1;

    move-result-object v2

    const-string v3, "allStats"

    .line 9
    invoke-static {v9, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v8, v9}, Llive/hms/video/a/d/q;->m(Ljava/util/Map;)Lorg/webrtc/m1;

    move-result-object v3

    .line 10
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 11
    iget-boolean v4, v8, Llive/hms/video/a/d/q;->f:Z

    if-eqz v4, :cond_7

    if-eqz v2, :cond_6

    .line 12
    sget-object v4, Llive/hms/video/a/d/c$a;->f:Llive/hms/video/a/d/c$a$a;

    invoke-virtual {v4, v2}, Llive/hms/video/a/d/c$a$a;->a(Lorg/webrtc/m1;)Llive/hms/video/a/d/c$a;

    move-result-object v4

    invoke-interface {v11, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6
    if-eqz v3, :cond_7

    .line 13
    sget-object v4, Llive/hms/video/a/d/c$b;->f:Llive/hms/video/a/d/c$b$a;

    invoke-virtual {v4, v3}, Llive/hms/video/a/d/c$b$a;->a(Lorg/webrtc/m1;)Llive/hms/video/a/d/c$b;

    move-result-object v3

    .line 14
    invoke-interface {v11, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    :cond_7
    iget-boolean v3, v8, Llive/hms/video/a/d/q;->f:Z

    const/4 v12, 0x0

    const-string v13, "audio"

    const-string v14, "video"

    if-eqz v3, :cond_c

    .line 16
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_8
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    .line 17
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/webrtc/m1;

    invoke-virtual {v5}, Lorg/webrtc/m1;->d()Ljava/lang/String;

    move-result-object v5

    const-string v6, "outbound-rtp"

    invoke-static {v5, v6}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_9

    goto :goto_3

    .line 18
    :cond_9
    invoke-direct {v8, v4}, Llive/hms/video/a/d/q;->k(Ljava/util/Map$Entry;)Ljava/lang/String;

    move-result-object v5

    .line 19
    invoke-static {v5, v14}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-direct {v8, v4, v1, v2}, Llive/hms/video/a/d/q;->f(Ljava/util/Map$Entry;Ljava/util/Map;Lorg/webrtc/m1;)Llive/hms/video/a/d/l$a$b;

    move-result-object v4

    goto :goto_4

    .line 20
    :cond_a
    invoke-static {v5, v13}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-direct {v8, v4, v1, v2}, Llive/hms/video/a/d/q;->e(Ljava/util/Map$Entry;Ljava/util/Map;Lorg/webrtc/m1;)Llive/hms/video/a/d/l$a$a;

    move-result-object v4

    goto :goto_4

    :cond_b
    move-object v4, v12

    .line 21
    :goto_4
    instance-of v5, v4, Llive/hms/video/a/d/l;

    if-eqz v5, :cond_8

    .line 22
    invoke-virtual {v4}, Llive/hms/video/a/d/l;->c()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_8

    .line 23
    invoke-interface {v10, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 24
    :cond_c
    invoke-interface {v9}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const-wide/16 v2, 0x0

    move-wide v15, v2

    move-wide/from16 v17, v15

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_13

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Ljava/util/Map$Entry;

    .line 25
    iget-boolean v2, v8, Llive/hms/video/a/d/q;->f:Z

    if-eqz v2, :cond_11

    .line 26
    sget-object v2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v3, v8, Llive/hms/video/a/d/q;->d:Ljava/lang/String;

    const-string v4, "Extra time to log all stats start"

    invoke-virtual {v2, v3, v4}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/webrtc/m1;

    invoke-virtual {v2}, Lorg/webrtc/m1;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "inbound-rtp"

    invoke-static {v2, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_f

    .line 28
    invoke-direct {v8, v7}, Llive/hms/video/a/d/q;->k(Ljava/util/Map$Entry;)Ljava/lang/String;

    move-result-object v2

    .line 29
    invoke-static {v2, v14}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-direct {v8, v7, v9}, Llive/hms/video/a/d/q;->h(Ljava/util/Map$Entry;Ljava/util/Map;)Llive/hms/video/a/d/o;

    move-result-object v2

    goto :goto_6

    .line 30
    :cond_d
    invoke-static {v2, v13}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-direct {v8, v7, v9}, Llive/hms/video/a/d/q;->d(Ljava/util/Map$Entry;Ljava/util/Map;)Llive/hms/video/a/d/b;

    move-result-object v2

    goto :goto_6

    :cond_e
    move-object v2, v12

    :goto_6
    if-eqz v2, :cond_f

    .line 31
    instance-of v3, v2, Llive/hms/video/a/d/l;

    if-eqz v3, :cond_f

    .line 32
    invoke-virtual {v2}, Llive/hms/video/a/d/l;->c()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_f

    .line 33
    invoke-interface {v10, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    const/4 v5, 0x0

    const/4 v6, 0x4

    const/16 v19, 0x0

    const-string v3, "packetsReceived"

    move-object v2, v8

    move-object v4, v7

    move-object/from16 v20, v7

    move-object/from16 v7, v19

    .line 34
    invoke-static/range {v2 .. v7}, Llive/hms/video/a/d/q;->j(Llive/hms/video/a/d/q;Ljava/lang/String;Ljava/util/Map$Entry;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Number;

    move-result-object v2

    if-nez v2, :cond_10

    goto :goto_7

    .line 35
    :cond_10
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    add-long v17, v17, v2

    .line 36
    :goto_7
    sget-object v2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v3, v8, Llive/hms/video/a/d/q;->d:Ljava/lang/String;

    const-string v4, "Extra time to log all stats end"

    invoke-virtual {v2, v3, v4}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_8

    :cond_11
    move-object/from16 v20, v7

    :goto_8
    const/4 v5, 0x0

    const/4 v6, 0x4

    const/4 v7, 0x0

    const-string v3, "packetsLost"

    move-object v2, v8

    move-object/from16 v4, v20

    .line 37
    invoke-static/range {v2 .. v7}, Llive/hms/video/a/d/q;->j(Llive/hms/video/a/d/q;Ljava/lang/String;Ljava/util/Map$Entry;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Number;

    move-result-object v2

    if-nez v2, :cond_12

    goto/16 :goto_5

    .line 38
    :cond_12
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    add-long/2addr v15, v2

    goto/16 :goto_5

    .line 39
    :cond_13
    invoke-direct {v8, v9}, Llive/hms/video/a/d/q;->g(Ljava/util/Map;)Llive/hms/video/a/d/g;

    move-result-object v1

    if-eqz v1, :cond_14

    .line 40
    sget-object v2, Llive/hms/video/a/d/g;->j:Llive/hms/video/a/d/g$a;

    invoke-virtual {v2}, Llive/hms/video/a/d/g$a;->b()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v10, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    :cond_14
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_15
    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/a/d/c;

    .line 42
    instance-of v3, v2, Llive/hms/video/a/d/c$a;

    if-eqz v3, :cond_16

    .line 43
    sget-object v3, Llive/hms/video/a/d/c$a;->f:Llive/hms/video/a/d/c$a$a;

    invoke-virtual {v3}, Llive/hms/video/a/d/c$a$a;->b()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v10, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    .line 44
    :cond_16
    instance-of v3, v2, Llive/hms/video/a/d/c$b;

    if-eqz v3, :cond_15

    .line 45
    sget-object v3, Llive/hms/video/a/d/c$b;->f:Llive/hms/video/a/d/c$b$a;

    invoke-virtual {v3}, Llive/hms/video/a/d/c$b$a;->b()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v10, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    .line 46
    :cond_17
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    sget-object v2, Llive/hms/video/utils/HMSLogger$LogFiles;->STATISTICS:Llive/hms/video/utils/HMSLogger$LogFiles;

    iget-object v3, v8, Llive/hms/video/a/d/q;->d:Ljava/lang/String;

    invoke-virtual {v1, v2, v3, v9}, Llive/hms/video/utils/HMSLogger;->j(Llive/hms/video/utils/HMSLogger$LogFiles;Ljava/lang/String;Ljava/util/Map;)V

    .line 47
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v2, v8, Llive/hms/video/a/d/q;->d:Ljava/lang/String;

    const-string v3, "Stop"

    invoke-virtual {v1, v2, v3}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    new-instance v1, Llive/hms/video/a/d/i;

    move-object v2, v1

    move-wide v3, v15

    move-object v5, v10

    move-wide/from16 v6, v17

    invoke-direct/range {v2 .. v7}, Llive/hms/video/a/d/i;-><init>(JLjava/util/Map;J)V

    return-object v1
.end method


# virtual methods
.method public final c(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Llive/hms/video/a/d/q;->f:Z

    return-void
.end method

.method public l()Lkotlinx/coroutines/flow/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/q;->g:Lkotlinx/coroutines/flow/x;

    return-object v0
.end method
