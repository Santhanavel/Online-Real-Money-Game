.class public Lin/juspay/services/HyperServices;
.super Ljava/lang/Object;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lin/juspay/services/HyperServices$a;
    }
.end annotation


# static fields
.field private static final CRASHED:Ljava/lang/String; = "CRASHED"

.field private static final LOG_TAG:Ljava/lang/String; = "HyperServices"

.field private static final REQUEST_ID:Ljava/lang/String; = "requestId"

.field private static duiInterface:Lin/juspay/hypersdk/core/DuiInterface;

.field private static preFetchJuspayServices:Lin/juspay/hypersdk/core/JuspayServices;

.field private static prefetchBundleParams:Lorg/json/JSONObject;


# instance fields
.field private activeTag:Ljava/lang/String;

.field protected activity:Landroidx/fragment/app/FragmentActivity;

.field private activityIds:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/fragment/app/FragmentActivity;",
            ">;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private activityLaunchDelegate:Lin/juspay/hypersdk/ui/ActivityLaunchDelegate;

.field protected container:Landroid/view/ViewGroup;

.field private currentActivityId:Ljava/lang/String;

.field protected fragment:Lin/juspay/hypersdk/HyperFragment;

.field private fragmentAttachFailed:Z

.field private final fragmentTag:Ljava/lang/String;

.field private hyperExceptionHandler:Lin/juspay/services/HyperServices$a;

.field private initiateCalled:Z

.field protected isDUIReady:Z

.field protected jpConsumingBackPress:Z

.field protected merchantCallback:Lin/juspay/hypersdk/ui/HyperPaymentsCallback;

.field private final queue:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field private requestId:Ljava/lang/String;

.field private requestPermissionDelegate:Lin/juspay/hypersdk/ui/RequestPermissionDelegate;

