.class Lorg/wonday/orientation/OrientationModule$a;
.super Landroid/view/OrientationEventListener;
.source "OrientationModule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/wonday/orientation/OrientationModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/wonday/orientation/OrientationModule;


# direct methods
.method constructor <init>(Lorg/wonday/orientation/OrientationModule;Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    invoke-direct {p0, p2, p3}, Landroid/view/OrientationEventListener;-><init>(Landroid/content/Context;I)V

    return-void
.end method


# virtual methods
.method public onOrientationChanged(I)V
    .locals 4

    .line 1
    const-class v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "DeviceOrientation changed to "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "ReactNative"

    invoke-static {v2, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    invoke-static {v1}, Lorg/wonday/orientation/OrientationModule;->access$000(Lorg/wonday/orientation/OrientationModule;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, -0x1

    if-ne p1, v3, :cond_0

    const-string v1, "UNKNOWN"

    goto :goto_1

    :cond_0
    const/16 v3, 0x163

    if-gt p1, v3, :cond_4

    const/4 v3, 0x5

    if-ge p1, v3, :cond_1

    goto :goto_0

    :cond_1
    const/16 v3, 0x55

    if-le p1, v3, :cond_2

    const/16 v3, 0x5f

    if-ge p1, v3, :cond_2

    const-string v1, "LANDSCAPE-RIGHT"

    goto :goto_1

    :cond_2
    const/16 v3, 0xaf

    if-le p1, v3, :cond_3

    const/16 v3, 0xb9

    if-ge p1, v3, :cond_3

    const-string v1, "PORTRAIT-UPSIDEDOWN"

    goto :goto_1

    :cond_3
    const/16 v3, 0x109

    if-le p1, v3, :cond_5

    const/16 v3, 0x113

    if-ge p1, v3, :cond_5

    const-string v1, "LANDSCAPE-LEFT"

    goto :goto_1

    :cond_4
    :goto_0
    const-string v1, "PORTRAIT"

    .line 3
    :cond_5
    :goto_1
    iget-object p1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    invoke-static {p1}, Lorg/wonday/orientation/OrientationModule;->access$000(Lorg/wonday/orientation/OrientationModule;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    .line 4
    iget-object p1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    invoke-static {p1, v1}, Lorg/wonday/orientation/OrientationModule;->access$002(Lorg/wonday/orientation/OrientationModule;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v3, "deviceOrientation"

    .line 6
    invoke-interface {p1, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object v1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    iget-object v1, v1, Lorg/wonday/orientation/OrientationModule;->ctx:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->hasActiveCatalystInstance()Z

    move-result v1

    if-eqz v1, :cond_6

    .line 8
    iget-object v1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    iget-object v1, v1, Lorg/wonday/orientation/OrientationModule;->ctx:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 9
    invoke-virtual {v1, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    const-string v3, "deviceOrientationDidChange"

    .line 10
    invoke-interface {v1, v3, p1}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    .line 11
    :cond_6
    iget-object p1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    invoke-static {p1}, Lorg/wonday/orientation/OrientationModule;->access$100(Lorg/wonday/orientation/OrientationModule;)Ljava/lang/String;

    move-result-object p1

    .line 12
    iget-object v1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    invoke-static {v1}, Lorg/wonday/orientation/OrientationModule;->access$200(Lorg/wonday/orientation/OrientationModule;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    .line 13
    iget-object v1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    invoke-static {v1, p1}, Lorg/wonday/orientation/OrientationModule;->access$202(Lorg/wonday/orientation/OrientationModule;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Orientation changed to "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "orientation"

    .line 16
    invoke-interface {v1, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    iget-object p1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    iget-object p1, p1, Lorg/wonday/orientation/OrientationModule;->ctx:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->hasActiveCatalystInstance()Z

    move-result p1

    if-eqz p1, :cond_7

    .line 18
    iget-object p1, p0, Lorg/wonday/orientation/OrientationModule$a;->a:Lorg/wonday/orientation/OrientationModule;

    iget-object p1, p1, Lorg/wonday/orientation/OrientationModule;->ctx:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 19
    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    const-string v0, "orientationDidChange"

    .line 20
    invoke-interface {p1, v0, v1}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_7
    return-void
.end method
