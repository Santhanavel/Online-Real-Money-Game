.class public Lcom/clevertap/android/sdk/pushnotification/fcm/a;
.super Ljava/lang/Object;
.source "CTFcmMessageHandler.java"

# interfaces
.implements Lcom/clevertap/android/sdk/pushnotification/fcm/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/clevertap/android/sdk/pushnotification/fcm/d;",
        "Ljava/lang/Object<",
        "Lcom/google/firebase/messaging/v0;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lcom/clevertap/android/sdk/l0/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/clevertap/android/sdk/l0/b<",
            "Lcom/google/firebase/messaging/v0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/clevertap/android/sdk/pushnotification/fcm/b;

    invoke-direct {v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/b;-><init>()V

    invoke-direct {p0, v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/a;-><init>(Lcom/clevertap/android/sdk/l0/b;)V

    return-void
.end method

.method constructor <init>(Lcom/clevertap/android/sdk/l0/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/clevertap/android/sdk/l0/b<",
            "Lcom/google/firebase/messaging/v0;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/a;->a:Lcom/clevertap/android/sdk/l0/b;

    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 3

    const-string v0, "PushProvider"

    .line 1
    :try_start_0
    invoke-static {}, Lcom/clevertap/android/sdk/pushnotification/i;->d()Lcom/clevertap/android/sdk/l0/c;

    move-result-object v1

    sget-object v2, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->FCM:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    .line 2
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->getType()Ljava/lang/String;

    move-result-object v2

    .line 3
    invoke-interface {v1, p1, p2, v2}, Lcom/clevertap/android/sdk/l0/c;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/clevertap/android/sdk/pushnotification/PushConstants;->a:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "New token received from FCM - "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/clevertap/android/sdk/d0;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p1, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/clevertap/android/sdk/pushnotification/PushConstants;->a:Ljava/lang/String;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "Error onNewToken"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v0, p2, p1}, Lcom/clevertap/android/sdk/d0;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public b(Landroid/content/Context;Lcom/google/firebase/messaging/v0;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/a;->a:Lcom/clevertap/android/sdk/l0/b;

    invoke-interface {v0, p2}, Lcom/clevertap/android/sdk/l0/b;->a(Ljava/lang/Object;)Landroid/os/Bundle;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 2
    invoke-static {}, Lcom/clevertap/android/sdk/pushnotification/i;->d()Lcom/clevertap/android/sdk/l0/c;

    move-result-object v0

    sget-object v1, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->FCM:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    .line 3
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, p1, p2, v1}, Lcom/clevertap/android/sdk/l0/c;->c(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;)Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
