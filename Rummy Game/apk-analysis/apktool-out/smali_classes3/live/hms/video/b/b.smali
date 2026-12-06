.class public final Llive/hms/video/b/b;
.super Ljava/lang/Object;
.source "AnalyticsEventFactory.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/b/b$a;
    }
.end annotation


# static fields
.field public static final a:Llive/hms/video/b/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/b/b;

    invoke-direct {v0}, Llive/hms/video/b/b;-><init>()V

    sput-object v0, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Z)Llive/hms/video/b/a;
    .locals 4

    const/4 v0, 0x1

    new-array v0, v0, [Lkotlin/k;

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    const-string v1, "isHardwareAEC"

    invoke-static {v1, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 2
    invoke-static {v0}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object p1

    .line 3
    sget-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 4
    new-instance v2, Llive/hms/video/b/a;

    const-string v3, "aec.isHardware"

    invoke-direct {v2, v3, v0, v1, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v2
.end method

.method public final b(JZ)Llive/hms/video/b/a;
    .locals 2

    const/4 v0, 0x2

    new-array v0, v0, [Lkotlin/k;

    .line 1
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    const-string p2, "time"

    invoke-static {p2, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 p2, 0x0

    aput-object p1, v0, p2

    if-eqz p3, :cond_0

    const-string p1, "legacy"

    goto :goto_0

    :cond_0
    const-string p1, "8.0-focus"

    :goto_0
    const-string p3, "focus"

    .line 2
    invoke-static {p3, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 p3, 0x1

    aput-object p1, v0, p3

    .line 3
    invoke-static {v0}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object p1

    .line 4
    sget-object p3, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 5
    new-instance v0, Llive/hms/video/b/a;

    const-string v1, "audio.focus.type"

    invoke-direct {v0, v1, p3, p2, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v0
.end method

.method public final c(Llive/hms/video/error/HMSException;Llive/hms/video/sdk/models/enums/RetrySchedulerState;)Llive/hms/video/b/a;
    .locals 3

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->g()Ljava/util/HashMap;

    move-result-object p1

    .line 2
    invoke-virtual {p2}, Llive/hms/video/sdk/models/enums/RetrySchedulerState;->getCurrentState()Ljava/lang/String;

    move-result-object p2

    const-string v0, "transport_state"

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    sget-object p2, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 4
    new-instance v0, Llive/hms/video/b/a;

    const-string v1, "connect.failed"

    const/4 v2, 0x0

    invoke-direct {v0, v1, p2, v2, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v0
.end method

.method public final d(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->g()Ljava/util/HashMap;

    move-result-object p1

    .line 2
    sget-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 3
    new-instance v1, Llive/hms/video/b/a;

    const-string v2, "consistency.failed"

    const/4 v3, 0x0

    invoke-direct {v1, v2, v0, v3, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v1
.end method

.method public final e(Llive/hms/video/error/HMSException;Llive/hms/video/sdk/models/enums/RetrySchedulerState;)Llive/hms/video/b/a;
    .locals 3

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->g()Ljava/util/HashMap;

    move-result-object p1

    .line 2
    invoke-virtual {p2}, Llive/hms/video/sdk/models/enums/RetrySchedulerState;->getCurrentState()Ljava/lang/String;

    move-result-object p2

    const-string v0, "transport_state"

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    sget-object p2, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 4
    new-instance v0, Llive/hms/video/b/a;

    const-string v1, "disconnected"

    const/4 v2, 0x0

    invoke-direct {v0, v1, p2, v2, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v0
.end method

.method public final f(Ljava/lang/String;)Llive/hms/video/b/a;
    .locals 4

    const-string v0, "owned"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    new-array v0, v0, [Lkotlin/k;

    const-string v1, "focusGained"

    .line 1
    invoke-static {v1, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 2
    invoke-static {v0}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object p1

    .line 3
    sget-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 4
    new-instance v2, Llive/hms/video/b/a;

    const-string v3, "audio.focus.owned"

    invoke-direct {v2, v3, v0, v1, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v2
.end method

.method public final g(Ljava/util/Date;Ljava/util/Date;Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;
    .locals 3

    const-string v0, "requestedAt"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "respondedAt"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    new-array v0, v0, [Lkotlin/k;

    .line 1
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    const-string v1, "requested_at"

    invoke-static {v1, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 2
    invoke-virtual {p2}, Ljava/util/Date;->getTime()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    const-string p2, "responded_at"

    invoke-static {p2, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 p2, 0x1

    aput-object p1, v0, p2

    .line 3
    invoke-static {v0}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object p1

    .line 4
    invoke-virtual {p3}, Llive/hms/video/error/HMSException;->g()Ljava/util/HashMap;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 5
    sget-object p2, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 6
    new-instance p3, Llive/hms/video/b/a;

    const-string v0, "join.failed"

    invoke-direct {p3, v0, p2, v1, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object p3
.end method

.method public final h(ZLjava/util/HashMap;)Llive/hms/video/b/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Llive/hms/video/b/a;"
        }
    .end annotation

    const-string v0, "eventMap"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    const-string v0, "success"

    goto :goto_0

    :cond_0
    const-string v0, "failure"

    :goto_0
    if-eqz p1, :cond_1

    .line 1
    sget-object p1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    goto :goto_1

    :cond_1
    sget-object p1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    :goto_1
    const-string v1, "join."

    .line 2
    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 3
    new-instance v1, Llive/hms/video/b/a;

    const/4 v2, 0x0

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    invoke-static {p2, v3}, Lkotlin/collections/d0;->n(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    check-cast v3, Ljava/util/HashMap;

    invoke-direct {v1, v0, p1, v2, v3}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v1
.end method

.method public final i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Llive/hms/video/b/a;
    .locals 2

    const/4 v0, 0x3

    new-array v0, v0, [Lkotlin/k;

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "internalLocalPeerName"

    invoke-static {v1, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 2
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "correctLocalPeerName"

    invoke-static {p2, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 p2, 0x1

    aput-object p1, v0, p2

    .line 3
    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "peerId"

    invoke-static {p2, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 p2, 0x2

    aput-object p1, v0, p2

    .line 4
    invoke-static {v0}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object p1

    .line 5
    sget-object p2, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 6
    new-instance p3, Llive/hms/video/b/a;

    const-string v0, "peer.error.localpeerid"

    invoke-direct {p3, v0, p2, v1, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object p3
.end method

.method public final j(ILjava/lang/Double;)Llive/hms/video/b/a;
    .locals 3

    if-nez p2, :cond_0

    const-string p2, "null"

    :cond_0
    const/4 v0, 0x2

    new-array v0, v0, [Lkotlin/k;

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string v1, "score"

    invoke-static {v1, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    const-string v2, "downLink"

    .line 2
    invoke-static {v2, p2}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p2

    aput-object p2, v0, p1

    .line 3
    invoke-static {v0}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object p1

    .line 4
    sget-object p2, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 5
    new-instance v0, Llive/hms/video/b/a;

    const-string v2, "perf.networkquality.preview"

    invoke-direct {v0, v2, p2, v1, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v0
.end method

.method public final k(ZLjava/util/HashMap;)Llive/hms/video/b/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;)",
            "Llive/hms/video/b/a;"
        }
    .end annotation

    const-string v0, "eventMap"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    const-string v0, "success"

    goto :goto_0

    :cond_0
    const-string v0, "failure"

    :goto_0
    if-eqz p1, :cond_1

    .line 1
    sget-object p1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    goto :goto_1

    :cond_1
    sget-object p1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    :goto_1
    const-string v1, "preview."

    .line 2
    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 3
    new-instance v1, Llive/hms/video/b/a;

    const/4 v2, 0x0

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    invoke-static {p2, v3}, Lkotlin/collections/d0;->n(Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;

    check-cast v3, Ljava/util/HashMap;

    invoke-direct {v1, v0, p1, v2, v3}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v1
.end method

.method public final l(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->g()Ljava/util/HashMap;

    move-result-object p1

    .line 2
    sget-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 3
    new-instance v1, Llive/hms/video/b/a;

    const-string v2, "publish.failed"

    const/4 v3, 0x0

    invoke-direct {v1, v2, v0, v3, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v1
.end method

.method public final m(JLjava/lang/String;JJZ)Llive/hms/video/b/a;
    .locals 2

    const-string v0, "trackId"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x5

    new-array v0, v0, [Lkotlin/k;

    const-string v1, "trackID"

    .line 1
    invoke-static {v1, p3}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p3

    const/4 v1, 0x0

    aput-object p3, v0, v1

    .line 2
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    const-string p2, "recoveredAt"

    invoke-static {p2, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 p2, 0x1

    aput-object p1, v0, p2

    .line 3
    invoke-static {p4, p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    const-string p2, "degradedAt"

    invoke-static {p2, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 p2, 0x2

    aput-object p1, v0, p2

    .line 4
    invoke-static {p6, p7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    const-string p2, "duration"

    invoke-static {p2, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 p2, 0x3

    aput-object p1, v0, p2

    .line 5
    invoke-static {p8}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    const-string p2, "hidden"

    invoke-static {p2, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 p2, 0x4

    aput-object p1, v0, p2

    .line 6
    invoke-static {v0}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object p1

    .line 7
    sget-object p2, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 8
    new-instance p3, Llive/hms/video/b/a;

    const-string p4, "video.degradation.stats"

    invoke-direct {p3, p4, p2, v1, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object p3
.end method

.method public final n(Llive/hms/video/audio/HMSAudioManager$AudioDevice;)Llive/hms/video/b/a;
    .locals 4

    const-string v0, "selectedDevice"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    new-array v1, v0, [Lkotlin/k;

    .line 1
    sget-object v2, Llive/hms/video/b/b$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v2, p1

    if-eq p1, v0, :cond_4

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    const/4 v0, 0x3

    if-eq p1, v0, :cond_2

    const/4 v0, 0x4

    if-eq p1, v0, :cond_1

    const/4 v0, 0x5

    if-ne p1, v0, :cond_0

    const-string p1, "none"

    goto :goto_0

    .line 2
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    const-string p1, "bt"

    goto :goto_0

    :cond_2
    const-string p1, "earpiece"

    goto :goto_0

    :cond_3
    const-string p1, "wiredhs"

    goto :goto_0

    :cond_4
    const-string p1, "speakerphone"

    :goto_0
    const-string v0, "speakerOutput"

    .line 3
    invoke-static {v0, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    const/4 v0, 0x0

    aput-object p1, v1, v0

    .line 4
    invoke-static {v1}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object p1

    .line 5
    sget-object v1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 6
    new-instance v2, Llive/hms/video/b/a;

    const-string v3, "audio.stats"

    invoke-direct {v2, v3, v1, v0, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v2
.end method

.method public final o(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->g()Ljava/util/HashMap;

    move-result-object p1

    .line 2
    sget-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 3
    new-instance v1, Llive/hms/video/b/a;

    const-string v2, "subscribe.failed"

    const/4 v3, 0x0

    invoke-direct {v1, v2, v0, v3, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v1
.end method

.method public final p(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->g()Ljava/util/HashMap;

    move-result-object p1

    .line 2
    sget-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 3
    new-instance v1, Llive/hms/video/b/a;

    const-string v2, "videopresence.failed"

    const/4 v3, 0x0

    invoke-direct {v1, v2, v0, v3, p1}, Llive/hms/video/b/a;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;ZLjava/util/HashMap;)V

    return-object v1
.end method
