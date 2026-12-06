.class public Lin/juspay/hypersdkreact/HyperSdkReactModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "HyperSdkReactModule.java"

# interfaces
.implements Lcom/facebook/react/bridge/ActivityEventListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;
    }
.end annotation


# static fields
.field private static final HYPER_EVENT:Ljava/lang/String; = "HyperEvent"

.field private static final SDK_TRACKER_LABEL:Ljava/lang/String; = "hyper_sdk_react"

.field private static final lock:Ljava/lang/Object;

.field private static final requestPermissionsResultDelegate:Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;


# instance fields
.field private hyperServices:Lin/juspay/services/HyperServices;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->lock:Ljava/lang/Object;

    .line 2
    new-instance v0, Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;-><init>(Lin/juspay/hypersdkreact/HyperSdkReactModule$1;)V

    sput-object v0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->requestPermissionsResultDelegate:Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;

    return-void
.end method

.method constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    invoke-virtual {p1, p0}, Lcom/facebook/react/bridge/ReactContext;->addActivityEventListener(Lcom/facebook/react/bridge/ActivityEventListener;)V

    return-void
.end method

.method static synthetic access$100(Lin/juspay/hypersdkreact/HyperSdkReactModule;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    return-object p0
.end method

.method public static onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 2

    .line 1
    sget-object v0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    sget-object v1, Lin/juspay/hypersdkreact/HyperSdkReactModule;->requestPermissionsResultDelegate:Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;

    invoke-virtual {v1, p0, p1, p2}, Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 3
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method


# virtual methods
.method public createHyperServices()V
    .locals 6
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    sget-object v0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    check-cast v1, Landroidx/fragment/app/FragmentActivity;

    if-nez v1, :cond_0

    const-string v1, "hypersdk"

    const-string v2, "error"

    const-string v3, "hyper_sdk_react"

    const-string v4, "createHyperServices"

    const-string v5, "activity is null"

    .line 3
    invoke-static {v1, v2, v3, v4, v5}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    monitor-exit v0

    return-void

    .line 5
    :cond_0
    new-instance v2, Lin/juspay/services/HyperServices;

    invoke-direct {v2, v1}, Lin/juspay/services/HyperServices;-><init>(Landroidx/fragment/app/FragmentActivity;)V

    iput-object v2, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    .line 6
    invoke-virtual {v2}, Lin/juspay/services/HyperServices;->resetActivity()V

    .line 7
    sget-object v1, Lin/juspay/hypersdkreact/HyperSdkReactModule;->requestPermissionsResultDelegate:Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;

    iget-object v2, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    invoke-virtual {v1, v2}, Lin/juspay/hypersdkreact/HyperSdkReactModule$RequestPermissionsResultDelegate;->set(Lin/juspay/services/HyperServices;)V

    .line 8
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public getConstants()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lin/juspay/hypersdkreact/HyperSdkReactModule$1;

    invoke-direct {v0, p0}, Lin/juspay/hypersdkreact/HyperSdkReactModule$1;-><init>(Lin/juspay/hypersdkreact/HyperSdkReactModule;)V

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "HyperSdkReact"

    return-object v0
.end method

.method public initiate(Ljava/lang/String;)V
    .locals 5
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    sget-object v0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    check-cast p1, Landroidx/fragment/app/FragmentActivity;

    if-nez p1, :cond_0

    const-string p1, "hypersdk"

    const-string v1, "error"

    const-string v2, "hyper_sdk_react"

    const-string v3, "initiate"

    const-string v4, "activity is null"

    .line 4
    invoke-static {p1, v1, v2, v3, v4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    .line 6
    :cond_0
    :try_start_2
    iget-object v2, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    if-nez v2, :cond_1

    const-string p1, "hypersdk"

    const-string v1, "error"

    const-string v2, "hyper_sdk_react"

    const-string v3, "initiate"

    const-string v4, "hyperServices is null"

    .line 7
    invoke-static {p1, v1, v2, v3, v4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 8
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    return-void

    .line 9
    :cond_1
    :try_start_4
    iget-object v2, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    new-instance v3, Lin/juspay/hypersdkreact/HyperSdkReactModule$2;

    invoke-direct {v3, p0}, Lin/juspay/hypersdkreact/HyperSdkReactModule$2;-><init>(Lin/juspay/hypersdkreact/HyperSdkReactModule;)V

    invoke-virtual {v2, p1, v1, v3}, Lin/juspay/services/HyperServices;->initiate(Landroidx/fragment/app/FragmentActivity;Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception p1

    .line 10
    :try_start_5
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    .line 11
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public isInitialised(Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    sget-object v0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    .line 3
    :try_start_1
    iget-object v1, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    invoke-virtual {v1}, Lin/juspay/services/HyperServices;->isInitialised()Z

    move-result v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    move-exception v1

    .line 4
    :try_start_2
    invoke-virtual {v1}, Ljava/lang/Exception;->printStackTrace()V

    :cond_0
    const/4 v1, 0x0

    .line 5
    :goto_0
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    .line 7
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method

.method public isNull()Z
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
        isBlockingSynchronousMethod = true
    .end annotation

    .line 1
    iget-object v0, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public onActivityResult(Landroid/app/Activity;IILandroid/content/Intent;)V
    .locals 2

    .line 1
    sget-object p1, Lin/juspay/hypersdkreact/HyperSdkReactModule;->lock:Ljava/lang/Object;

    monitor-enter p1

    .line 2
    :try_start_0
    iget-object v0, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    if-nez v0, :cond_0

    const-string p2, "hypersdk"

    const-string p3, "error"

    const-string p4, "hyper_sdk_react"

    const-string v0, "onActivityResult"

    const-string v1, "hyperServices is null"

    .line 3
    invoke-static {p2, p3, p4, v0, v1}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    monitor-exit p1

    return-void

    .line 5
    :cond_0
    iget-object v0, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    invoke-virtual {v0, p2, p3, p4}, Lin/juspay/services/HyperServices;->onActivityResult(IILandroid/content/Intent;)V

    .line 6
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public onBackPressed()Z
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
        isBlockingSynchronousMethod = true
    .end annotation

    .line 1
    sget-object v0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    invoke-virtual {v1}, Lin/juspay/services/HyperServices;->onBackPressed()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    monitor-exit v0

    return v1

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 0

    return-void
.end method

.method public preFetch(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p1

    invoke-static {p1, v0}, Lin/juspay/services/HyperServices;->preFetch(Landroid/content/Context;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 3
    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public process(Ljava/lang/String;)V
    .locals 5
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    sget-object v0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    check-cast p1, Landroidx/fragment/app/FragmentActivity;

    if-nez p1, :cond_0

    const-string p1, "hypersdk"

    const-string v1, "error"

    const-string v2, "hyper_sdk_react"

    const-string v3, "initiate"

    const-string v4, "activity is null"

    .line 4
    invoke-static {p1, v1, v2, v3, v4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    .line 6
    :cond_0
    :try_start_2
    iget-object v2, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    if-nez v2, :cond_1

    const-string p1, "hypersdk"

    const-string v1, "error"

    const-string v2, "hyper_sdk_react"

    const-string v3, "initiate"

    const-string v4, "hyperServices is null"

    .line 7
    invoke-static {p1, v1, v2, v3, v4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 8
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    return-void

    .line 9
    :cond_1
    :try_start_4
    iget-object v2, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    invoke-virtual {v2, p1, v1}, Lin/juspay/services/HyperServices;->process(Landroidx/fragment/app/FragmentActivity;Lorg/json/JSONObject;)V
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception p1

    .line 10
    :try_start_5
    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V

    .line 11
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    throw p1
.end method

.method public terminate()V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    sget-object v0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    if-eqz v1, :cond_0

    .line 3
    iget-object v1, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    invoke-virtual {v1}, Lin/juspay/services/HyperServices;->terminate()V

    :cond_0
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule;->hyperServices:Lin/juspay/services/HyperServices;

    .line 5
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
