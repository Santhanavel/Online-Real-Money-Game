.class public final Llive/hms/video/e/o$p0;
.super Ljava/lang/Object;
.source "SDKDelegate.kt"

# interfaces
.implements Llive/hms/video/f/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;-><init>(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/media/settings/c;Llive/hms/video/e/p;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/e/o$p0$a;
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/o;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/google/gson/JsonObject;)V
    .locals 7

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v1, "onNotification :: "

    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "SDKDelegate"

    invoke-virtual {v0, v2, v1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "method"

    .line 2
    invoke-virtual {p1, v0}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/gson/JsonElement;->getAsString()Ljava/lang/String;

    move-result-object v1

    .line 3
    sget-object v3, Llive/hms/video/sdk/models/k;->a:Llive/hms/video/sdk/models/k$d;

    invoke-static {v1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "params"

    invoke-virtual {p1, v4}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/gson/JsonElement;->getAsJsonObject()Lcom/google/gson/JsonObject;

    move-result-object v4

    const-string v5, "message.get(\"params\").asJsonObject"

    invoke-static {v4, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v1, v4}, Llive/hms/video/sdk/models/k$d;->a(Ljava/lang/String;Lcom/google/gson/JsonObject;)Llive/hms/video/sdk/models/k;

    move-result-object v3

    .line 4
    instance-of v4, v3, Llive/hms/video/sdk/models/k$d0;

    if-eqz v4, :cond_0

    .line 5
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v1, "Ignoring unsupported notification: "

    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v2, p1}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 6
    :cond_0
    iget-object v4, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v4}, Llive/hms/video/e/o;->R(Llive/hms/video/e/o;)Llive/hms/video/transport/models/TransportState;

    move-result-object v4

    sget-object v5, Llive/hms/video/transport/models/TransportState;->Failed:Llive/hms/video/transport/models/TransportState;

    if-ne v4, v5, :cond_1

    .line 7
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v0, "Ignoring notification as transport layer has failed & maybe in progress"

    invoke-virtual {p1, v2, v0}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 8
    :cond_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "method="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " params="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v4

    sparse-switch v4, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v4, "peer-list"

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    goto/16 :goto_1

    .line 10
    :cond_2
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->U(Llive/hms/video/e/o;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 11
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->J(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/o;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$p;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/o;->b(Llive/hms/video/sdk/models/k$p;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    .line 12
    :cond_3
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->o(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/d;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$p;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/d;->b(Llive/hms/video/sdk/models/k$p;)Ljava/util/List;

    move-result-object p1

    .line 13
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v0

    if-nez v0, :cond_4

    const/4 v0, 0x0

    goto :goto_0

    :cond_4
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->k()Ljava/lang/String;

    move-result-object v0

    :goto_0
    move-object v4, v0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Llive/hms/video/f/b$a;->b(Llive/hms/video/f/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 14
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->V(Llive/hms/video/e/o;)Lkotlinx/coroutines/z1;

    goto/16 :goto_2

    :sswitch_1
    const-string v4, "on-track-add"

    .line 15
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    goto/16 :goto_1

    .line 16
    :cond_5
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->D(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/l;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$a0;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/l;->c(Llive/hms/video/sdk/models/k$a0;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_2
    const-string v4, "on-hls-start"

    .line 17
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    goto/16 :goto_1

    .line 18
    :cond_6
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->t(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/c;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$e;

    const/4 v0, 0x1

    .line 19
    invoke-virtual {v3, v0}, Llive/hms/video/sdk/models/k$e;->d(Z)V

    .line 20
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    .line 21
    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/c;->b(Llive/hms/video/sdk/models/k$e;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_3
    const-string v4, "on-peer-leave-request"

    .line 22
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    goto/16 :goto_1

    .line 23
    :cond_7
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->x(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/h;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$r;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/h;->b(Llive/hms/video/sdk/models/k$r;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_4
    const-string v4, "on-policy-change"

    .line 24
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto/16 :goto_1

    .line 25
    :cond_8
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->z(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/j;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$s;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/j;->c(Llive/hms/video/sdk/models/k$s;)Ljava/util/List;

    move-result-object p1

    .line 26
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;

    move-result-object v0

    sget-object v1, Llive/hms/video/sdk/models/EVENT_TYPE;->POLICY_CHANGE:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0, v1}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    .line 27
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->W(Llive/hms/video/e/o;)V

    goto/16 :goto_2

    :sswitch_5
    const-string v4, "active-speakers"

    .line 28
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    goto/16 :goto_1

    .line 29
    :cond_9
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->c(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/a;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$x;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/a;->b(Llive/hms/video/sdk/models/k$x;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_6
    const-string v4, "on-track-update-request"

    .line 30
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    goto/16 :goto_1

    .line 31
    :cond_a
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->G(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/s;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$c0;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/s;->d(Llive/hms/video/sdk/models/k$c0;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_7
    const-string v4, "on-track-update"

    .line 32
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    goto/16 :goto_1

    .line 33
    :cond_b
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->F(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/n;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$a0;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/n;->c(Llive/hms/video/sdk/models/k$a0;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_8
    const-string v4, "on-peer-update"

    .line 34
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    goto/16 :goto_1

    .line 35
    :cond_c
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->y(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/i;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$l;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/i;->b(Llive/hms/video/sdk/models/k$l;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_9
    const-string v4, "on-peer-leave"

    .line 36
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/16 :goto_1

    .line 37
    :cond_d
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->v(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/f;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$o;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/f;->b(Llive/hms/video/sdk/models/k$o;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_a
    const-string v4, "on-record-start"

    .line 38
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    goto/16 :goto_1

    .line 39
    :cond_e
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->A(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/p;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$t$a;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/p;->b(Llive/hms/video/sdk/models/k$t;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_b
    const-string v4, "on-record-stop"

    .line 40
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    goto/16 :goto_1

    .line 41
    :cond_f
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->A(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/p;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$t$b;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/p;->b(Llive/hms/video/sdk/models/k$t;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_c
    const-string v4, "room-state"

    .line 42
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    goto/16 :goto_1

    .line 43
    :cond_10
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->h(Llive/hms/video/e/o;)Z

    move-result p1

    if-nez p1, :cond_11

    .line 44
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->J(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/o;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$p;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/o;->b(Llive/hms/video/sdk/models/k$p;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    .line 45
    :cond_11
    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_d
    const-string v4, "on-hls-stop"

    .line 46
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    goto/16 :goto_1

    .line 47
    :cond_12
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->t(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/c;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$e;

    const/4 v0, 0x0

    .line 48
    invoke-virtual {v3, v0}, Llive/hms/video/sdk/models/k$e;->d(Z)V

    .line 49
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    .line 50
    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/c;->b(Llive/hms/video/sdk/models/k$e;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_e
    const-string v4, "on-broadcast"

    .line 51
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    goto/16 :goto_1

    .line 52
    :cond_13
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->e(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/b;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$i;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/b;->c(Llive/hms/video/sdk/models/k$i;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_f
    const-string v4, "on-change-track-mute-state-request"

    .line 53
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    goto/16 :goto_1

    .line 54
    :cond_14
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->G(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/s;

    move-result-object p1

    .line 55
    check-cast v3, Llive/hms/video/sdk/models/k$c;

    .line 56
    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/s;->c(Llive/hms/video/sdk/models/k$c;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_10
    const-string v4, "on-peer-join"

    .line 57
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    goto/16 :goto_1

    .line 58
    :cond_15
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->u(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/e;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$n;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/e;->b(Llive/hms/video/sdk/models/k$n;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_11
    const-string v4, "on-track-layer-update"

    .line 59
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    goto :goto_1

    .line 60
    :cond_16
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->E(Llive/hms/video/e/o;)Llive/hms/video/e/t;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$k;

    invoke-virtual {p1, v3}, Llive/hms/video/e/t;->b(Llive/hms/video/sdk/models/k$k;)Ljava/util/List;

    move-result-object p1

    goto/16 :goto_2

    :sswitch_12
    const-string v4, "on-rtmp-stop"

    .line 61
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    goto :goto_1

    .line 62
    :cond_17
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->C(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/q;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$v$b;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/q;->b(Llive/hms/video/sdk/models/k$v;)Ljava/util/List;

    move-result-object p1

    goto :goto_2

    :sswitch_13
    const-string v4, "on-rtmp-start"

    .line 63
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_18

    goto :goto_1

    .line 64
    :cond_18
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->C(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/q;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$v$a;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/q;->b(Llive/hms/video/sdk/models/k$v;)Ljava/util/List;

    move-result-object p1

    goto :goto_2

    :sswitch_14
    const-string v4, "on-role-change-request"

    .line 65
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    goto :goto_1

    .line 66
    :cond_19
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->B(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/k;

    move-result-object p1

    check-cast v3, Llive/hms/video/sdk/models/k$j;

    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/k;->b(Llive/hms/video/sdk/models/k$j;)Ljava/util/List;

    move-result-object p1

    goto :goto_2

    :sswitch_15
    const-string v4, "on-connection-quality-update"

    .line 67
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    goto :goto_1

    .line 68
    :cond_1a
    iget-object p1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->w(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/g;

    move-result-object p1

    .line 69
    check-cast v3, Llive/hms/video/sdk/models/k$q;

    .line 70
    invoke-virtual {p1, v3}, Llive/hms/video/sdk/managers/g;->b(Llive/hms/video/sdk/models/k$q;)Ljava/util/List;

    move-result-object p1

    goto :goto_2

    .line 71
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Ignoring unknown method="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->getAsString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " received"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object p1

    .line 73
    :goto_2
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0, p1}, Llive/hms/video/e/o;->b(Llive/hms/video/e/o;Ljava/util/List;)V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x7bb99248 -> :sswitch_15
        -0x78eb3d45 -> :sswitch_14
        -0x70022758 -> :sswitch_13
        -0x5e73ad04 -> :sswitch_12
        -0x5487fb4b -> :sswitch_11
        -0x40fa7fb9 -> :sswitch_10
        -0x40287010 -> :sswitch_f
        -0x1f49b1ad -> :sswitch_e
        -0x1db7acb2 -> :sswitch_d
        -0x9a0f6e1 -> :sswitch_c
        0x11771110 -> :sswitch_b
        0x1d6add14 -> :sswitch_a
        0x21c20f3a -> :sswitch_9
        0x267788a6 -> :sswitch_8
        0x26af90b9 -> :sswitch_7
        0x2f779d7b -> :sswitch_6
        0x33532b3b -> :sswitch_5
        0x3bac493d -> :sswitch_4
        0x5da80afc -> :sswitch_3
        0x66c1e296 -> :sswitch_2
        0x6ca2a6b1 -> :sswitch_1
        0x7dd1ee29 -> :sswitch_0
    .end sparse-switch
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    new-instance v1, Llive/hms/video/e/o$p0$c;

    invoke-direct {v1}, Llive/hms/video/e/o$p0$c;-><init>()V

    invoke-virtual {v0, v1}, Llive/hms/video/e/o;->Y0(Llive/hms/video/e/d;)V

    return-void
.end method

.method public c(Llive/hms/video/media/tracks/d;)V
    .locals 2

    const-string v0, "localTrack"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/sdk/models/x;->a:Llive/hms/video/sdk/models/x$b;

    check-cast p1, Llive/hms/video/media/tracks/i;

    iget-object v1, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Llive/hms/video/sdk/models/x$b;->a(Llive/hms/video/media/tracks/i;Llive/hms/video/e/p;)Llive/hms/video/sdk/models/x$h;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 2
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p1}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-static {v0, p1}, Llive/hms/video/e/o;->b(Llive/hms/video/e/o;Ljava/util/List;)V

    :cond_0
    return-void
.end method

.method public d(Llive/hms/video/error/HMSException;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->g(Llive/hms/video/e/o;)Llive/hms/video/e/j;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    :goto_0
    return-void
.end method

.method public e(Llive/hms/video/transport/models/TransportState;Llive/hms/video/error/HMSException;)V
    .locals 7

    const-string v0, "state"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onStateChange :: "

    .line 1
    invoke-static {v0, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "SDKDelegate"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    sget-object v0, Llive/hms/video/e/o$p0$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x4

    if-eq v0, v1, :cond_5

    const/4 v1, 0x5

    if-eq v0, v1, :cond_2

    const/4 v1, 0x6

    if-eq v0, v1, :cond_0

    goto/16 :goto_4

    .line 3
    :cond_0
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->U(Llive/hms/video/e/o;)Z

    move-result v0

    if-nez v0, :cond_8

    .line 4
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Llive/hms/video/e/o;->h0(Llive/hms/video/e/o;Z)V

    .line 5
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->l(Llive/hms/video/e/o;)Llive/hms/video/e/i;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-interface {v0, p2}, Llive/hms/video/e/i;->e(Llive/hms/video/error/HMSException;)V

    .line 6
    :goto_0
    iget-object p2, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p2}, Llive/hms/video/e/o;->N(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/r;

    move-result-object p2

    sget-object v0, Llive/hms/video/sdk/managers/DegradationRunState;->PAUSED:Llive/hms/video/sdk/managers/DegradationRunState;

    invoke-virtual {p2, v0}, Llive/hms/video/sdk/managers/r;->z(Llive/hms/video/sdk/managers/DegradationRunState;)V

    goto :goto_4

    .line 7
    :cond_2
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->l(Llive/hms/video/e/o;)Llive/hms/video/e/i;

    move-result-object v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-interface {v0, p2}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 8
    :goto_1
    iget-object v0, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->j(Llive/hms/video/e/o;)Llive/hms/video/e/g;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-interface {v0, p2}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 9
    :goto_2
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v2, 0x0

    const/4 v3, 0x0

    new-instance v4, Llive/hms/video/e/o$p0$b;

    iget-object p2, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    const/4 v0, 0x0

    invoke-direct {v4, p2, v0}, Llive/hms/video/e/o$p0$b;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_4

    .line 10
    :cond_5
    iget-object p2, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p2}, Llive/hms/video/e/o;->U(Llive/hms/video/e/o;)Z

    move-result p2

    if-eqz p2, :cond_7

    .line 11
    iget-object p2, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p2}, Llive/hms/video/e/o;->l(Llive/hms/video/e/o;)Llive/hms/video/e/i;

    move-result-object p2

    if-nez p2, :cond_6

    goto :goto_3

    :cond_6
    invoke-interface {p2}, Llive/hms/video/e/i;->m()V

    .line 12
    :goto_3
    iget-object p2, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p2}, Llive/hms/video/e/o;->N(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/r;

    move-result-object p2

    sget-object v0, Llive/hms/video/sdk/managers/DegradationRunState;->RUNNING:Llive/hms/video/sdk/managers/DegradationRunState;

    invoke-virtual {p2, v0}, Llive/hms/video/sdk/managers/r;->z(Llive/hms/video/sdk/managers/DegradationRunState;)V

    .line 13
    :cond_7
    iget-object p2, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    const/4 v0, 0x0

    invoke-static {p2, v0}, Llive/hms/video/e/o;->h0(Llive/hms/video/e/o;Z)V

    .line 14
    :cond_8
    :goto_4
    iget-object p2, p0, Llive/hms/video/e/o$p0;->a:Llive/hms/video/e/o;

    invoke-static {p2, p1}, Llive/hms/video/e/o;->i0(Llive/hms/video/e/o;Llive/hms/video/transport/models/TransportState;)V

    return-void
.end method
