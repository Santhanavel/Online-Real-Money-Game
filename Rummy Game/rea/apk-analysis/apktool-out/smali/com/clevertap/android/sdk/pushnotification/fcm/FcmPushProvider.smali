.class public Lcom/clevertap/android/sdk/pushnotification/fcm/FcmPushProvider;
.super Ljava/lang/Object;
.source "FcmPushProvider.java"

# interfaces
.implements Lcom/clevertap/android/sdk/pushnotification/b;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "unused"
    }
.end annotation


# instance fields
.field private handler:Lcom/clevertap/android/sdk/pushnotification/fcm/e;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/pushnotification/c;Landroid/content/Context;Lcom/clevertap/android/sdk/n;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "unused"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;

    invoke-direct {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/pushnotification/fcm/c;-><init>(Lcom/clevertap/android/sdk/pushnotification/c;Landroid/content/Context;Lcom/clevertap/android/sdk/n;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/FcmPushProvider;->handler:Lcom/clevertap/android/sdk/pushnotification/fcm/e;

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
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/FcmPushProvider;->handler:Lcom/clevertap/android/sdk/pushnotification/fcm/e;

    invoke-interface {v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/e;->getPushType()Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    move-result-object v0

    return-object v0
.end method

.method public isAvailable()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/FcmPushProvider;->handler:Lcom/clevertap/android/sdk/pushnotification/fcm/e;

    invoke-interface {v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/e;->isAvailable()Z

    move-result v0

    return v0
.end method

.method public isSupported()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/FcmPushProvider;->handler:Lcom/clevertap/android/sdk/pushnotification/fcm/e;

    invoke-interface {v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/e;->isSupported()Z

    move-result v0

    return v0
.end method

.method public minSDKSupportVersionCode()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public requestToken()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/FcmPushProvider;->handler:Lcom/clevertap/android/sdk/pushnotification/fcm/e;

    invoke-interface {v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/e;->requestToken()V

    return-void
.end method

.method setHandler(Lcom/clevertap/android/sdk/pushnotification/fcm/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/FcmPushProvider;->handler:Lcom/clevertap/android/sdk/pushnotification/fcm/e;

    return-void
.end method
