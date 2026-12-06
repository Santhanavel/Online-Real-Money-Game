.class public final Llive/hms/video/e/h;
.super Ljava/lang/Object;
.source "HMSSDK.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/e/h$a;
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/media/settings/e;

.field private final b:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

.field private final c:Llive/hms/video/utils/HMSLogger$LogLevel;

.field private final d:Landroid/content/Context;

.field private final e:Llive/hms/video/media/settings/c;

.field private final f:Lkotlinx/coroutines/g3/b;

.field private final g:Llive/hms/video/e/p;

.field private final h:Llive/hms/video/e/o;


# direct methods
.method public constructor <init>(Llive/hms/video/media/settings/e;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;Llive/hms/video/utils/HMSLogger$LogLevel;ZLandroid/content/Context;Llive/hms/video/media/settings/c;)V
    .locals 6

    const-string p4, "hmsSettings"

    invoke-static {p1, p4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "hmsAnalyticsEventLevel"

    invoke-static {p2, p4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "hmsWebRtcLogLevel"

    invoke-static {p3, p4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "applicationContext"

    invoke-static {p5, p4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "hmsLogSettings"

    invoke-static {p6, p4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/e/h;->a:Llive/hms/video/media/settings/e;

    .line 3
    iput-object p2, p0, Llive/hms/video/e/h;->b:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 4
    iput-object p3, p0, Llive/hms/video/e/h;->c:Llive/hms/video/utils/HMSLogger$LogLevel;

    .line 5
    iput-object p5, p0, Llive/hms/video/e/h;->d:Landroid/content/Context;

    .line 6
    iput-object p6, p0, Llive/hms/video/e/h;->e:Llive/hms/video/media/settings/c;

    const/4 p1, 0x0

    const/4 p2, 0x1

    const/4 p3, 0x0

    .line 7
    invoke-static {p1, p2, p3}, Lkotlinx/coroutines/g3/d;->b(ZILjava/lang/Object;)Lkotlinx/coroutines/g3/b;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/e/h;->f:Lkotlinx/coroutines/g3/b;

    .line 8
    new-instance p1, Llive/hms/video/e/p;

    const/4 p2, 0x3

    invoke-direct {p1, p3, p3, p2, p3}, Llive/hms/video/e/p;-><init>(Ljava/util/Map;Ljava/util/concurrent/ConcurrentHashMap;ILkotlin/u/d/g;)V

    iput-object p1, p0, Llive/hms/video/e/h;->g:Llive/hms/video/e/p;

    .line 9
    new-instance p1, Llive/hms/video/e/o;

    .line 10
    iget-object v1, p0, Llive/hms/video/e/h;->d:Landroid/content/Context;

    iget-object v2, p0, Llive/hms/video/e/h;->a:Llive/hms/video/media/settings/e;

    iget-object v3, p0, Llive/hms/video/e/h;->e:Llive/hms/video/media/settings/c;

    iget-object v4, p0, Llive/hms/video/e/h;->g:Llive/hms/video/e/p;

    iget-object v5, p0, Llive/hms/video/e/h;->b:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    move-object v0, p1

    .line 11
    invoke-direct/range {v0 .. v5}, Llive/hms/video/e/o;-><init>(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/media/settings/c;Llive/hms/video/e/p;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V

    iput-object p1, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    .line 12
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object p2, p0, Llive/hms/video/e/h;->e:Llive/hms/video/media/settings/c;

    invoke-virtual {p2}, Llive/hms/video/media/settings/c;->a()Llive/hms/video/utils/HMSLogger$LogLevel;

    move-result-object p2

    invoke-virtual {p1, p2}, Llive/hms/video/utils/HMSLogger;->l(Llive/hms/video/utils/HMSLogger$LogLevel;)V

    .line 13
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object p2, p0, Llive/hms/video/e/h;->c:Llive/hms/video/utils/HMSLogger$LogLevel;

    invoke-virtual {p1, p2}, Llive/hms/video/utils/HMSLogger;->m(Llive/hms/video/utils/HMSLogger$LogLevel;)V

    .line 14
    invoke-direct {p0}, Llive/hms/video/e/h;->o()V

    return-void
.end method

.method public static synthetic A(Llive/hms/video/e/h;Llive/hms/video/e/d;Landroid/content/Intent;Landroid/app/Notification;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Llive/hms/video/e/h;->z(Llive/hms/video/e/d;Landroid/content/Intent;Landroid/app/Notification;)V

    return-void
.end method

.method public static final synthetic b(Llive/hms/video/e/h;)Llive/hms/video/e/o;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    return-object p0
.end method

.method public static final synthetic c(Llive/hms/video/e/h;)Lkotlinx/coroutines/g3/b;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/h;->f:Lkotlinx/coroutines/g3/b;

    return-object p0
.end method

.method private final o()V
    .locals 4

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->e:Llive/hms/video/media/settings/c;

    invoke-virtual {v0}, Llive/hms/video/media/settings/c;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    sget-object v0, Llive/hms/video/utils/p;->a:Llive/hms/video/utils/p;

    iget-object v1, p0, Llive/hms/video/e/h;->d:Landroid/content/Context;

    invoke-virtual {v0, v1}, Llive/hms/video/utils/p;->l(Landroid/content/Context;)Ljava/lang/String;

    .line 3
    new-instance v0, Llive/hms/video/services/LogAlarmManager;

    invoke-direct {v0}, Llive/hms/video/services/LogAlarmManager;-><init>()V

    iget-object v1, p0, Llive/hms/video/e/h;->d:Landroid/content/Context;

    iget-object v2, p0, Llive/hms/video/e/h;->e:Llive/hms/video/media/settings/c;

    invoke-virtual {v2}, Llive/hms/video/media/settings/c;->b()J

    move-result-wide v2

    invoke-virtual {v0, v1, v2, v3}, Llive/hms/video/services/LogAlarmManager;->b(Landroid/content/Context;J)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final B(Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;)V
    .locals 1

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2}, Llive/hms/video/e/o;->W0(Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;)V

    return-void
.end method

.method public final C(Llive/hms/video/e/d;)V
    .locals 1

    const-string v0, "hmsActionResultListener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1}, Llive/hms/video/e/o;->X0(Llive/hms/video/e/d;)V

    return-void
.end method

.method public final D(Llive/hms/video/e/d;)V
    .locals 1

    const-string v0, "hmsActionResultListener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1}, Llive/hms/video/e/o;->Y0(Llive/hms/video/e/d;)V

    return-void
.end method

.method public final a(Llive/hms/video/sdk/models/p;Llive/hms/video/e/d;)V
    .locals 1

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2}, Llive/hms/video/e/o;->J0(Llive/hms/video/sdk/models/p;Llive/hms/video/e/d;)V

    return-void
.end method

.method public final d(Llive/hms/video/e/e;)V
    .locals 1

    const-string v0, "observer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1}, Llive/hms/video/e/o;->R0(Llive/hms/video/e/e;)V

    return-void
.end method

.method public final e(Ljava/lang/String;Llive/hms/video/e/d;)V
    .locals 1

    const-string v0, "metadata"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2}, Llive/hms/video/e/o;->m0(Ljava/lang/String;Llive/hms/video/e/d;)V

    return-void
.end method

.method public final f(Ljava/lang/String;Llive/hms/video/e/d;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2}, Llive/hms/video/e/o;->n0(Ljava/lang/String;Llive/hms/video/e/d;)V

    return-void
.end method

.method public final g(Llive/hms/video/sdk/models/l;Llive/hms/video/sdk/models/z/b;ZLlive/hms/video/e/d;)V
    .locals 1

    const-string v0, "forPeer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "toRole"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2, p3, p4}, Llive/hms/video/e/o;->K0(Llive/hms/video/sdk/models/l;Llive/hms/video/sdk/models/z/b;ZLlive/hms/video/e/d;)V

    return-void
.end method

.method public final h(Llive/hms/video/media/tracks/i;ZLlive/hms/video/e/d;)V
    .locals 1

    const-string v0, "forRemoteTrack"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2, p3}, Llive/hms/video/e/o;->o0(Llive/hms/video/media/tracks/i;ZLlive/hms/video/e/d;)V

    return-void
.end method

.method public final i(ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/d;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Llive/hms/video/media/tracks/HMSTrackType;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;",
            "Llive/hms/video/e/d;",
            ")V"
        }
    .end annotation

    const-string v0, "hmsActionResultListener"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v1, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    if-nez p4, :cond_0

    const/4 p4, 0x0

    move-object v5, p4

    goto :goto_1

    .line 2
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p4, v2}, Lkotlin/collections/m;->r(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 3
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p4

    :goto_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 4
    check-cast v2, Llive/hms/video/sdk/models/z/b;

    .line 5
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    move-object v5, v0

    :goto_1
    move v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, Llive/hms/video/e/o;->p0(ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/d;)V

    return-void
.end method

.method public final j(Ljava/lang/String;ZLlive/hms/video/e/d;)V
    .locals 1

    const-string v0, "reason"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2, p3}, Llive/hms/video/e/o;->q0(Ljava/lang/String;ZLlive/hms/video/e/d;)V

    return-void
.end method

.method public final k()Llive/hms/video/sdk/models/h;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->g:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v0

    return-object v0
.end method

.method public final l()[Llive/hms/video/sdk/models/n;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->g:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->t()[Llive/hms/video/sdk/models/n;

    move-result-object v0

    return-object v0
.end method

.method public final m()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->g:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->w()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/m;->a0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final n()Llive/hms/video/sdk/models/q;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->g:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v0

    return-object v0
.end method

.method public final p()Z
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0}, Llive/hms/video/e/o;->z0()Z

    move-result v0

    return v0
.end method

.method public final q(Llive/hms/video/sdk/models/b;Llive/hms/video/e/i;)V
    .locals 7

    const-string v0, "config"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsUpdateListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/h$b;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, p2, v0}, Llive/hms/video/e/h$b;-><init>(Llive/hms/video/e/h;Llive/hms/video/sdk/models/b;Llive/hms/video/e/i;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final r(Llive/hms/video/e/d;)V
    .locals 6

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v3, Llive/hms/video/e/h$c;

    const/4 v1, 0x0

    invoke-direct {v3, p0, p1, v1}, Llive/hms/video/e/h$c;-><init>(Llive/hms/video/e/h;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final s(Llive/hms/video/sdk/models/b;Llive/hms/video/e/g;)V
    .locals 7

    const-string v0, "config"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/h$d;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, p2, v0}, Llive/hms/video/e/h$d;-><init>(Llive/hms/video/e/h;Llive/hms/video/sdk/models/b;Llive/hms/video/e/g;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final t(Llive/hms/video/sdk/models/n;Ljava/lang/String;Llive/hms/video/e/d;)V
    .locals 1

    const-string v0, "peer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reason"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2, p3}, Llive/hms/video/e/o;->I0(Llive/hms/video/sdk/models/n;Ljava/lang/String;Llive/hms/video/e/d;)V

    return-void
.end method

.method public final u(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/e/f;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsMessageResultListener"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p2, p1, p3}, Llive/hms/video/e/o;->O0(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/e/f;)V

    return-void
.end method

.method public final v(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/l;Llive/hms/video/e/f;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "peerTo"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsMessageResultListener"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p2, p1, p3, p4}, Llive/hms/video/e/o;->P0(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/l;Llive/hms/video/e/f;)V

    return-void
.end method

.method public final w(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;",
            "Llive/hms/video/e/f;",
            ")V"
        }
    .end annotation

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsRolesTo"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsMessageResultListener"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p2, p1, p3, p4}, Llive/hms/video/e/o;->N0(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/f;)V

    return-void
.end method

.method public final x(Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;)V
    .locals 1

    const-string v0, "config"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2}, Llive/hms/video/e/o;->T0(Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;)V

    return-void
.end method

.method public final y(Llive/hms/video/sdk/models/m;Llive/hms/video/e/d;)V
    .locals 1

    const-string v0, "config"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2}, Llive/hms/video/e/o;->U0(Llive/hms/video/sdk/models/m;Llive/hms/video/e/d;)V

    return-void
.end method

.method public final z(Llive/hms/video/e/d;Landroid/content/Intent;Landroid/app/Notification;)V
    .locals 1

    const-string v0, "hmsActionResultListener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/h;->h:Llive/hms/video/e/o;

    invoke-virtual {v0, p1, p2, p3}, Llive/hms/video/e/o;->V0(Llive/hms/video/e/d;Landroid/content/Intent;Landroid/app/Notification;)V

    return-void
.end method
