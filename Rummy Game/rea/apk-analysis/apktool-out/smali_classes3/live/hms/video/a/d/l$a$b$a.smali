.class public final Llive/hms/video/a/d/l$a$b$a;
.super Ljava/lang/Object;
.source "WebrtcStats.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/a/d/l$a$b;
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

    invoke-direct {p0}, Llive/hms/video/a/d/l$a$b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;Lorg/webrtc/m1;Lorg/webrtc/m1;Ljava/lang/Double;)Llive/hms/video/a/d/l$a$b;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lorg/webrtc/m1;",
            "Lorg/webrtc/m1;",
            "Ljava/lang/Double;",
            ")",
            "Llive/hms/video/a/d/l$a$b;"
        }
    .end annotation

    move-object v0, p1

    const-string v1, "videoStat"

    invoke-static {p1, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "frameWidth"

    .line 1
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    long-to-int v1, v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :goto_0
    const-string v3, "frameHeight"

    .line 2
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Long;

    if-nez v3, :cond_1

    move-object v3, v2

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    long-to-int v4, v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    :goto_1
    if-eqz v1, :cond_2

    if-eqz v3, :cond_2

    .line 3
    new-instance v4, Llive/hms/video/media/settings/f;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-direct {v4, v1, v3}, Llive/hms/video/media/settings/f;-><init>(II)V

    move-object v8, v4

    goto :goto_2

    :cond_2
    move-object v8, v2

    :goto_2
    const-string v1, "framesPerSecond"

    .line 4
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Ljava/lang/Number;

    const-string v1, "bytesSent"

    .line 5
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v7, v1

    check-cast v7, Ljava/math/BigInteger;

    if-nez p3, :cond_3

    :goto_3
    move-object v1, v2

    goto :goto_4

    .line 6
    :cond_3
    invoke-virtual/range {p3 .. p3}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    const-string v3, "currentRoundTripTime"

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    :goto_4
    move-object v6, v1

    check-cast v6, Ljava/lang/Double;

    if-nez p2, :cond_5

    goto :goto_5

    .line 7
    :cond_5
    invoke-virtual/range {p2 .. p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object v1

    if-nez v1, :cond_6

    goto :goto_5

    :cond_6
    const-string v2, "trackIdentifier"

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    :goto_5
    move-object v10, v2

    check-cast v10, Ljava/lang/String;

    const-string v1, "packetsSent"

    .line 8
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Ljava/lang/Long;

    .line 9
    new-instance v0, Llive/hms/video/a/d/l$a$b;

    const/4 v13, 0x0

    move-object v5, v0

    move-object/from16 v11, p4

    invoke-direct/range {v5 .. v13}, Llive/hms/video/a/d/l$a$b;-><init>(Ljava/lang/Double;Ljava/math/BigInteger;Llive/hms/video/media/settings/f;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Lkotlin/u/d/g;)V

    return-object v0
.end method
