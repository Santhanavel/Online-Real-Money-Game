.class public final Llive/hms/video/a/d/g$a;
.super Ljava/lang/Object;
.source "WebrtcStats.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/a/d/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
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

    invoke-direct {p0}, Llive/hms/video/a/d/g$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lorg/webrtc/m1;Lorg/webrtc/m1;)Llive/hms/video/a/d/g;
    .locals 13

    const-string v0, "transportInfo"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "icePairInfo"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lorg/webrtc/m1;->c()D

    move-result-wide v0

    .line 2
    invoke-virtual {p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object p2

    const-string v2, "bytesSent"

    .line 3
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Ljava/math/BigInteger;

    const-string v2, "bytesReceived"

    .line 4
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Ljava/math/BigInteger;

    .line 5
    invoke-virtual {p1}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v2

    const-string v3, "packetsSent"

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Ljava/math/BigInteger;

    .line 6
    invoke-virtual {p1}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object p1

    const-string v2, "packetsReceived"

    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v7, p1

    check-cast v7, Ljava/math/BigInteger;

    const-string p1, "totalRoundTripTime"

    .line 7
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v8, p1

    check-cast v8, Ljava/lang/Double;

    const-string p1, "currentRoundTripTime"

    .line 8
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v9, p1

    check-cast v9, Ljava/lang/Double;

    const-string p1, "availableOutgoingBitrate"

    .line 9
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v10, p1

    check-cast v10, Ljava/lang/Double;

    const-string p1, "availableIncomingBitrate"

    .line 10
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v11, p1

    check-cast v11, Ljava/lang/Double;

    .line 11
    new-instance p1, Llive/hms/video/a/d/g;

    .line 12
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v12

    move-object v3, p1

    .line 13
    invoke-direct/range {v3 .. v12}, Llive/hms/video/a/d/g;-><init>(Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V

    return-object p1
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Llive/hms/video/a/d/g;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
