.class public final Llive/hms/video/sdk/models/k$d;
.super Ljava/lang/Object;
.source "HMSNotifications.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/sdk/models/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Llive/hms/video/sdk/models/k$d;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lcom/google/gson/JsonObject;)Llive/hms/video/sdk/models/k;
    .locals 4

    const-class v0, Llive/hms/video/sdk/models/k$a0;

    const-class v1, Llive/hms/video/sdk/models/k$p;

    const-class v2, Llive/hms/video/sdk/models/k$e;

    const-string v3, "method"

    invoke-static {p1, v3}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "params"

    invoke-static {p2, v3}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v3

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "peer-list"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "on-track-add"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_12

    goto/16 :goto_0

    :sswitch_2
    const-string v0, "on-hls-start"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    goto/16 :goto_0

    :sswitch_3
    const-string v0, "on-peer-leave-request"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto/16 :goto_0

    :cond_0
    const-class v0, Llive/hms/video/sdk/models/k$r;

    goto/16 :goto_1

    :sswitch_4
    const-string v0, "on-policy-change"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto/16 :goto_0

    :cond_1
    const-class v0, Llive/hms/video/sdk/models/k$s;

    goto/16 :goto_1

    :sswitch_5
    const-string v0, "active-speakers"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto/16 :goto_0

    :cond_2
    const-class v0, Llive/hms/video/sdk/models/k$x;

    goto/16 :goto_1

    :sswitch_6
    const-string v0, "on-track-update-request"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto/16 :goto_0

    :cond_3
    const-class v0, Llive/hms/video/sdk/models/k$c0;

    goto/16 :goto_1

    :sswitch_7
    const-string v1, "on-track-update"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_12

    goto/16 :goto_0

    :sswitch_8
    const-string v0, "on-peer-update"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    goto/16 :goto_0

    :cond_4
    const-class v0, Llive/hms/video/sdk/models/k$l;

    goto/16 :goto_1

    :sswitch_9
    const-string v0, "on-peer-leave"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    goto/16 :goto_0

    :cond_5
    const-class v0, Llive/hms/video/sdk/models/k$o;

    goto/16 :goto_1

    :sswitch_a
    const-string v0, "on-record-start"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    goto/16 :goto_0

    :cond_6
    const-class v0, Llive/hms/video/sdk/models/k$t$a;

    goto/16 :goto_1

    :sswitch_b
    const-string v0, "on-record-stop"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    goto/16 :goto_0

    :cond_7
    const-class v0, Llive/hms/video/sdk/models/k$t$b;

    goto/16 :goto_1

    :sswitch_c
    const-string v0, "room-state"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    goto/16 :goto_0

    :cond_8
    move-object v0, v1

    goto/16 :goto_1

    :sswitch_d
    const-string v0, "on-hls-stop"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    goto/16 :goto_0

    :cond_9
    move-object v0, v2

    goto/16 :goto_1

    :sswitch_e
    const-string v0, "on-broadcast"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_a

    goto :goto_0

    :cond_a
    const-class v0, Llive/hms/video/sdk/models/k$i;

    goto :goto_1

    :sswitch_f
    const-string v0, "on-change-track-mute-state-request"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_b

    goto :goto_0

    :cond_b
    const-class v0, Llive/hms/video/sdk/models/k$c;

    goto :goto_1

    :sswitch_10
    const-string v0, "on-peer-join"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_c

    goto :goto_0

    :cond_c
    const-class v0, Llive/hms/video/sdk/models/k$n;

    goto :goto_1

    :sswitch_11
    const-string v0, "on-track-layer-update"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_d

    goto :goto_0

    :cond_d
    const-class v0, Llive/hms/video/sdk/models/k$k;

    goto :goto_1

    :sswitch_12
    const-string v0, "on-rtmp-stop"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_e

    goto :goto_0

    :cond_e
    const-class v0, Llive/hms/video/sdk/models/k$v$b;

    goto :goto_1

    :sswitch_13
    const-string v0, "on-rtmp-start"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_f

    goto :goto_0

    :cond_f
    const-class v0, Llive/hms/video/sdk/models/k$v$a;

    goto :goto_1

    :sswitch_14
    const-string v0, "on-role-change-request"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_10

    goto :goto_0

    :cond_10
    const-class v0, Llive/hms/video/sdk/models/k$j;

    goto :goto_1

    :sswitch_15
    const-string v0, "on-connection-quality-update"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_11

    goto :goto_0

    :cond_11
    const-class v0, Llive/hms/video/sdk/models/k$q;

    goto :goto_1

    :goto_0
    const-class v0, Llive/hms/video/sdk/models/k$d0;

    .line 2
    :cond_12
    :goto_1
    sget-object p1, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    invoke-virtual {p1}, Llive/hms/video/utils/h;->a()Lcom/google/gson/Gson;

    move-result-object p1

    invoke-virtual {p1, p2, v0}, Lcom/google/gson/Gson;->fromJson(Lcom/google/gson/JsonElement;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "GsonUtils.gson.fromJson(params, cls)"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Llive/hms/video/sdk/models/k;

    return-object p1

    nop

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
