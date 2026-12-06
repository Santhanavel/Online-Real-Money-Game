.class final Llive/hms/video/e/o$m$a;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o$m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.SDKDelegate$join$2$1$1"
    f = "SDKDelegate.kt"
    l = {
        0x305,
        0x309,
        0x318,
        0x32c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Llive/hms/video/e/o;

.field final synthetic e:Llive/hms/video/sdk/models/b;

.field final synthetic f:Llive/hms/video/sdk/models/h;

.field final synthetic g:Llive/hms/video/e/i;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/b;Llive/hms/video/sdk/models/h;Llive/hms/video/e/i;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Llive/hms/video/sdk/models/b;",
            "Llive/hms/video/sdk/models/h;",
            "Llive/hms/video/e/i;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$m$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    iput-object p2, p0, Llive/hms/video/e/o$m$a;->e:Llive/hms/video/sdk/models/b;

    iput-object p3, p0, Llive/hms/video/e/o$m$a;->f:Llive/hms/video/sdk/models/h;

    iput-object p4, p0, Llive/hms/video/e/o$m$a;->g:Llive/hms/video/e/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method

.method private static final m(Llive/hms/video/e/i;Llive/hms/video/audio/BluetoothErrorType;)V
    .locals 8

    .line 1
    sget-object v0, Llive/hms/video/error/ErrorFactory;->a:Llive/hms/video/error/ErrorFactory;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x1e

    const/4 v7, 0x0

    move-object v1, p1

    invoke-static/range {v0 .. v7}, Llive/hms/video/error/ErrorFactory;->b(Llive/hms/video/error/ErrorFactory;Llive/hms/video/audio/BluetoothErrorType;Llive/hms/video/error/ErrorFactory$Action;ZLjava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    invoke-interface {p0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    return-void
.end method

.method private static final p(Llive/hms/video/audio/HMSAudioManager$AudioDevice;Ljava/util/Set;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "onAudioManagerDevicesChanged: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", selected: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "SDKDelegate"

    .line 2
    invoke-static {p1, p0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic r(Llive/hms/video/e/i;Llive/hms/video/audio/BluetoothErrorType;)V
    .locals 0

    invoke-static {p0, p1}, Llive/hms/video/e/o$m$a;->m(Llive/hms/video/e/i;Llive/hms/video/audio/BluetoothErrorType;)V

    return-void
.end method

.method public static synthetic s(Llive/hms/video/audio/HMSAudioManager$AudioDevice;Ljava/util/Set;)V
    .locals 0

    invoke-static {p0, p1}, Llive/hms/video/e/o$m$a;->p(Llive/hms/video/audio/HMSAudioManager$AudioDevice;Ljava/util/Set;)V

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
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$m$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$m$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$m$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 6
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

    new-instance p1, Llive/hms/video/e/o$m$a;

    iget-object v1, p0, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    iget-object v2, p0, Llive/hms/video/e/o$m$a;->e:Llive/hms/video/sdk/models/b;

    iget-object v3, p0, Llive/hms/video/e/o$m$a;->f:Llive/hms/video/sdk/models/h;

    iget-object v4, p0, Llive/hms/video/e/o$m$a;->g:Llive/hms/video/e/i;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Llive/hms/video/e/o$m$a;-><init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/b;Llive/hms/video/sdk/models/h;Llive/hms/video/e/i;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v9, p0

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v10

    .line 1
    iget v0, v9, Llive/hms/video/e/o$m$a;->c:I

    const/4 v11, 0x4

    const/4 v12, 0x3

    const/4 v8, 0x2

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x1

    if-eqz v0, :cond_4

    if-eq v0, v15, :cond_3

    if-eq v0, v8, :cond_2

    if-eq v0, v12, :cond_1

    if-ne v0, v11, :cond_0

    iget-object v0, v9, Llive/hms/video/e/o$m$a;->b:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/error/HMSException;

    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_7

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_1
    :try_start_0
    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_2
    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception v0

    goto/16 :goto_6

    :cond_3
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->b:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/e/o;

    :try_start_1
    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    move-object/from16 v1, p1

    goto :goto_0

    :cond_4
    invoke-static/range {p1 .. p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    :try_start_2
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->R(Llive/hms/video/e/o;)Llive/hms/video/transport/models/TransportState;

    move-result-object v0

    sget-object v1, Llive/hms/video/transport/models/TransportState;->Connected:Llive/hms/video/transport/models/TransportState;

    if-eq v0, v1, :cond_6

    .line 5
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    iget-object v1, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v1

    iget-object v2, v9, Llive/hms/video/e/o$m$a;->e:Llive/hms/video/sdk/models/b;

    invoke-virtual {v2}, Llive/hms/video/sdk/models/b;->a()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v9, Llive/hms/video/e/o$m$a;->e:Llive/hms/video/sdk/models/b;

    invoke-virtual {v3}, Llive/hms/video/sdk/models/b;->c()Ljava/lang/String;

    move-result-object v3

    iget-object v4, v9, Llive/hms/video/e/o$m$a;->f:Llive/hms/video/sdk/models/h;

    invoke-virtual {v4}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v4

    sget-object v5, Llive/hms/video/sdk/models/enums/RetrySchedulerState;->JOINED:Llive/hms/video/sdk/models/enums/RetrySchedulerState;

    iget-object v6, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v6}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object v6

    iput-object v0, v9, Llive/hms/video/e/o$m$a;->b:Ljava/lang/Object;

    iput v15, v9, Llive/hms/video/e/o$m$a;->c:I

    move-object/from16 v7, p0

    invoke-interface/range {v1 .. v7}, Llive/hms/video/f/b;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/enums/RetrySchedulerState;Llive/hms/video/sdk/models/w;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v10, :cond_5

    return-object v10

    :cond_5
    :goto_0
    check-cast v1, Llive/hms/video/signal/c/b;

    invoke-static {v0, v1}, Llive/hms/video/e/o;->e0(Llive/hms/video/e/o;Llive/hms/video/signal/c/b;)V

    .line 6
    :cond_6
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v0

    iget-object v1, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v1}, Llive/hms/video/e/o;->n(Llive/hms/video/e/o;)Llive/hms/video/signal/c/b;

    move-result-object v1

    if-nez v1, :cond_7

    :goto_1
    move-object v1, v14

    goto :goto_2

    :cond_7
    invoke-virtual {v1}, Llive/hms/video/signal/c/b;->c()Llive/hms/video/signal/c/g;

    move-result-object v1

    if-nez v1, :cond_8

    goto :goto_1

    :cond_8
    invoke-virtual {v1}, Llive/hms/video/signal/c/g;->a()Ljava/util/List;

    move-result-object v1

    :goto_2
    invoke-virtual {v0, v1}, Llive/hms/video/e/p;->G(Ljava/util/List;)V

    .line 7
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v1

    .line 8
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->e:Llive/hms/video/sdk/models/b;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/b;->a()Ljava/lang/String;

    move-result-object v2

    .line 9
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->f:Llive/hms/video/sdk/models/h;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v3

    .line 10
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->e:Llive/hms/video/sdk/models/b;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/b;->e()Ljava/lang/String;

    move-result-object v4

    .line 11
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->e:Llive/hms/video/sdk/models/b;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/b;->d()Ljava/lang/String;

    move-result-object v5

    .line 12
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->l()Llive/hms/video/e/u/a;

    move-result-object v0

    if-nez v0, :cond_a

    :cond_9
    const/4 v6, 0x0

    goto :goto_3

    :cond_a
    sget-object v6, Llive/hms/video/e/u/b$a;->b:Llive/hms/video/e/u/b$a;

    invoke-virtual {v0, v6}, Llive/hms/video/e/u/a;->a(Llive/hms/video/e/u/b;)Z

    move-result v0

    if-ne v0, v15, :cond_9

    const/4 v6, 0x1

    .line 13
    :goto_3
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->e:Llive/hms/video/sdk/models/b;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/b;->c()Ljava/lang/String;

    move-result-object v7

    .line 14
    iput-object v14, v9, Llive/hms/video/e/o$m$a;->b:Ljava/lang/Object;

    iput v8, v9, Llive/hms/video/e/o$m$a;->c:I

    move-object/from16 v8, p0

    invoke-interface/range {v1 .. v8}, Llive/hms/video/f/b;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_b

    return-object v10

    .line 15
    :cond_b
    :goto_4
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0, v15}, Llive/hms/video/e/o;->b0(Llive/hms/video/e/o;Z)V

    .line 16
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->s(Llive/hms/video/e/o;)Llive/hms/video/e/l;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/l;->f()V

    .line 17
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->K(Llive/hms/video/e/o;)Llive/hms/video/e/n;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/n;->c()V

    .line 18
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0, v14}, Llive/hms/video/e/o;->c0(Llive/hms/video/e/o;Llive/hms/video/e/g;)V

    .line 19
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    iget-object v1, v9, Llive/hms/video/e/o$m$a;->f:Llive/hms/video/sdk/models/h;

    iput v12, v9, Llive/hms/video/e/o$m$a;->c:I

    invoke-static {v0, v1, v9}, Llive/hms/video/e/o;->X(Llive/hms/video/e/o;Llive/hms/video/sdk/models/h;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_c

    return-object v10

    .line 20
    :cond_c
    :goto_5
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->i(Llive/hms/video/e/o;)Llive/hms/video/audio/HMSAudioManager;

    move-result-object v0

    .line 21
    iget-object v1, v9, Llive/hms/video/e/o$m$a;->g:Llive/hms/video/e/i;

    new-instance v2, Llive/hms/video/e/a;

    invoke-direct {v2, v1}, Llive/hms/video/e/a;-><init>(Llive/hms/video/e/i;)V

    sget-object v1, Llive/hms/video/e/b;->a:Llive/hms/video/e/b;

    .line 22
    invoke-virtual {v0, v2, v1}, Llive/hms/video/audio/HMSAudioManager;->n(Llive/hms/video/audio/b;Llive/hms/video/audio/HMSAudioManager$c;)V

    .line 23
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->m(Llive/hms/video/e/o;)Llive/hms/video/e/k;

    move-result-object v0

    invoke-virtual {v0, v15}, Llive/hms/video/e/k;->h(Z)V

    .line 24
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->r(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    move-result-object v0

    new-instance v1, Llive/hms/video/e/o$m$a$a;

    iget-object v2, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-direct {v1, v2}, Llive/hms/video/e/o$m$a$a;-><init>(Llive/hms/video/e/o;)V

    invoke-virtual {v0, v1}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->d(Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;

    move-result-object v0

    .line 25
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object v1

    invoke-static {v1}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlinx/coroutines/flow/g;->p(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/o0;)Lkotlinx/coroutines/z1;

    move-result-object v0
    :try_end_2
    .catch Llive/hms/video/error/HMSException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_8

    .line 26
    :goto_6
    iget-object v1, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v1, v13}, Llive/hms/video/e/o;->b0(Llive/hms/video/e/o;Z)V

    .line 27
    iget-object v1, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v1}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object v1

    sget-object v2, Llive/hms/video/sdk/models/EVENT_TYPE;->JOIN_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v1, v2}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    iput-object v0, v9, Llive/hms/video/e/o$m$a;->b:Ljava/lang/Object;

    iput v11, v9, Llive/hms/video/e/o$m$a;->c:I

    invoke-virtual {v1, v13, v9}, Llive/hms/video/sdk/models/w;->l(ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v10, :cond_d

    return-object v10

    .line 28
    :cond_d
    :goto_7
    iget-object v1, v9, Llive/hms/video/e/o$m$a;->g:Llive/hms/video/e/i;

    invoke-interface {v1, v0}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 29
    iget-object v0, v9, Llive/hms/video/e/o$m$a;->d:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0, v14}, Llive/hms/video/e/p;->L(Llive/hms/video/sdk/models/q;)V

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    :goto_8
    return-object v0
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$m$a;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
