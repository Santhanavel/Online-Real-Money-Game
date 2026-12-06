.class public final Lcom/reactnativehmssdk/e;
.super Ljava/lang/Object;
.source "HMSHelper.kt"


# static fields
.field public static final a:Lcom/reactnativehmssdk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/reactnativehmssdk/e;

    invoke-direct {v0}, Lcom/reactnativehmssdk/e;-><init>()V

    sput-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final c(Landroid/graphics/Bitmap;Lcom/facebook/react/bridge/WritableMap;Lcom/facebook/react/bridge/ReactContext;ILjava/lang/String;I)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    move-object/from16 v4, p4

    const-class v5, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    const-string v6, "$bitmap"

    invoke-static {v0, v6}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "$reactContext"

    invoke-static {v2, v6}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "$sdkId"

    invoke-static {v4, v6}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "captureFrame"

    const-string v7, "captureSurfaceView"

    if-nez p5, :cond_0

    const-string v4, "bitmap: "

    .line 1
    invoke-static {v4, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v7, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    new-instance v4, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v4}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 3
    sget-object v8, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v9, 0x64

    invoke-virtual {v0, v8, v9, v4}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 4
    invoke-virtual {v4}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    const/4 v4, 0x0

    .line 5
    invoke-static {v0, v4}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v0

    const-string v4, "encodeToString(byteArray, Base64.DEFAULT)"

    invoke-static {v0, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "Base64: "

    .line 6
    invoke-static {v4, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v7, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const-string v4, "result"

    .line 7
    invoke-interface {v1, v4, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-virtual {v2, v5}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    .line 9
    invoke-interface {v0, v3, v6, v1}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    goto :goto_1

    .line 10
    :cond_0
    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v8, "copyResult: "

    invoke-static {v8, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {v0}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/reactnativehmssdk/f;

    if-nez v0, :cond_1

    goto :goto_0

    .line 12
    :cond_1
    new-instance v4, Llive/hms/video/error/HMSException;

    const/16 v8, 0x67

    .line 13
    invoke-static/range {p5 .. p5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    .line 14
    invoke-static/range {p5 .. p5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    .line 15
    invoke-static/range {p5 .. p5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v11

    .line 16
    invoke-static/range {p5 .. p5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v12

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0xe0

    const/16 v17, 0x0

    move-object v7, v4

    .line 17
    invoke-direct/range {v7 .. v17}, Llive/hms/video/error/HMSException;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/HashMap;ILkotlin/u/d/g;)V

    .line 18
    invoke-virtual {v0, v4}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    .line 19
    :goto_0
    invoke-static/range {p5 .. p5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    const-string v4, "error"

    invoke-interface {v1, v4, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    invoke-virtual {v2, v5}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    .line 21
    invoke-interface {v0, v3, v6, v1}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :goto_1
    return-void
.end method

.method private final d(Ljava/lang/String;)Llive/hms/video/media/codec/HMSAudioCodec;
    .locals 1

    const-string v0, "opus"

    .line 1
    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 2
    sget-object p1, Llive/hms/video/media/codec/HMSAudioCodec;->OPUS:Llive/hms/video/media/codec/HMSAudioCodec;

    return-object p1

    .line 3
    :cond_0
    sget-object p1, Llive/hms/video/media/codec/HMSAudioCodec;->OPUS:Llive/hms/video/media/codec/HMSAudioCodec;

    return-object p1
.end method

.method private final e(Lcom/facebook/react/bridge/ReadableMap;Z)Llive/hms/video/media/settings/b;
    .locals 2

    .line 1
    new-instance v0, Llive/hms/video/media/settings/b$a;

    invoke-direct {v0}, Llive/hms/video/media/settings/b$a;-><init>()V

    .line 2
    invoke-virtual {v0, p2}, Llive/hms/video/media/settings/b$a;->d(Z)Llive/hms/video/media/settings/b$a;

    if-eqz p1, :cond_0

    const-string p2, "maxBitrate"

    .line 3
    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result p2

    const-string v1, "codec"

    .line 4
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/e;->d(Ljava/lang/String;)Llive/hms/video/media/codec/HMSAudioCodec;

    move-result-object p1

    .line 5
    invoke-virtual {v0, p2}, Llive/hms/video/media/settings/b$a;->c(I)Llive/hms/video/media/settings/b$a;

    .line 6
    invoke-virtual {v0, p1}, Llive/hms/video/media/settings/b$a;->b(Llive/hms/video/media/codec/HMSAudioCodec;)Llive/hms/video/media/settings/b$a;

    .line 7
    :cond_0
    invoke-virtual {v0}, Llive/hms/video/media/settings/b$a;->a()Llive/hms/video/media/settings/b;

    move-result-object p1

    return-object p1
.end method

.method private final f(Ljava/lang/String;)Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;
    .locals 1

    const-string v0, "FRONT"

    .line 1
    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    sget-object p1, Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;->FRONT:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    return-object p1

    :cond_0
    const-string v0, "BACK"

    .line 3
    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 4
    sget-object p1, Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;->BACK:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    return-object p1

    .line 5
    :cond_1
    sget-object p1, Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;->FRONT:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    return-object p1
.end method

.method private final g(Ljava/util/HashMap;)Llive/hms/video/sdk/models/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Llive/hms/video/sdk/models/d;"
        }
    .end annotation

    .line 1
    new-instance v0, Llive/hms/video/sdk/models/d;

    const-string v1, ""

    invoke-direct {v0, v1, v1}, Llive/hms/video/sdk/models/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p1, :cond_2

    const-string v0, "meetingUrl"

    .line 2
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type kotlin.String"

    if-eqz v0, :cond_1

    check-cast v0, Ljava/lang/String;

    const-string v2, "metadata"

    .line 3
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    check-cast p1, Ljava/lang/String;

    .line 4
    new-instance v1, Llive/hms/video/sdk/models/d;

    invoke-direct {v1, v0, p1}, Llive/hms/video/sdk/models/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    move-object v0, v1

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_0
    return-object v0
.end method

.method private final v(Ljava/lang/String;)Llive/hms/video/media/codec/HMSVideoCodec;
    .locals 1

    if-eqz p1, :cond_3

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "H264"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    sget-object p1, Llive/hms/video/media/codec/HMSVideoCodec;->H264:Llive/hms/video/media/codec/HMSVideoCodec;

    return-object p1

    :sswitch_1
    const-string v0, "VP9"

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    sget-object p1, Llive/hms/video/media/codec/HMSVideoCodec;->VP9:Llive/hms/video/media/codec/HMSVideoCodec;

    return-object p1

    :sswitch_2
    const-string v0, "VP8"

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_0

    .line 6
    :cond_2
    sget-object p1, Llive/hms/video/media/codec/HMSVideoCodec;->VP8:Llive/hms/video/media/codec/HMSVideoCodec;

    return-object p1

    .line 7
    :cond_3
    :goto_0
    sget-object p1, Llive/hms/video/media/codec/HMSVideoCodec;->H264:Llive/hms/video/media/codec/HMSVideoCodec;

    return-object p1

    nop

    :sswitch_data_0
    .sparse-switch
        0x14cbe -> :sswitch_2
        0x14cbf -> :sswitch_1
        0x217d28 -> :sswitch_0
    .end sparse-switch
.end method

.method private final w(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/media/settings/f;
    .locals 4

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object v1, v0

    goto :goto_0

    :cond_0
    const-string v1, "width"

    .line 1
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    :goto_0
    if-nez p1, :cond_1

    move-object p1, v0

    goto :goto_1

    :cond_1
    const-string v2, "height"

    .line 2
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    :goto_1
    if-eqz v1, :cond_2

    if-eqz p1, :cond_2

    .line 3
    new-instance v0, Llive/hms/video/media/settings/f;

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    double-to-int v1, v1

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    double-to-int p1, v2

    invoke-direct {v0, v1, p1}, Llive/hms/video/media/settings/f;-><init>(II)V

    :cond_2
    return-object v0
.end method

.method private final x(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/media/settings/HMSVideoTrackSettings;
    .locals 6

    .line 1
    new-instance v0, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    invoke-direct {v0}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;-><init>()V

    if-eqz p1, :cond_1

    const-string v1, "codec"

    .line 2
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/e;->v(Ljava/lang/String;)Llive/hms/video/media/codec/HMSVideoCodec;

    move-result-object v1

    const-string v2, "resolution"

    .line 3
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/reactnativehmssdk/e;->w(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/media/settings/f;

    move-result-object v2

    const-string v3, "maxBitrate"

    .line 4
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v3

    const-string v4, "maxFrameRate"

    .line 5
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v4

    const-string v5, "cameraFacing"

    .line 6
    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/e;->f(Ljava/lang/String;)Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    move-result-object p1

    .line 7
    invoke-virtual {v0, v1}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->c(Llive/hms/video/media/codec/HMSVideoCodec;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 8
    invoke-virtual {v0, p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->b(Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    if-eqz v2, :cond_0

    .line 9
    invoke-virtual {v0, v2}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->f(Llive/hms/video/media/settings/f;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 10
    :cond_0
    invoke-virtual {v0, v3}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->d(I)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 11
    invoke-virtual {v0, v4}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->e(I)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 12
    :cond_1
    invoke-virtual {v0}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->a()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic y(Landroid/graphics/Bitmap;Lcom/facebook/react/bridge/WritableMap;Lcom/facebook/react/bridge/ReactContext;ILjava/lang/String;I)V
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/reactnativehmssdk/e;->c(Landroid/graphics/Bitmap;Lcom/facebook/react/bridge/WritableMap;Lcom/facebook/react/bridge/ReactContext;ILjava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReadableMap;",
            "[",
            "Lkotlin/k<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    const-string v0, "requiredKeys"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    .line 1
    :cond_0
    array-length v1, p2

    const/4 v2, 0x0

    :cond_1
    :goto_0
    if-ge v2, v1, :cond_9

    aget-object v3, p2, v2

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v3}, Lkotlin/k;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v3}, Lkotlin/k;->b()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 2
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_8

    .line 3
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v5

    const v6, -0x6bc5b3cf

    if-eq v5, v6, :cond_6

    const v6, 0x12d3c

    if-eq v5, v6, :cond_4

    const v6, 0x3c98239

    if-eq v5, v6, :cond_2

    goto :goto_0

    :cond_2
    const-string v5, "Array"

    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto :goto_0

    .line 4
    :cond_3
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v3

    if-nez v3, :cond_1

    return v0

    :cond_4
    const-string v5, "Map"

    .line 5
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    goto :goto_0

    .line 6
    :cond_5
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v3

    if-nez v3, :cond_1

    return v0

    :cond_6
    const-string v5, "String"

    .line 7
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    goto :goto_0

    .line 8
    :cond_7
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_1

    :cond_8
    return v0

    :cond_9
    const/4 p1, 0x1

    return p1
.end method

.method public final b(Lorg/webrtc/SurfaceViewRenderer;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;Landroid/content/Context;I)V
    .locals 8

    const-string v0, "surfaceView"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkId"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "requestId"

    if-eqz p3, :cond_0

    const/4 v2, 0x0

    .line 2
    invoke-interface {p3, v2}, Lcom/facebook/react/bridge/ReadableArray;->getInt(I)I

    move-result p3

    invoke-interface {v0, v1, p3}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    goto :goto_0

    :cond_0
    const/4 p3, -0x1

    .line 3
    invoke-interface {v0, v1, p3}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 4
    :goto_0
    check-cast p4, Lcom/facebook/react/bridge/ReactContext;

    .line 5
    :try_start_0
    invoke-virtual {p1}, Landroid/view/SurfaceView;->getWidth()I

    move-result p3

    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHeight()I

    move-result v1

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p3, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p3

    const-string v1, "createBitmap(surfaceView\u2026 Bitmap.Config.ARGB_8888)"

    invoke-static {p3, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v7, Lcom/reactnativehmssdk/a;

    move-object v1, v7

    move-object v2, p3

    move-object v3, v0

    move-object v4, p4

    move v5, p5

    move-object v6, p2

    invoke-direct/range {v1 .. v6}, Lcom/reactnativehmssdk/a;-><init>(Landroid/graphics/Bitmap;Lcom/facebook/react/bridge/WritableMap;Lcom/facebook/react/bridge/ReactContext;ILjava/lang/String;)V

    .line 7
    new-instance v1, Landroid/os/Handler;

    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 8
    invoke-static {p1, p3, v7, v1}, Landroid/view/PixelCopy;->request(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    const-string p3, "error: "

    .line 9
    invoke-static {p3, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    const-string v1, "captureSurfaceView"

    invoke-static {v1, p3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    sget-object p3, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    invoke-virtual {p3}, Lcom/reactnativehmssdk/HMSManager$a;->a()Ljava/util/Map;

    move-result-object p3

    invoke-interface {p3, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/reactnativehmssdk/f;

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    move-object p3, p1

    check-cast p3, Llive/hms/video/error/HMSException;

    invoke-virtual {p2, p3}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    .line 11
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    const-string p2, "error"

    invoke-interface {v0, p2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    const-class p1, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    invoke-virtual {p4, p1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    const-string p2, "captureFrame"

    invoke-interface {p1, p5, p2, v0}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :goto_2
    return-void
.end method

.method public final h(Ljava/util/ArrayList;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/d;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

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

    check-cast v1, Ljava/util/HashMap;

    .line 3
    invoke-direct {p0, v1}, Lcom/reactnativehmssdk/e;->g(Ljava/util/HashMap;)Llive/hms/video/sdk/models/d;

    move-result-object v1

    .line 4
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final i(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/sdk/models/g;
    .locals 6

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    new-array v1, v0, [Lkotlin/k;

    .line 1
    new-instance v2, Lkotlin/k;

    const-string v3, "hlsRecordingConfig"

    const-string v4, "Map"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    invoke-virtual {p0, p1, v1}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 2
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    if-eqz p1, :cond_2

    new-array v1, v0, [Lkotlin/k;

    .line 3
    new-instance v2, Lkotlin/k;

    const-string v3, "singleFilePerLayer"

    const-string v5, "Boolean"

    invoke-direct {v2, v3, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v2, v1, v4

    .line 4
    invoke-virtual {p0, p1, v1}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    new-array v0, v0, [Lkotlin/k;

    .line 6
    new-instance v2, Lkotlin/k;

    const-string v3, "videoOnDemand"

    invoke-direct {v2, v3, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v2, v0, v4

    .line 7
    invoke-virtual {p0, p1, v0}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 8
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v4

    .line 9
    :cond_1
    new-instance p1, Llive/hms/video/sdk/models/g;

    invoke-direct {p1, v1, v4}, Llive/hms/video/sdk/models/g;-><init>(ZZ)V

    return-object p1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public final j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReadableMap;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/reactnativehmssdk/f;",
            ">;)",
            "Lcom/reactnativehmssdk/f;"
        }
    .end annotation

    const-string v0, "credentials"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsCollection"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "id"

    .line 1
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 2
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/reactnativehmssdk/f;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public final k(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/sdk/models/b;
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "credentials"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v2, Llive/hms/video/sdk/models/b;

    const-string v11, "username"

    .line 2
    invoke-interface {v1, v11}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v12, "null cannot be cast to non-null type kotlin.String"

    if-eqz v4, :cond_1e

    const-string v13, "authToken"

    .line 3
    invoke-interface {v1, v13}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_1d

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x1c

    const/4 v10, 0x0

    move-object v3, v2

    .line 4
    invoke-direct/range {v3 .. v10}, Llive/hms/video/sdk/models/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILkotlin/u/d/g;)V

    const/4 v3, 0x3

    new-array v3, v3, [Lkotlin/k;

    .line 5
    new-instance v4, Lkotlin/k;

    const-string v5, "endpoint"

    const-string v6, "String"

    invoke-direct {v4, v5, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v7

    .line 6
    new-instance v4, Lkotlin/k;

    const-string v8, "metadata"

    invoke-direct {v4, v8, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v9, 0x1

    aput-object v4, v3, v9

    .line 7
    new-instance v4, Lkotlin/k;

    const-string v10, "captureNetworkQualityInPreview"

    const-string v14, "Boolean"

    invoke-direct {v4, v10, v14}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v15, 0x2

    aput-object v4, v3, v15

    .line 8
    invoke-virtual {v0, v1, v3}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v3

    if-eqz v3, :cond_4

    .line 9
    invoke-interface {v1, v11}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    if-eqz v17, :cond_3

    .line 10
    invoke-interface {v1, v13}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    if-eqz v18, :cond_2

    .line 11
    invoke-interface {v1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v21

    if-eqz v21, :cond_1

    .line 12
    invoke-interface {v1, v8}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    if-eqz v19, :cond_0

    .line 13
    invoke-interface {v1, v10}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v20

    .line 14
    new-instance v2, Llive/hms/video/sdk/models/b;

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v21}, Llive/hms/video/sdk/models/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    goto/16 :goto_0

    .line 15
    :cond_0
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 16
    :cond_1
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 17
    :cond_2
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 18
    :cond_3
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    new-array v3, v15, [Lkotlin/k;

    .line 19
    new-instance v4, Lkotlin/k;

    invoke-direct {v4, v5, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v7

    new-instance v4, Lkotlin/k;

    invoke-direct {v4, v8, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v9

    .line 20
    invoke-virtual {v0, v1, v3}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v3

    if-eqz v3, :cond_9

    .line 21
    invoke-interface {v1, v11}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    if-eqz v17, :cond_8

    .line 22
    invoke-interface {v1, v13}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    if-eqz v18, :cond_7

    .line 23
    invoke-interface {v1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v21

    if-eqz v21, :cond_6

    .line 24
    invoke-interface {v1, v8}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    if-eqz v19, :cond_5

    .line 25
    new-instance v2, Llive/hms/video/sdk/models/b;

    const/16 v20, 0x0

    const/16 v22, 0x8

    const/16 v23, 0x0

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v23}, Llive/hms/video/sdk/models/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILkotlin/u/d/g;)V

    goto/16 :goto_0

    .line 26
    :cond_5
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 27
    :cond_6
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 28
    :cond_7
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 29
    :cond_8
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_9
    new-array v3, v15, [Lkotlin/k;

    .line 30
    new-instance v4, Lkotlin/k;

    invoke-direct {v4, v5, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v7

    new-instance v4, Lkotlin/k;

    invoke-direct {v4, v10, v14}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v9

    .line 31
    invoke-virtual {v0, v1, v3}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v3

    if-eqz v3, :cond_d

    .line 32
    invoke-interface {v1, v11}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    if-eqz v17, :cond_c

    .line 33
    invoke-interface {v1, v13}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    if-eqz v18, :cond_b

    .line 34
    invoke-interface {v1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v21

    if-eqz v21, :cond_a

    .line 35
    invoke-interface {v1, v10}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v20

    .line 36
    new-instance v2, Llive/hms/video/sdk/models/b;

    const/16 v19, 0x0

    const/16 v22, 0x4

    const/16 v23, 0x0

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v23}, Llive/hms/video/sdk/models/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILkotlin/u/d/g;)V

    goto/16 :goto_0

    .line 37
    :cond_a
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 38
    :cond_b
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 39
    :cond_c
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_d
    new-array v3, v15, [Lkotlin/k;

    .line 40
    new-instance v4, Lkotlin/k;

    invoke-direct {v4, v8, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v7

    new-instance v4, Lkotlin/k;

    invoke-direct {v4, v10, v14}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v9

    .line 41
    invoke-virtual {v0, v1, v3}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v3

    if-eqz v3, :cond_11

    .line 42
    new-instance v2, Llive/hms/video/sdk/models/b;

    .line 43
    invoke-interface {v1, v11}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    if-eqz v16, :cond_10

    .line 44
    invoke-interface {v1, v13}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    if-eqz v17, :cond_f

    .line 45
    invoke-interface {v1, v8}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    if-eqz v18, :cond_e

    .line 46
    invoke-interface {v1, v10}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v19

    const/16 v20, 0x0

    const/16 v21, 0x10

    const/16 v22, 0x0

    move-object v15, v2

    .line 47
    invoke-direct/range {v15 .. v22}, Llive/hms/video/sdk/models/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILkotlin/u/d/g;)V

    goto/16 :goto_0

    .line 48
    :cond_e
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 49
    :cond_f
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 50
    :cond_10
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_11
    new-array v3, v9, [Lkotlin/k;

    .line 51
    new-instance v4, Lkotlin/k;

    invoke-direct {v4, v5, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v7

    invoke-virtual {v0, v1, v3}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v3

    if-eqz v3, :cond_15

    .line 52
    new-instance v2, Llive/hms/video/sdk/models/b;

    .line 53
    invoke-interface {v1, v11}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    if-eqz v16, :cond_14

    .line 54
    invoke-interface {v1, v13}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    if-eqz v17, :cond_13

    const/16 v18, 0x0

    const/16 v19, 0x0

    .line 55
    invoke-interface {v1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v20

    if-eqz v20, :cond_12

    const/16 v21, 0xc

    const/16 v22, 0x0

    move-object v15, v2

    .line 56
    invoke-direct/range {v15 .. v22}, Llive/hms/video/sdk/models/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILkotlin/u/d/g;)V

    goto/16 :goto_0

    .line 57
    :cond_12
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 58
    :cond_13
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 59
    :cond_14
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_15
    new-array v3, v9, [Lkotlin/k;

    .line 60
    new-instance v4, Lkotlin/k;

    invoke-direct {v4, v8, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v7

    invoke-virtual {v0, v1, v3}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v3

    if-eqz v3, :cond_19

    .line 61
    new-instance v2, Llive/hms/video/sdk/models/b;

    .line 62
    invoke-interface {v1, v11}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    if-eqz v16, :cond_18

    .line 63
    invoke-interface {v1, v13}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    if-eqz v17, :cond_17

    .line 64
    invoke-interface {v1, v8}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    if-eqz v18, :cond_16

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x18

    const/16 v22, 0x0

    move-object v15, v2

    .line 65
    invoke-direct/range {v15 .. v22}, Llive/hms/video/sdk/models/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_0

    .line 66
    :cond_16
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 67
    :cond_17
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 68
    :cond_18
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_19
    new-array v3, v9, [Lkotlin/k;

    .line 69
    new-instance v4, Lkotlin/k;

    invoke-direct {v4, v10, v14}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v7

    .line 70
    invoke-virtual {v0, v1, v3}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v3

    if-eqz v3, :cond_1c

    .line 71
    new-instance v2, Llive/hms/video/sdk/models/b;

    .line 72
    invoke-interface {v1, v11}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    if-eqz v15, :cond_1b

    .line 73
    invoke-interface {v1, v13}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    if-eqz v16, :cond_1a

    const/16 v17, 0x0

    .line 74
    invoke-interface {v1, v10}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v18

    const/16 v19, 0x0

    const/16 v20, 0x14

    const/16 v21, 0x0

    move-object v14, v2

    .line 75
    invoke-direct/range {v14 .. v21}, Llive/hms/video/sdk/models/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_0

    .line 76
    :cond_1a
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 77
    :cond_1b
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1c
    :goto_0
    return-object v2

    .line 78
    :cond_1d
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 79
    :cond_1e
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final l(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/sdk/models/l;
    .locals 1

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 1
    sget-object v0, Llive/hms/video/utils/n;->a:Llive/hms/video/utils/n$a;

    invoke-virtual {v0, p1, p2}, Llive/hms/video/utils/n$a;->d(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/sdk/models/l;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final m(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/f;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 1
    sget-object v1, Llive/hms/video/utils/n;->a:Llive/hms/video/utils/n$a;

    invoke-virtual {v1, p1, p2}, Llive/hms/video/utils/n$a;->c(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/a;

    move-result-object p1

    instance-of p2, p1, Llive/hms/video/media/tracks/f;

    if-eqz p2, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/media/tracks/f;

    :cond_0
    return-object v0
.end method

.method public final n(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/sdk/models/n;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 1
    sget-object v1, Llive/hms/video/utils/n;->a:Llive/hms/video/utils/n$a;

    invoke-virtual {v1, p1, p2}, Llive/hms/video/utils/n$a;->d(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/sdk/models/l;

    move-result-object p1

    instance-of p2, p1, Llive/hms/video/sdk/models/n;

    if-eqz p2, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/sdk/models/n;

    :cond_0
    return-object v0
.end method

.method public final o(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/g;
    .locals 2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 1
    sget-object v1, Llive/hms/video/utils/n;->a:Llive/hms/video/utils/n$a;

    invoke-virtual {v1, p1, p2}, Llive/hms/video/utils/n$a;->f(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/k;

    move-result-object p1

    instance-of p2, p1, Llive/hms/video/media/tracks/g;

    if-eqz p2, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/media/tracks/g;

    :cond_0
    return-object v0
.end method

.method public final p(Ljava/lang/String;Ljava/util/List;)Llive/hms/video/sdk/models/z/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;)",
            "Llive/hms/video/sdk/models/z/b;"
        }
    .end annotation

    if-eqz p1, :cond_1

    if-eqz p2, :cond_1

    .line 1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/sdk/models/z/b;

    .line 2
    invoke-virtual {v0}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public final q(Ljava/util/ArrayList;Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;)",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p1, :cond_2

    if-eqz p2, :cond_2

    .line 2
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/sdk/models/z/b;

    .line 3
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 4
    invoke-virtual {v1}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 5
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 6
    :cond_2
    invoke-static {v0}, Lkotlin/collections/m;->a0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final r(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReadableArray;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p1, :cond_1

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->toArrayList()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    check-cast v1, Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type kotlin.String"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    return-object v0
.end method

.method public final s(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/i;
    .locals 1

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 1
    sget-object v0, Llive/hms/video/utils/n;->a:Llive/hms/video/utils/n$a;

    invoke-virtual {v0, p1, p2}, Llive/hms/video/utils/n$a;->e(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/i;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final t(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/media/settings/e;
    .locals 8

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    const/4 v1, 0x1

    new-array v2, v1, [Lkotlin/k;

    .line 1
    new-instance v3, Lkotlin/k;

    const-string v4, "useHardwareEchoCancellation"

    const-string v5, "Boolean"

    invoke-direct {v3, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x0

    aput-object v3, v2, v5

    .line 2
    invoke-virtual {p0, p1, v2}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 3
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    new-array v3, v1, [Lkotlin/k;

    .line 4
    new-instance v4, Lkotlin/k;

    const-string v6, "video"

    const-string v7, "Map"

    invoke-direct {v4, v6, v7}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v5

    invoke-virtual {p0, p1, v3}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 5
    invoke-interface {p1, v6}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v3

    goto :goto_1

    :cond_2
    move-object v3, v0

    :goto_1
    new-array v1, v1, [Lkotlin/k;

    .line 6
    new-instance v4, Lkotlin/k;

    const-string v6, "audio"

    invoke-direct {v4, v6, v7}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v1, v5

    invoke-virtual {p0, p1, v1}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 7
    invoke-interface {p1, v6}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    goto :goto_2

    :cond_3
    move-object p1, v0

    :goto_2
    if-nez v3, :cond_4

    if-nez p1, :cond_4

    if-nez v2, :cond_4

    return-object v0

    .line 8
    :cond_4
    invoke-direct {p0, v3}, Lcom/reactnativehmssdk/e;->x(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v0

    .line 9
    invoke-direct {p0, p1, v2}, Lcom/reactnativehmssdk/e;->e(Lcom/facebook/react/bridge/ReadableMap;Z)Llive/hms/video/media/settings/b;

    move-result-object p1

    .line 10
    new-instance v1, Llive/hms/video/media/settings/e$a;

    invoke-direct {v1}, Llive/hms/video/media/settings/e$a;-><init>()V

    .line 11
    invoke-virtual {v1, p1}, Llive/hms/video/media/settings/e$a;->a(Llive/hms/video/media/settings/b;)Llive/hms/video/media/settings/e$a;

    invoke-virtual {v1, v0}, Llive/hms/video/media/settings/e$a;->c(Llive/hms/video/media/settings/HMSVideoTrackSettings;)Llive/hms/video/media/settings/e$a;

    invoke-virtual {v1}, Llive/hms/video/media/settings/e$a;->b()Llive/hms/video/media/settings/e;

    move-result-object p1

    return-object p1
.end method

.method public final u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReadableMap;",
            "[",
            "Lkotlin/k<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    const-string v0, "requiredKeys"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p1, :cond_0

    const-string p1, "Object_Is_Null"

    return-object p1

    :cond_0
    const/4 v0, 0x0

    .line 1
    array-length v1, p2

    :cond_1
    :goto_0
    if-ge v0, v1, :cond_9

    aget-object v2, p2, v0

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {v2}, Lkotlin/k;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2}, Lkotlin/k;->b()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 2
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_8

    .line 3
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v4

    const v5, -0x6bc5b3cf

    const-string v6, "_Is_Null"

    if-eq v4, v5, :cond_6

    const v5, 0x12d3c

    if-eq v4, v5, :cond_4

    const v5, 0x3c98239

    if-eq v4, v5, :cond_2

    goto :goto_0

    :cond_2
    const-string v4, "Array"

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_0

    .line 4
    :cond_3
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v2

    if-nez v2, :cond_1

    .line 5
    invoke-static {v3, v6}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_4
    const-string v4, "Map"

    .line 6
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_0

    .line 7
    :cond_5
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v2

    if-nez v2, :cond_1

    .line 8
    invoke-static {v3, v6}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_6
    const-string v4, "String"

    .line 9
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_0

    .line 10
    :cond_7
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1

    .line 11
    invoke-static {v3, v6}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_8
    const-string p1, "_Is_Required"

    .line 12
    invoke-static {v3, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_9
    const/4 p1, 0x0

    return-object p1
.end method
