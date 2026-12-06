.class public final Llive/hms/video/f/a;
.super Ljava/lang/Object;
.source "HMSTransport.kt"

# interfaces
.implements Llive/hms/video/f/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/f/a$a;
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/f/c;

.field private final b:Llive/hms/video/a/h/c;

.field private c:Llive/hms/video/transport/models/a;

.field private d:Llive/hms/video/sdk/models/w;

.field private e:Z

.field private f:Llive/hms/video/a/f/a;

.field private g:Llive/hms/video/a/h/a;

.field private h:Llive/hms/video/transport/models/TransportState;

.field private final i:Llive/hms/video/b/c;

.field private j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Llive/hms/video/media/tracks/i;",
            ">;"
        }
    .end annotation
.end field

.field private k:Llive/hms/video/media/tracks/i;

.field private l:Llive/hms/video/signal/c/b;

.field private m:Lorg/webrtc/MediaStream;

.field private n:Llive/hms/video/d/a/a;

.field private final o:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Llive/hms/video/transport/models/c;",
            ">;"
        }
    .end annotation
.end field

.field private final p:Llive/hms/video/f/d;

.field private final q:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final r:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final s:Llive/hms/video/f/a$u;

.field private final t:Llive/hms/video/signal/a;

.field private final u:Llive/hms/video/f/a$o;

