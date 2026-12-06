.class public Lcom/gameskraft/rummyculture/Utilities;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "Utilities.java"


# instance fields
.field public final TAG:Ljava/lang/String;

.field private context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/gameskraft/rummyculture/Utilities;->context:Landroid/content/Context;

    const-string v0, "rummyculture/Utilities"

    .line 3
    iput-object v0, p0, Lcom/gameskraft/rummyculture/Utilities;->TAG:Ljava/lang/String;

    .line 4
    iput-object p1, p0, Lcom/gameskraft/rummyculture/Utilities;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "Utilities"

    return-object v0
.end method

.method public onExitApp()V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    :try_start_0
    sget-object v0, Lcom/gameskraft/rummyculture/MainActivity;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/gameskraft/rummyculture/MainActivity;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    .line 2
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    sget-object v0, Lcom/gameskraft/rummyculture/MainActivity;->reactContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Landroid/app/Activity;->finishAndRemoveTask()V

    .line 5
    invoke-static {v1}, Ljava/lang/System;->exit(I)V

    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->finishAndRemoveTask()V

    .line 8
    invoke-static {v1}, Ljava/lang/System;->exit(I)V

    return-void

    .line 9
    :cond_1
    sget-object v0, Lcom/gameskraft/rummyculture/MainActivity;->mainActivityRef:Landroid/app/Activity;

    if-eqz v0, :cond_2

    .line 10
    sget-object v0, Lcom/gameskraft/rummyculture/MainActivity;->mainActivityRef:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->finishAndRemoveTask()V

    .line 11
    invoke-static {v1}, Ljava/lang/System;->exit(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string v0, "rummyculture/Utilities"

    const-string v1, "Failed to kill app"

    .line 12
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    :goto_0
    return-void
.end method
