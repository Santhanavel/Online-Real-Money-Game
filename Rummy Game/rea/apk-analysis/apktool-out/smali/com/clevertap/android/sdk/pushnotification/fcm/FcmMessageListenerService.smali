.class public Lcom/clevertap/android/sdk/pushnotification/fcm/FcmMessageListenerService;
.super Lcom/google/firebase/messaging/FirebaseMessagingService;
.source "FcmMessageListenerService.java"


# instance fields
.field private a:Lcom/clevertap/android/sdk/pushnotification/fcm/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/messaging/FirebaseMessagingService;-><init>()V

    .line 2
    new-instance v0, Lcom/clevertap/android/sdk/pushnotification/fcm/a;

    invoke-direct {v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/a;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/FcmMessageListenerService;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/d;

    return-void
.end method


# virtual methods
.method public onMessageReceived(Lcom/google/firebase/messaging/v0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/FcmMessageListenerService;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/d;

    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Lcom/clevertap/android/sdk/pushnotification/fcm/d;->b(Landroid/content/Context;Lcom/google/firebase/messaging/v0;)Z

    return-void
.end method

.method public onNewToken(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/google/firebase/messaging/FirebaseMessagingService;->onNewToken(Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/FcmMessageListenerService;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/d;

    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Lcom/clevertap/android/sdk/pushnotification/fcm/d;->a(Landroid/content/Context;Ljava/lang/String;)Z

    return-void
.end method
