.class public final Lcom/reactnativehmssdk/d;
.super Ljava/lang/Object;
.source "HMSDecoder.kt"


# static fields
.field public static final a:Lcom/reactnativehmssdk/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/reactnativehmssdk/d;

    invoke-direct {v0}, Lcom/reactnativehmssdk/d;-><init>()V

    sput-object v0, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final A(Llive/hms/video/sdk/models/z/b;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "name"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->b()Llive/hms/video/sdk/models/z/c;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->u(Llive/hms/video/sdk/models/z/c;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "permissions"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->v(Llive/hms/video/sdk/models/z/d;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "publishSettings"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->e()Llive/hms/video/sdk/models/z/f;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->E(Llive/hms/video/sdk/models/z/f;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "subscribeSettings"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->c()I

    move-result p1

    const-string v1, "priority"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    :cond_0
    return-object v0
.end method

.method private final D(Llive/hms/video/sdk/models/z/e;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/e;->a()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    const-string v2, "degradeGracePeriodSeconds"

    .line 3
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/e;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    const-string v2, "packetLossThreshold"

    .line 5
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/e;->c()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    const-string v1, "recoverGracePeriodSeconds"

    .line 7
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method private final E(Llive/hms/video/sdk/models/z/f;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/f;->a()I

    move-result v1

    const-string v2, "maxSubsBitRate"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/f;->b()Llive/hms/video/sdk/models/z/e;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->D(Llive/hms/video/sdk/models/z/e;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "subscribeDegradationParam"

    .line 4
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/f;->c()Ljava/util/ArrayList;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/d;->L(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    const-string v1, "subscribeTo"

    .line 6
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    :cond_0
    return-object v0
.end method

.method private final G(Llive/hms/video/sdk/models/z/g;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/g;->b()Llive/hms/video/media/codec/HMSVideoCodec;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/g;->a()I

    move-result v1

    const-string v2, "bitRate"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/g;->c()I

    move-result v1

    const-string v2, "frameRate"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/g;->e()I

    move-result v1

    const-string v2, "width"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/g;->d()I

    move-result v1

    const-string v2, "height"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/g;->b()Llive/hms/video/media/codec/HMSVideoCodec;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v1, "codec"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method private final H(Llive/hms/video/media/tracks/k;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/tracks/k;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    const-string v2, "type"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackId"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "source"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackDescription"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v1

    const-string v2, "isMute"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/media/tracks/k;->p()Z

    move-result p1

    const-string v1, "isDegraded"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    :cond_0
    return-object v0
.end method

.method private final I(Llive/hms/video/media/settings/f;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/settings/f;->a()I

    move-result v1

    const-string v2, "height"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/settings/f;->b()I

    move-result p1

    const-string v1, "width"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    return-object v0
.end method

.method private final J(Llive/hms/video/media/settings/HMSVideoTrackSettings;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->c()Llive/hms/video/media/codec/HMSVideoCodec;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    const-string v2, "codec"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->d()I

    move-result v1

    const-string v2, "maxBitrate"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e()I

    move-result v1

    const-string v2, "maxFrameRate"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->b()Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    const-string v2, "cameraFacing"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->c()Llive/hms/video/media/codec/HMSVideoCodec;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackDescription"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->f()Llive/hms/video/media/settings/f;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/d;->I(Llive/hms/video/media/settings/f;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "resolution"

    .line 8
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_0
    return-object v0
.end method

.method private final L(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/facebook/react/bridge/WritableArray;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const-string v1, "createArray()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 3
    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushString(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method private final a([Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableArray;
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const-string v1, "createArray()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-static {p1}, Lkotlin/u/d/b;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/sdk/models/l;

    .line 3
    invoke-virtual {p0, v1}, Lcom/reactnativehmssdk/d;->t(Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    .line 4
    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method private final c(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Llive/hms/video/media/tracks/i;",
            ">;)",
            "Lcom/facebook/react/bridge/WritableArray;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const-string v1, "createArray()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/media/tracks/i;

    .line 3
    invoke-virtual {p0, v1}, Lcom/reactnativehmssdk/d;->F(Llive/hms/video/media/tracks/i;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    .line 4
    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method private final e(Llive/hms/video/sdk/models/a;)Lcom/facebook/react/bridge/ReadableMap;
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/a;->b()Z

    move-result v1

    const-string v2, "running"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/a;->c()Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "startedAt"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/a;->d()Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "stoppedAt"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/a;->b()Z

    move-result v1

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/a;->a()Llive/hms/video/error/HMSException;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/reactnativehmssdk/d;->d(Llive/hms/video/error/HMSException;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "error"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_0
    const-string p1, "input"

    .line 7
    invoke-static {v0, p1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method private final f(Ljava/util/ArrayList;)Lcom/facebook/react/bridge/ReadableArray;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Llive/hms/video/sdk/models/f;",
            ">;)",
            "Lcom/facebook/react/bridge/ReadableArray;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/sdk/models/f;

    .line 3
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    .line 4
    invoke-virtual {v1}, Llive/hms/video/sdk/models/f;->a()Ljava/lang/String;

    move-result-object v3

    const-string v4, "hlsStreamUrl"

    invoke-interface {v2, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {v1}, Llive/hms/video/sdk/models/f;->b()Ljava/lang/String;

    move-result-object v3

    const-string v4, "meetingUrl"

    invoke-interface {v2, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {v1}, Llive/hms/video/sdk/models/f;->c()Ljava/lang/String;

    move-result-object v3

    const-string v4, "metadata"

    invoke-interface {v2, v4, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {v1}, Llive/hms/video/sdk/models/f;->d()Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "startedAt"

    invoke-interface {v2, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-interface {v0, v2}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_0
    const-string p1, "variants"

    .line 9
    invoke-static {v0, p1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method private final g(Llive/hms/video/sdk/models/v;)Lcom/facebook/react/bridge/ReadableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-eqz p1, :cond_3

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/v;->b()Ljava/lang/Boolean;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const-string v2, "running"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 3
    :goto_0
    invoke-virtual {p1}, Llive/hms/video/sdk/models/v;->c()Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "startedAt"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/v;->a()Llive/hms/video/sdk/models/g;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Llive/hms/video/sdk/models/g;->a()Z

    move-result v1

    const-string v2, "singleFilePerLayer"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 5
    :goto_1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/v;->a()Llive/hms/video/sdk/models/g;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/g;->b()Z

    move-result p1

    const-string v1, "videoOnDemand"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    :cond_3
    :goto_2
    const-string p1, "input"

    .line 6
    invoke-static {v0, p1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method private final h(Llive/hms/video/sdk/models/e;)Lcom/facebook/react/bridge/ReadableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/e;->a()Z

    move-result v1

    const-string v2, "running"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/e;->b()Ljava/util/ArrayList;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/d;->f(Ljava/util/ArrayList;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    const-string v1, "variants"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    :cond_0
    const-string p1, "input"

    .line 4
    invoke-static {v0, p1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method private final i(Llive/hms/video/sdk/models/r;)Lcom/facebook/react/bridge/ReadableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/r;->b()Z

    move-result v1

    const-string v2, "running"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/r;->c()Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "startedAt"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/r;->d()Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "stoppedAt"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/r;->a()Llive/hms/video/error/HMSException;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/reactnativehmssdk/d;->d(Llive/hms/video/error/HMSException;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "error"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_0
    const-string p1, "input"

    .line 6
    invoke-static {v0, p1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method private final j(Llive/hms/video/sdk/models/s;)Lcom/facebook/react/bridge/ReadableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/s;->b()Z

    move-result v1

    const-string v2, "running"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/s;->c()Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "startedAt"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/s;->a()Llive/hms/video/error/HMSException;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/reactnativehmssdk/d;->d(Llive/hms/video/error/HMSException;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "error"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_0
    const-string p1, "input"

    .line 5
    invoke-static {v0, p1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method private final k(Llive/hms/video/sdk/models/z/a;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/a;->b()Llive/hms/video/media/codec/HMSAudioCodec;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/a;->a()I

    move-result v1

    const-string v2, "bitRate"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/a;->b()Llive/hms/video/media/codec/HMSAudioCodec;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v1, "codec"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method private final l(Llive/hms/video/media/tracks/a;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/tracks/a;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    const-string v2, "type"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackId"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "source"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackDescription"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result p1

    const-string v1, "isMute"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    :cond_0
    return-object v0
.end method

.method private final m(Llive/hms/video/media/settings/b;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->c()I

    move-result v1

    const-string v2, "maxBitrate"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->e()D

    move-result-wide v1

    const-string v3, "volume"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->d()Z

    move-result v1

    const-string v2, "useHardwareAcousticEchoCanceler"

    .line 5
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->b()Llive/hms/video/media/codec/HMSAudioCodec;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v1, "codec"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "trackDescription"

    const-string v1, ""

    .line 7
    invoke-interface {v0, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method private final o(Llive/hms/video/media/tracks/c;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/tracks/c;->t()D

    move-result-wide v1

    const-string v3, "volume"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/tracks/c;->p()Llive/hms/video/media/settings/b;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->m(Llive/hms/video/media/settings/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "settings"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackId"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "source"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackDescription"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v1

    const-string v2, "isMute"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 8
    invoke-virtual {p1}, Llive/hms/video/media/tracks/a;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v1, "type"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method private final q(Llive/hms/video/media/tracks/e;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/tracks/k;->p()Z

    move-result v1

    const-string v2, "isDegraded"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/tracks/e;->u()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->J(Llive/hms/video/media/settings/HMSVideoTrackSettings;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "settings"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackId"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "source"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackDescription"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v1

    const-string v2, "isMute"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 8
    invoke-virtual {p1}, Llive/hms/video/media/tracks/k;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v1, "type"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method private final s(Llive/hms/video/a/g/j/b;)Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/a/g/j/b;->a()I

    move-result p1

    const-string v1, "downlinkQuality"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    :cond_0
    return-object v0
.end method

.method private final u(Llive/hms/video/sdk/models/z/c;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/c;->c()Z

    move-result v1

    const-string v2, "endRoom"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/c;->f()Z

    move-result v1

    const-string v2, "removeOthers"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/c;->d()Z

    move-result v1

    const-string v2, "mute"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/c;->b()Z

    move-result v1

    const-string v2, "changeRoleForce"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/c;->h()Z

    move-result v1

    const-string v2, "unmute"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/c;->e()Z

    move-result v1

    const-string v2, "recording"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 8
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/c;->g()Z

    move-result v1

    const-string v2, "streaming"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 9
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/c;->a()Z

    move-result p1

    const-string v1, "changeRole"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    :cond_0
    return-object v0
.end method

.method private final v(Llive/hms/video/sdk/models/z/d;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/d;->b()Llive/hms/video/sdk/models/z/a;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->k(Llive/hms/video/sdk/models/z/a;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "audio"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/d;->d()Llive/hms/video/sdk/models/z/g;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->G(Llive/hms/video/sdk/models/z/g;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "video"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/d;->c()Llive/hms/video/sdk/models/z/g;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->G(Llive/hms/video/sdk/models/z/g;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "screen"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v1, "videoSimulcastLayers"

    const/4 v2, 0x0

    .line 5
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v1, "screenSimulcastLayers"

    .line 6
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/d;->a()Ljava/util/ArrayList;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/d;->L(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    const-string v1, "allowed"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    :cond_0
    return-object v0
.end method

.method private final w(Llive/hms/video/media/tracks/f;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/tracks/f;->r()Z

    move-result v1

    const-string v2, "isPlaybackAllowed"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackId"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "source"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackDescription"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v1

    const-string v2, "isMute"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/media/tracks/a;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v1, "type"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method private final z(Llive/hms/video/media/tracks/g;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/tracks/g;->p()Z

    move-result v1

    const-string v2, "isDegraded"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/tracks/g;->z()Z

    move-result v1

    const-string v2, "isPlaybackAllowed"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackId"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "source"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackDescription"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v1

    const-string v2, "isMute"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 8
    invoke-virtual {p1}, Llive/hms/video/media/tracks/k;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v1, "type"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method


# virtual methods
.method public final B(Llive/hms/video/sdk/models/p;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/p;->a()Llive/hms/video/sdk/models/l;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/reactnativehmssdk/d;->t(Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "requestedBy"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/p;->b()Llive/hms/video/sdk/models/z/b;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/d;->A(Llive/hms/video/sdk/models/z/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "suggestedRole"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "id"

    .line 4
    invoke-interface {v0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method public final C(Llive/hms/video/sdk/models/q;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->h()Ljava/lang/String;

    move-result-object v1

    const-string v2, "id"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->k()Ljava/lang/String;

    move-result-object v1

    const-string v2, "sessionId"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->e()Ljava/lang/String;

    move-result-object v1

    const-string v2, "name"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v1, 0x0

    const-string v2, "metaData"

    .line 5
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->l()Ljava/lang/Long;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "startedAt"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->a()Llive/hms/video/sdk/models/a;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->e(Llive/hms/video/sdk/models/a;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    const-string v2, "browserRecordingState"

    .line 8
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 9
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->i()Llive/hms/video/sdk/models/r;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->i(Llive/hms/video/sdk/models/r;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    const-string v2, "rtmpHMSRtmpStreamingState"

    .line 10
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 11
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->j()Llive/hms/video/sdk/models/s;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->j(Llive/hms/video/sdk/models/s;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    const-string v2, "serverRecordingState"

    .line 12
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 13
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->c()Llive/hms/video/sdk/models/e;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->h(Llive/hms/video/sdk/models/e;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    const-string v2, "hlsStreamingState"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 14
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->b()Llive/hms/video/sdk/models/v;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->g(Llive/hms/video/sdk/models/v;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    const-string v2, "hlsRecordingState"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 15
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->d()Llive/hms/video/sdk/models/h;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/reactnativehmssdk/d;->p(Llive/hms/video/sdk/models/h;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "localPeer"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 16
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->g()[Llive/hms/video/sdk/models/l;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->a([Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v1

    const-string v2, "peers"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 17
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->f()I

    move-result p1

    const-string v1, "peerCount"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    :cond_0
    return-object v0
.end method

.method public final F(Llive/hms/video/media/tracks/i;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackId"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "source"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "trackDescription"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v1

    const-string v2, "isMute"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v1, "type"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method public final K([Llive/hms/video/media/tracks/i;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_2

    .line 2
    invoke-static {p1}, Lkotlin/u/d/b;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/media/tracks/i;

    .line 3
    instance-of v2, v1, Llive/hms/video/media/tracks/e;

    if-eqz v2, :cond_1

    .line 4
    move-object v2, v1

    check-cast v2, Llive/hms/video/media/tracks/e;

    invoke-direct {p0, v2}, Lcom/reactnativehmssdk/d;->q(Llive/hms/video/media/tracks/e;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "videoTrack"

    invoke-interface {v0, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 5
    :cond_1
    instance-of v2, v1, Llive/hms/video/media/tracks/c;

    if-eqz v2, :cond_0

    .line 6
    check-cast v1, Llive/hms/video/media/tracks/c;

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->o(Llive/hms/video/media/tracks/c;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "audioTrack"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_2
    return-object v0
.end method

.method public final b(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;)",
            "Lcom/facebook/react/bridge/WritableArray;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const-string v1, "createArray()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/sdk/models/z/b;

    .line 3
    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->A(Llive/hms/video/sdk/models/z/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    .line 4
    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final d(Llive/hms/video/error/HMSException;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    if-eqz p1, :cond_0

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->b()I

    move-result v1

    const-string v2, "code"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 3
    invoke-virtual {p1}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "localizedDescription"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "description"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "message"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "name"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "action"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final n(Llive/hms/video/sdk/models/a0/a;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "id"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "createMap()"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/a0/a;->b()Llive/hms/video/sdk/models/l;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/reactnativehmssdk/d;->t(Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "requestedBy"

    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/a0/a;->c()Llive/hms/video/media/tracks/i;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    const-string v3, "trackType"

    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/a0/a;->a()Z

    move-result p1

    const-string v2, "mute"

    invoke-interface {v1, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 5
    invoke-interface {v1, v0, p2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method

.method public final p(Llive/hms/video/sdk/models/h;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v1

    const-string v2, "peerID"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->g()Ljava/lang/String;

    move-result-object v1

    const-string v2, "name"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->l()Z

    move-result v1

    const-string v2, "isLocal"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "customerUserID"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->f()Ljava/lang/String;

    move-result-object v1

    const-string v2, "metadata"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->h()Llive/hms/video/a/g/j/b;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->s(Llive/hms/video/a/g/j/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "networkQuality"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 8
    invoke-virtual {p1}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->l(Llive/hms/video/media/tracks/a;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "audioTrack"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 9
    invoke-virtual {p1}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->H(Llive/hms/video/media/tracks/k;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "videoTrack"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 10
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->e()Llive/hms/video/sdk/models/z/b;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->A(Llive/hms/video/sdk/models/z/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "role"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 11
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->c(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v1

    const-string v2, "auxiliaryTracks"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 12
    invoke-virtual {p1}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->o(Llive/hms/video/media/tracks/c;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "localAudioTrackData"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 13
    invoke-virtual {p1}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/d;->q(Llive/hms/video/media/tracks/e;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "localVideoTrackData"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_0
    return-object v0
.end method

.method public final r(Llive/hms/video/sdk/models/j;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/j;->a()Llive/hms/video/sdk/models/l;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/reactnativehmssdk/d;->t(Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "recipientPeer"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/j;->b()Ljava/util/List;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/reactnativehmssdk/d;->b(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v1

    const-string v2, "recipientRoles"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/j;->c()Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v1, "recipientType"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method public final t(Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v1

    const-string v2, "peerID"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->g()Ljava/lang/String;

    move-result-object v1

    const-string v2, "name"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->l()Z

    move-result v1

    const-string v2, "isLocal"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "customerUserID"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->f()Ljava/lang/String;

    move-result-object v1

    const-string v2, "metadata"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->h()Llive/hms/video/a/g/j/b;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->s(Llive/hms/video/a/g/j/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "networkQuality"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 8
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->b()Llive/hms/video/media/tracks/a;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->l(Llive/hms/video/media/tracks/a;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "audioTrack"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 9
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->k()Llive/hms/video/media/tracks/k;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->H(Llive/hms/video/media/tracks/k;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "videoTrack"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 10
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->e()Llive/hms/video/sdk/models/z/b;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->A(Llive/hms/video/sdk/models/z/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "role"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 11
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/d;->c(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    const-string v1, "auxiliaryTracks"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    :cond_0
    return-object v0
.end method

.method public final x(Llive/hms/video/sdk/models/n;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v1

    const-string v2, "peerID"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->g()Ljava/lang/String;

    move-result-object v1

    const-string v2, "name"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->l()Z

    move-result v1

    const-string v2, "isLocal"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "customerUserID"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->f()Ljava/lang/String;

    move-result-object v1

    const-string v2, "metadata"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->h()Llive/hms/video/a/g/j/b;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->s(Llive/hms/video/a/g/j/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "networkQuality"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 8
    invoke-virtual {p1}, Llive/hms/video/sdk/models/n;->q()Llive/hms/video/media/tracks/f;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->l(Llive/hms/video/media/tracks/a;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "audioTrack"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 9
    invoke-virtual {p1}, Llive/hms/video/sdk/models/n;->r()Llive/hms/video/media/tracks/g;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->H(Llive/hms/video/media/tracks/k;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "videoTrack"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 10
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->e()Llive/hms/video/sdk/models/z/b;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->A(Llive/hms/video/sdk/models/z/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "role"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 11
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->c(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v1

    const-string v2, "auxiliaryTracks"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 12
    invoke-virtual {p1}, Llive/hms/video/sdk/models/n;->q()Llive/hms/video/media/tracks/f;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/d;->w(Llive/hms/video/media/tracks/f;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "remoteAudioTrackData"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 13
    invoke-virtual {p1}, Llive/hms/video/sdk/models/n;->r()Llive/hms/video/media/tracks/g;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/d;->z(Llive/hms/video/media/tracks/g;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "remoteVideoTrackData"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    :cond_0
    return-object v0
.end method

.method public final y([Llive/hms/video/sdk/models/n;)Lcom/facebook/react/bridge/WritableArray;
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const-string v1, "createArray()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-static {p1}, Lkotlin/u/d/b;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/sdk/models/n;

    .line 3
    invoke-virtual {p0, v1}, Lcom/reactnativehmssdk/d;->x(Llive/hms/video/sdk/models/n;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method