.field private webViewConfigurationCallback:Lin/juspay/hypersdk/core/JuspayWebViewConfigurationCallback;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    iput-object v0, p0, Lin/juspay/services/HyperServices;->queue:Ljava/util/Queue;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lin/juspay/services/HyperServices;->fragmentTag:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lin/juspay/hypersdk/core/JuspayCoreLib;->setApplicationContext(Landroid/content/Context;)V

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lin/juspay/services/HyperServices;->activityIds:Ljava/util/HashMap;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/FragmentActivity;)V
    .locals 4
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-direct {p0, p1, v0}, Lin/juspay/services/HyperServices;-><init>(Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;)V

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v0, "hypersdk"

    const-string v1, "info"

    const-string v2, "hyper_service"

    const-string v3, "view_group"

    invoke-static {v0, v1, v2, v3, p1}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;)V
    .locals 3
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    invoke-direct {p0, p1}, Lin/juspay/services/HyperServices;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    iput-object p2, p0, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    const/4 p2, 0x0

    iput-object p2, p0, Lin/juspay/services/HyperServices;->activeTag:Ljava/lang/String;

    const/4 p2, 0x0

    iput-boolean p2, p0, Lin/juspay/services/HyperServices;->jpConsumingBackPress:Z

    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, Lin/juspay/services/HyperServices;->activityIds:Ljava/util/HashMap;

    invoke-direct {p0, p1}, Lin/juspay/services/HyperServices;->getIdForActivity(Landroidx/fragment/app/FragmentActivity;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lin/juspay/services/HyperServices;->currentActivityId:Ljava/lang/String;

    new-instance p1, Lin/juspay/services/HyperServices$a;

    invoke-direct {p1, p0}, Lin/juspay/services/HyperServices$a;-><init>(Lin/juspay/services/HyperServices;)V

    iput-object p1, p0, Lin/juspay/services/HyperServices;->hyperExceptionHandler:Lin/juspay/services/HyperServices$a;

    const-string p1, "hypersdk"

    const-string p2, "info"

    const-string v0, "hyper_service"

    const-string v1, "sdk_create"

    const-string v2, "success"

    invoke-static {p1, p2, v0, v1, v2}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method static synthetic access$000(Lin/juspay/services/HyperServices;Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lin/juspay/services/HyperServices;->createAndSetupFragment(Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V

    return-void
.end method

.method static synthetic access$100(Lin/juspay/services/HyperServices;)Z
    .locals 0

    iget-boolean p0, p0, Lin/juspay/services/HyperServices;->initiateCalled:Z

    return p0
.end method

.method static synthetic access$1000(Lin/juspay/services/HyperServices;Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lin/juspay/services/HyperServices;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void
.end method

.method static synthetic access$200(Lin/juspay/services/HyperServices;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lin/juspay/services/HyperServices;->logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method static synthetic access$300(Lin/juspay/services/HyperServices;)V
    .locals 0

    invoke-direct {p0}, Lin/juspay/services/HyperServices;->removeFragment()V

    return-void
.end method

.method static synthetic access$402(Lin/juspay/services/HyperServices;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lin/juspay/services/HyperServices;->currentActivityId:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$500(Lin/juspay/services/HyperServices;Landroidx/fragment/app/FragmentActivity;)Ljava/lang/String;
    .locals 0

    invoke-direct {p0, p1}, Lin/juspay/services/HyperServices;->getIdForActivity(Landroidx/fragment/app/FragmentActivity;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$600(Lin/juspay/services/HyperServices;)V
    .locals 0

    invoke-direct {p0}, Lin/juspay/services/HyperServices;->addFragment()V

    return-void
.end method

.method static synthetic access$700(Lin/juspay/services/HyperServices;Lorg/json/JSONObject;)V
    .locals 0

    invoke-direct {p0, p1}, Lin/juspay/services/HyperServices;->doProcess(Lorg/json/JSONObject;)V

    return-void
.end method

.method static synthetic access$802(Lin/juspay/services/HyperServices;Z)Z
    .locals 0

    iput-boolean p1, p0, Lin/juspay/services/HyperServices;->fragmentAttachFailed:Z

    return p1
.end method

.method static synthetic access$902(Lin/juspay/services/HyperServices;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lin/juspay/services/HyperServices;->activeTag:Ljava/lang/String;

    return-object p1
.end method

.method private addFragment()V
    .locals 3

    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/m;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/m;->m()Landroidx/fragment/app/w;

    move-result-object v0

    iget-object v1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    iget-object v2, p0, Lin/juspay/services/HyperServices;->fragmentTag:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroidx/fragment/app/w;->e(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Landroidx/fragment/app/w;

    invoke-virtual {v0}, Landroidx/fragment/app/w;->k()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x14

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    if-eqz v0, :cond_0

    new-instance v1, Lin/juspay/services/HyperServices$5;

    invoke-direct {v1, p0}, Lin/juspay/services/HyperServices$5;-><init>(Lin/juspay/services/HyperServices;)V

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    :cond_0
    return-void
.end method

.method private declared-synchronized addToQueue(Lorg/json/JSONObject;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lin/juspay/services/HyperServices;->queue:Ljava/util/Queue;

    invoke-interface {v0, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method private createAndSetupFragment(Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V
    .locals 6

    iput-object p2, p0, Lin/juspay/services/HyperServices;->merchantCallback:Lin/juspay/hypersdk/ui/HyperPaymentsCallback;

    invoke-virtual {p0}, Lin/juspay/services/HyperServices;->createFragment()Lin/juspay/hypersdk/HyperFragment;

    move-result-object p2

    iput-object p2, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    invoke-virtual {p0, p1}, Lin/juspay/services/HyperServices;->configureFragment(Lorg/json/JSONObject;)V

    iget-object p1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    new-instance p2, Lin/juspay/services/HyperServices$2;

    invoke-direct {p2, p0}, Lin/juspay/services/HyperServices$2;-><init>(Lin/juspay/services/HyperServices;)V

    invoke-virtual {p1, p2}, Lin/juspay/hypersdk/HyperFragment;->setCallback(Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V

    :try_start_0
    invoke-direct {p0}, Lin/juspay/services/HyperServices;->addFragment()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v5

    const/4 p1, 0x1

    iput-boolean p1, p0, Lin/juspay/services/HyperServices;->fragmentAttachFailed:Z

    const-string v0, "HyperServices"

    const-string v1, "lifecycle"

    const-string v2, "hypersdk"

    const-string v3, "initiate"

    const-string v4, "Failed to attach HyperFragment to activity"

    invoke-static/range {v0 .. v5}, Lin/juspay/hypersdk/core/SdkTracker;->trackAndLogBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method private static createJuspayService(Landroid/content/Context;Landroid/widget/FrameLayout;)Lin/juspay/hypersdk/core/JuspayServices;
    .locals 7

    new-instance v6, Lin/juspay/hypersdk/core/JuspayServices;

    const-string v0, "file:///android_asset/base.html"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v5

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, v6

    move-object v1, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v5}, Lin/juspay/hypersdk/core/JuspayServices;-><init>(Landroid/content/Context;Lin/juspay/mystique/ErrorCallback;ZLandroid/widget/FrameLayout;[Ljava/lang/String;)V

    return-object v6
.end method

.method private declared-synchronized doProcess(Lorg/json/JSONObject;)V
    .locals 4

    monitor-enter p0

    :try_start_0
    const-string v0, "info"

    const-string v1, "process"

    const-string v2, "started"

    invoke-direct {p0, v0, v1, v2, p1}, Lin/juspay/services/HyperServices;->logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "payload"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "merchant_root_view"

    iget-object v2, p0, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    invoke-virtual {v2}, Landroid/view/ViewGroup;->getId()I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "merchant_keyboard_mode"

    iget-object v2, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v2

    iget v2, v2, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "processStartedTime"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v1, "currentActivityId"

    iget-object v2, p0, Lin/juspay/services/HyperServices;->currentActivityId:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "payload"

    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    invoke-virtual {v1, v0}, Lin/juspay/hypersdk/HyperFragment;->setUpMerchantFragments(Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :catch_0
    move-exception v0

    :try_start_1
    invoke-virtual {v0}, Lorg/json/JSONException;->printStackTrace()V

    :cond_0
    :goto_0
    const-string v0, "requestId"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string p1, "error"

    const-string v0, "process"

    const-string v1, "request_id_present"

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {p0, p1, v0, v1, v2}, Lin/juspay/services/HyperServices;->logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    :try_start_2
    const-string v0, "requestId"

    const-string v1, "process"

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lin/juspay/services/HyperServices;->requestId:Ljava/lang/String;

    invoke-static {}, Lin/juspay/hypersdk/core/JuspayCoreLib;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lin/juspay/hypersdk/utils/IntegrationUtils;->getAppName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "CRASHED"

    invoke-static {v0, v1, v2}, Lin/juspay/hypersdk/data/KeyValueStore;->contains(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {v0}, Lin/juspay/hypersdk/utils/IntegrationUtils;->getAppName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "CRASHED"

    const/4 v3, 0x1

    invoke-static {v0, v1, v2, v3}, Lin/juspay/hypersdk/data/KeyValueStore;->remove(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-static {v0, p1}, Lin/juspay/services/a;->a(Landroid/content/Context;Lorg/json/JSONObject;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v0, "JP_016"

    const-string v1, "Some error occurred in Juspay Safe Mode"

    invoke-direct {p0, p1, v0, v1}, Lin/juspay/services/HyperServices;->startSafeModeSDK(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :cond_2
    :try_start_3
    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->isDUIReady:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    const-string v1, "process"

    invoke-virtual {v0, v1, p1}, Lin/juspay/hypersdk/HyperFragment;->onMerchantEvent(Ljava/lang/String;Lorg/json/JSONObject;)Z

    iget-object p1, p0, Lin/juspay/services/HyperServices;->requestId:Ljava/lang/String;

    iput-object p1, p0, Lin/juspay/services/HyperServices;->activeTag:Ljava/lang/String;

    goto :goto_1

    :cond_3
    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->fragmentAttachFailed:Z

    if-eqz v0, :cond_4

    const-string v0, "JP500"

    const-string v1, "Fragment null or not attached"

    invoke-direct {p0, p1, v0, v1}, Lin/juspay/services/HyperServices;->startSafeModeSDK(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "error"

    const-string v0, "process"

    const-string v1, "fragment_not_attached"

    const-string v2, "There\'s a problem with attaching fragment"

    invoke-direct {p0, p1, v0, v1, v2}, Lin/juspay/services/HyperServices;->logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_4
    invoke-direct {p0, p1}, Lin/juspay/services/HyperServices;->addToQueue(Lorg/json/JSONObject;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_1
    monitor-exit p0

    return-void

    :goto_2
    monitor-exit p0

    throw p1
.end method

.method public static exitPreFetch(Landroidx/fragment/app/FragmentActivity;)V
    .locals 4

    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v0, "hypersdk"

    const-string v1, "info"

    const-string v2, "prefetch"

    const-string v3, "begin_exitPreFetch"

    invoke-static {v0, v1, v2, v3, p0}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    sget-object p0, Lin/juspay/services/HyperServices;->preFetchJuspayServices:Lin/juspay/hypersdk/core/JuspayServices;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lin/juspay/hypersdk/core/JuspayServices;->destroy()V

    goto :goto_0

    :cond_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v3, "juspayServices_is_null"

    invoke-static {v0, v1, v2, v3, p0}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v3, "completed"

    invoke-static {v0, v1, v2, v3, p0}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method protected static exitSDK(Lin/juspay/hypersdk/ui/HyperPaymentsCallback;ZLjava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;)V
    .locals 7

    const-string v4, "process_result"

    move-object v0, p0

    move v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p4

    move-object v6, p5

    invoke-static/range {v0 .. v6}, Lin/juspay/services/HyperServices;->notifyMerchant(Lin/juspay/hypersdk/ui/HyperPaymentsCallback;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    return-void
.end method

.method private getIdForActivity(Landroidx/fragment/app/FragmentActivity;)Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lin/juspay/services/HyperServices;->activityIds:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/fragment/app/FragmentActivity;

    if-ne v2, p1, :cond_0

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1

    :cond_1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lin/juspay/services/HyperServices;->activityIds:Ljava/util/HashMap;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method private logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 8

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    const-string v1, "hypersdk"

    if-nez v0, :cond_0

    invoke-static {v1, p1, p2, p3, p4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-virtual {v0}, Lin/juspay/hypersdk/HyperFragment;->getJuspayServices()Lin/juspay/hypersdk/core/JuspayServices;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lin/juspay/hypersdk/core/JuspayServices;->getSdkTracker()Lin/juspay/hypersdk/core/SdkTracker;

    move-result-object v0

    :goto_0
    move-object v2, v0

    if-eqz v2, :cond_2

    const-string v3, "hypersdk"

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    move-object v7, p4

    invoke-virtual/range {v2 .. v7}, Lin/juspay/hypersdk/core/SdkTracker;->trackLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {v1, p1, p2, p3, p4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_1
    return-void
.end method

.method private logSafeExceptions(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 9

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    const-string v1, "lifecycle"

    if-nez v0, :cond_0

    invoke-static {v1, p1, p2, p3, p4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_0
    invoke-virtual {v0}, Lin/juspay/hypersdk/HyperFragment;->getJuspayServices()Lin/juspay/hypersdk/core/JuspayServices;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lin/juspay/hypersdk/core/JuspayServices;->getSdkTracker()Lin/juspay/hypersdk/core/SdkTracker;

    move-result-object v0

    :goto_0
    move-object v2, v0

    if-eqz v2, :cond_2

    const-string v3, "HyperServices"

    const-string v4, "lifecycle"

    move-object v5, p1

    move-object v6, p2

    move-object v7, p3

    move-object v8, p4

    invoke-virtual/range {v2 .. v8}, Lin/juspay/hypersdk/core/SdkTracker;->trackAndLogException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_2
    invoke-static {v1, p1, p2, p3, p4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    return-void
.end method

.method private static notifyMerchant(Lin/juspay/hypersdk/ui/HyperPaymentsCallback;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;)V
    .locals 4

    const-string v0, "requestId"

    const-string v1, "service"

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    const-string v3, ""

    invoke-virtual {p5, v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {p5, v1, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p5

    invoke-virtual {v2, v1, p5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p5, "error"

    invoke-virtual {v2, p5, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string p1, "errorCode"

    invoke-virtual {v2, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "errorMessage"

    invoke-virtual {v2, p1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "event"

    invoke-virtual {v2, p1, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "payload"

    if-nez p6, :cond_0

    new-instance p6, Lorg/json/JSONObject;

    invoke-direct {p6}, Lorg/json/JSONObject;-><init>()V

    :cond_0
    invoke-virtual {v2, p1, p6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance p1, Lin/juspay/hypersdk/data/JuspayResponseHandlerDummyImpl;

    invoke-direct {p1}, Lin/juspay/hypersdk/data/JuspayResponseHandlerDummyImpl;-><init>()V

    invoke-interface {p0, v2, p1}, Lin/juspay/hypersdk/ui/HyperPaymentsCallback;->onEvent(Lorg/json/JSONObject;Lin/juspay/hypersdk/data/JuspayResponseHandler;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    move-object p6, p0

    const-string p1, "HyperServices"

    const-string p2, "action"

    const-string p3, "system"

    const-string p4, "exit_sdk_error"

    const-string p5, "Error while sending response to merchant"

    invoke-static/range {p1 .. p6}, Lin/juspay/hypersdk/core/SdkTracker;->trackAndLogBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method private notifyMerchant(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 7

    iget-object v0, p0, Lin/juspay/services/HyperServices;->merchantCallback:Lin/juspay/hypersdk/ui/HyperPaymentsCallback;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    const/4 v6, 0x0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-static/range {v0 .. v6}, Lin/juspay/services/HyperServices;->notifyMerchant(Lin/juspay/hypersdk/ui/HyperPaymentsCallback;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    :cond_0
    return-void
.end method

.method public static preFetch(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    const-string v0, "hypersdk"

    const-string v1, "info"

    const-string v2, "prefetch"

    const-string v3, "client_id"

    invoke-static {v0, v1, v2, v3, p1}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    const-string v1, "service"

    const-string v2, "in.juspay.hyperpay"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "payload"

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "clientId"

    invoke-virtual {v2, v3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v1, "HyperServices"

    const-string v2, "Error writing to JSON"

    invoke-static {v1, v2, p1}, Lin/juspay/hypersdk/core/JuspayLogger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    invoke-static {p0, v0}, Lin/juspay/services/HyperServices;->preFetch(Landroid/content/Context;Lorg/json/JSONObject;)V

    return-void
.end method

.method public static preFetch(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 6
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lin/juspay/hypersdk/core/JuspayCoreLib;->setApplicationContext(Landroid/content/Context;)V

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-eq v0, v1, :cond_0

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, Lin/juspay/services/HyperServices$1;

    invoke-direct {v1, p0, p1}, Lin/juspay/services/HyperServices$1;-><init>(Landroid/content/Context;Lorg/json/JSONObject;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :cond_0
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x13

    if-gt v0, v1, :cond_1

    const-string p0, "hypersdk"

    const-string p1, "info"

    const-string v0, "prefetch"

    const-string v1, "skipping_prefetch"

    const-string v2, "app is running on KitKat"

    invoke-static {p0, p1, v0, v1, v2}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_1
    const-string v0, "pre_fetch"

    const-string v1, "true"

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "use_local_assets"

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    sget v2, Lin/juspay/hypersdk/R$bool;->use_local_assets:I

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v1

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    sput-object p1, Lin/juspay/services/HyperServices;->prefetchBundleParams:Lorg/json/JSONObject;

    const/4 v0, 0x0

    invoke-static {p0, v0}, Lin/juspay/services/HyperServices;->createJuspayService(Landroid/content/Context;Landroid/widget/FrameLayout;)Lin/juspay/hypersdk/core/JuspayServices;

    move-result-object v1

    sput-object v1, Lin/juspay/services/HyperServices;->preFetchJuspayServices:Lin/juspay/hypersdk/core/JuspayServices;

    invoke-virtual {v1, p1}, Lin/juspay/hypersdk/core/JuspayServices;->start(Lorg/json/JSONObject;)V

    sget-object v1, Lin/juspay/services/HyperServices;->preFetchJuspayServices:Lin/juspay/hypersdk/core/JuspayServices;

    invoke-static {p0, v1}, Lin/juspay/hypersdk/HyperFragment;->firstTimeSetup(Landroid/content/Context;Lin/juspay/hypersdk/core/JuspayServices;)V

    sget-object v1, Lin/juspay/services/HyperServices;->preFetchJuspayServices:Lin/juspay/hypersdk/core/JuspayServices;

    invoke-static {p0, p1, v1}, Lin/juspay/hypersdk/HyperFragment;->prefetchBootLoaderFile(Landroid/content/Context;Lorg/json/JSONObject;Lin/juspay/hypersdk/core/JuspayServices;)V

    sget-object p0, Lin/juspay/services/HyperServices;->preFetchJuspayServices:Lin/juspay/hypersdk/core/JuspayServices;

    invoke-virtual {p0}, Lin/juspay/hypersdk/core/JuspayServices;->getDynamicUI()Lin/juspay/mystique/DynamicUI;

    move-result-object p0

    new-instance p1, Lin/juspay/hypersdk/core/JBridge;

    sget-object v1, Lin/juspay/services/HyperServices;->preFetchJuspayServices:Lin/juspay/hypersdk/core/JuspayServices;

    invoke-direct {p1, v1, v0, v0}, Lin/juspay/hypersdk/core/JBridge;-><init>(Lin/juspay/hypersdk/core/JuspayServices;Landroid/app/Activity;Lin/juspay/hypersdk/HyperFragment;)V

    sput-object p1, Lin/juspay/services/HyperServices;->duiInterface:Lin/juspay/hypersdk/core/DuiInterface;

    const-string v0, "JBridge"

    invoke-virtual {p0, p1, v0}, Lin/juspay/mystique/DynamicUI;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "file:///android_asset/base.html"

    invoke-virtual {p0, p1}, Lin/juspay/mystique/DynamicUI;->loadURL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    move-object v5, p0

    const-string v0, "HyperServices"

    const-string v1, "lifecycle"

    const-string v2, "hypersdk"

    const-string v3, "prefetch"

    const-string v4, "Exception happened in PREFETCH"

    invoke-static/range {v0 .. v5}, Lin/juspay/hypersdk/core/SdkTracker;->trackAndLogBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public static preFetch(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V
    .locals 4
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    const-string v0, "hypersdk"

    const-string v1, "info"

    const-string v2, "prefetch"

    const-string v3, "client_id"

    invoke-static {v0, v1, v2, v3, p1}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    const-string v1, "service"

    const-string v2, "in.juspay.hyperpay"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "payload"

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    const-string v3, "clientId"

    invoke-virtual {v2, v3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v1, "HyperServices"

    const-string v2, "Error writing to JSON"

    invoke-static {v1, v2, p1}, Lin/juspay/hypersdk/core/JuspayLogger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    invoke-static {p0, v0}, Lin/juspay/services/HyperServices;->preFetch(Landroidx/fragment/app/FragmentActivity;Lorg/json/JSONObject;)V

    return-void
.end method

.method public static preFetch(Landroidx/fragment/app/FragmentActivity;Lorg/json/JSONObject;)V
    .locals 0
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-static {p0, p1}, Lin/juspay/services/HyperServices;->preFetch(Landroid/content/Context;Lorg/json/JSONObject;)V

    return-void
.end method

.method public static prefetchOnEvent(Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x2

    new-array v1, v0, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    sget-object p0, Lin/juspay/services/HyperServices;->prefetchBundleParams:Lorg/json/JSONObject;

    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object p0

    invoke-static {p0, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object p0

    const/4 v0, 0x1

    aput-object p0, v1, v0

    const-string p0, "window.onMerchantEvent(\'%s\',atob(\'%s\'));"

    invoke-static {p0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    sget-object v0, Lin/juspay/services/HyperServices;->duiInterface:Lin/juspay/hypersdk/core/DuiInterface;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Lin/juspay/hypersdk/core/DuiInterface;->invokeCustomFnInDUIWebview(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const-string p0, "HyperServices"

    const-string v0, "duiInterface not Found on Merchant Event"

    invoke-static {p0, v0}, Lin/juspay/hypersdk/core/JuspayLogger;->e(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method private removeFragment()V
    .locals 2

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/lifecycle/Lifecycle;->b()Landroidx/lifecycle/Lifecycle$State;

    move-result-object v0

    sget-object v1, Landroidx/lifecycle/Lifecycle$State;->DESTROYED:Landroidx/lifecycle/Lifecycle$State;

    if-ne v0, v1, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/m;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/m;->G0()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, Lin/juspay/services/HyperServices;->fragmentTag:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroidx/fragment/app/m;->j0(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Landroidx/fragment/app/m;->m()Landroidx/fragment/app/w;

    move-result-object v0

    iget-object v1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    invoke-virtual {v0, v1}, Landroidx/fragment/app/w;->o(Landroidx/fragment/app/Fragment;)Landroidx/fragment/app/w;

    invoke-virtual {v0}, Landroidx/fragment/app/w;->k()V

    :cond_2
    return-void
.end method

.method private startSafeModeSDK(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lin/juspay/services/HyperServices;->merchantCallback:Lin/juspay/hypersdk/ui/HyperPaymentsCallback;

    iget-object v1, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    invoke-static {v0, v1, p1, p2, p3}, Lin/juspay/services/a;->a(Lin/juspay/hypersdk/ui/HyperPaymentsCallback;Landroidx/fragment/app/FragmentActivity;Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private transformToNewPayload(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const-string v0, "service"

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    if-eqz p1, :cond_0

    :try_start_0
    const-string v2, "requestId"

    invoke-virtual {v1, v2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1
    const-string p1, "payload"

    invoke-virtual {v1, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V

    :goto_2
    return-object v1
.end method

.method private uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 10

    invoke-static {}, Lin/juspay/hypersdk/core/JuspayCoreLib;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-static {p1}, Lin/juspay/hypersdk/utils/IntegrationUtils;->getAppName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    const-string v2, "CRASHED"

    const-string v3, "true"

    invoke-static {p1, v0, v2, v3, v1}, Lin/juspay/hypersdk/data/KeyValueStore;->write(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    iget-object p1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    const-string v0, "SDK Crashed Uncaught exception handler"

    const-string v1, "sdk_crashed"

    const-string v2, "hypersdk"

    const-string v3, "lifecycle"

    if-nez p1, :cond_1

    :cond_0
    invoke-static {v3, v2, v1, v0, p2}, Lin/juspay/hypersdk/core/SdkTracker;->trackAndGetExceptionLog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Lin/juspay/hypersdk/HyperFragment;->getJuspayServices()Lin/juspay/hypersdk/core/JuspayServices;

    move-result-object p1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Lin/juspay/hypersdk/core/JuspayServices;->getSdkTracker()Lin/juspay/hypersdk/core/SdkTracker;

    move-result-object p1

    :goto_0
    move-object v4, p1

    if-eqz v4, :cond_0

    const-string v5, "lifecycle"

    const-string v6, "hypersdk"

    const-string v7, "sdk_crashed"

    const-string v8, "SDK Crashed Uncaught exception handler"

    move-object v9, p2

    invoke-virtual/range {v4 .. v9}, Lin/juspay/hypersdk/core/SdkTracker;->getExceptionLog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    :goto_1
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object p1

    invoke-static {p1}, Lin/juspay/hypersdk/core/LogPusher;->addLogsToPersistedQueue([B)V

    :cond_3
    return-void
.end method


# virtual methods
.method protected checkAndStartInitiate(Lorg/json/JSONObject;)Z
    .locals 5

    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->initiateCalled:Z

    const-string v1, "initiate"

    if-eqz v0, :cond_0

    const-string v0, "JP_017"

    const-string v2, "initiate() can only be called once without terminate()"

    const-string v3, "initiate_result"

    invoke-direct {p0, v0, v2, v3, p1}, Lin/juspay/services/HyperServices;->notifyMerchant(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    const-string p1, "error"

    const-string v0, "interrupted"

    invoke-direct {p0, p1, v1, v0, v2}, Lin/juspay/services/HyperServices;->logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 p1, 0x1

    iput-boolean p1, p0, Lin/juspay/services/HyperServices;->initiateCalled:Z

    const-string v0, "hypersdk"

    const-string v2, "info"

    const-string v3, "started"

    const-string v4, "Started initiating the SDK"

    invoke-static {v0, v2, v1, v3, v4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return p1
.end method

.method protected configureFragment(Lorg/json/JSONObject;)V
    .locals 3

    :try_start_0
    const-string v0, "service_based"

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "use_local_assets"

    iget-object v1, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v1}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    sget v2, Lin/juspay/hypersdk/R$bool;->use_local_assets:I

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v1

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v0, "payload"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "currentActivityId"

    iget-object v2, p0, Lin/juspay/services/HyperServices;->currentActivityId:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "HyperServices"

    const-string v2, "Failed to write to JSON"

    invoke-static {v1, v2, v0}, Lin/juspay/hypersdk/core/JuspayLogger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    iget-object v1, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    iget-object v2, p0, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1, v2}, Lin/juspay/hypersdk/HyperFragment;->setContainerAndActivity(Landroid/app/Activity;Landroid/view/ViewGroup;)V

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    invoke-virtual {v0, p1}, Lin/juspay/hypersdk/HyperFragment;->setBundleParameters(Lorg/json/JSONObject;)V

    iget-object p1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {p1, v0}, Lin/juspay/hypersdk/HyperFragment;->setAssetManagementFlag(Landroid/app/Activity;)V

    return-void
.end method

.method protected createFragment()Lin/juspay/hypersdk/HyperFragment;
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    new-instance v0, Lin/juspay/hypersdk/HyperFragment;

    invoke-direct {v0}, Lin/juspay/hypersdk/HyperFragment;-><init>()V

    iget-object v1, p0, Lin/juspay/services/HyperServices;->activityLaunchDelegate:Lin/juspay/hypersdk/ui/ActivityLaunchDelegate;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Lin/juspay/hypersdk/HyperFragment;->setActivityLaunchDelegate(Lin/juspay/hypersdk/ui/ActivityLaunchDelegate;)V

    :cond_0
    iget-object v1, p0, Lin/juspay/services/HyperServices;->requestPermissionDelegate:Lin/juspay/hypersdk/ui/RequestPermissionDelegate;

    if-eqz v1, :cond_1

    invoke-virtual {v0, v1}, Lin/juspay/hypersdk/HyperFragment;->setRequestPermissionDelegate(Lin/juspay/hypersdk/ui/RequestPermissionDelegate;)V

    :cond_1
    iget-object v1, p0, Lin/juspay/services/HyperServices;->webViewConfigurationCallback:Lin/juspay/hypersdk/core/JuspayWebViewConfigurationCallback;

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Lin/juspay/hypersdk/HyperFragment;->setWebViewConfigurationCallback(Lin/juspay/hypersdk/core/JuspayWebViewConfigurationCallback;)V

    :cond_2
    return-object v0
.end method

.method protected getFragment()Lin/juspay/hypersdk/HyperFragment;
    .locals 1

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    return-object v0
.end method

.method public getJuspayServices()Lin/juspay/hypersdk/core/JuspayServices;
    .locals 1

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lin/juspay/hypersdk/HyperFragment;->getJuspayServices()Lin/juspay/hypersdk/core/JuspayServices;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method protected handleOnEvent(Lorg/json/JSONObject;)Z
    .locals 11

    const-string v0, "event"

    const-string v1, "on_event"

    const-string v2, "payload"

    const/4 v3, 0x1

    :try_start_0
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    move-result v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    const v7, -0x7247da8c

    const-string v8, "jp_consuming_backpress"

    const/4 v9, -0x1

    const/4 v10, 0x0

    if-eq v6, v7, :cond_1

    const v7, 0x2b93c43d

    if-eq v6, v7, :cond_0

    goto :goto_0

    :cond_0
    :try_start_1
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/4 v5, 0x0

    goto :goto_1

    :cond_1
    const-string v6, "onJOSReady"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz v5, :cond_2

    const/4 v5, 0x1

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v5, -0x1

    :goto_1
    if-eqz v5, :cond_9

    if-eq v5, v3, :cond_8

    :try_start_2
    const-string v4, "default"

    invoke-virtual {p1, v0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v4

    const v5, 0x1755bed

    if-eq v4, v5, :cond_4

    const v5, 0x6ebfc483

    if-eq v4, v5, :cond_3

    goto :goto_2

    :cond_3
    const-string v4, "initiate_result"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 v9, 0x1

    goto :goto_2

    :cond_4
    const-string v4, "process_result"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-eqz v0, :cond_5

    const/4 v9, 0x0

    :cond_5
    :goto_2
    const-string v0, "ended"

    const-string v4, "info"

    if-eqz v9, :cond_7

    if-eq v9, v3, :cond_6

    :try_start_3
    invoke-direct {p0, v4, v1, v2, p1}, Lin/juspay/services/HyperServices;->logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_4

    :cond_6
    const-string v2, "initiate"

    :goto_3
    invoke-direct {p0, v4, v2, v0, p1}, Lin/juspay/services/HyperServices;->logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_4

    :cond_7
    const-string v2, "process"
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_3

    :catch_0
    :goto_4
    :try_start_4
    const-string v0, "action"

    const-string v2, ""

    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "DUI_READY"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_b

    iput-boolean v3, p0, Lin/juspay/services/HyperServices;->isDUIReady:Z

    invoke-virtual {p0}, Lin/juspay/services/HyperServices;->processQueue()V

    :cond_8
    return v10

    :cond_9
    if-nez v4, :cond_a

    iput-boolean v3, p0, Lin/juspay/services/HyperServices;->jpConsumingBackPress:Z

    goto :goto_5

    :cond_a
    invoke-virtual {v4, v8}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, Lin/juspay/services/HyperServices;->jpConsumingBackPress:Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    :goto_5
    return v10

    :catch_1
    move-exception p1

    const-string v0, "android"

    const-string v2, "on_event_failed_during_evaluation"

    invoke-direct {p0, v0, v1, v2, p1}, Lin/juspay/services/HyperServices;->logSafeExceptions(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_b
    return v3
.end method

.method public initiate(Landroid/os/Bundle;Lin/juspay/hypersdk/ui/JuspayPaymentsCallback;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-static {p1}, Lin/juspay/hypersdk/utils/Utils;->toJSON(Landroid/os/Bundle;)Lorg/json/JSONObject;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p0, v0, p1}, Lin/juspay/services/HyperServices;->transformToNewPayload(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-static {p2}, Lin/juspay/hypersdk/ui/HyperPaymentsCallbackAdapter;->createJuspayPaymentsDelegate(Lin/juspay/hypersdk/ui/JuspayPaymentsCallback;)Lin/juspay/hypersdk/ui/HyperPaymentsCallbackAdapter;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lin/juspay/services/HyperServices;->initiate(Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V

    return-void
.end method

.method public declared-synchronized initiate(Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V
    .locals 3
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    monitor-enter p0

    :try_start_0
    iput-object p2, p0, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    const-string p2, "hypersdk"

    const-string v0, "info"

    const-string v1, "initiate"

    const-string v2, "started"

    invoke-static {p2, v0, v1, v2, p3}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1, p3, p4}, Lin/juspay/services/HyperServices;->initiate(Landroidx/fragment/app/FragmentActivity;Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized initiate(Landroidx/fragment/app/FragmentActivity;Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V
    .locals 5
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    if-eq v0, p1, :cond_0

    const-string v0, "hypersdk"

    const-string v1, "info"

    const-string v2, "initiate"

    const-string v3, "activity_changed"

    const-string v4, "true"

    invoke-static {v0, v1, v2, v3, v4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    iput-object p1, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    invoke-direct {p0, p1}, Lin/juspay/services/HyperServices;->getIdForActivity(Landroidx/fragment/app/FragmentActivity;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lin/juspay/services/HyperServices;->currentActivityId:Ljava/lang/String;

    invoke-virtual {p0, p2, p3}, Lin/juspay/services/HyperServices;->initiate(Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized initiate(Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V
    .locals 4
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    monitor-enter p0

    :try_start_0
    const-string v0, "hypersdk"

    const-string v1, "info"

    const-string v2, "initiate"

    const-string v3, "started"

    invoke-static {v0, v1, v2, v3, p1}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    const-string v0, "payload"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "initiateStartedTime"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {v0, v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v1, "payload"

    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    :try_start_2
    invoke-virtual {p0, p1}, Lin/juspay/services/HyperServices;->checkAndStartInitiate(Lorg/json/JSONObject;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lin/juspay/services/HyperServices;->hyperExceptionHandler:Lin/juspay/services/HyperServices$a;

    if-nez v0, :cond_0

    new-instance v0, Lin/juspay/services/HyperServices$a;

    invoke-direct {v0, p0}, Lin/juspay/services/HyperServices$a;-><init>(Lin/juspay/services/HyperServices;)V

    iput-object v0, p0, Lin/juspay/services/HyperServices;->hyperExceptionHandler:Lin/juspay/services/HyperServices$a;

    :cond_0
    iget-object v0, p0, Lin/juspay/services/HyperServices;->hyperExceptionHandler:Lin/juspay/services/HyperServices$a;

    invoke-virtual {v0}, Lin/juspay/services/HyperServices$a;->a()V

    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    new-instance v1, Lin/juspay/services/HyperServices$3;

    invoke-direct {v1, p0, p1, p2}, Lin/juspay/services/HyperServices$3;-><init>(Lin/juspay/services/HyperServices;Lorg/json/JSONObject;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public isInitialised()Z
    .locals 5
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->initiateCalled:Z

    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v0

    const-string v1, "hypersdk"

    const-string v2, "info"

    const-string v3, "initiate"

    const-string v4, "isInitialised()"

    invoke-static {v1, v2, v3, v4, v0}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->initiateCalled:Z

    return v0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v0, :cond_0

    const v1, 0xffff

    and-int/2addr p1, v1

    invoke-virtual {v0, p1, p2, p3}, Lin/juspay/hypersdk/HyperFragment;->onActivityResult(IILandroid/content/Intent;)V

    :cond_0
    return-void
.end method

.method public onBackPressed()Z
    .locals 8
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->jpConsumingBackPress:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "android"

    const-string v2, "info"

    const-string v3, "on_back_pressed"

    const-string v4, "consuming_backpress"

    invoke-static {v1, v2, v3, v4, v0}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->isDUIReady:Z

    if-nez v0, :cond_2

    iget-object v0, p0, Lin/juspay/services/HyperServices;->queue:Ljava/util/Queue;

    invoke-interface {v0}, Ljava/util/Queue;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lin/juspay/services/HyperServices;->queue:Ljava/util/Queue;

    invoke-interface {v0}, Ljava/util/Queue;->clear()V

    iget-object v0, p0, Lin/juspay/services/HyperServices;->requestId:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "backpressed"

    :cond_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    const-string v3, "requestId"

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget-object v0, p0, Lin/juspay/services/HyperServices;->merchantCallback:Lin/juspay/hypersdk/ui/HyperPaymentsCallback;

    if-eqz v0, :cond_1

    const-string v0, "JP_002"

    const-string v3, "User Aborted Transaction"

    const-string v4, "process_result"

    invoke-direct {p0, v0, v3, v4, v2}, Lin/juspay/services/HyperServices;->notifyMerchant(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    move-object v7, v0

    const-string v2, "HyperServices"

    const-string v3, "action"

    const-string v4, "user"

    const-string v5, "exit_sdk_error"

    const-string v6, "Error while giving response to merchant on backpress"

    invoke-static/range {v2 .. v7}, Lin/juspay/hypersdk/core/SdkTracker;->trackAndLogBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    return v1

    :cond_2
    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->jpConsumingBackPress:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    invoke-virtual {v0}, Lin/juspay/hypersdk/HyperFragment;->onBackPressed()V

    return v1

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public onMerchantEvent(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, Lin/juspay/hypersdk/HyperFragment;->onMerchantEvent(Ljava/lang/String;Lorg/json/JSONObject;)Z

    :cond_0
    return-void
.end method

.method public onMerchantEvent(Lorg/json/JSONObject;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lin/juspay/hypersdk/HyperFragment;->onMerchantEvent(Lorg/json/JSONObject;)V

    :cond_0
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v0, :cond_0

    const v1, 0xffff

    and-int/2addr p1, v1

    invoke-virtual {v0, p1, p2, p3}, Lin/juspay/hypersdk/HyperFragment;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    :cond_0
    return-void
.end method

.method public declared-synchronized process(Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;Lorg/json/JSONObject;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    monitor-enter p0

    :try_start_0
    new-instance v0, Lin/juspay/services/HyperServices$4;

    invoke-direct {v0, p0, p1, p2, p3}, Lin/juspay/services/HyperServices$4;-><init>(Lin/juspay/services/HyperServices;Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;Lorg/json/JSONObject;)V

    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized process(Landroidx/fragment/app/FragmentActivity;Lorg/json/JSONObject;)V
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    monitor-enter p0

    :try_start_0
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const v1, 0x1020002

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {p0, p1, v0, p2}, Lin/juspay/services/HyperServices;->process(Landroidx/fragment/app/FragmentActivity;Landroid/view/ViewGroup;Lorg/json/JSONObject;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public process(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 3
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    :try_start_0
    invoke-direct {p0, p1, p2}, Lin/juspay/services/HyperServices;->transformToNewPayload(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "hypersdk"

    const-string v1, "process"

    const-string v2, "Exception while inserting requestId in deprecated process"

    invoke-direct {p0, v0, v1, v2, p1}, Lin/juspay/services/HyperServices;->logSafeExceptions(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    invoke-virtual {p0, p2}, Lin/juspay/services/HyperServices;->process(Lorg/json/JSONObject;)V

    return-void
.end method

.method public declared-synchronized process(Lorg/json/JSONObject;)V
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->initiateCalled:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    new-instance v1, Lin/juspay/services/HyperServices$6;

    invoke-direct {v1, p0, p1}, Lin/juspay/services/HyperServices$6;-><init>(Lin/juspay/services/HyperServices;Lorg/json/JSONObject;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "initiate() must be called before calling process()"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method protected processQueue()V
    .locals 4

    iget-object v0, p0, Lin/juspay/services/HyperServices;->queue:Ljava/util/Queue;

    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/json/JSONObject;

    const-string v1, "info"

    const-string v2, "process_queue"

    const-string v3, "data"

    invoke-direct {p0, v1, v2, v3, v0}, Lin/juspay/services/HyperServices;->logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v1, p0, Lin/juspay/services/HyperServices;->isDUIReady:Z

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v1, :cond_0

    invoke-virtual {p0, v0}, Lin/juspay/services/HyperServices;->process(Lorg/json/JSONObject;)V

    invoke-virtual {p0}, Lin/juspay/services/HyperServices;->processQueue()V

    :cond_0
    return-void
.end method

.method public resetActivity()V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {p0, v0}, Lin/juspay/services/HyperServices;->resetActivity(Landroidx/fragment/app/FragmentActivity;)V

    return-void
.end method

.method public resetActivity(Landroidx/fragment/app/FragmentActivity;)V
    .locals 4
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    if-eq p1, v0, :cond_0

    return-void

    :cond_0
    const-string p1, "hypersdk"

    const-string v0, "info"

    const-string v1, "terminate"

    const-string v2, "resetActivity()"

    const-string v3, "called"

    invoke-static {p1, v0, v1, v2, v3}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz p1, :cond_1

    invoke-direct {p0}, Lin/juspay/services/HyperServices;->removeFragment()V

    iget-object p1, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    invoke-virtual {p1}, Lin/juspay/hypersdk/HyperFragment;->removeActivityAndContainer()V

    :cond_1
    const/4 p1, 0x0

    iput-object p1, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    iput-object p1, p0, Lin/juspay/services/HyperServices;->container:Landroid/view/ViewGroup;

    return-void
.end method

.method public setActivityLaunchDelegate(Lin/juspay/hypersdk/ui/ActivityLaunchDelegate;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iput-object p1, p0, Lin/juspay/services/HyperServices;->activityLaunchDelegate:Lin/juspay/hypersdk/ui/ActivityLaunchDelegate;

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lin/juspay/hypersdk/HyperFragment;->setActivityLaunchDelegate(Lin/juspay/hypersdk/ui/ActivityLaunchDelegate;)V

    :cond_0
    return-void
.end method

.method public setRequestPermissionDelegate(Lin/juspay/hypersdk/ui/RequestPermissionDelegate;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iput-object p1, p0, Lin/juspay/services/HyperServices;->requestPermissionDelegate:Lin/juspay/hypersdk/ui/RequestPermissionDelegate;

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lin/juspay/hypersdk/HyperFragment;->setRequestPermissionDelegate(Lin/juspay/hypersdk/ui/RequestPermissionDelegate;)V

    :cond_0
    return-void
.end method

.method public setWebViewConfigurationCallback(Lin/juspay/hypersdk/core/JuspayWebViewConfigurationCallback;)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    iput-object p1, p0, Lin/juspay/services/HyperServices;->webViewConfigurationCallback:Lin/juspay/hypersdk/core/JuspayWebViewConfigurationCallback;

    iget-object v0, p0, Lin/juspay/services/HyperServices;->fragment:Lin/juspay/hypersdk/HyperFragment;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lin/juspay/hypersdk/HyperFragment;->setWebViewConfigurationCallback(Lin/juspay/hypersdk/core/JuspayWebViewConfigurationCallback;)V

    :cond_0
    return-void
.end method

.method public declared-synchronized terminate()V
    .locals 5
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lin/juspay/services/HyperServices;->initiateCalled:Z

    if-nez v0, :cond_0

    const-string v0, "hypersdk"

    const-string v1, "warning"

    const-string v2, "terminate"

    const-string v3, "started"

    const-string v4, "Terminate called again, skipping"

    invoke-static {v0, v1, v2, v3, v4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :cond_0
    const/4 v0, 0x0

    :try_start_1
    iput-boolean v0, p0, Lin/juspay/services/HyperServices;->initiateCalled:Z

    const-string v0, "hypersdk"

    const-string v1, "info"

    const-string v2, "terminate"

    const-string v3, "started"

    const-string v4, "Terminating the SDK"

    invoke-static {v0, v1, v2, v3, v4}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootLifecycle(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lin/juspay/services/HyperServices;->hyperExceptionHandler:Lin/juspay/services/HyperServices$a;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lin/juspay/services/HyperServices;->hyperExceptionHandler:Lin/juspay/services/HyperServices$a;

    invoke-virtual {v0}, Lin/juspay/services/HyperServices$a;->b()V

    iput-object v1, p0, Lin/juspay/services/HyperServices;->hyperExceptionHandler:Lin/juspay/services/HyperServices$a;

    :cond_1
    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    if-eqz v0, :cond_2

    iput-object v1, p0, Lin/juspay/services/HyperServices;->currentActivityId:Ljava/lang/String;

    iget-object v0, p0, Lin/juspay/services/HyperServices;->activity:Landroidx/fragment/app/FragmentActivity;

    new-instance v1, Lin/juspay/services/HyperServices$7;

    invoke-direct {v1, p0}, Lin/juspay/services/HyperServices$7;-><init>(Lin/juspay/services/HyperServices;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public terminate(Lorg/json/JSONObject;)V
    .locals 3

    const-string v0, "info"

    const-string v1, "terminate_process"

    const-string v2, "request"

    invoke-direct {p0, v0, v1, v2, p1}, Lin/juspay/services/HyperServices;->logSafeEvents(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "terminate"

    invoke-virtual {p0, v0, p1}, Lin/juspay/services/HyperServices;->onMerchantEvent(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void
.end method
