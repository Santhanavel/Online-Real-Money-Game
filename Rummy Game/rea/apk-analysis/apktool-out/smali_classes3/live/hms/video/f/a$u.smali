.class public final Llive/hms/video/f/a$u;
.super Ljava/lang/Object;
.source "HMSTransport.kt"

# interfaces
.implements Llive/hms/video/signal/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a;-><init>(Landroid/content/Context;Llive/hms/video/f/c;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;Llive/hms/video/media/settings/e;Llive/hms/video/a/h/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/f/a$u$a;
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/f/a;


# direct methods
.method constructor <init>(Llive/hms/video/f/a;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/google/gson/JsonObject;)V
    .locals 3

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-static {v0}, Llive/hms/video/f/a;->M(Llive/hms/video/f/a;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-virtual {v0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v0

    sget-object v1, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    if-eq v0, v1, :cond_1

    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-virtual {v0}, Llive/hms/video/f/a;->U()Llive/hms/video/transport/models/TransportState;

    move-result-object v0

    sget-object v1, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    if-ne v0, v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-static {v0}, Llive/hms/video/f/a;->D(Llive/hms/video/f/a;)Llive/hms/video/f/c;

    move-result-object v0

    invoke-interface {v0, p1}, Llive/hms/video/f/c;->a(Lcom/google/gson/JsonObject;)V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Ignoring "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " as leave in progress"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "HMSTransport"

    invoke-virtual {v0, v1, p1}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public b(Llive/hms/video/error/HMSException;)V
    .locals 8

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->b()I

    move-result v0

    const v1, 0xa029

    if-ne v0, v1, :cond_0

    .line 2
    sget-object v2, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v3, 0x0

    const/4 v4, 0x0

    new-instance v5, Llive/hms/video/f/a$u$d;

    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    const/4 v1, 0x0

    invoke-direct {v5, v0, v1}, Llive/hms/video/f/a$u$d;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    const/4 v6, 0x3

    const/4 v7, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    .line 3
    :cond_0
    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-static {v0}, Llive/hms/video/f/a;->D(Llive/hms/video/f/a;)Llive/hms/video/f/c;

    move-result-object v0

    sget-object v1, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    invoke-interface {v0, v1, p1}, Llive/hms/video/f/c;->e(Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;)V

    return-void
.end method

.method public c(Llive/hms/video/connection/models/c;)V
    .locals 4

    const-string v0, "trickle"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/connection/models/c;->b()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v0

    sget-object v1, Llive/hms/video/f/a$u$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    .line 2
    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-static {v0}, Llive/hms/video/f/a;->J(Llive/hms/video/f/a;)Llive/hms/video/a/h/a;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string p1, "subscribeConnection"

    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v2

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 3
    :cond_2
    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-static {v0}, Llive/hms/video/f/a;->E(Llive/hms/video/f/a;)Llive/hms/video/a/f/a;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 4
    :goto_0
    invoke-virtual {v0}, Llive/hms/video/a/b;->j()Lorg/webrtc/SessionDescription;

    move-result-object v1

    const-string v2, "[role="

    const-string v3, "HMSTransport"

    if-eqz v1, :cond_3

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "] Adding ice-candidate="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Llive/hms/video/connection/models/c;->a()Llive/hms/video/connection/models/b;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 6
    invoke-static {v3, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/connection/models/c;->a()Llive/hms/video/connection/models/b;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/connection/models/b;->a()Lorg/webrtc/IceCandidate;

    move-result-object p1

    invoke-virtual {v0, p1}, Llive/hms/video/a/b;->a(Lorg/webrtc/IceCandidate;)Z

    goto :goto_1

    .line 8
    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "] Queuing ice-candidate="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Llive/hms/video/connection/models/c;->a()Llive/hms/video/connection/models/b;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 9
    invoke-static {v3, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    invoke-virtual {v0}, Llive/hms/video/a/b;->g()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {p1}, Llive/hms/video/connection/models/c;->a()Llive/hms/video/connection/models/b;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/connection/models/b;->a()Lorg/webrtc/IceCandidate;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1
    return-void

    :cond_4
    const-string p1, "publishConnection"

    .line 11
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v2
.end method

.method public d(Llive/hms/video/error/HMSException;)V
    .locals 8

    const-string v0, "exception"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-virtual {v0}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object v0

    iget-object v1, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-static {v1}, Llive/hms/video/f/a;->I(Llive/hms/video/f/a;)Llive/hms/video/signal/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Llive/hms/video/b/c;->g(Llive/hms/video/b/e;)Z

    .line 2
    sget-object v2, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v5, Llive/hms/video/f/a$u$b;

    iget-object v0, p0, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    const/4 v1, 0x0

    invoke-direct {v5, v0, p1, v1}, Llive/hms/video/f/a$u$b;-><init>(Llive/hms/video/f/a;Llive/hms/video/error/HMSException;Lkotlin/t/d;)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x3

    const/4 v7, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public e(Llive/hms/video/connection/models/HMSSessionDescription;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/connection/models/HMSSessionDescription;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    instance-of v2, v0, Llive/hms/video/f/a$u$c;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Llive/hms/video/f/a$u$c;

    iget v3, v2, Llive/hms/video/f/a$u$c;->g:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Llive/hms/video/f/a$u$c;->g:I

    goto :goto_0

    :cond_0
    new-instance v2, Llive/hms/video/f/a$u$c;

    invoke-direct {v2, v1, v0}, Llive/hms/video/f/a$u$c;-><init>(Llive/hms/video/f/a$u;Lkotlin/t/d;)V

    :goto_0
    iget-object v0, v2, Llive/hms/video/f/a$u$c;->e:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v3

    .line 1
    iget v4, v2, Llive/hms/video/f/a$u$c;->g:I

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    const-string v8, "HMSTransport"

    if-eqz v4, :cond_4

    if-eq v4, v7, :cond_3

    if-eq v4, v6, :cond_2

    if-ne v4, v5, :cond_1

    iget-object v3, v2, Llive/hms/video/f/a$u$c;->d:Ljava/lang/Object;

    check-cast v3, Lorg/webrtc/SessionDescription;

    iget-object v4, v2, Llive/hms/video/f/a$u$c;->c:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/a/h/a;

    iget-object v5, v2, Llive/hms/video/f/a$u$c;->b:Ljava/lang/Object;

    check-cast v5, Llive/hms/video/a/h/a;

    iget-object v2, v2, Llive/hms/video/f/a$u$c;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/f/a$u;

    :try_start_0
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception v0

    move-object v12, v0

    goto/16 :goto_5

    .line 2
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_2
    iget-object v4, v2, Llive/hms/video/f/a$u$c;->c:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/a/h/a;

    iget-object v6, v2, Llive/hms/video/f/a$u$c;->b:Ljava/lang/Object;

    check-cast v6, Llive/hms/video/a/h/a;

    iget-object v7, v2, Llive/hms/video/f/a$u$c;->a:Ljava/lang/Object;

    check-cast v7, Llive/hms/video/f/a$u;

    :try_start_1
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_3

    :catch_1
    move-exception v0

    move-object v12, v0

    move-object v2, v7

    goto/16 :goto_5

    :cond_3
    iget-object v4, v2, Llive/hms/video/f/a$u$c;->c:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/a/h/a;

    iget-object v7, v2, Llive/hms/video/f/a$u$c;->b:Ljava/lang/Object;

    check-cast v7, Llive/hms/video/a/h/a;

    iget-object v9, v2, Llive/hms/video/f/a$u$c;->a:Ljava/lang/Object;

    check-cast v9, Llive/hms/video/f/a$u;

    :try_start_2
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_1

    :catch_2
    move-exception v0

    move-object v12, v0

    move-object v2, v9

    goto/16 :goto_5

    :cond_4
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V

    const-string v0, "[role=SUBSCRIBE] onOffer renegotiation START \u23f0"

    .line 4
    invoke-static {v8, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    :try_start_3
    iget-object v0, v1, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-static {v0}, Llive/hms/video/f/a;->J(Llive/hms/video/f/a;)Llive/hms/video/a/h/a;

    move-result-object v4

    if-eqz v4, :cond_9

    .line 6
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/connection/models/HMSSessionDescription;->b()Lorg/webrtc/SessionDescription;

    move-result-object v0

    iput-object v1, v2, Llive/hms/video/f/a$u$c;->a:Ljava/lang/Object;

    iput-object v4, v2, Llive/hms/video/f/a$u$c;->b:Ljava/lang/Object;

    iput-object v4, v2, Llive/hms/video/f/a$u$c;->c:Ljava/lang/Object;

    iput v7, v2, Llive/hms/video/f/a$u$c;->g:I

    invoke-virtual {v4, v0, v2}, Llive/hms/video/a/b;->q(Lorg/webrtc/SessionDescription;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    if-ne v0, v3, :cond_5

    return-object v3

    :cond_5
    move-object v9, v1

    move-object v7, v4

    .line 7
    :goto_1
    :try_start_4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "[SUBSCRIBE] Adding "

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Llive/hms/video/a/b;->g()Ljava/util/ArrayList;

    move-result-object v10

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v10

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, " ice-candidates ["

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Llive/hms/video/a/b;->g()Ljava/util/ArrayList;

    move-result-object v10

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v10, 0x5d

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v8, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-virtual {v4}, Llive/hms/video/a/b;->g()Ljava/util/ArrayList;

    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lorg/webrtc/IceCandidate;

    .line 10
    invoke-virtual {v4, v10}, Llive/hms/video/a/b;->a(Lorg/webrtc/IceCandidate;)Z

    goto :goto_2

    .line 11
    :cond_6
    invoke-virtual {v4}, Llive/hms/video/a/b;->g()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 12
    sget-object v0, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    invoke-virtual {v0}, Llive/hms/video/c/g;->e()Lorg/webrtc/MediaConstraints;

    move-result-object v0

    iput-object v9, v2, Llive/hms/video/f/a$u$c;->a:Ljava/lang/Object;

    iput-object v7, v2, Llive/hms/video/f/a$u$c;->b:Ljava/lang/Object;

    iput-object v4, v2, Llive/hms/video/f/a$u$c;->c:Ljava/lang/Object;

    iput v6, v2, Llive/hms/video/f/a$u$c;->g:I

    invoke-virtual {v4, v0, v2}, Llive/hms/video/a/b;->e(Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    if-ne v0, v3, :cond_7

    return-object v3

    :cond_7
    move-object v6, v7

    move-object v7, v9

    .line 13
    :goto_3
    :try_start_5
    check-cast v0, Lorg/webrtc/SessionDescription;

    .line 14
    iput-object v7, v2, Llive/hms/video/f/a$u$c;->a:Ljava/lang/Object;

    iput-object v6, v2, Llive/hms/video/f/a$u$c;->b:Ljava/lang/Object;

    iput-object v4, v2, Llive/hms/video/f/a$u$c;->c:Ljava/lang/Object;

    iput-object v0, v2, Llive/hms/video/f/a$u$c;->d:Ljava/lang/Object;

    iput v5, v2, Llive/hms/video/f/a$u$c;->g:I

    invoke-virtual {v4, v0, v2}, Llive/hms/video/a/b;->p(Lorg/webrtc/SessionDescription;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v2
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    if-ne v2, v3, :cond_8

    return-object v3

    :cond_8
    move-object v3, v0

    move-object v2, v7

    .line 15
    :goto_4
    :try_start_6
    invoke-virtual {v4}, Llive/hms/video/a/b;->m()Llive/hms/video/signal/a;

    move-result-object v0

    sget-object v4, Llive/hms/video/connection/models/HMSSessionDescription;->c:Llive/hms/video/connection/models/HMSSessionDescription$a;

    invoke-virtual {v4, v3}, Llive/hms/video/connection/models/HMSSessionDescription$a;->a(Lorg/webrtc/SessionDescription;)Llive/hms/video/connection/models/HMSSessionDescription;

    move-result-object v3

    invoke-interface {v0, v3}, Llive/hms/video/signal/a;->m(Llive/hms/video/connection/models/HMSSessionDescription;)V

    const-string v0, "[role=SUBSCRIBE] onOffer renegotiation DONE \u2705"

    .line 16
    invoke-static {v8, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    goto/16 :goto_7

    :cond_9
    :try_start_7
    const-string v0, "subscribeConnection"

    .line 17
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3

    const/4 v0, 0x0

    throw v0

    :catch_3
    move-exception v0

    move-object v12, v0

    move-object v2, v1

    :goto_5
    const-string v0, "[role=SUBSCRIBE] onOffer renegotiation FAILED \u274c"

    .line 18
    invoke-static {v8, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    iget-object v0, v2, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    sget-object v3, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    invoke-static {v0, v3}, Llive/hms/video/f/a;->Q(Llive/hms/video/f/a;Llive/hms/video/transport/models/TransportState;)V

    .line 20
    instance-of v0, v12, Llive/hms/video/error/HMSException;

    if-nez v0, :cond_b

    .line 21
    sget-object v9, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    .line 22
    sget-object v10, Llive/hms/video/error/ErrorFactory$Action;->SUBSCRIBE:Llive/hms/video/error/ErrorFactory$Action;

    .line 23
    invoke-virtual {v12}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_a

    const-string v0, "Renegotiation with offer received from server failed"

    :cond_a
    move-object v11, v0

    const/4 v13, 0x0

    const/16 v14, 0x8

    const/4 v15, 0x0

    .line 24
    invoke-static/range {v9 .. v15}, Llive/hms/video/error/ErrorFactory$a;->n(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v0

    goto :goto_6

    .line 25
    :cond_b
    move-object v0, v12

    check-cast v0, Llive/hms/video/error/HMSException;

    .line 26
    :goto_6
    iget-object v3, v2, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-static {v3}, Llive/hms/video/f/a;->B(Llive/hms/video/f/a;)Ljava/util/HashMap;

    move-result-object v3

    const-string v4, "subscribe-renegotiation-callback"

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llive/hms/video/transport/models/c;

    if-nez v3, :cond_c

    .line 27
    iget-object v4, v2, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-virtual {v4}, Llive/hms/video/f/a;->v()Llive/hms/video/b/c;

    move-result-object v4

    sget-object v5, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {v5, v0}, Llive/hms/video/b/b;->o(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object v5

    invoke-virtual {v4, v5}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    invoke-virtual {v4}, Llive/hms/video/b/c;->d()V

    .line 28
    iget-object v2, v2, Llive/hms/video/f/a$u;->a:Llive/hms/video/f/a;

    invoke-static {v2}, Llive/hms/video/f/a;->D(Llive/hms/video/f/a;)Llive/hms/video/f/c;

    move-result-object v2

    invoke-interface {v2, v0}, Llive/hms/video/f/c;->d(Llive/hms/video/error/HMSException;)V

    :cond_c
    if-nez v3, :cond_d

    goto :goto_7

    .line 29
    :cond_d
    invoke-virtual {v3}, Llive/hms/video/transport/models/c;->a()Lkotlinx/coroutines/w;

    move-result-object v2

    if-nez v2, :cond_e

    goto :goto_7

    :cond_e
    invoke-interface {v2, v0}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    move-result v0

    invoke-static {v0}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    .line 30
    :goto_7
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0
.end method
