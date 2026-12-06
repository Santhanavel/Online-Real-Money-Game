.class public Lcom/clevertap/android/xps/XiaomiPushProvider;
.super Ljava/lang/Object;
.source "XiaomiPushProvider.java"

# interfaces
.implements Lcom/clevertap/android/sdk/pushnotification/b;


# instance fields
.field private final ctPushListener:Lcom/clevertap/android/sdk/pushnotification/c;

.field private miSdkHandler:Lcom/clevertap/android/xps/b;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/pushnotification/c;Landroid/content/Context;Lcom/clevertap/android/sdk/n;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "unused"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/xps/XiaomiPushProvider;->ctPushListener:Lcom/clevertap/android/sdk/pushnotification/c;

    .line 3
    new-instance p1, Lcom/clevertap/android/xps/f;

    invoke-direct {p1, p2, p3}, Lcom/clevertap/android/xps/f;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;)V

    iput-object p1, p0, Lcom/clevertap/android/xps/XiaomiPushProvider;->miSdkHandler:Lcom/clevertap/android/xps/b;

    return-void
.end method


# virtual methods
.method public getPlatform()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public getPushType()Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->XPS:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    return-object v0
.end method

.method public isAvailable()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/xps/XiaomiPushProvider;->miSdkHandler:Lcom/clevertap/android/xps/b;

    invoke-interface {v0}, Lcom/clevertap/android/xps/b;->isAvailable()Z

    move-result v0

    return v0
.end method

.method public isSupported()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public minSDKSupportVersionCode()I
    .locals 1

    const/16 v0, 0x7850

    return v0
.end method

.method public requestToken()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/xps/XiaomiPushProvider;->ctPushListener:Lcom/clevertap/android/sdk/pushnotification/c;

    iget-object v1, p0, Lcom/clevertap/android/xps/XiaomiPushProvider;->miSdkHandler:Lcom/clevertap/android/xps/b;

    invoke-interface {v1}, Lcom/clevertap/android/xps/b;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/clevertap/android/xps/XiaomiPushProvider;->getPushType()Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/clevertap/android/sdk/pushnotification/c;->a(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;)V

    return-void
.end method

.method setMiSdkHandler(Lcom/clevertap/android/xps/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/xps/XiaomiPushProvider;->miSdkHandler:Lcom/clevertap/android/xps/b;

    return-void
.end method
