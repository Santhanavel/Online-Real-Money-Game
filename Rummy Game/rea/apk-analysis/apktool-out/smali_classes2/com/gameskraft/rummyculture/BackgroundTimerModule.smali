.class public Lcom/gameskraft/rummyculture/BackgroundTimerModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "BackgroundTimerModule.java"


# instance fields
.field private handler:Landroid/os/Handler;

.field private final listener:Lcom/facebook/react/bridge/LifecycleEventListener;

.field private powerManager:Landroid/os/PowerManager;

.field private reactContext:Lcom/facebook/react/bridge/ReactContext;

.field private runnable:Ljava/lang/Runnable;

.field private wakeLock:Landroid/os/PowerManager$WakeLock;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    new-instance v0, Lcom/gameskraft/rummyculture/BackgroundTimerModule$1;

    invoke-direct {v0, p0}, Lcom/gameskraft/rummyculture/BackgroundTimerModule$1;-><init>(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)V

    iput-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->listener:Lcom/facebook/react/bridge/LifecycleEventListener;

    .line 3
    iput-object p1, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    .line 4
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-string v1, "power"

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/PowerManager;

    iput-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->powerManager:Landroid/os/PowerManager;

    const/4 v1, 0x1

    const-string v2, "rummyculture:bg_wakelock"

    .line 5
    invoke-virtual {v0, v1, v2}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object v0

    iput-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 6
    iget-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->listener:Lcom/facebook/react/bridge/LifecycleEventListener;

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->addLifecycleEventListener(Lcom/facebook/react/bridge/LifecycleEventListener;)V

    return-void
.end method

.method static synthetic access$000(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)Landroid/os/PowerManager$WakeLock;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->wakeLock:Landroid/os/PowerManager$WakeLock;

    return-object p0
.end method

.method static synthetic access$100(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)Lcom/facebook/react/bridge/ReactContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    return-object p0
.end method

.method static synthetic access$200(Lcom/gameskraft/rummyculture/BackgroundTimerModule;Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->sendEvent(Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$300(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$400(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    return-object p0
.end method

.method private sendEvent(Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-class v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 2
    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    const/4 v0, 0x0

    .line 3
    invoke-interface {p1, p2, v0}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public addListener(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNBackgroundTimer"

    return-object v0
.end method

.method public removeListeners(Ljava/lang/Integer;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    return-void
.end method

.method public setTimeout(Ljava/lang/String;D)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 2
    new-instance v1, Lcom/gameskraft/rummyculture/BackgroundTimerModule$3;

    invoke-direct {v1, p0, p1}, Lcom/gameskraft/rummyculture/BackgroundTimerModule$3;-><init>(Lcom/gameskraft/rummyculture/BackgroundTimerModule;Ljava/lang/String;)V

    double-to-long p1, p2

    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public start(I)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->wakeLock:Landroid/os/PowerManager$WakeLock;

    invoke-virtual {p1}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->wakeLock:Landroid/os/PowerManager$WakeLock;

    invoke-virtual {p1}, Landroid/os/PowerManager$WakeLock;->acquire()V

    .line 2
    :cond_0
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->handler:Landroid/os/Handler;

    .line 3
    new-instance p1, Lcom/gameskraft/rummyculture/BackgroundTimerModule$2;

    invoke-direct {p1, p0}, Lcom/gameskraft/rummyculture/BackgroundTimerModule$2;-><init>(Lcom/gameskraft/rummyculture/BackgroundTimerModule;)V

    iput-object p1, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->runnable:Ljava/lang/Runnable;

    .line 4
    iget-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->handler:Landroid/os/Handler;

    invoke-virtual {v0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public stop()V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->wakeLock:Landroid/os/PowerManager$WakeLock;

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->wakeLock:Landroid/os/PowerManager$WakeLock;

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->handler:Landroid/os/Handler;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lcom/gameskraft/rummyculture/BackgroundTimerModule;->runnable:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    :cond_1
    return-void
.end method
