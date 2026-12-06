.class public Lcom/clevertap/android/xps/XiaomiMessageReceiver;
.super Lcom/xiaomi/mipush/sdk/PushMessageReceiver;
.source "XiaomiMessageReceiver.java"


# instance fields
.field private a:Lcom/clevertap/android/xps/a;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/xiaomi/mipush/sdk/PushMessageReceiver;-><init>()V

    .line 2
    new-instance v0, Lcom/clevertap/android/xps/d;

    new-instance v1, Lcom/clevertap/android/xps/e;

    invoke-direct {v1}, Lcom/clevertap/android/xps/e;-><init>()V

    invoke-direct {v0, v1}, Lcom/clevertap/android/xps/d;-><init>(Lcom/clevertap/android/xps/c;)V

    iput-object v0, p0, Lcom/clevertap/android/xps/XiaomiMessageReceiver;->a:Lcom/clevertap/android/xps/a;

    return-void
.end method


# virtual methods
.method public onNotificationMessageArrived(Landroid/content/Context;Lcom/xiaomi/mipush/sdk/MiPushMessage;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/xiaomi/mipush/sdk/PushMessageReceiver;->onNotificationMessageArrived(Landroid/content/Context;Lcom/xiaomi/mipush/sdk/MiPushMessage;)V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/clevertap/android/xps/g;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "onNotificationMessageArrived is called"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "PushProvider"

    invoke-static {v1, v0}, Lcom/clevertap/android/sdk/d0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/xps/XiaomiMessageReceiver;->a:Lcom/clevertap/android/xps/a;

    invoke-interface {v0, p1, p2}, Lcom/clevertap/android/xps/a;->a(Landroid/content/Context;Lcom/xiaomi/mipush/sdk/MiPushMessage;)Z

    return-void
.end method

.method public onReceivePassThroughMessage(Landroid/content/Context;Lcom/xiaomi/mipush/sdk/MiPushMessage;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/clevertap/android/xps/g;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "onReceivePassThroughMessage is called"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "PushProvider"

    invoke-static {v1, v0}, Lcom/clevertap/android/sdk/d0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/xps/XiaomiMessageReceiver;->a:Lcom/clevertap/android/xps/a;

    invoke-interface {v0, p1, p2}, Lcom/clevertap/android/xps/a;->a(Landroid/content/Context;Lcom/xiaomi/mipush/sdk/MiPushMessage;)Z

    return-void
.end method

.method public onReceiveRegisterResult(Landroid/content/Context;Lcom/xiaomi/mipush/sdk/MiPushCommandMessage;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/xiaomi/mipush/sdk/PushMessageReceiver;->onReceiveRegisterResult(Landroid/content/Context;Lcom/xiaomi/mipush/sdk/MiPushCommandMessage;)V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/clevertap/android/xps/g;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "onReceiveRegisterResult is called"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "PushProvider"

    invoke-static {v1, v0}, Lcom/clevertap/android/sdk/d0;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/xps/XiaomiMessageReceiver;->a:Lcom/clevertap/android/xps/a;

    invoke-interface {v0, p1, p2}, Lcom/clevertap/android/xps/a;->b(Landroid/content/Context;Lcom/xiaomi/mipush/sdk/MiPushCommandMessage;)I

    return-void
.end method
