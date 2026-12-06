.class public Lcom/gameskraft/rummyculture/modules/MiPushModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "MiPushModule.java"


# static fields
.field private static TAG:Ljava/lang/String; = "MiPushModule"


# instance fields
.field private handler:Landroid/os/Handler;

.field private reactContext:Lcom/facebook/react/bridge/ReactContext;

.field private runnable:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/rummyculture/modules/MiPushModule;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "MiPushModule"

    return-object v0
.end method

.method public register()V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/gameskraft/rummyculture/modules/MiPushModule;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    const-string v1, "2882303761518036388"

    const-string v2, "5991803696388"

    invoke-static {v0, v1, v2}, Lcom/xiaomi/mipush/sdk/MiPushClient;->registerPush(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/gameskraft/rummyculture/modules/MiPushModule;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v0}, Lcom/xiaomi/mipush/sdk/MiPushClient;->getRegId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/gameskraft/rummyculture/modules/MiPushModule;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->T(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v1

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    const/4 v2, 0x1

    .line 4
    invoke-virtual {v1, v0, v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->W0(Ljava/lang/String;Z)V

    goto :goto_0

    .line 5
    :cond_0
    sget-object v0, Lcom/gameskraft/rummyculture/modules/MiPushModule;->TAG:Ljava/lang/String;

    const-string v1, "clevertap or xiaomiToken not available"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 6
    :catch_0
    sget-object v0, Lcom/gameskraft/rummyculture/modules/MiPushModule;->TAG:Ljava/lang/String;

    const-string v1, "Exception in MiPushHelper"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method
