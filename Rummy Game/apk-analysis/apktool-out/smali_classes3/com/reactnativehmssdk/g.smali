.class public final Lcom/reactnativehmssdk/g;
.super Landroid/widget/FrameLayout;
.source "HMSView.kt"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ViewConstructor"
    }
.end annotation


# instance fields
.field private a:Lorg/webrtc/SurfaceViewRenderer;

.field private b:Llive/hms/video/media/tracks/k;

.field private c:Z

.field private d:Ljava/lang/String;

.field private e:Lorg/webrtc/RendererCommon$ScalingType;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance v0, Lorg/webrtc/SurfaceViewRenderer;

    invoke-direct {v0, p1}, Lorg/webrtc/SurfaceViewRenderer;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    const-string p1, "12345"

    .line 3
    iput-object p1, p0, Lcom/reactnativehmssdk/g;->d:Ljava/lang/String;

    .line 4
    sget-object p1, Lorg/webrtc/RendererCommon$ScalingType;->SCALE_ASPECT_FILL:Lorg/webrtc/RendererCommon$ScalingType;

    iput-object p1, p0, Lcom/reactnativehmssdk/g;->e:Lorg/webrtc/RendererCommon$ScalingType;

    .line 5
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string v0, "layout_inflater"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    check-cast p1, Landroid/view/LayoutInflater;

    .line 6
    sget v0, Lcom/reactnativehmssdk/R$layout;->hms_view:I

    invoke-virtual {p1, v0, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    .line 7
    sget v0, Lcom/reactnativehmssdk/R$id;->surfaceView:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    const-string v0, "view.findViewById(R.id.surfaceView)"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lorg/webrtc/SurfaceViewRenderer;

    iput-object p1, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0}, Lorg/webrtc/SurfaceViewRenderer;->setEnableHardwareScaler(Z)V

    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type android.view.LayoutInflater"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final b()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "message"

    const-string v2, "MyMessage"

    .line 2
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_0

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    .line 4
    const-class v2, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/uimanager/events/RCTEventEmitter;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getId()I

    move-result v2

    const-string v3, "topChange"

    invoke-interface {v1, v2, v3, v0}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v1, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    iget-object v2, p0, Lcom/reactnativehmssdk/g;->d:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v4

    const-string v3, "context"

    invoke-static {v4, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getId()I

    move-result v5

    move-object v3, p1

    invoke-virtual/range {v0 .. v5}, Lcom/reactnativehmssdk/e;->b(Lorg/webrtc/SurfaceViewRenderer;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;Landroid/content/Context;I)V

    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/reactnativehmssdk/f;",
            ">;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    const-string v0, "hmsCollection"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 1
    iput-object p1, p0, Lcom/reactnativehmssdk/g;->d:Ljava/lang/String;

    .line 2
    :cond_0
    iget-object p1, p0, Lcom/reactnativehmssdk/g;->d:Ljava/lang/String;

    invoke-interface {p3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/reactnativehmssdk/f;

    const/4 p3, 0x0

    if-nez p1, :cond_1

    move-object p1, p3

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object p1

    :goto_0
    if-eqz p2, :cond_4

    if-eqz p1, :cond_4

    if-eqz p4, :cond_2

    .line 3
    iget-object v0, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    invoke-virtual {p4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p4

    invoke-virtual {v0, p4}, Lorg/webrtc/SurfaceViewRenderer;->setMirror(Z)V

    .line 4
    :cond_2
    invoke-virtual {p1}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    sget-object p3, Llive/hms/video/utils/n;->a:Llive/hms/video/utils/n$a;

    invoke-virtual {p3, p2, p1}, Llive/hms/video/utils/n$a;->f(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/k;

    move-result-object p3

    :goto_1
    iput-object p3, p0, Lcom/reactnativehmssdk/g;->b:Llive/hms/video/media/tracks/k;

    :cond_4
    return-void
.end method

.method public final d(Ljava/lang/String;)V
    .locals 2

    if-eqz p1, :cond_6

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, -0x774996f1

    if-eq v0, v1, :cond_4

    const v1, -0x3c16eaf6

    if-eq v0, v1, :cond_2

    const v1, 0x48625b8a

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "ASPECT_FIT"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    .line 2
    :cond_1
    iget-object p1, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    sget-object v0, Lorg/webrtc/RendererCommon$ScalingType;->SCALE_ASPECT_FIT:Lorg/webrtc/RendererCommon$ScalingType;

    invoke-virtual {p1, v0}, Lorg/webrtc/SurfaceViewRenderer;->setScalingType(Lorg/webrtc/RendererCommon$ScalingType;)V

    .line 3
    sget-object p1, Lorg/webrtc/RendererCommon$ScalingType;->SCALE_ASPECT_FIT:Lorg/webrtc/RendererCommon$ScalingType;

    iput-object p1, p0, Lcom/reactnativehmssdk/g;->e:Lorg/webrtc/RendererCommon$ScalingType;

    return-void

    :cond_2
    const-string v0, "ASPECT_FILL"

    .line 4
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_0

    .line 5
    :cond_3
    iget-object p1, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    sget-object v0, Lorg/webrtc/RendererCommon$ScalingType;->SCALE_ASPECT_FILL:Lorg/webrtc/RendererCommon$ScalingType;

    invoke-virtual {p1, v0}, Lorg/webrtc/SurfaceViewRenderer;->setScalingType(Lorg/webrtc/RendererCommon$ScalingType;)V

    .line 6
    sget-object p1, Lorg/webrtc/RendererCommon$ScalingType;->SCALE_ASPECT_FILL:Lorg/webrtc/RendererCommon$ScalingType;

    iput-object p1, p0, Lcom/reactnativehmssdk/g;->e:Lorg/webrtc/RendererCommon$ScalingType;

    return-void

    :cond_4
    const-string v0, "ASPECT_BALANCED"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    :goto_0
    return-void

    .line 8
    :cond_5
    iget-object p1, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    sget-object v0, Lorg/webrtc/RendererCommon$ScalingType;->SCALE_ASPECT_BALANCED:Lorg/webrtc/RendererCommon$ScalingType;

    invoke-virtual {p1, v0}, Lorg/webrtc/SurfaceViewRenderer;->setScalingType(Lorg/webrtc/RendererCommon$ScalingType;)V

    .line 9
    sget-object p1, Lorg/webrtc/RendererCommon$ScalingType;->SCALE_ASPECT_BALANCED:Lorg/webrtc/RendererCommon$ScalingType;

    iput-object p1, p0, Lcom/reactnativehmssdk/g;->e:Lorg/webrtc/RendererCommon$ScalingType;

    :cond_6
    return-void
.end method

.method public final e(Ljava/lang/Boolean;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v0, p1}, Landroid/view/SurfaceView;->setZOrderMediaOverlay(Z)V

    :cond_0
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 2
    iget-object v0, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    sget-object v1, Llive/hms/video/utils/r;->a:Llive/hms/video/utils/r;

    invoke-virtual {v1}, Llive/hms/video/utils/r;->a()Lorg/webrtc/m0$b;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/webrtc/SurfaceViewRenderer;->d(Lorg/webrtc/m0$b;Lorg/webrtc/RendererCommon$c;)V

    .line 3
    iget-object v0, p0, Lcom/reactnativehmssdk/g;->b:Llive/hms/video/media/tracks/k;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    invoke-virtual {v0, v1}, Llive/hms/video/media/tracks/k;->o(Lorg/webrtc/VideoSink;)V

    .line 4
    :goto_0
    iget-boolean v0, p0, Lcom/reactnativehmssdk/g;->c:Z

    if-nez v0, :cond_2

    .line 5
    iget-object v0, p0, Lcom/reactnativehmssdk/g;->e:Lorg/webrtc/RendererCommon$ScalingType;

    sget-object v1, Lorg/webrtc/RendererCommon$ScalingType;->SCALE_ASPECT_FILL:Lorg/webrtc/RendererCommon$ScalingType;

    if-eq v0, v1, :cond_1

    .line 6
    invoke-direct {p0}, Lcom/reactnativehmssdk/g;->b()V

    :cond_1
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/reactnativehmssdk/g;->c:Z

    :cond_2
    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onDetachedFromWindow()V

    .line 2
    iget-object v0, p0, Lcom/reactnativehmssdk/g;->b:Llive/hms/video/media/tracks/k;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    invoke-virtual {v0, v1}, Llive/hms/video/media/tracks/k;->q(Lorg/webrtc/VideoSink;)V

    .line 3
    :goto_0
    iget-object v0, p0, Lcom/reactnativehmssdk/g;->a:Lorg/webrtc/SurfaceViewRenderer;

    invoke-virtual {v0}, Lorg/webrtc/SurfaceViewRenderer;->i()V

    return-void
.end method
