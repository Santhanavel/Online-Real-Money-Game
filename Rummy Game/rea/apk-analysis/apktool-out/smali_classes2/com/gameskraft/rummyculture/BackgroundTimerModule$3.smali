.class Lcom/gameskraft/rummyculture/BackgroundTimerModule$3;
.super Ljava/lang/Object;
.source "BackgroundTimerModule.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gameskraft/rummyculture/BackgroundTimerModule;->setTimeout(Ljava/lang/String;D)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gameskraft/rummyculture/BackgroundTimerModule;

.field final synthetic val$id:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/gameskraft/rummyculture/BackgroundTimerModule;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule$3;->this$0:Lcom/gameskraft/rummyculture/BackgroundTimerModule;

    iput-object p2, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule$3;->val$id:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule$3;->this$0:Lcom/gameskraft/rummyculture/BackgroundTimerModule;

    invoke-static {v0}, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->access$300(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->hasActiveCatalystInstance()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule$3;->this$0:Lcom/gameskraft/rummyculture/BackgroundTimerModule;

    invoke-static {v0}, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->access$400(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 3
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    iget-object v1, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule$3;->val$id:Ljava/lang/String;

    const-string v2, "backgroundTimer.timeout"

    .line 4
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
