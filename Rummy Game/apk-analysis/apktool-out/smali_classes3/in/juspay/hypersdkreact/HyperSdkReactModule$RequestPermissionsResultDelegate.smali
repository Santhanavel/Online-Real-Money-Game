.class Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;
.super Ljava/lang/Object;
.source "HyperSdkReactModule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lin/juspay/hypersdkreact/HyperSdkReactModule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "RequestPermissionsResultDelegate"
.end annotation


# instance fields
.field private hyperServicesHolder:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lin/juspay/services/HyperServices;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/ref/WeakReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;->hyperServicesHolder:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method synthetic constructor <init>(Lin/juspay/hypersdkreact/HyperSdkReactModule$1;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;-><init>()V

    return-void
.end method


# virtual methods
.method onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;->hyperServicesHolder:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lin/juspay/services/HyperServices;

    if-nez v0, :cond_0

    const-string p1, "hypersdk"

    const-string p2, "error"

    const-string p3, "hyper_sdk_react"

    const-string v0, "onRequestPermissionsResult"

    const-string v1, "hyperServices is null"

    .line 2
    invoke-static {p1, p2, p3, v0, v1}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    .line 3
    :cond_0
    invoke-virtual {v0, p1, p2, p3}, Lin/juspay/services/HyperServices;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    return-void
.end method

.method declared-synchronized set(Lin/juspay/services/HyperServices;)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;->hyperServicesHolder:Ljava/lang/ref/WeakReference;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