.field private final v:Llive/hms/video/f/a$w;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Llive/hms/video/f/c;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;Llive/hms/video/media/settings/e;Llive/hms/video/a/h/c;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "observer"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsEventLevel"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsTrackSettings"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "trackFactory"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    .line 3
    iput-object p5, p0, Llive/hms/video/f/a;->b:Llive/hms/video/a/h/c;

    .line 4
    sget-object p2, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    iput-object p2, p0, Llive/hms/video/f/a;->h:Llive/hms/video/transport/models/TransportState;

    .line 5
    new-instance p2, Llive/hms/video/b/c;

    invoke-direct {p2, p1, p3}, Llive/hms/video/b/c;-><init>(Landroid/content/Context;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V

    iput-object p2, p0, Llive/hms/video/f/a;->i:Llive/hms/video/b/c;

    .line 6
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    .line 7
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, Llive/hms/video/f/a;->o:Ljava/util/HashMap;

    .line 8
    new-instance p2, Llive/hms/video/f/d;

    invoke-virtual {p0}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object p3

    new-instance p5, Llive/hms/video/f/a$q;

    invoke-direct {p5, p0}, Llive/hms/video/f/a$q;-><init>(Llive/hms/video/f/a;)V

    invoke-direct {p2, p3, p5}, Llive/hms/video/f/d;-><init>(Llive/hms/video/b/c;Lkotlin/u/c/p;)V

    iput-object p2, p0, Llive/hms/video/f/a;->p:Llive/hms/video/f/d;

    .line 9
    new-instance p2, Llive/hms/video/f/a$p;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, Llive/hms/video/f/a$p;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    iput-object p2, p0, Llive/hms/video/f/a;->q:Lkotlin/u/c/l;

    .line 10
    new-instance p2, Llive/hms/video/f/a$r;

    invoke-direct {p2, p0, p3}, Llive/hms/video/f/a$r;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    iput-object p2, p0, Llive/hms/video/f/a;->r:Lkotlin/u/c/l;

    .line 11
    new-instance p2, Llive/hms/video/f/a$s;

    invoke-direct {p2, p0, p3}, Llive/hms/video/f/a$s;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    .line 12
    sget-object p2, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {p0}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object p3

    invoke-virtual {p2, p1, p4, p3}, Llive/hms/video/c/d;->e(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/b/c;)V

    .line 13
    new-instance p1, Llive/hms/video/f/a$u;

    invoke-direct {p1, p0}, Llive/hms/video/f/a$u;-><init>(Llive/hms/video/f/a;)V

    iput-object p1, p0, Llive/hms/video/f/a;->s:Llive/hms/video/f/a$u;

    .line 14
    new-instance p1, Llive/hms/video/signal/d/b;

    iget-object p2, p0, Llive/hms/video/f/a;->s:Llive/hms/video/f/a$u;

    invoke-direct {p1, p2}, Llive/hms/video/signal/d/b;-><init>(Llive/hms/video/signal/b;)V

    iput-object p1, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    .line 15
    new-instance p1, Llive/hms/video/f/a$o;

    invoke-direct {p1, p0}, Llive/hms/video/f/a$o;-><init>(Llive/hms/video/f/a;)V

    iput-object p1, p0, Llive/hms/video/f/a;->u:Llive/hms/video/f/a$o;

    .line 16
    new-instance p1, Llive/hms/video/f/a$w;

    invoke-direct {p1, p0}, Llive/hms/video/f/a$w;-><init>(Llive/hms/video/f/a;)V

    iput-object p1, p0, Llive/hms/video/f/a;->v:Llive/hms/video/f/a$w;

    return-void
.end method

.method public static final synthetic B(Llive/hms/video/f/a;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/a;->o:Ljava/util/HashMap;

    return-object p0
.end method

.method public static final synthetic C(Llive/hms/video/f/a;)Llive/hms/video/transport/models/a;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/a;->c:Llive/hms/video/transport/models/a;

    return-object p0
.end method

.method public static final synthetic D(Llive/hms/video/f/a;)Llive/hms/video/f/c;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    return-object p0
.end method

.method public static final synthetic E(Llive/hms/video/f/a;)Llive/hms/video/a/f/a;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/a;->f:Llive/hms/video/a/f/a;

    return-object p0
.end method

.method public static final synthetic F(Llive/hms/video/f/a;)Lkotlin/u/c/l;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/a;->q:Lkotlin/u/c/l;

    return-object p0
.end method

.method public static final synthetic G(Llive/hms/video/f/a;)Llive/hms/video/f/d;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/a;->p:Llive/hms/video/f/d;

    return-object p0
.end method

.method public static final synthetic H(Llive/hms/video/f/a;)Lkotlin/u/c/l;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/a;->r:Lkotlin/u/c/l;

    return-object p0
.end method

.method public static final synthetic I(Llive/hms/video/f/a;)Llive/hms/video/signal/a;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    return-object p0
.end method

.method public static final synthetic J(Llive/hms/video/f/a;)Llive/hms/video/a/h/a;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/f/a;->g:Llive/hms/video/a/h/a;

    return-object p0
.end method

.method public static final synthetic K(Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Llive/hms/video/f/a;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic L(Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Llive/hms/video/f/a;->W(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic M(Llive/hms/video/f/a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Llive/hms/video/f/a;->e:Z

    return p0
.end method

.method public static final synthetic N(Llive/hms/video/f/a;Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Llive/hms/video/f/a;->X(Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic O(Llive/hms/video/f/a;Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Llive/hms/video/f/a;->Y(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic P(Llive/hms/video/f/a;Llive/hms/video/error/HMSException;Llive/hms/video/transport/models/TransportFailureCategory;Lkotlin/u/c/l;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Llive/hms/video/f/a;->Z(Llive/hms/video/error/HMSException;Llive/hms/video/transport/models/TransportFailureCategory;Lkotlin/u/c/l;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic Q(Llive/hms/video/f/a;Llive/hms/video/transport/models/TransportState;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/f/a;->a0(Llive/hms/video/transport/models/TransportState;)V

    return-void
.end method

.method public static final synthetic R(Llive/hms/video/f/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/f/a;->c0(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic S(Llive/hms/video/f/a;Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Llive/hms/video/f/a;->d0(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final T(Llive/hms/video/error/HMSException;)V
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    invoke-direct {p0, v0}, Llive/hms/video/f/a;->a0(Llive/hms/video/transport/models/TransportState;)V

    .line 2
    throw p1
.end method

.method private final V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/signal/c/b;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object v1, p0

    move-object/from16 v0, p4

    instance-of v2, v0, Llive/hms/video/f/a$e;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Llive/hms/video/f/a$e;

    iget v3, v2, Llive/hms/video/f/a$e;->f:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Llive/hms/video/f/a$e;->f:I

    goto :goto_0

    :cond_0
    new-instance v2, Llive/hms/video/f/a$e;

    invoke-direct {v2, p0, v0}, Llive/hms/video/f/a$e;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object v0, v2, Llive/hms/video/f/a$e;->d:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v10

    .line 1
    iget v3, v2, Llive/hms/video/f/a$e;->f:I

    const/4 v4, 0x1

    const/4 v11, 0x0

    const-string v12, "HMSTransport"

    const/4 v13, 0x2

    if-eqz v3, :cond_3

    if-eq v3, v4, :cond_2

    if-ne v3, v13, :cond_1

    iget-object v3, v2, Llive/hms/video/f/a$e;->b:Ljava/lang/Object;

    check-cast v3, Llive/hms/video/signal/c/b;

    iget-object v2, v2, Llive/hms/video/f/a$e;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/f/a;

    :try_start_0
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_5

    :catch_0
    move-exception v0

    goto/16 :goto_8

    .line 2
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_2
    iget-object v3, v2, Llive/hms/video/f/a$e;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v2, Llive/hms/video/f/a$e;->b:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v5, v2, Llive/hms/video/f/a$e;->a:Ljava/lang/Object;

    check-cast v5, Llive/hms/video/f/a;

    :try_start_1
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    move-object v14, v3

    move-object v3, v0

    move-object v0, v4

    goto :goto_2

    :catch_1
    move-exception v0

    goto/16 :goto_a

    :cond_3
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V

    const-string v0, "connect: started \u23f0"

    .line 4
    invoke-static {v12, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    :try_start_2
    iget-object v0, v1, Llive/hms/video/f/a;->d:Llive/hms/video/sdk/models/w;

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    sget-object v3, Llive/hms/video/sdk/models/EVENT_TYPE;->INIT_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0, v3}, Llive/hms/video/sdk/models/w;->m(Llive/hms/video/sdk/models/EVENT_TYPE;)V
    :try_end_2
    .catch Llive/hms/video/error/HMSException; {:try_start_2 .. :try_end_2} :catch_4

    .line 6
    :goto_1
    :try_start_3
    sget-object v3, Llive/hms/video/signal/c/c;->a:Llive/hms/video/signal/c/c;

    const/4 v5, 0x0

    const/4 v8, 0x2

    const/4 v9, 0x0

    iput-object v1, v2, Llive/hms/video/f/a$e;->a:Ljava/lang/Object;

    move-object/from16 v0, p1

    iput-object v0, v2, Llive/hms/video/f/a$e;->b:Ljava/lang/Object;

    move-object/from16 v14, p3

    iput-object v14, v2, Llive/hms/video/f/a$e;->c:Ljava/lang/Object;

    iput v4, v2, Llive/hms/video/f/a$e;->f:I

    move-object/from16 v4, p1

    move-object/from16 v6, p2

    move-object v7, v2

    invoke-static/range {v3 .. v9}, Llive/hms/video/signal/c/c;->b(Llive/hms/video/signal/c/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    if-ne v3, v10, :cond_5

    return-object v10

    :cond_5
    move-object v5, v1

    :goto_2
    :try_start_4
    check-cast v3, Llive/hms/video/signal/c/b;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 7
    :try_start_5
    iget-object v4, v5, Llive/hms/video/f/a;->d:Llive/hms/video/sdk/models/w;

    if-nez v4, :cond_6

    goto :goto_3

    :cond_6
    sget-object v6, Llive/hms/video/sdk/models/EVENT_TYPE;->INIT_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v4, v6}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    .line 8
    :goto_3
    sget-object v4, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    invoke-virtual {v4}, Llive/hms/video/utils/l;->f()Ljava/lang/String;

    move-result-object v4

    .line 9
    iget-object v6, v5, Llive/hms/video/f/a;->d:Llive/hms/video/sdk/models/w;

    if-nez v6, :cond_7

    goto :goto_4

    :cond_7
    sget-object v7, Llive/hms/video/sdk/models/EVENT_TYPE;->WEB_SOCKET_CONNECT_TIME:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v6, v7}, Llive/hms/video/sdk/models/w;->m(Llive/hms/video/sdk/models/EVENT_TYPE;)V
    :try_end_5
    .catch Llive/hms/video/error/HMSException; {:try_start_5 .. :try_end_5} :catch_4

    .line 10
    :goto_4
    :try_start_6
    iget-object v6, v5, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3}, Llive/hms/video/signal/c/b;->a()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "?peer="

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, "&token="

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "&user_agent="

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v5, v2, Llive/hms/video/f/a$e;->a:Ljava/lang/Object;

    iput-object v3, v2, Llive/hms/video/f/a$e;->b:Ljava/lang/Object;

    iput-object v11, v2, Llive/hms/video/f/a$e;->c:Ljava/lang/Object;

    iput v13, v2, Llive/hms/video/f/a$e;->f:I

    invoke-interface {v6, v0, v2}, Llive/hms/video/signal/a;->r(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    if-ne v0, v10, :cond_8

    return-object v10

    :cond_8
    move-object v2, v5

    .line 11
    :goto_5
    :try_start_7
    iget-object v0, v2, Llive/hms/video/f/a;->d:Llive/hms/video/sdk/models/w;

    if-nez v0, :cond_9

    goto :goto_6

    :cond_9
    sget-object v4, Llive/hms/video/sdk/models/EVENT_TYPE;->WEB_SOCKET_CONNECT_TIME:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0, v4}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    .line 12
    :goto_6
    iget-object v0, v2, Llive/hms/video/f/a;->d:Llive/hms/video/sdk/models/w;

    if-nez v0, :cond_a

    goto :goto_7

    :cond_a
    sget-object v4, Llive/hms/video/sdk/models/EVENT_TYPE;->POLICY_CHANGE:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0, v4}, Llive/hms/video/sdk/models/w;->m(Llive/hms/video/sdk/models/EVENT_TYPE;)V

    .line 13
    :goto_7
    invoke-virtual {v2}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object v0

    iget-object v4, v2, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-virtual {v0, v4}, Llive/hms/video/b/c;->c(Llive/hms/video/b/e;)Z

    .line 14
    invoke-virtual {v2}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/b/c;->d()V
    :try_end_7
    .catch Llive/hms/video/error/HMSException; {:try_start_7 .. :try_end_7} :catch_4

    const-string v0, "connect: successful \u2705"

    .line 15
    invoke-static {v12, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    sget-object v0, Llive/hms/video/transport/models/TransportState;->Connected:Llive/hms/video/transport/models/TransportState;

    invoke-direct {v2, v0}, Llive/hms/video/f/a;->a0(Llive/hms/video/transport/models/TransportState;)V

    .line 17
    iget-object v0, v2, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    invoke-virtual {v2}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v2

    invoke-static {v0, v2, v11, v13, v11}, Llive/hms/video/f/c$a;->a(Llive/hms/video/f/c;Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;ILjava/lang/Object;)V

    return-object v3

    :catch_2
    move-exception v0

    move-object v2, v5

    .line 18
    :goto_8
    :try_start_8
    iget-object v2, v2, Llive/hms/video/f/a;->d:Llive/hms/video/sdk/models/w;

    if-nez v2, :cond_b

    goto :goto_9

    :cond_b
    sget-object v3, Llive/hms/video/sdk/models/EVENT_TYPE;->WEB_SOCKET_CONNECT_TIME:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v2, v3}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    .line 19
    :goto_9
    throw v0

    :catch_3
    move-exception v0

    move-object v5, v1

    .line 20
    :goto_a
    iget-object v2, v5, Llive/hms/video/f/a;->d:Llive/hms/video/sdk/models/w;

    if-nez v2, :cond_c

    goto :goto_b

    :cond_c
    sget-object v3, Llive/hms/video/sdk/models/EVENT_TYPE;->INIT_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v2, v3}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    .line 21
    :goto_b
    throw v0
    :try_end_8
    .catch Llive/hms/video/error/HMSException; {:try_start_8 .. :try_end_8} :catch_4

    :catch_4
    move-exception v0

    .line 22
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "internalConnect:: failed \u274c [error="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v3, 0x5d

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v12, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    throw v0
.end method

.method private final W(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Llive/hms/video/connection/models/a;",
            "Z",
            "Lorg/webrtc/MediaConstraints;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    move-object/from16 v3, p6

    instance-of v4, v3, Llive/hms/video/f/a$f;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Llive/hms/video/f/a$f;

    iget v5, v4, Llive/hms/video/f/a$f;->k:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Llive/hms/video/f/a$f;->k:I

    goto :goto_0

    :cond_0
    new-instance v4, Llive/hms/video/f/a$f;

    invoke-direct {v4, v1, v3}, Llive/hms/video/f/a$f;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object v3, v4, Llive/hms/video/f/a$f;->i:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v5

    .line 1
    iget v6, v4, Llive/hms/video/f/a$f;->k:I

    const/4 v7, 0x4

    const/4 v8, 0x3

    const/4 v9, 0x2

    const/4 v10, 0x0

    const/4 v11, 0x1

    const-string v12, "HMSTransport"

    if-eqz v6, :cond_5

    if-eq v6, v11, :cond_4

    if-eq v6, v9, :cond_3

    if-eq v6, v8, :cond_2

    if-ne v6, v7, :cond_1

    iget-object v0, v4, Llive/hms/video/f/a$f;->e:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/a/f/a;

    iget-object v2, v4, Llive/hms/video/f/a$f;->d:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/a/f/a;

    iget-object v2, v4, Llive/hms/video/f/a$f;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/Date;

    iget-object v5, v4, Llive/hms/video/f/a$f;->b:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    iget-object v4, v4, Llive/hms/video/f/a$f;->a:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/f/a;

    :try_start_0
    invoke-static {v3}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_6

    :catch_0
    move-exception v0

    goto/16 :goto_8

    .line 2
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_2
    iget-object v0, v4, Llive/hms/video/f/a$f;->e:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/a/f/a;

    iget-object v2, v4, Llive/hms/video/f/a$f;->d:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/a/f/a;

    iget-object v6, v4, Llive/hms/video/f/a$f;->c:Ljava/lang/Object;

    check-cast v6, Ljava/util/Date;

    iget-object v8, v4, Llive/hms/video/f/a$f;->b:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    iget-object v9, v4, Llive/hms/video/f/a$f;->a:Ljava/lang/Object;

    check-cast v9, Llive/hms/video/f/a;

    :try_start_1
    invoke-static {v3}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_1

    move-object v14, v8

    move-object v15, v9

    move-object v9, v2

    move-object v2, v6

    goto/16 :goto_5

    :catch_1
    move-exception v0

    move-object v2, v6

    move-object v4, v9

    goto/16 :goto_8

    :cond_3
    iget-boolean v0, v4, Llive/hms/video/f/a$f;->h:Z

    iget-object v2, v4, Llive/hms/video/f/a$f;->g:Ljava/lang/Object;

    check-cast v2, Lorg/webrtc/SessionDescription;

    iget-object v6, v4, Llive/hms/video/f/a$f;->f:Ljava/lang/Object;

    check-cast v6, Llive/hms/video/a/f/a;

    iget-object v9, v4, Llive/hms/video/f/a$f;->e:Ljava/lang/Object;

    check-cast v9, Llive/hms/video/a/f/a;

    iget-object v13, v4, Llive/hms/video/f/a$f;->d:Ljava/lang/Object;

    check-cast v13, Ljava/util/Date;

    iget-object v14, v4, Llive/hms/video/f/a$f;->c:Ljava/lang/Object;

    check-cast v14, Ljava/lang/String;

    iget-object v15, v4, Llive/hms/video/f/a$f;->b:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v7, v4, Llive/hms/video/f/a$f;->a:Ljava/lang/Object;

    check-cast v7, Llive/hms/video/f/a;

    :try_start_2
    invoke-static {v3}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Llive/hms/video/error/HMSException; {:try_start_2 .. :try_end_2} :catch_2

    move-object v3, v13

    move-object v13, v14

    move-object v14, v15

    move-object v15, v7

    goto/16 :goto_3

    :catch_2
    move-exception v0

    move-object v4, v7

    move-object v2, v13

    goto/16 :goto_8

    :cond_4
    iget-boolean v0, v4, Llive/hms/video/f/a$f;->h:Z

    iget-object v2, v4, Llive/hms/video/f/a$f;->f:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/a/f/a;

    iget-object v6, v4, Llive/hms/video/f/a$f;->e:Ljava/lang/Object;

    check-cast v6, Llive/hms/video/a/f/a;

    iget-object v7, v4, Llive/hms/video/f/a$f;->d:Ljava/lang/Object;

    check-cast v7, Ljava/util/Date;

    iget-object v13, v4, Llive/hms/video/f/a$f;->c:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    iget-object v14, v4, Llive/hms/video/f/a$f;->b:Ljava/lang/Object;

    check-cast v14, Ljava/lang/String;

    iget-object v15, v4, Llive/hms/video/f/a$f;->a:Ljava/lang/Object;

    check-cast v15, Llive/hms/video/f/a;

    :try_start_3
    invoke-static {v3}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Llive/hms/video/error/HMSException; {:try_start_3 .. :try_end_3} :catch_3

    move-object/from16 v16, v6

    move-object v6, v2

    move-object v2, v7

    move-object/from16 v7, v16

    goto/16 :goto_2

    :catch_3
    move-exception v0

    move-object v2, v7

    :goto_1
    move-object v4, v15

    goto/16 :goto_8

    :cond_5
    invoke-static {v3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    sget-object v3, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Joining with name="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " & config="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v12, v6}, Llive/hms/video/utils/HMSLogger;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    new-instance v3, Ljava/util/Date;

    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    .line 6
    new-instance v6, Llive/hms/video/a/f/a;

    iget-object v7, v1, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    iget-object v13, v1, Llive/hms/video/f/a;->u:Llive/hms/video/f/a$o;

    invoke-direct {v6, v7, v2, v13}, Llive/hms/video/a/f/a;-><init>(Llive/hms/video/signal/a;Lorg/webrtc/PeerConnection$RTCConfiguration;Llive/hms/video/a/f/b;)V

    iput-object v6, v1, Llive/hms/video/f/a;->f:Llive/hms/video/a/f/a;

    .line 7
    new-instance v6, Llive/hms/video/a/h/a;

    iget-object v7, v1, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    iget-object v13, v1, Llive/hms/video/f/a;->v:Llive/hms/video/f/a$w;

    iget-object v14, v1, Llive/hms/video/f/a;->b:Llive/hms/video/a/h/c;

    invoke-direct {v6, v7, v2, v13, v14}, Llive/hms/video/a/h/a;-><init>(Llive/hms/video/signal/a;Lorg/webrtc/PeerConnection$RTCConfiguration;Llive/hms/video/a/h/b;Llive/hms/video/a/h/c;)V

    iput-object v6, v1, Llive/hms/video/f/a;->g:Llive/hms/video/a/h/a;

    .line 8
    :try_start_4
    iget-object v6, v1, Llive/hms/video/f/a;->f:Llive/hms/video/a/f/a;

    if-eqz v6, :cond_c

    const-string v2, "join: Starting offer negotiation with server"

    .line 9
    invoke-static {v12, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    iput-object v1, v4, Llive/hms/video/f/a$f;->a:Ljava/lang/Object;

    iput-object v0, v4, Llive/hms/video/f/a$f;->b:Ljava/lang/Object;

    move-object/from16 v2, p2

    iput-object v2, v4, Llive/hms/video/f/a$f;->c:Ljava/lang/Object;

    iput-object v3, v4, Llive/hms/video/f/a$f;->d:Ljava/lang/Object;

    iput-object v6, v4, Llive/hms/video/f/a$f;->e:Ljava/lang/Object;

    iput-object v6, v4, Llive/hms/video/f/a$f;->f:Ljava/lang/Object;

    move/from16 v7, p4

    iput-boolean v7, v4, Llive/hms/video/f/a$f;->h:Z

    iput v11, v4, Llive/hms/video/f/a$f;->k:I

    move-object/from16 v13, p5

    invoke-virtual {v6, v13, v4}, Llive/hms/video/a/b;->f(Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v13
    :try_end_4
    .catch Llive/hms/video/error/HMSException; {:try_start_4 .. :try_end_4} :catch_6

    if-ne v13, v5, :cond_6

    return-object v5

    :cond_6
    move-object v14, v0

    move-object v15, v1

    move v0, v7

    move-object v7, v6

    move-object/from16 v16, v13

    move-object v13, v2

    move-object v2, v3

    move-object/from16 v3, v16

    .line 11
    :goto_2
    :try_start_5
    check-cast v3, Lorg/webrtc/SessionDescription;

    .line 12
    iput-object v15, v4, Llive/hms/video/f/a$f;->a:Ljava/lang/Object;

    iput-object v14, v4, Llive/hms/video/f/a$f;->b:Ljava/lang/Object;

    iput-object v13, v4, Llive/hms/video/f/a$f;->c:Ljava/lang/Object;

    iput-object v2, v4, Llive/hms/video/f/a$f;->d:Ljava/lang/Object;

    iput-object v7, v4, Llive/hms/video/f/a$f;->e:Ljava/lang/Object;

    iput-object v6, v4, Llive/hms/video/f/a$f;->f:Ljava/lang/Object;

    iput-object v3, v4, Llive/hms/video/f/a$f;->g:Ljava/lang/Object;

    iput-boolean v0, v4, Llive/hms/video/f/a$f;->h:Z

    iput v9, v4, Llive/hms/video/f/a$f;->k:I

    invoke-virtual {v6, v3, v4}, Llive/hms/video/a/b;->p(Lorg/webrtc/SessionDescription;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v9
    :try_end_5
    .catch Llive/hms/video/error/HMSException; {:try_start_5 .. :try_end_5} :catch_5

    if-ne v9, v5, :cond_7

    return-object v5

    :cond_7
    move-object v9, v7

    move-object/from16 v16, v3

    move-object v3, v2

    move-object/from16 v2, v16

    .line 13
    :goto_3
    :try_start_6
    invoke-virtual {v6}, Llive/hms/video/a/b;->m()Llive/hms/video/signal/a;

    move-result-object v7

    if-eqz v0, :cond_8

    goto :goto_4

    :cond_8
    const/4 v0, 0x0

    const/4 v11, 0x0

    .line 14
    :goto_4
    sget-object v0, Llive/hms/video/connection/models/HMSSessionDescription;->c:Llive/hms/video/connection/models/HMSSessionDescription$a;

    invoke-virtual {v0, v2}, Llive/hms/video/connection/models/HMSSessionDescription$a;->a(Lorg/webrtc/SessionDescription;)Llive/hms/video/connection/models/HMSSessionDescription;

    move-result-object v0

    .line 15
    iput-object v15, v4, Llive/hms/video/f/a$f;->a:Ljava/lang/Object;

    iput-object v14, v4, Llive/hms/video/f/a$f;->b:Ljava/lang/Object;

    iput-object v3, v4, Llive/hms/video/f/a$f;->c:Ljava/lang/Object;

    iput-object v9, v4, Llive/hms/video/f/a$f;->d:Ljava/lang/Object;

    iput-object v6, v4, Llive/hms/video/f/a$f;->e:Ljava/lang/Object;

    iput-object v10, v4, Llive/hms/video/f/a$f;->f:Ljava/lang/Object;

    iput-object v10, v4, Llive/hms/video/f/a$f;->g:Ljava/lang/Object;

    iput v8, v4, Llive/hms/video/f/a$f;->k:I

    move-object/from16 p1, v7

    move-object/from16 p2, v14

    move-object/from16 p3, v13

    move/from16 p4, v11

    move-object/from16 p5, v0

    move-object/from16 p6, v4

    invoke-interface/range {p1 .. p6}, Llive/hms/video/signal/a;->q(Ljava/lang/String;Ljava/lang/String;ZLlive/hms/video/connection/models/HMSSessionDescription;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catch Llive/hms/video/error/HMSException; {:try_start_6 .. :try_end_6} :catch_4

    if-ne v0, v5, :cond_9

    return-object v5

    :cond_9
    move-object v2, v3

    move-object v3, v0

    move-object v0, v6

    .line 16
    :goto_5
    :try_start_7
    check-cast v3, Llive/hms/video/connection/models/HMSSessionDescription;

    .line 17
    invoke-virtual {v3}, Llive/hms/video/connection/models/HMSSessionDescription;->b()Lorg/webrtc/SessionDescription;

    move-result-object v3

    iput-object v15, v4, Llive/hms/video/f/a$f;->a:Ljava/lang/Object;

    iput-object v14, v4, Llive/hms/video/f/a$f;->b:Ljava/lang/Object;

    iput-object v2, v4, Llive/hms/video/f/a$f;->c:Ljava/lang/Object;

    iput-object v9, v4, Llive/hms/video/f/a$f;->d:Ljava/lang/Object;

    iput-object v0, v4, Llive/hms/video/f/a$f;->e:Ljava/lang/Object;

    const/4 v6, 0x4

    iput v6, v4, Llive/hms/video/f/a$f;->k:I

    invoke-virtual {v0, v3, v4}, Llive/hms/video/a/b;->q(Lorg/webrtc/SessionDescription;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v3
    :try_end_7
    .catch Llive/hms/video/error/HMSException; {:try_start_7 .. :try_end_7} :catch_5

    if-ne v3, v5, :cond_a

    return-object v5

    :cond_a
    move-object v5, v14

    move-object v4, v15

    .line 18
    :goto_6
    :try_start_8
    invoke-virtual {v0}, Llive/hms/video/a/b;->g()Ljava/util/ArrayList;

    move-result-object v3

    .line 19
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_b

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lorg/webrtc/IceCandidate;

    .line 20
    invoke-virtual {v0, v6}, Llive/hms/video/a/b;->a(Lorg/webrtc/IceCandidate;)Z

    goto :goto_7

    :cond_b
    const-string v0, "join: Offer negotiation with server successful"

    .line 21
    invoke-static {v12, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_8
    .catch Llive/hms/video/error/HMSException; {:try_start_8 .. :try_end_8} :catch_0

    .line 22
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Join successful [name="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x5d

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v12, v2}, Llive/hms/video/utils/HMSLogger;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0

    :catch_4
    move-exception v0

    move-object v2, v3

    goto/16 :goto_1

    :catch_5
    move-exception v0

    goto/16 :goto_1

    :cond_c
    :try_start_9
    const-string v0, "publishConnection"

    .line 24
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_9
    .catch Llive/hms/video/error/HMSException; {:try_start_9 .. :try_end_9} :catch_6

    throw v10

    :catch_6
    move-exception v0

    move-object v4, v1

    move-object v2, v3

    .line 25
    :goto_8
    invoke-virtual {v4}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object v3

    sget-object v4, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    new-instance v5, Ljava/util/Date;

    invoke-direct {v5}, Ljava/util/Date;-><init>()V

    invoke-virtual {v4, v2, v5, v0}, Llive/hms/video/b/b;->g(Ljava/util/Date;Ljava/util/Date;Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object v2

    invoke-virtual {v3, v2}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    invoke-virtual {v3}, Llive/hms/video/b/c;->d()V

    .line 26
    throw v0
.end method

.method private final X(Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/webrtc/MediaConstraints;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    instance-of v2, v0, Llive/hms/video/f/a$j;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Llive/hms/video/f/a$j;

    iget v3, v2, Llive/hms/video/f/a$j;->h:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Llive/hms/video/f/a$j;->h:I

    goto :goto_0

    :cond_0
    new-instance v2, Llive/hms/video/f/a$j;

    invoke-direct {v2, v1, v0}, Llive/hms/video/f/a$j;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object v0, v2, Llive/hms/video/f/a$j;->f:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v3

    .line 1
    iget v4, v2, Llive/hms/video/f/a$j;->h:I

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x1

    const/4 v9, 0x0

    const-string v10, "HMSTransport"

    if-eqz v4, :cond_5

    if-eq v4, v8, :cond_4

    if-eq v4, v7, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    iget-object v3, v2, Llive/hms/video/f/a$j;->b:Ljava/lang/Object;

    check-cast v3, Llive/hms/video/a/f/a;

    iget-object v2, v2, Llive/hms/video/f/a$j;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/transport/models/c;

    :try_start_0
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_5

    :catch_0
    move-exception v0

    move-object v6, v0

    goto/16 :goto_6

    .line 2
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_2
    iget-object v4, v2, Llive/hms/video/f/a$j;->c:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/a/f/a;

    iget-object v6, v2, Llive/hms/video/f/a$j;->b:Ljava/lang/Object;

    check-cast v6, Llive/hms/video/a/f/a;

    iget-object v7, v2, Llive/hms/video/f/a$j;->a:Ljava/lang/Object;

    check-cast v7, Llive/hms/video/transport/models/c;

    :try_start_1
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    move-object/from16 v16, v7

    move-object v7, v4

    move-object/from16 v4, v16

    goto/16 :goto_4

    :catch_1
    move-exception v0

    move-object v6, v0

    move-object v2, v7

    goto/16 :goto_6

    :cond_3
    iget-object v4, v2, Llive/hms/video/f/a$j;->e:Ljava/lang/Object;

    check-cast v4, Lorg/webrtc/SessionDescription;

    iget-object v7, v2, Llive/hms/video/f/a$j;->d:Ljava/lang/Object;

    check-cast v7, Llive/hms/video/a/f/a;

    iget-object v11, v2, Llive/hms/video/f/a$j;->c:Ljava/lang/Object;

    check-cast v11, Llive/hms/video/a/f/a;

    iget-object v12, v2, Llive/hms/video/f/a$j;->b:Ljava/lang/Object;

    check-cast v12, Llive/hms/video/transport/models/c;

    iget-object v13, v2, Llive/hms/video/f/a$j;->a:Ljava/lang/Object;

    check-cast v13, Llive/hms/video/f/a;

    :try_start_2
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    move-object v0, v4

    move-object v4, v12

    goto/16 :goto_2

    :cond_4
    iget-object v4, v2, Llive/hms/video/f/a$j;->d:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/a/f/a;

    iget-object v11, v2, Llive/hms/video/f/a$j;->c:Ljava/lang/Object;

    check-cast v11, Llive/hms/video/a/f/a;

    iget-object v12, v2, Llive/hms/video/f/a$j;->b:Ljava/lang/Object;

    check-cast v12, Llive/hms/video/transport/models/c;

    iget-object v13, v2, Llive/hms/video/f/a$j;->a:Ljava/lang/Object;

    check-cast v13, Llive/hms/video/f/a;

    :try_start_3
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    move-object/from16 v16, v11

    move-object v11, v4

    move-object v4, v12

    move-object/from16 v12, v16

    goto :goto_1

    :catch_2
    move-exception v0

    move-object v6, v0

    move-object v2, v12

    goto/16 :goto_6

    :cond_5
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V

    const-string v0, "[role=PUBLISH] onRenegotiationNeeded START \u23f0"

    .line 4
    invoke-static {v10, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object v0, v1, Llive/hms/video/f/a;->o:Ljava/util/HashMap;

    const-string v4, "publish-renegotiation-callback"

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Llive/hms/video/transport/models/c;

    if-nez v4, :cond_6

    const-string v0, "[role=PUBLISH] onRenegotiationNeeded called without any callback"

    .line 6
    invoke-static {v10, v0}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    :cond_6
    :try_start_4
    iget-object v0, v1, Llive/hms/video/f/a;->f:Llive/hms/video/a/f/a;

    if-eqz v0, :cond_e

    const-string v11, "[role=PUBLISH] onRenegotiationNeeded: initiating renegotiation"

    .line 8
    invoke-static {v10, v11}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    iput-object v1, v2, Llive/hms/video/f/a$j;->a:Ljava/lang/Object;

    iput-object v4, v2, Llive/hms/video/f/a$j;->b:Ljava/lang/Object;

    iput-object v0, v2, Llive/hms/video/f/a$j;->c:Ljava/lang/Object;

    iput-object v0, v2, Llive/hms/video/f/a$j;->d:Ljava/lang/Object;

    iput v8, v2, Llive/hms/video/f/a$j;->h:I

    move-object/from16 v11, p1

    invoke-virtual {v0, v11, v2}, Llive/hms/video/a/b;->f(Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v3, :cond_7

    return-object v3

    :cond_7
    move-object v12, v0

    move-object v13, v1

    move-object v0, v11

    move-object v11, v12

    .line 10
    :goto_1
    check-cast v0, Lorg/webrtc/SessionDescription;

    .line 11
    iput-object v13, v2, Llive/hms/video/f/a$j;->a:Ljava/lang/Object;

    iput-object v4, v2, Llive/hms/video/f/a$j;->b:Ljava/lang/Object;

    iput-object v12, v2, Llive/hms/video/f/a$j;->c:Ljava/lang/Object;

    iput-object v11, v2, Llive/hms/video/f/a$j;->d:Ljava/lang/Object;

    iput-object v0, v2, Llive/hms/video/f/a$j;->e:Ljava/lang/Object;

    iput v7, v2, Llive/hms/video/f/a$j;->h:I

    invoke-virtual {v11, v0, v2}, Llive/hms/video/a/b;->p(Lorg/webrtc/SessionDescription;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v3, :cond_8

    return-object v3

    :cond_8
    move-object v7, v11

    move-object v11, v12

    .line 12
    :goto_2
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 13
    iget-object v13, v13, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_3
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_9

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Llive/hms/video/media/tracks/i;

    .line 14
    sget-object v15, Llive/hms/video/sdk/models/k$z;->h:Llive/hms/video/sdk/models/k$z$a;

    const-string v8, "track"

    invoke-static {v14, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v15, v14}, Llive/hms/video/sdk/models/k$z$a;->a(Llive/hms/video/media/tracks/i;)Llive/hms/video/sdk/models/k$z;

    move-result-object v8

    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v8, 0x1

    goto :goto_3

    .line 15
    :cond_9
    invoke-virtual {v7}, Llive/hms/video/a/b;->m()Llive/hms/video/signal/a;

    move-result-object v8

    sget-object v13, Llive/hms/video/connection/models/HMSSessionDescription;->c:Llive/hms/video/connection/models/HMSSessionDescription$a;

    invoke-virtual {v13, v0}, Llive/hms/video/connection/models/HMSSessionDescription$a;->a(Lorg/webrtc/SessionDescription;)Llive/hms/video/connection/models/HMSSessionDescription;

    move-result-object v0

    iput-object v4, v2, Llive/hms/video/f/a$j;->a:Ljava/lang/Object;

    iput-object v11, v2, Llive/hms/video/f/a$j;->b:Ljava/lang/Object;

    iput-object v7, v2, Llive/hms/video/f/a$j;->c:Ljava/lang/Object;

    iput-object v9, v2, Llive/hms/video/f/a$j;->d:Ljava/lang/Object;

    iput-object v9, v2, Llive/hms/video/f/a$j;->e:Ljava/lang/Object;

    iput v6, v2, Llive/hms/video/f/a$j;->h:I

    invoke-interface {v8, v0, v12, v2}, Llive/hms/video/signal/a;->p(Llive/hms/video/connection/models/HMSSessionDescription;Ljava/util/List;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_a

    return-object v3

    :cond_a
    move-object v6, v11

    .line 16
    :goto_4
    check-cast v0, Llive/hms/video/connection/models/HMSSessionDescription;

    .line 17
    invoke-virtual {v0}, Llive/hms/video/connection/models/HMSSessionDescription;->b()Lorg/webrtc/SessionDescription;

    move-result-object v0

    iput-object v4, v2, Llive/hms/video/f/a$j;->a:Ljava/lang/Object;

    iput-object v6, v2, Llive/hms/video/f/a$j;->b:Ljava/lang/Object;

    iput-object v9, v2, Llive/hms/video/f/a$j;->c:Ljava/lang/Object;

    iput v5, v2, Llive/hms/video/f/a$j;->h:I

    invoke-virtual {v7, v0, v2}, Llive/hms/video/a/b;->q(Lorg/webrtc/SessionDescription;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    if-ne v0, v3, :cond_b

    return-object v3

    :cond_b
    move-object v2, v4

    :goto_5
    :try_start_5
    const-string v0, "[role=PUBLISH] onRenegotiationNeeded DONE \u2705"

    .line 18
    invoke-static {v10, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    if-nez v2, :cond_c

    goto :goto_8

    .line 19
    :cond_c
    invoke-virtual {v2}, Llive/hms/video/transport/models/c;->a()Lkotlinx/coroutines/w;

    move-result-object v0

    if-nez v0, :cond_d

    goto :goto_8

    :cond_d
    const/4 v3, 0x1

    invoke-static {v3}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-interface {v0, v3}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    goto :goto_8

    :cond_e
    :try_start_6
    const-string v0, "publishConnection"

    .line 20
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    throw v9

    :catch_3
    move-exception v0

    move-object v6, v0

    move-object v2, v4

    .line 21
    :goto_6
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v3, "[role=PUBLISH] onRenegotiationNeeded FAILED \u274c"

    invoke-virtual {v0, v10, v3, v6}, Llive/hms/video/utils/HMSLogger;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    instance-of v0, v6, Llive/hms/video/error/HMSException;

    if-nez v0, :cond_10

    .line 23
    sget-object v3, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    .line 24
    sget-object v4, Llive/hms/video/error/ErrorFactory$Action;->PUBLISH:Llive/hms/video/error/ErrorFactory$Action;

    .line 25
    invoke-virtual {v6}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_f

    const-string v0, "Renegotiation of local offer with server failed"

    :cond_f
    move-object v5, v0

    const/4 v7, 0x0

    const/16 v8, 0x8

    const/4 v9, 0x0

    .line 26
    invoke-static/range {v3 .. v9}, Llive/hms/video/error/ErrorFactory$a;->n(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v0

    goto :goto_7

    .line 27
    :cond_10
    move-object v0, v6

    check-cast v0, Llive/hms/video/error/HMSException;

    :goto_7
    if-nez v2, :cond_11

    goto :goto_8

    .line 28
    :cond_11
    invoke-virtual {v2}, Llive/hms/video/transport/models/c;->a()Lkotlinx/coroutines/w;

    move-result-object v2

    if-nez v2, :cond_12

    goto :goto_8

    :cond_12
    invoke-interface {v2, v0}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    move-result v0

    invoke-static {v0}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    .line 29
    :goto_8
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0
.end method

.method private final Y(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/i;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    instance-of v3, v2, Llive/hms/video/f/a$k;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Llive/hms/video/f/a$k;

    iget v4, v3, Llive/hms/video/f/a$k;->f:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Llive/hms/video/f/a$k;->f:I

    goto :goto_0

    :cond_0
    new-instance v3, Llive/hms/video/f/a$k;

    invoke-direct {v3, v0, v2}, Llive/hms/video/f/a$k;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object v2, v3, Llive/hms/video/f/a$k;->d:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v4

    .line 1
    iget v5, v3, Llive/hms/video/f/a$k;->f:I

    const/4 v6, 0x2

    const-string v7, "HMSTransport"

    const/4 v8, 0x1

    if-eqz v5, :cond_2

    if-ne v5, v8, :cond_1

    iget-object v1, v3, Llive/hms/video/f/a$k;->c:Ljava/lang/Object;

    check-cast v1, Lorg/webrtc/RtpTransceiver;

    iget-object v4, v3, Llive/hms/video/f/a$k;->b:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/media/tracks/i;

    iget-object v3, v3, Llive/hms/video/f/a$k;->a:Ljava/lang/Object;

    check-cast v3, Llive/hms/video/f/a;

    invoke-static {v2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object v2, v1

    move-object v1, v4

    goto/16 :goto_2

    .line 2
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 3
    :cond_2
    invoke-static {v2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "publish: track="

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " STARTING"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v7, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v2, 0x0

    .line 5
    invoke-static {v2, v8, v2}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v5

    .line 6
    iget-object v15, v0, Llive/hms/video/f/a;->o:Ljava/util/HashMap;

    new-instance v14, Llive/hms/video/transport/models/c;

    .line 7
    sget-object v11, Llive/hms/video/error/HMSAction;->Publish:Llive/hms/video/error/HMSAction;

    const/4 v12, 0x0

    const/4 v13, 0x4

    const/16 v16, 0x0

    move-object v9, v14

    move-object v10, v5

    move-object v2, v14

    move-object/from16 v14, v16

    .line 8
    invoke-direct/range {v9 .. v14}, Llive/hms/video/transport/models/c;-><init>(Lkotlinx/coroutines/w;Llive/hms/video/error/HMSAction;Ljava/util/HashMap;ILkotlin/u/d/g;)V

    const-string v9, "publish-renegotiation-callback"

    invoke-interface {v15, v9, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v2

    sget-object v9, Llive/hms/video/f/a$a;->a:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v9, v2

    if-eq v2, v8, :cond_4

    if-ne v2, v6, :cond_3

    .line 10
    move-object v2, v1

    check-cast v2, Llive/hms/video/media/tracks/e;

    invoke-virtual {v2}, Llive/hms/video/media/tracks/e;->w()Llive/hms/video/d/a/a;

    move-result-object v2

    goto :goto_1

    :cond_3
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    .line 11
    :cond_4
    move-object v2, v1

    check-cast v2, Llive/hms/video/media/tracks/c;

    invoke-virtual {v2}, Llive/hms/video/media/tracks/c;->r()Llive/hms/video/d/a/a;

    move-result-object v2

    .line 12
    :goto_1
    iget-object v9, v0, Llive/hms/video/f/a;->f:Llive/hms/video/a/f/a;

    if-eqz v9, :cond_8

    invoke-virtual {v2, v9, v1}, Llive/hms/video/d/a/a;->d(Llive/hms/video/a/f/a;Llive/hms/video/media/tracks/i;)Lorg/webrtc/RtpTransceiver;

    move-result-object v2

    .line 13
    iput-object v0, v3, Llive/hms/video/f/a$k;->a:Ljava/lang/Object;

    iput-object v1, v3, Llive/hms/video/f/a$k;->b:Ljava/lang/Object;

    iput-object v2, v3, Llive/hms/video/f/a$k;->c:Ljava/lang/Object;

    iput v8, v3, Llive/hms/video/f/a$k;->f:I

    invoke-interface {v5, v3}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v4, :cond_5

    return-object v4

    :cond_5
    move-object v3, v0

    .line 14
    :goto_2
    invoke-virtual {v1}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v4

    sget-object v5, Llive/hms/video/f/a$a;->a:[I

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v4, v5, v4

    if-eq v4, v8, :cond_7

    if-eq v4, v6, :cond_6

    goto :goto_3

    .line 15
    :cond_6
    move-object v4, v1

    check-cast v4, Llive/hms/video/media/tracks/e;

    .line 16
    iget-object v5, v3, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-virtual {v4, v5}, Llive/hms/video/media/tracks/e;->B(Llive/hms/video/signal/a;)V

    .line 17
    invoke-virtual {v4, v2}, Llive/hms/video/media/tracks/e;->C(Lorg/webrtc/RtpTransceiver;)V

    .line 18
    new-instance v2, Llive/hms/video/f/a$l;

    iget-object v3, v3, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    invoke-direct {v2, v3}, Llive/hms/video/f/a$l;-><init>(Llive/hms/video/f/c;)V

    invoke-virtual {v4, v2}, Llive/hms/video/media/tracks/e;->z(Lkotlin/u/c/l;)V

    goto :goto_3

    .line 19
    :cond_7
    move-object v4, v1

    check-cast v4, Llive/hms/video/media/tracks/c;

    .line 20
    iget-object v5, v3, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-virtual {v4, v5}, Llive/hms/video/media/tracks/c;->x(Llive/hms/video/signal/a;)V

    .line 21
    invoke-virtual {v4, v2}, Llive/hms/video/media/tracks/c;->y(Lorg/webrtc/RtpTransceiver;)V

    .line 22
    new-instance v2, Llive/hms/video/f/a$m;

    iget-object v3, v3, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    invoke-direct {v2, v3}, Llive/hms/video/f/a$m;-><init>(Llive/hms/video/f/c;)V

    invoke-virtual {v4, v2}, Llive/hms/video/media/tracks/c;->v(Lkotlin/u/c/l;)V

    .line 23
    :goto_3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "publish: trackId="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " DONE"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;

    return-object v1

    :cond_8
    const-string v1, "publishConnection"

    .line 25
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1
.end method

.method private final Z(Llive/hms/video/error/HMSException;Llive/hms/video/transport/models/TransportFailureCategory;Lkotlin/u/c/l;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/error/HMSException;",
            "Llive/hms/video/transport/models/TransportFailureCategory;",
            "Lkotlin/u/c/l<",
            "-",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Llive/hms/video/f/a$t;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Llive/hms/video/f/a$t;

    iget v1, v0, Llive/hms/video/f/a$t;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/f/a$t;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/f/a$t;

    invoke-direct {v0, p0, p4}, Llive/hms/video/f/a$t;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    move-object v8, v0

    iget-object p4, v8, Llive/hms/video/f/a$t;->b:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, v8, Llive/hms/video/f/a$t;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v2, :cond_1

    iget-object p1, v8, Llive/hms/video/f/a$t;->a:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Llive/hms/video/transport/models/TransportFailureCategory;

    :try_start_0
    invoke-static {p4}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p4}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    :try_start_1
    sget-object p4, Llive/hms/video/transport/models/TransportFailureCategory;->JoinAPIFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    if-ne p2, p4, :cond_3

    const-wide/16 v3, 0x1f4

    goto :goto_1

    :cond_3
    const-wide/32 v3, 0xea60

    :goto_1
    move-wide v6, v3

    .line 5
    iget-object v1, p0, Llive/hms/video/f/a;->p:Llive/hms/video/f/d;

    const/4 v4, 0x0

    iput-object p2, v8, Llive/hms/video/f/a$t;->a:Ljava/lang/Object;

    iput v2, v8, Llive/hms/video/f/a$t;->d:I

    move-object v2, p2

    move-object v3, p1

    move-object v5, p3

    invoke-virtual/range {v1 .. v8}, Llive/hms/video/f/d;->f(Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_4

    return-object v0

    .line 6
    :cond_4
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :catch_0
    move-exception p1

    .line 7
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "Failed while retrying "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " :: "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->c()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string p3, "HMSTransport"

    invoke-static {p3, p2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method private a0(Llive/hms/video/transport/models/TransportState;)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Transport state change: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "HMSTransport"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    sget-object v0, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    if-ne p1, v0, :cond_0

    invoke-virtual {p0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v0

    sget-object v1, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    if-eq v0, v1, :cond_0

    .line 3
    sget-object v2, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v3, 0x0

    const/4 v4, 0x0

    new-instance v5, Llive/hms/video/f/a$v;

    const/4 v0, 0x0

    invoke-direct {v5, p0, v0}, Llive/hms/video/f/a$v;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    const/4 v6, 0x3

    const/4 v7, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    .line 4
    :cond_0
    iput-object p1, p0, Llive/hms/video/f/a;->h:Llive/hms/video/transport/models/TransportState;

    return-void
.end method

.method private final b0(Llive/hms/video/error/HMSException;)Z
    .locals 6

    const/4 v0, 0x2

    new-array v1, v0, [Ljava/lang/Integer;

    const/16 v2, 0x7d3

    .line 1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const/16 v2, 0x3eb

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v4, 0x1

    aput-object v2, v1, v4

    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->b()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/collections/f;->n([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->b()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "5"

    const/4 v5, 0x0

    invoke-static {v1, v2, v3, v0, v5}, Lkotlin/text/g;->B(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    .line 3
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->b()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    const-string v1, "429"

    invoke-static {p1, v1, v3, v0, v5}, Lkotlin/text/g;->B(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    const/4 v3, 0x1

    :cond_1
    return v3
.end method

.method private final c0(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Llive/hms/video/f/a$x;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/f/a$x;

    iget v1, v0, Llive/hms/video/f/a$x;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/f/a$x;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/f/a$x;

    invoke-direct {v0, p0, p1}, Llive/hms/video/f/a$x;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Llive/hms/video/f/a$x;->b:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/f/a$x;->d:I

    const/4 v3, 0x3

    const/4 v4, 0x0

    const-string v5, "tearDownTransport: DONE \u2705"

    const/4 v6, 0x1

    const-string v7, "HMSTransport"

    const/4 v8, 0x2

    const/4 v9, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v8, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Llive/hms/video/f/a$x;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/f/a;

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_4

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :catch_0
    move-exception p1

    goto/16 :goto_5

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    iget-object v2, v0, Llive/hms/video/f/a$x;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/f/a;

    :try_start_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_3

    :cond_3
    iget-object v2, v0, Llive/hms/video/f/a$x;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/f/a;

    :try_start_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    move-object v0, v2

    goto/16 :goto_6

    :catch_1
    move-exception p1

    move-object v0, v2

    goto/16 :goto_5

    :cond_4
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object p1

    sget-object v2, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    if-eq p1, v2, :cond_c

    const-string p1, "tearDownTransport: START \u23f0"

    .line 5
    invoke-static {v7, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iput-boolean v6, p0, Llive/hms/video/f/a;->e:Z

    .line 7
    iget-object p1, p0, Llive/hms/video/f/a;->p:Llive/hms/video/f/d;

    invoke-virtual {p1}, Llive/hms/video/f/d;->d()V

    .line 8
    iget-object p1, p0, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_5
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/media/tracks/i;

    .line 9
    instance-of v10, v2, Llive/hms/video/media/tracks/e;

    if-eqz v10, :cond_5

    invoke-virtual {v2}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v10

    if-nez v10, :cond_5

    .line 10
    check-cast v2, Llive/hms/video/media/tracks/e;

    invoke-virtual {v2}, Llive/hms/video/media/tracks/e;->D()V

    goto :goto_1

    .line 11
    :cond_6
    iput-object v9, p0, Llive/hms/video/f/a;->c:Llive/hms/video/transport/models/a;

    .line 12
    invoke-virtual {p0}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object p1

    iget-object v2, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-virtual {p1, v2}, Llive/hms/video/b/c;->g(Llive/hms/video/b/e;)Z

    .line 13
    iget-object p1, p0, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 14
    :try_start_3
    iget-object p1, p0, Llive/hms/video/f/a;->f:Llive/hms/video/a/f/a;

    if-eqz p1, :cond_8

    .line 15
    iget-object p1, p0, Llive/hms/video/f/a;->f:Llive/hms/video/a/f/a;

    if-eqz p1, :cond_7

    iput-object p0, v0, Llive/hms/video/f/a$x;->a:Ljava/lang/Object;

    iput v6, v0, Llive/hms/video/f/a$x;->d:I

    invoke-virtual {p1, v0}, Llive/hms/video/a/f/a;->c(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    return-object v1

    :cond_7
    const-string p1, "publishConnection"

    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    throw v9

    :cond_8
    move-object v2, p0

    .line 16
    :goto_2
    :try_start_4
    iget-object p1, v2, Llive/hms/video/f/a;->g:Llive/hms/video/a/h/a;

    if-eqz p1, :cond_a

    .line 17
    iget-object p1, v2, Llive/hms/video/f/a;->g:Llive/hms/video/a/h/a;

    if-eqz p1, :cond_9

    iput-object v2, v0, Llive/hms/video/f/a$x;->a:Ljava/lang/Object;

    iput v8, v0, Llive/hms/video/f/a$x;->d:I

    invoke-virtual {p1, v0}, Llive/hms/video/a/h/a;->c(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_a

    return-object v1

    :cond_9
    const-string p1, "subscribeConnection"

    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw v9

    .line 18
    :cond_a
    :goto_3
    :try_start_5
    iget-object p1, v2, Llive/hms/video/f/a;->b:Llive/hms/video/a/h/c;

    invoke-virtual {p1}, Llive/hms/video/a/h/c;->close()V

    .line 19
    iget-object p1, v2, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    iput-object v2, v0, Llive/hms/video/f/a$x;->a:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/f/a$x;->d:I

    invoke-interface {p1, v0}, Llive/hms/video/signal/a;->n(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    if-ne p1, v1, :cond_b

    return-object v1

    :cond_b
    move-object v0, v2

    .line 20
    :goto_4
    sget-object p1, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    invoke-direct {v0, p1}, Llive/hms/video/f/a;->a0(Llive/hms/video/transport/models/TransportState;)V

    .line 21
    iget-object p1, v0, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    invoke-virtual {v0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v1

    invoke-static {p1, v1, v9, v8, v9}, Llive/hms/video/f/c$a;->a(Llive/hms/video/f/c;Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;ILjava/lang/Object;)V

    .line 22
    invoke-static {v7, v5}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    iput-boolean v4, v0, Llive/hms/video/f/a;->e:Z

    .line 24
    iput-object v9, v0, Llive/hms/video/f/a;->n:Llive/hms/video/d/a/a;

    .line 25
    iput-object v9, v0, Llive/hms/video/f/a;->m:Lorg/webrtc/MediaStream;

    goto :goto_7

    :catchall_2
    move-exception p1

    move-object v0, p0

    goto :goto_6

    :catch_2
    move-exception p1

    move-object v0, p0

    .line 26
    :goto_5
    :try_start_6
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v2, "tearDownTransport: FAILED \u274c"

    invoke-virtual {v1, v7, v2, p1}, Llive/hms/video/utils/HMSLogger;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_4

    .line 27
    :goto_6
    sget-object v1, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    invoke-direct {v0, v1}, Llive/hms/video/f/a;->a0(Llive/hms/video/transport/models/TransportState;)V

    .line 28
    iget-object v1, v0, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    invoke-virtual {v0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v2

    invoke-static {v1, v2, v9, v8, v9}, Llive/hms/video/f/c$a;->a(Llive/hms/video/f/c;Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;ILjava/lang/Object;)V

    .line 29
    invoke-static {v7, v5}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    iput-boolean v4, v0, Llive/hms/video/f/a;->e:Z

    .line 31
    iput-object v9, v0, Llive/hms/video/f/a;->n:Llive/hms/video/d/a/a;

    .line 32
    iput-object v9, v0, Llive/hms/video/f/a;->m:Lorg/webrtc/MediaStream;

    throw p1

    .line 33
    :cond_c
    :goto_7
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method private final d0(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/i;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/f/a$y;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/f/a$y;

    iget v1, v0, Llive/hms/video/f/a$y;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/f/a$y;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/f/a$y;

    invoke-direct {v0, p0, p2}, Llive/hms/video/f/a$y;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/f/a$y;->b:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/f/a$y;->d:I

    const-string v3, "HMSTransport"

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Llive/hms/video/f/a$y;->a:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/media/tracks/i;

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_3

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
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "unpublish: track="

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " STARTING"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v3, p2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 5
    invoke-static {p2, v4, p2}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v2

    .line 6
    iget-object v11, p0, Llive/hms/video/f/a;->o:Ljava/util/HashMap;

    new-instance v12, Llive/hms/video/transport/models/c;

    .line 7
    sget-object v7, Llive/hms/video/error/HMSAction;->Unpublish:Llive/hms/video/error/HMSAction;

    const/4 v8, 0x0

    const/4 v9, 0x4

    const/4 v10, 0x0

    move-object v5, v12

    move-object v6, v2

    .line 8
    invoke-direct/range {v5 .. v10}, Llive/hms/video/transport/models/c;-><init>(Lkotlinx/coroutines/w;Llive/hms/video/error/HMSAction;Ljava/util/HashMap;ILkotlin/u/d/g;)V

    const-string v5, "publish-renegotiation-callback"

    invoke-interface {v11, v5, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v5

    sget-object v6, Llive/hms/video/f/a$a;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5

    const/4 v6, 0x2

    if-eq v5, v4, :cond_4

    if-ne v5, v6, :cond_3

    .line 10
    move-object v5, p1

    check-cast v5, Llive/hms/video/media/tracks/e;

    invoke-virtual {v5}, Llive/hms/video/media/tracks/e;->w()Llive/hms/video/d/a/a;

    move-result-object v5

    goto :goto_1

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 11
    :cond_4
    move-object v5, p1

    check-cast v5, Llive/hms/video/media/tracks/c;

    invoke-virtual {v5}, Llive/hms/video/media/tracks/c;->r()Llive/hms/video/d/a/a;

    move-result-object v5

    .line 12
    :goto_1
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v7

    sget-object v8, Llive/hms/video/f/a$a;->a:[I

    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget v7, v8, v7

    if-eq v7, v4, :cond_6

    if-eq v7, v6, :cond_5

    goto :goto_2

    .line 13
    :cond_5
    move-object v6, p1

    check-cast v6, Llive/hms/video/media/tracks/e;

    .line 14
    invoke-virtual {v6, p2}, Llive/hms/video/media/tracks/e;->B(Llive/hms/video/signal/a;)V

    .line 15
    invoke-virtual {v6, p2}, Llive/hms/video/media/tracks/e;->C(Lorg/webrtc/RtpTransceiver;)V

    .line 16
    invoke-virtual {v6}, Llive/hms/video/media/tracks/e;->D()V

    .line 17
    invoke-virtual {v6, p2}, Llive/hms/video/media/tracks/e;->z(Lkotlin/u/c/l;)V

    goto :goto_2

    .line 18
    :cond_6
    move-object v6, p1

    check-cast v6, Llive/hms/video/media/tracks/c;

    .line 19
    invoke-virtual {v6, p2}, Llive/hms/video/media/tracks/c;->x(Llive/hms/video/signal/a;)V

    .line 20
    invoke-virtual {v6, p2}, Llive/hms/video/media/tracks/c;->y(Lorg/webrtc/RtpTransceiver;)V

    .line 21
    invoke-virtual {v6, p2}, Llive/hms/video/media/tracks/c;->v(Lkotlin/u/c/l;)V

    .line 22
    :goto_2
    iget-object v6, p0, Llive/hms/video/f/a;->f:Llive/hms/video/a/f/a;

    if-eqz v6, :cond_8

    invoke-virtual {v5, v6, p1}, Llive/hms/video/d/a/a;->e(Llive/hms/video/a/f/a;Llive/hms/video/media/tracks/i;)V

    .line 23
    iput-object p1, v0, Llive/hms/video/f/a$y;->a:Ljava/lang/Object;

    iput v4, v0, Llive/hms/video/f/a$y;->d:I

    invoke-interface {v2, v0}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_7

    return-object v1

    .line 24
    :cond_7
    :goto_3
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "unpublish: trackId="

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " DONE"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_8
    const-string p1, "publishConnection"

    .line 26
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public A([Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Llive/hms/video/media/tracks/i;",
            "Lkotlin/t/d<",
            "-",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/media/tracks/i;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/f/a$n;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/f/a$n;

    iget v1, v0, Llive/hms/video/f/a$n;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/f/a$n;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/f/a$n;

    invoke-direct {v0, p0, p2}, Llive/hms/video/f/a$n;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/f/a$n;->g:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/f/a$n;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget p1, v0, Llive/hms/video/f/a$n;->f:I

    iget v2, v0, Llive/hms/video/f/a$n;->e:I

    iget-object v4, v0, Llive/hms/video/f/a$n;->d:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/media/tracks/i;

    iget-object v5, v0, Llive/hms/video/f/a$n;->c:Ljava/lang/Object;

    check-cast v5, [Llive/hms/video/media/tracks/i;

    iget-object v6, v0, Llive/hms/video/f/a$n;->b:Ljava/lang/Object;

    check-cast v6, Ljava/util/ArrayList;

    iget-object v7, v0, Llive/hms/video/f/a$n;->a:Ljava/lang/Object;

    check-cast v7, Llive/hms/video/f/a;

    :try_start_0
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_3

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
    sget-object p2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v2, "publish :: "

    invoke-static {v2, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "HMSTransport"

    invoke-virtual {p2, v4, v2}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    .line 6
    array-length v4, p1

    move-object v7, p0

    move-object v6, p2

    move-object p2, p1

    move p1, v4

    :cond_3
    :goto_1
    if-ge v2, p1, :cond_5

    aget-object v4, p2, v2

    add-int/lit8 v2, v2, 0x1

    .line 7
    iget-object v5, v7, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    .line 8
    iget-object v5, v7, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 9
    :try_start_1
    iput-object v7, v0, Llive/hms/video/f/a$n;->a:Ljava/lang/Object;

    iput-object v6, v0, Llive/hms/video/f/a$n;->b:Ljava/lang/Object;

    iput-object p2, v0, Llive/hms/video/f/a$n;->c:Ljava/lang/Object;

    iput-object v4, v0, Llive/hms/video/f/a$n;->d:Ljava/lang/Object;

    iput v2, v0, Llive/hms/video/f/a$n;->e:I

    iput p1, v0, Llive/hms/video/f/a$n;->f:I

    iput v3, v0, Llive/hms/video/f/a$n;->i:I

    invoke-direct {v7, v4, v0}, Llive/hms/video/f/a;->Y(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_4

    return-object v1

    :cond_4
    move-object v5, p2

    .line 10
    :goto_2
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    move-object p2, v5

    goto :goto_1

    .line 11
    :goto_3
    invoke-virtual {v7}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object p2

    sget-object v0, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {v0, p1}, Llive/hms/video/b/b;->l(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object v0

    invoke-virtual {p2, v0}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    invoke-virtual {p2}, Llive/hms/video/b/c;->d()V

    .line 12
    throw p1

    :cond_5
    return-object v6
.end method

.method public U()Llive/hms/video/transport/models/TransportState;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->h:Llive/hms/video/transport/models/TransportState;

    return-object v0
.end method

.method public a(Llive/hms/video/sdk/models/c;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/c;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2}, Llive/hms/video/signal/a;->a(Llive/hms/video/sdk/models/c;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public b(Llive/hms/video/media/tracks/i;Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/i;",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2, p3, p4}, Llive/hms/video/signal/a;->b(Llive/hms/video/media/tracks/i;Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public c(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2}, Llive/hms/video/signal/a;->c(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public d(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1}, Llive/hms/video/signal/a;->d(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public e(ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Llive/hms/video/media/tracks/HMSTrackType;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    move v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    invoke-interface/range {v0 .. v6}, Llive/hms/video/signal/a;->e(ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public f(Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2, p3}, Llive/hms/video/signal/a;->f(Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public g(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Llive/hms/video/f/a$i;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/f/a$i;

    iget v1, v0, Llive/hms/video/f/a$i;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/f/a$i;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/f/a$i;

    invoke-direct {v0, p0, p1}, Llive/hms/video/f/a$i;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Llive/hms/video/f/a$i;->b:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/f/a$i;->d:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_2

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    iget-object v2, v0, Llive/hms/video/f/a$i;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/f/a;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object p1

    sget-object v2, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    if-eq p1, v2, :cond_6

    .line 5
    iget-object p1, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    iput-object p0, v0, Llive/hms/video/f/a$i;->a:Ljava/lang/Object;

    iput v4, v0, Llive/hms/video/f/a$i;->d:I

    invoke-interface {p1, v0}, Llive/hms/video/signal/a;->g(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v2, p0

    :goto_1
    const/4 p1, 0x0

    .line 6
    iput-object p1, v0, Llive/hms/video/f/a$i;->a:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/f/a$i;->d:I

    invoke-direct {v2, v0}, Llive/hms/video/f/a;->c0(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    .line 7
    :cond_5
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_6
    const-string p1, "HMSTransport"

    const-string v0, "Ignoring leave() call, transport is already in disconnected state"

    .line 8
    invoke-static {p1, v0}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public h(Llive/hms/video/sdk/models/m;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/m;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2}, Llive/hms/video/signal/a;->h(Llive/hms/video/sdk/models/m;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public i(Llive/hms/video/sdk/models/c;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/c;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2}, Llive/hms/video/signal/a;->i(Llive/hms/video/sdk/models/c;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public j(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2}, Llive/hms/video/signal/a;->j(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2, p3}, Llive/hms/video/signal/a;->k(Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public l(Llive/hms/video/signal/d/c/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/signal/d/c/a;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2}, Llive/hms/video/signal/a;->l(Llive/hms/video/signal/d/c/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public m(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Llive/hms/video/f/a$a0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/f/a$a0;

    iget v1, v0, Llive/hms/video/f/a$a0;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/f/a$a0;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/f/a$a0;

    invoke-direct {v0, p0, p1}, Llive/hms/video/f/a$a0;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Llive/hms/video/f/a$a0;->b:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/f/a$a0;->d:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v0, v0, Llive/hms/video/f/a$a0;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/f/a;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/f/a;->k:Llive/hms/video/media/tracks/i;

    if-nez p1, :cond_3

    goto :goto_2

    .line 5
    :cond_3
    iget-object v2, p0, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    iput-object p0, v0, Llive/hms/video/f/a$a0;->a:Ljava/lang/Object;

    iput v4, v0, Llive/hms/video/f/a$a0;->d:I

    invoke-direct {p0, p1, v0}, Llive/hms/video/f/a;->d0(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v0, p0

    .line 7
    :goto_1
    iput-object v3, v0, Llive/hms/video/f/a;->k:Llive/hms/video/media/tracks/i;

    .line 8
    sget-object v3, Lkotlin/q;->a:Lkotlin/q;

    :goto_2
    if-nez v3, :cond_5

    const-string p1, "HMSTransport"

    const-string v0, "No screenshare track present to unpublish"

    .line 9
    invoke-static {p1, v0}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    :cond_5
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public n(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lorg/webrtc/n1;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->g:Llive/hms/video/a/h/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Llive/hms/video/a/b;->n(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    const-string p1, "subscribeConnection"

    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0}, Llive/hms/video/signal/a;->isConnected()Z

    move-result v0

    return v0
.end method

.method public p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object v0

    invoke-virtual {v0, p1, p3, p2}, Llive/hms/video/b/c;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public q(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/media/tracks/HMSTrackType;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Llive/hms/video/media/settings/e;",
            "Llive/hms/video/media/tracks/HMSTrackType;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/media/tracks/i;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p4, Llive/hms/video/utils/k;

    invoke-direct {p4}, Llive/hms/video/utils/k;-><init>()V

    .line 2
    iget-object v0, p0, Llive/hms/video/f/a;->m:Lorg/webrtc/MediaStream;

    if-eqz v0, :cond_0

    iget-object v0, p0, Llive/hms/video/f/a;->n:Llive/hms/video/d/a/a;

    if-nez v0, :cond_1

    .line 3
    :cond_0
    sget-object v0, Llive/hms/video/utils/o;->a:Llive/hms/video/utils/o;

    invoke-virtual {v0}, Llive/hms/video/utils/o;->d()Ljava/lang/String;

    move-result-object v0

    .line 4
    sget-object v1, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v1}, Llive/hms/video/c/d;->b()Lorg/webrtc/PeerConnectionFactory;

    move-result-object v1

    invoke-virtual {v1, v0}, Lorg/webrtc/PeerConnectionFactory;->h(Ljava/lang/String;)Lorg/webrtc/MediaStream;

    move-result-object v0

    iput-object v0, p0, Llive/hms/video/f/a;->m:Lorg/webrtc/MediaStream;

    .line 5
    new-instance v0, Llive/hms/video/d/a/a;

    iget-object v1, p0, Llive/hms/video/f/a;->m:Lorg/webrtc/MediaStream;

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Llive/hms/video/d/a/a;-><init>(Lorg/webrtc/MediaStream;)V

    iput-object v0, p0, Llive/hms/video/f/a;->n:Llive/hms/video/d/a/a;

    .line 6
    :cond_1
    sget-object v0, Llive/hms/video/media/tracks/HMSTrackType;->AUDIO:Llive/hms/video/media/tracks/HMSTrackType;

    const/4 v1, 0x0

    if-ne p3, v0, :cond_3

    .line 7
    invoke-virtual {p2}, Llive/hms/video/media/settings/e;->a()Llive/hms/video/media/settings/b;

    move-result-object p3

    if-nez p3, :cond_2

    goto :goto_0

    :cond_2
    const-string v0, "android.permission.RECORD_AUDIO"

    .line 8
    invoke-virtual {p4, p1, v0}, Llive/hms/video/utils/k;->a(Landroid/content/Context;Ljava/lang/String;)V

    .line 9
    sget-object p1, Llive/hms/video/d/a/d;->a:Llive/hms/video/d/a/d;

    invoke-virtual {p2}, Llive/hms/video/media/settings/e;->a()Llive/hms/video/media/settings/b;

    move-result-object p2

    invoke-virtual {p1, p2}, Llive/hms/video/d/a/d;->b(Llive/hms/video/media/settings/b;)Lorg/webrtc/AudioTrack;

    move-result-object p1

    .line 10
    iget-object p2, p0, Llive/hms/video/f/a;->m:Lorg/webrtc/MediaStream;

    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p2, p1}, Lorg/webrtc/MediaStream;->a(Lorg/webrtc/AudioTrack;)Z

    .line 11
    new-instance p2, Llive/hms/video/media/tracks/c;

    .line 12
    iget-object p4, p0, Llive/hms/video/f/a;->n:Llive/hms/video/d/a/a;

    invoke-static {p4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const-string v0, "regular"

    .line 13
    invoke-direct {p2, p4, p1, p3, v0}, Llive/hms/video/media/tracks/c;-><init>(Llive/hms/video/d/a/a;Lorg/webrtc/AudioTrack;Llive/hms/video/media/settings/b;Ljava/lang/String;)V

    return-object p2

    .line 14
    :cond_3
    sget-object v0, Llive/hms/video/media/tracks/HMSTrackType;->VIDEO:Llive/hms/video/media/tracks/HMSTrackType;

    if-ne p3, v0, :cond_5

    .line 15
    invoke-virtual {p2}, Llive/hms/video/media/settings/e;->b()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v5

    if-nez v5, :cond_4

    const-string p1, "HMSTransport"

    const-string p2, "getLocalTrackByType :: Video Settings of HMSTrackSettings is null"

    .line 16
    invoke-static {p1, p2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_4
    const-string p2, "android.permission.CAMERA"

    .line 17
    invoke-virtual {p4, p1, p2}, Llive/hms/video/utils/k;->a(Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    sget-object p2, Llive/hms/video/d/a/d;->a:Llive/hms/video/d/a/d;

    const/4 p3, 0x0

    const/4 p4, 0x1

    invoke-static {p2, p3, p4, v1}, Llive/hms/video/d/a/d;->e(Llive/hms/video/d/a/d;ZILjava/lang/Object;)Lorg/webrtc/VideoTrack;

    move-result-object v4

    .line 19
    iget-object p2, p0, Llive/hms/video/f/a;->m:Lorg/webrtc/MediaStream;

    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p2, v4}, Lorg/webrtc/MediaStream;->b(Lorg/webrtc/VideoTrack;)Z

    .line 20
    sget-object p2, Llive/hms/video/d/a/d;->a:Llive/hms/video/d/a/d;

    .line 21
    invoke-virtual {p0}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object p3

    .line 22
    invoke-virtual {p2, p1, v5, p3}, Llive/hms/video/d/a/d;->c(Landroid/content/Context;Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/b/c;)Llive/hms/video/media/tracks/j;

    move-result-object v6

    .line 23
    new-instance p1, Llive/hms/video/media/tracks/e;

    .line 24
    iget-object v3, p0, Llive/hms/video/f/a;->n:Llive/hms/video/d/a/a;

    invoke-static {v3}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const-string v7, "regular"

    move-object v2, p1

    .line 25
    invoke-direct/range {v2 .. v7}, Llive/hms/video/media/tracks/e;-><init>(Llive/hms/video/d/a/a;Lorg/webrtc/VideoTrack;Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/media/tracks/b;Ljava/lang/String;)V

    return-object p1

    :cond_5
    :goto_0
    return-object v1
.end method

.method public r(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/i;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "publish: screenshare track="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " STARTING"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "HMSTransport"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 3
    iput-object p1, p0, Llive/hms/video/f/a;->k:Llive/hms/video/media/tracks/i;

    .line 4
    iget-object v0, p0, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-direct {p0, p1, p2}, Llive/hms/video/f/a;->Y(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 6
    :cond_1
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public s(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lorg/webrtc/n1;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->f:Llive/hms/video/a/f/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Llive/hms/video/a/b;->n(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    const-string p1, "publishConnection"

    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public t(Landroid/content/Context;Llive/hms/video/media/settings/e;Landroid/content/Intent;Landroid/app/Notification;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Llive/hms/video/media/settings/e;",
            "Landroid/content/Intent;",
            "Landroid/app/Notification;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/media/tracks/i;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Llive/hms/video/media/settings/e;->b()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object p2

    if-nez p2, :cond_0

    const-string p1, "HMSTransport"

    const-string p2, "getScreenShareTrack :: Video Settings of HMSTrackSettings is null"

    .line 2
    invoke-static {p1, p2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1

    .line 3
    :cond_0
    sget-object p5, Llive/hms/video/d/a/d;->a:Llive/hms/video/d/a/d;

    const/4 v0, 0x1

    invoke-virtual {p5, v0}, Llive/hms/video/d/a/d;->d(Z)Lorg/webrtc/VideoTrack;

    move-result-object p5

    .line 4
    sget-object v0, Llive/hms/video/utils/o;->a:Llive/hms/video/utils/o;

    invoke-virtual {v0}, Llive/hms/video/utils/o;->d()Ljava/lang/String;

    move-result-object v0

    .line 5
    sget-object v1, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v1}, Llive/hms/video/c/d;->b()Lorg/webrtc/PeerConnectionFactory;

    move-result-object v1

    invoke-virtual {v1, v0}, Lorg/webrtc/PeerConnectionFactory;->h(Ljava/lang/String;)Lorg/webrtc/MediaStream;

    move-result-object v0

    .line 6
    new-instance v6, Llive/hms/video/d/a/a;

    const-string v1, "nativeStream"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v6, v0}, Llive/hms/video/d/a/a;-><init>(Lorg/webrtc/MediaStream;)V

    .line 7
    new-instance v7, Llive/hms/video/media/tracks/e;

    .line 8
    sget-object v0, Llive/hms/video/d/a/d;->a:Llive/hms/video/d/a/d;

    .line 9
    new-instance v5, Llive/hms/video/f/a$d;

    iget-object v1, p0, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    invoke-direct {v5, v1}, Llive/hms/video/f/a$d;-><init>(Llive/hms/video/f/c;)V

    move-object v1, p1

    move-object v2, p3

    move-object v3, p2

    move-object v4, p4

    .line 10
    invoke-virtual/range {v0 .. v5}, Llive/hms/video/d/a/d;->f(Landroid/content/Context;Landroid/content/Intent;Llive/hms/video/media/settings/HMSVideoTrackSettings;Landroid/app/Notification;Lkotlin/u/c/a;)Llive/hms/video/media/tracks/b;

    move-result-object v4

    const-string v5, "screen"

    move-object v0, v7

    move-object v1, v6

    move-object v2, p5

    .line 11
    invoke-direct/range {v0 .. v5}, Llive/hms/video/media/tracks/e;-><init>(Llive/hms/video/d/a/a;Lorg/webrtc/VideoTrack;Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/media/tracks/b;Ljava/lang/String;)V

    return-object v7
.end method

.method public u(Ljava/lang/String;Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p3, p2, p4}, Llive/hms/video/signal/a;->o(Ljava/lang/String;ZLjava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public v()Llive/hms/video/b/c;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->i:Llive/hms/video/b/c;

    return-object v0
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v10, p0

    move-object/from16 v0, p7

    instance-of v1, v0, Llive/hms/video/f/a$g;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Llive/hms/video/f/a$g;

    iget v2, v1, Llive/hms/video/f/a$g;->j:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Llive/hms/video/f/a$g;->j:I

    goto :goto_0

    :cond_0
    new-instance v1, Llive/hms/video/f/a$g;

    invoke-direct {v1, v10, v0}, Llive/hms/video/f/a$g;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    move-object v11, v1

    iget-object v0, v11, Llive/hms/video/f/a$g;->h:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v12

    .line 1
    iget v1, v11, Llive/hms/video/f/a$g;->j:I

    const-string v14, "join: failed \u274c [token="

    const/4 v15, 0x0

    const/4 v9, 0x3

    const-string v8, "HMSTransport"

    const/4 v7, 0x1

    const/4 v6, 0x2

    if-eqz v1, :cond_4

    if-eq v1, v7, :cond_3

    if-eq v1, v6, :cond_2

    if-ne v1, v9, :cond_1

    iget-object v1, v11, Llive/hms/video/f/a$g;->b:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/error/HMSException;

    iget-object v2, v11, Llive/hms/video/f/a$g;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/f/a;

    :try_start_0
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_4

    move-object v13, v8

    const/4 v15, 0x2

    goto/16 :goto_7

    .line 2
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_2
    iget-boolean v1, v11, Llive/hms/video/f/a$g;->g:Z

    iget-object v2, v11, Llive/hms/video/f/a$g;->f:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/connection/models/a;

    iget-object v3, v11, Llive/hms/video/f/a$g;->e:Ljava/lang/Object;

    check-cast v3, Lorg/webrtc/MediaConstraints;

    iget-object v4, v11, Llive/hms/video/f/a$g;->d:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v7, v11, Llive/hms/video/f/a$g;->c:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object v15, v11, Llive/hms/video/f/a$g;->b:Ljava/lang/Object;

    check-cast v15, Ljava/lang/String;

    iget-object v13, v11, Llive/hms/video/f/a$g;->a:Ljava/lang/Object;

    check-cast v13, Llive/hms/video/f/a;

    :try_start_1
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    move-object v7, v13

    const/4 v15, 0x2

    move-object v13, v8

    goto/16 :goto_8

    :catch_0
    move-exception v0

    move-object v6, v2

    move-object v5, v4

    move-object v4, v7

    move-object v2, v15

    const/4 v15, 0x2

    move v7, v1

    move-object v1, v0

    move-object v0, v13

    move-object v13, v8

    move-object v8, v3

    goto/16 :goto_6

    :cond_3
    iget-boolean v1, v11, Llive/hms/video/f/a$g;->g:Z

    iget-object v2, v11, Llive/hms/video/f/a$g;->f:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/f/a;

    iget-object v3, v11, Llive/hms/video/f/a$g;->e:Ljava/lang/Object;

    check-cast v3, Llive/hms/video/f/a;

    iget-object v3, v11, Llive/hms/video/f/a$g;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v11, Llive/hms/video/f/a$g;->c:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v13, v11, Llive/hms/video/f/a$g;->b:Ljava/lang/Object;

    check-cast v13, Ljava/lang/String;

    iget-object v5, v11, Llive/hms/video/f/a$g;->a:Ljava/lang/Object;

    check-cast v5, Llive/hms/video/f/a;

    :try_start_2
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Llive/hms/video/error/HMSException; {:try_start_2 .. :try_end_2} :catch_1

    move-object v6, v2

    move-object v7, v5

    const/4 v15, 0x2

    move-object v5, v0

    move v2, v1

    move-object v1, v13

    const/4 v0, 0x1

    move-object v13, v8

    goto/16 :goto_3

    :catch_1
    move-exception v0

    move-object v1, v13

    move-object v13, v8

    goto/16 :goto_a

    :cond_4
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    invoke-virtual/range {p0 .. p0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v0

    sget-object v1, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    if-ne v0, v1, :cond_5

    .line 5
    sget-object v0, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    invoke-direct {v10, v0}, Llive/hms/video/f/a;->a0(Llive/hms/video/transport/models/TransportState;)V

    .line 6
    :cond_5
    iget-object v0, v10, Llive/hms/video/f/a;->p:Llive/hms/video/f/d;

    sget-object v1, Llive/hms/video/sdk/models/enums/RetrySchedulerState;->JOINED:Llive/hms/video/sdk/models/enums/RetrySchedulerState;

    invoke-virtual {v0, v1}, Llive/hms/video/f/d;->i(Llive/hms/video/sdk/models/enums/RetrySchedulerState;)V

    new-array v0, v9, [Llive/hms/video/transport/models/TransportState;

    .line 7
    sget-object v1, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    aput-object v1, v0, v15

    .line 8
    sget-object v1, Llive/hms/video/transport/models/TransportState;->Reconnecting:Llive/hms/video/transport/models/TransportState;

    aput-object v1, v0, v7

    .line 9
    sget-object v1, Llive/hms/video/transport/models/TransportState;->Connected:Llive/hms/video/transport/models/TransportState;

    aput-object v1, v0, v6

    .line 10
    invoke-virtual/range {p0 .. p0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/collections/f;->n([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    .line 11
    invoke-virtual/range {p0 .. p0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v0

    sget-object v1, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    if-ne v0, v1, :cond_6

    .line 12
    sget-object v0, Llive/hms/video/transport/models/TransportState;->Connecting:Llive/hms/video/transport/models/TransportState;

    invoke-direct {v10, v0}, Llive/hms/video/f/a;->a0(Llive/hms/video/transport/models/TransportState;)V

    .line 13
    iget-object v0, v10, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    invoke-virtual/range {p0 .. p0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v1

    const/4 v5, 0x0

    invoke-static {v0, v1, v5, v6, v5}, Llive/hms/video/f/c$a;->a(Llive/hms/video/f/c;Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;ILjava/lang/Object;)V

    goto :goto_1

    :cond_6
    const/4 v5, 0x0

    .line 14
    :goto_1
    new-instance v16, Llive/hms/video/transport/models/b;

    move-object/from16 v17, p1

    move-object/from16 v18, p2

    move-object/from16 v19, p3

    move-object/from16 v20, p4

    move-object/from16 v21, p6

    move/from16 v22, p5

    invoke-direct/range {v16 .. v22}, Llive/hms/video/transport/models/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    const-string v0, "join: started \u23f0"

    .line 15
    invoke-static {v8, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    iget-object v0, v10, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0}, Llive/hms/video/signal/a;->isConnected()Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object v0, v10, Llive/hms/video/f/a;->l:Llive/hms/video/signal/c/b;

    if-nez v0, :cond_7

    goto :goto_2

    :cond_7
    move-object/from16 v1, p1

    move-object/from16 v4, p3

    move-object/from16 v3, p4

    move/from16 v2, p5

    move-object v13, v8

    move-object v7, v10

    const/4 v0, 0x1

    const/4 v15, 0x2

    goto :goto_4

    :cond_8
    :goto_2
    const/4 v0, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x8

    const/16 v17, 0x0

    .line 17
    :try_start_3
    iput-object v10, v11, Llive/hms/video/f/a$g;->a:Ljava/lang/Object;

    move-object/from16 v4, p1

    iput-object v4, v11, Llive/hms/video/f/a$g;->b:Ljava/lang/Object;

    move-object/from16 v3, p3

    iput-object v3, v11, Llive/hms/video/f/a$g;->c:Ljava/lang/Object;

    move-object/from16 v2, p4

    iput-object v2, v11, Llive/hms/video/f/a$g;->d:Ljava/lang/Object;

    iput-object v10, v11, Llive/hms/video/f/a$g;->e:Ljava/lang/Object;

    iput-object v10, v11, Llive/hms/video/f/a$g;->f:Ljava/lang/Object;

    move/from16 v1, p5

    iput-boolean v1, v11, Llive/hms/video/f/a$g;->g:Z

    iput v7, v11, Llive/hms/video/f/a$g;->j:I
    :try_end_3
    .catch Llive/hms/video/error/HMSException; {:try_start_3 .. :try_end_3} :catch_7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p6

    move-object/from16 v4, p2

    move-object v15, v5

    move-object v5, v0

    const/4 v15, 0x2

    move-object v6, v13

    const/4 v0, 0x1

    move-object v7, v11

    move-object v13, v8

    move/from16 v8, v16

    move-object/from16 v9, v17

    :try_start_4
    invoke-static/range {v1 .. v9}, Llive/hms/video/f/b$a;->a(Llive/hms/video/f/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/enums/RetrySchedulerState;Llive/hms/video/sdk/models/w;Lkotlin/t/d;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_4
    .catch Llive/hms/video/error/HMSException; {:try_start_4 .. :try_end_4} :catch_6

    if-ne v1, v12, :cond_9

    return-object v12

    :cond_9
    move-object/from16 v4, p3

    move-object/from16 v3, p4

    move/from16 v2, p5

    move-object v5, v1

    move-object v6, v10

    move-object v7, v6

    move-object/from16 v1, p1

    :goto_3
    :try_start_5
    check-cast v5, Llive/hms/video/signal/c/b;
    :try_end_5
    .catch Llive/hms/video/error/HMSException; {:try_start_5 .. :try_end_5} :catch_5

    .line 18
    iput-object v5, v6, Llive/hms/video/f/a;->l:Llive/hms/video/signal/c/b;

    .line 19
    :goto_4
    sget-object v5, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    invoke-virtual {v5}, Llive/hms/video/c/g;->d()Lorg/webrtc/MediaConstraints;

    move-result-object v5

    .line 20
    sget-object v6, Llive/hms/video/connection/models/a;->a:Llive/hms/video/connection/models/a$a;

    iget-object v8, v7, Llive/hms/video/f/a;->l:Llive/hms/video/signal/c/b;

    if-eqz v8, :cond_e

    invoke-virtual {v6, v8}, Llive/hms/video/connection/models/a$a;->a(Llive/hms/video/signal/c/b;)Llive/hms/video/connection/models/a;

    move-result-object v6

    if-eqz v2, :cond_a

    goto :goto_5

    :cond_a
    const/4 v0, 0x0

    .line 21
    :goto_5
    :try_start_6
    iput-object v7, v11, Llive/hms/video/f/a$g;->a:Ljava/lang/Object;

    iput-object v1, v11, Llive/hms/video/f/a$g;->b:Ljava/lang/Object;

    iput-object v4, v11, Llive/hms/video/f/a$g;->c:Ljava/lang/Object;

    iput-object v3, v11, Llive/hms/video/f/a$g;->d:Ljava/lang/Object;

    iput-object v5, v11, Llive/hms/video/f/a$g;->e:Ljava/lang/Object;

    iput-object v6, v11, Llive/hms/video/f/a$g;->f:Ljava/lang/Object;

    iput-boolean v2, v11, Llive/hms/video/f/a$g;->g:Z

    iput v15, v11, Llive/hms/video/f/a$g;->j:I

    move-object/from16 p1, v7

    move-object/from16 p2, v4

    move-object/from16 p3, v3

    move-object/from16 p4, v6

    move/from16 p5, v0

    move-object/from16 p6, v5

    move-object/from16 p7, v11

    invoke-direct/range {p1 .. p7}, Llive/hms/video/f/a;->W(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_6
    .catch Llive/hms/video/error/HMSException; {:try_start_6 .. :try_end_6} :catch_2

    if-ne v0, v12, :cond_c

    return-object v12

    :catch_2
    move-exception v0

    move-object v8, v5

    move-object v5, v3

    move-object/from16 v23, v1

    move-object v1, v0

    move-object v0, v7

    move v7, v2

    move-object/from16 v2, v23

    .line 22
    :goto_6
    sget-object v3, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x5d

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v13, v2, v1}, Llive/hms/video/utils/HMSLogger;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    invoke-direct {v0, v1}, Llive/hms/video/f/a;->b0(Llive/hms/video/error/HMSException;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 24
    new-instance v14, Llive/hms/video/f/a$h;

    const/4 v9, 0x0

    move-object v2, v14

    move-object v3, v0

    invoke-direct/range {v2 .. v9}, Llive/hms/video/f/a$h;-><init>(Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)V

    .line 25
    :try_start_7
    sget-object v2, Llive/hms/video/transport/models/TransportFailureCategory;->JoinAPIFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    iput-object v0, v11, Llive/hms/video/f/a$g;->a:Ljava/lang/Object;

    iput-object v1, v11, Llive/hms/video/f/a$g;->b:Ljava/lang/Object;

    const/4 v3, 0x0

    iput-object v3, v11, Llive/hms/video/f/a$g;->c:Ljava/lang/Object;

    iput-object v3, v11, Llive/hms/video/f/a$g;->d:Ljava/lang/Object;

    iput-object v3, v11, Llive/hms/video/f/a$g;->e:Ljava/lang/Object;

    iput-object v3, v11, Llive/hms/video/f/a$g;->f:Ljava/lang/Object;

    const/4 v3, 0x3

    iput v3, v11, Llive/hms/video/f/a$g;->j:I

    invoke-direct {v0, v1, v2, v14, v11}, Llive/hms/video/f/a;->Z(Llive/hms/video/error/HMSException;Llive/hms/video/transport/models/TransportFailureCategory;Lkotlin/u/c/l;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1
    :try_end_7
    .catch Llive/hms/video/error/HMSException; {:try_start_7 .. :try_end_7} :catch_3

    if-ne v1, v12, :cond_b

    return-object v12

    :cond_b
    move-object v2, v0

    :goto_7
    move-object v7, v2

    :cond_c
    :goto_8
    const-string v0, "join: successful \u2705"

    .line 26
    invoke-static {v13, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    sget-object v0, Llive/hms/video/transport/models/TransportState;->Joined:Llive/hms/video/transport/models/TransportState;

    invoke-direct {v7, v0}, Llive/hms/video/f/a;->a0(Llive/hms/video/transport/models/TransportState;)V

    .line 28
    iget-object v0, v7, Llive/hms/video/f/a;->a:Llive/hms/video/f/c;

    invoke-virtual {v7}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2, v15, v2}, Llive/hms/video/f/c$a;->a(Llive/hms/video/f/c;Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;ILjava/lang/Object;)V

    .line 29
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0

    :catch_3
    move-object v2, v0

    .line 30
    :catch_4
    invoke-direct {v2, v1}, Llive/hms/video/f/a;->T(Llive/hms/video/error/HMSException;)V

    const/4 v2, 0x0

    throw v2

    :cond_d
    const/4 v2, 0x0

    .line 31
    invoke-direct {v0, v1}, Llive/hms/video/f/a;->T(Llive/hms/video/error/HMSException;)V

    throw v2

    :cond_e
    const/4 v2, 0x0

    const-string v0, "initConfig"

    .line 32
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v2

    :catch_5
    move-exception v0

    move-object v5, v7

    goto :goto_a

    :catch_6
    move-exception v0

    goto :goto_9

    :catch_7
    move-exception v0

    move-object v13, v8

    :goto_9
    move-object/from16 v1, p1

    move-object v5, v10

    .line 33
    :goto_a
    sget-object v2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x5d

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v13, v1, v0}, Llive/hms/video/utils/HMSLogger;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    invoke-virtual {v5}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object v1

    sget-object v2, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    sget-object v3, Llive/hms/video/sdk/models/enums/RetrySchedulerState;->JOINED:Llive/hms/video/sdk/models/enums/RetrySchedulerState;

    invoke-virtual {v2, v0, v3}, Llive/hms/video/b/b;->c(Llive/hms/video/error/HMSException;Llive/hms/video/sdk/models/enums/RetrySchedulerState;)Llive/hms/video/b/a;

    move-result-object v2

    invoke-virtual {v1, v2}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    invoke-virtual {v1}, Llive/hms/video/b/c;->d()V

    .line 35
    sget-object v1, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    invoke-direct {v5, v1}, Llive/hms/video/f/a;->a0(Llive/hms/video/transport/models/TransportState;)V

    .line 36
    throw v0

    .line 37
    :cond_f
    sget-object v0, Llive/hms/video/error/ErrorFactory$e;->a:Llive/hms/video/error/ErrorFactory$e;

    .line 38
    sget-object v1, Llive/hms/video/error/ErrorFactory$Action;->JOIN:Llive/hms/video/error/ErrorFactory$Action;

    invoke-virtual/range {p0 .. p0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v2

    const-string v3, "Cannot join a meeting in "

    invoke-static {v3, v2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    move-object/from16 p1, v0

    move-object/from16 p2, v1

    move-object/from16 p3, v2

    move-object/from16 p4, v3

    move-object/from16 p5, v4

    move/from16 p6, v5

    move-object/from16 p7, v6

    invoke-static/range {p1 .. p7}, Llive/hms/video/error/ErrorFactory$e;->b(Llive/hms/video/error/ErrorFactory$e;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v0

    throw v0
.end method

.method public x(Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a;->t:Llive/hms/video/signal/a;

    invoke-interface {v0, p1, p2, p3}, Llive/hms/video/signal/a;->s(Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public y([Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Llive/hms/video/media/tracks/i;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/f/a$z;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/f/a$z;

    iget v1, v0, Llive/hms/video/f/a$z;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/f/a$z;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/f/a$z;

    invoke-direct {v0, p0, p2}, Llive/hms/video/f/a$z;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/f/a$z;->e:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/f/a$z;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget p1, v0, Llive/hms/video/f/a$z;->d:I

    iget v2, v0, Llive/hms/video/f/a$z;->c:I

    iget-object v4, v0, Llive/hms/video/f/a$z;->b:Ljava/lang/Object;

    check-cast v4, [Llive/hms/video/media/tracks/i;

    iget-object v5, v0, Llive/hms/video/f/a$z;->a:Ljava/lang/Object;

    check-cast v5, Llive/hms/video/f/a;

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object p2, v4

    move-object v7, v1

    move-object v1, v0

    move v0, v2

    move-object v2, v7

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

    const/4 p2, 0x0

    .line 4
    array-length v2, p1

    move-object v5, p0

    move-object p2, p1

    move p1, v2

    move-object v2, v1

    move-object v1, v0

    const/4 v0, 0x0

    :cond_3
    :goto_1
    if-ge v0, p1, :cond_4

    aget-object v4, p2, v0

    add-int/lit8 v0, v0, 0x1

    .line 5
    iget-object v6, v5, Llive/hms/video/f/a;->j:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    iput-object v5, v1, Llive/hms/video/f/a$z;->a:Ljava/lang/Object;

    iput-object p2, v1, Llive/hms/video/f/a$z;->b:Ljava/lang/Object;

    iput v0, v1, Llive/hms/video/f/a$z;->c:I

    iput p1, v1, Llive/hms/video/f/a$z;->d:I

    iput v3, v1, Llive/hms/video/f/a$z;->g:I

    invoke-direct {v5, v4, v1}, Llive/hms/video/f/a;->d0(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v2, :cond_3

    return-object v2

    .line 7
    :cond_4
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/enums/RetrySchedulerState;Llive/hms/video/sdk/models/w;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Llive/hms/video/sdk/models/enums/RetrySchedulerState;",
            "Llive/hms/video/sdk/models/w;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/signal/c/b;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v0, p6

    instance-of v5, v0, Llive/hms/video/f/a$b;

    if-eqz v5, :cond_0

    move-object v5, v0

    check-cast v5, Llive/hms/video/f/a$b;

    iget v6, v5, Llive/hms/video/f/a$b;->g:I

    const/high16 v7, -0x80000000

    and-int v8, v6, v7

    if-eqz v8, :cond_0

    sub-int/2addr v6, v7

    iput v6, v5, Llive/hms/video/f/a$b;->g:I

    goto :goto_0

    :cond_0
    new-instance v5, Llive/hms/video/f/a$b;

    invoke-direct {v5, v1, v0}, Llive/hms/video/f/a$b;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object v0, v5, Llive/hms/video/f/a$b;->e:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v6

    .line 1
    iget v7, v5, Llive/hms/video/f/a$b;->g:I

    const/4 v8, 0x2

    const/4 v9, 0x1

    if-eqz v7, :cond_3

    if-eq v7, v9, :cond_2

    if-ne v7, v8, :cond_1

    iget-object v2, v5, Llive/hms/video/f/a$b;->b:Ljava/lang/Object;

    check-cast v2, Lkotlin/u/d/x;

    iget-object v3, v5, Llive/hms/video/f/a$b;->a:Ljava/lang/Object;

    check-cast v3, Llive/hms/video/f/a;

    :try_start_0
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception v0

    goto/16 :goto_6

    .line 2
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_2
    iget-object v2, v5, Llive/hms/video/f/a$b;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v5, Llive/hms/video/f/a$b;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v4, v5, Llive/hms/video/f/a$b;->b:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v7, v5, Llive/hms/video/f/a$b;->a:Ljava/lang/Object;

    check-cast v7, Llive/hms/video/f/a;

    :try_start_1
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_1

    move-object/from16 v16, v4

    move-object v4, v2

    move-object/from16 v2, v16

    goto :goto_2

    :catch_1
    move-exception v0

    move-object v14, v2

    move-object v13, v3

    move-object v12, v4

    :goto_1
    move-object v3, v7

    goto :goto_3

    :cond_3
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object/from16 v0, p5

    .line 4
    iput-object v0, v1, Llive/hms/video/f/a;->d:Llive/hms/video/sdk/models/w;

    .line 5
    :try_start_2
    new-instance v0, Llive/hms/video/transport/models/a;

    invoke-direct {v0, v2, v4, v3}, Llive/hms/video/transport/models/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v0, v1, Llive/hms/video/f/a;->c:Llive/hms/video/transport/models/a;

    .line 6
    iget-object v0, v1, Llive/hms/video/f/a;->p:Llive/hms/video/f/d;

    move-object/from16 v7, p4

    invoke-virtual {v0, v7}, Llive/hms/video/f/d;->i(Llive/hms/video/sdk/models/enums/RetrySchedulerState;)V

    .line 7
    iput-object v1, v5, Llive/hms/video/f/a$b;->a:Ljava/lang/Object;

    iput-object v2, v5, Llive/hms/video/f/a$b;->b:Ljava/lang/Object;

    iput-object v3, v5, Llive/hms/video/f/a$b;->c:Ljava/lang/Object;

    iput-object v4, v5, Llive/hms/video/f/a$b;->d:Ljava/lang/Object;

    iput v9, v5, Llive/hms/video/f/a$b;->g:I

    invoke-direct {v1, v2, v3, v4, v5}, Llive/hms/video/f/a;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Llive/hms/video/error/HMSException; {:try_start_2 .. :try_end_2} :catch_3

    if-ne v0, v6, :cond_4

    return-object v6

    :cond_4
    move-object v7, v1

    :goto_2
    :try_start_3
    check-cast v0, Llive/hms/video/signal/c/b;
    :try_end_3
    .catch Llive/hms/video/error/HMSException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_5

    :catch_2
    move-exception v0

    move-object v12, v2

    move-object v13, v3

    move-object v14, v4

    goto :goto_1

    :catch_3
    move-exception v0

    move-object v12, v2

    move-object v13, v3

    move-object v14, v4

    move-object v3, v1

    .line 8
    :goto_3
    new-instance v2, Lkotlin/u/d/x;

    invoke-direct {v2}, Lkotlin/u/d/x;-><init>()V

    .line 9
    sget-object v4, Llive/hms/video/transport/models/TransportFailureCategory;->ConnectFailed:Llive/hms/video/transport/models/TransportFailureCategory;

    .line 10
    new-instance v7, Llive/hms/video/f/a$c;

    const/4 v15, 0x0

    move-object v9, v7

    move-object v10, v2

    move-object v11, v3

    invoke-direct/range {v9 .. v15}, Llive/hms/video/f/a$c;-><init>(Lkotlin/u/d/x;Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)V

    .line 11
    invoke-direct {v3, v0}, Llive/hms/video/f/a;->b0(Llive/hms/video/error/HMSException;)Z

    move-result v9

    if-eqz v9, :cond_6

    .line 12
    :try_start_4
    iput-object v3, v5, Llive/hms/video/f/a$b;->a:Ljava/lang/Object;

    iput-object v2, v5, Llive/hms/video/f/a$b;->b:Ljava/lang/Object;

    const/4 v9, 0x0

    iput-object v9, v5, Llive/hms/video/f/a$b;->c:Ljava/lang/Object;

    iput-object v9, v5, Llive/hms/video/f/a$b;->d:Ljava/lang/Object;

    iput v8, v5, Llive/hms/video/f/a$b;->g:I

    invoke-direct {v3, v0, v4, v7, v5}, Llive/hms/video/f/a;->Z(Llive/hms/video/error/HMSException;Llive/hms/video/transport/models/TransportFailureCategory;Lkotlin/u/c/l;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catch Llive/hms/video/error/HMSException; {:try_start_4 .. :try_end_4} :catch_0

    if-ne v0, v6, :cond_5

    return-object v6

    .line 13
    :cond_5
    :goto_4
    iget-object v0, v2, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    check-cast v0, Llive/hms/video/signal/c/b;

    move-object v7, v3

    .line 14
    :goto_5
    iput-object v0, v7, Llive/hms/video/f/a;->l:Llive/hms/video/signal/c/b;

    return-object v0

    .line 15
    :goto_6
    throw v0

    .line 16
    :cond_6
    throw v0
.end method
