.class public final Llive/hms/video/a/d/l$a$a$a;
.super Ljava/lang/Object;
.source "WebrtcStats.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/a/d/l$a$a;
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

    invoke-direct {p0}, Llive/hms/video/a/d/l$a$a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;Lorg/webrtc/m1;Lorg/webrtc/m1;Ljava/lang/Double;)Llive/hms/video/a/d/l$a$a;
    .locals 8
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
            "Llive/hms/video/a/d/l$a$a;"
        }
    .end annotation

    const-string p4, "audioStat"

    invoke-static {p1, p4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p4, 0x0

    if-nez p2, :cond_0

    move-object v4, p4

    goto :goto_0

    .line 1
    :cond_0
    invoke-virtual {p2}, Lorg/webrtc/m1;->c()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    move-object v4, v0

    .line 2
    :goto_0
    new-instance v0, Llive/hms/video/a/d/l$a$a;

    if-nez p3, :cond_1

    :goto_1
    move-object p3, p4

    goto :goto_2

    .line 3
    :cond_1
    invoke-virtual {p3}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object p3

    if-nez p3, :cond_2

    goto :goto_1

    :cond_2
    const-string v1, "currentRoundTripTime"

    invoke-interface {p3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    :goto_2
    move-object v2, p3

    check-cast v2, Ljava/lang/Double;

    const-string p3, "bytesSent"

    .line 4
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    move-object v3, p3

    check-cast v3, Ljava/math/BigInteger;

    if-nez p2, :cond_3

    goto :goto_3

    .line 5
    :cond_3
    invoke-virtual {p2}, Lorg/webrtc/m1;->b()Ljava/util/Map;

    move-result-object p2

    if-nez p2, :cond_4

    goto :goto_3

    :cond_4
    const-string p3, "trackIdentifier"

    invoke-interface {p2, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    :goto_3
    move-object v5, p4

    check-cast v5, Ljava/lang/String;

    const-string p2, "packetsSent"

    .line 6
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v6, p1

    check-cast v6, Ljava/lang/Long;

    const/4 v7, 0x0

    move-object v1, v0

    .line 7
    invoke-direct/range {v1 .. v7}, Llive/hms/video/a/d/l$a$a;-><init>(Ljava/lang/Double;Ljava/math/BigInteger;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Long;Lkotlin/u/d/g;)V

    return-object v0
.end method
