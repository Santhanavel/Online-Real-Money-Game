.class public final Llive/hms/video/a/d/b$a;
.super Ljava/lang/Object;
.source "WebrtcStats.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/a/d/b;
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

    invoke-direct {p0}, Llive/hms/video/a/d/b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;Lorg/webrtc/m1;D)Llive/hms/video/a/d/b;
    .locals 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lorg/webrtc/m1;",
            "D)",
            "Llive/hms/video/a/d/b;"
        }
    .end annotation

    move-object/from16 v0, p1

    const-string v1, "audioStat"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    if-nez p2, :cond_0

    move-object v8, v1

    goto :goto_0

    .line 1
    :cond_0
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->c()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    move-object v8, v2

    :goto_0
    const-string v2, "jitter"

    .line 2
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Ljava/lang/Double;

    const-string v2, "packetsLost"

    .line 3
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Ljava/lang/Integer;

    const-string v2, "bytesReceived"

    .line 4
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Ljava/math/BigInteger;

    const-string v2, "packetsReceived"

    .line 5
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Ljava/lang/Long;

    const-string v2, "ssrc"

    .line 6
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Ljava/lang/Long;

    const-string v2, "lastPacketReceivedTimestamp"

    .line 7
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Ljava/lang/Double;

    const-string v2, "jitterBufferDelay"

    .line 8
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Ljava/lang/Double;

    const-string v2, "jitterBufferEmittedCount"

    .line 9
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v16, v2

    check-cast v16, Ljava/math/BigInteger;

    const-string v2, "totalSamplesReceived"

    .line 10
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Ljava/math/BigInteger;

    const-string v2, "totalSamplesDuration"

    .line 11
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Ljava/lang/Double;

    const-string v2, "concealedSamples"

    .line 12
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v21, v2

    check-cast v21, Ljava/math/BigInteger;

    const-string v2, "silentConcealedSamples"

    .line 13
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v22, v2

    check-cast v22, Ljava/math/BigInteger;

    const-string v2, "concealmentEvents"

    .line 14
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v23, v2

    check-cast v23, Ljava/math/BigInteger;

    const-string v2, "insertedSamplesForDeceleration"

    .line 15
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v24, v2

    check-cast v24, Ljava/math/BigInteger;

    const-string v2, "removedSamplesForAcceleration"

    .line 16
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v25, v2

    check-cast v25, Ljava/math/BigInteger;

    const-string v2, "audioLevel"

    .line 17
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, Ljava/lang/Double;

    const-string v2, "totalAudioEnergy"

    .line 18
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v18, v0

    check-cast v18, Ljava/lang/Double;

    if-nez p2, :cond_1

    :goto_1
    move-object v0, v1

    goto :goto_2

    .line 19
    :cond_1
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    const-string v2, "ended"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_2
    move-object v13, v0

    check-cast v13, Ljava/lang/Boolean;

    if-nez p2, :cond_3

    :goto_3
    move-object v0, v1

    goto :goto_4

    .line 20
    :cond_3
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    const-string v2, "detached"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_4
    move-object v14, v0

    check-cast v14, Ljava/lang/Boolean;

    if-nez p2, :cond_5

    :goto_5
    move-object v0, v1

    goto :goto_6

    .line 21
    :cond_5
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_6

    goto :goto_5

    :cond_6
    const-string v2, "trackIdentifier"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_6
    move-object v10, v0

    check-cast v10, Ljava/lang/String;

    if-nez p2, :cond_7

    :goto_7
    move-object v0, v1

    goto :goto_8

    .line 22
    :cond_7
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_8

    goto :goto_7

    :cond_8
    const-string v2, "jitterBufferFlushes"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_8
    move-object/from16 v26, v0

    check-cast v26, Ljava/math/BigInteger;

    if-nez p2, :cond_9

    :goto_9
    move-object v0, v1

    goto :goto_a

    .line 23
    :cond_9
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_a

    goto :goto_9

    :cond_a
    const-string v2, "delayedPacketOutageSamples"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_a
    move-object/from16 v27, v0

    check-cast v27, Ljava/math/BigInteger;

    if-nez p2, :cond_b

    :goto_b
    move-object v0, v1

    goto :goto_c

    .line 24
    :cond_b
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_c

    goto :goto_b

    :cond_c
    const-string v2, "relativePacketArrivalDelay"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_c
    move-object/from16 v28, v0

    check-cast v28, Ljava/lang/Double;

    if-nez p2, :cond_d

    :goto_d
    move-object v0, v1

    goto :goto_e

    .line 25
    :cond_d
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_e

    goto :goto_d

    :cond_e
    const-string v2, "jitterBufferTargetDelay"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_e
    move-object/from16 v29, v0

    check-cast v29, Ljava/lang/Double;

    if-nez p2, :cond_f

    :goto_f
    move-object v0, v1

    goto :goto_10

    .line 26
    :cond_f
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_10

    goto :goto_f

    :cond_10
    const-string v2, "interruptionCount"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    :goto_10
    move-object/from16 v30, v0

    check-cast v30, Ljava/lang/Long;

    if-nez p2, :cond_11

    goto :goto_11

    .line 27
    :cond_11
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_12

    goto :goto_11

    :cond_12
    const-string v1, "totalInterruptionDuration"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    :goto_11
    move-object/from16 v31, v1

    check-cast v31, Ljava/lang/Double;

    .line 28
    new-instance v0, Llive/hms/video/a/d/b;

    move-object v3, v0

    .line 29
    invoke-static/range {p3 .. p4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v9

    const/16 v32, 0x0

    .line 30
    invoke-direct/range {v3 .. v32}, Llive/hms/video/a/d/b;-><init>(Ljava/lang/Double;Ljava/lang/Integer;Ljava/math/BigInteger;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/math/BigInteger;Ljava/lang/Double;Ljava/lang/Double;Ljava/math/BigInteger;Ljava/lang/Double;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/math/BigInteger;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;Lkotlin/u/d/g;)V

    return-object v0
.end method
