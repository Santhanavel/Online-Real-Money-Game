.class public Lcom/clevertap/android/sdk/pushnotification/fcm/c;
.super Ljava/lang/Object;
.source "FcmSdkHandlerImpl.java"

# interfaces
.implements Lcom/clevertap/android/sdk/pushnotification/fcm/e;


# instance fields
.field private final a:Lcom/clevertap/android/sdk/n;

.field private final b:Landroid/content/Context;

.field private final c:Lcom/clevertap/android/sdk/pushnotification/c;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/pushnotification/c;Landroid/content/Context;Lcom/clevertap/android/sdk/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->b:Landroid/content/Context;

    .line 3
    iput-object p3, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->a:Lcom/clevertap/android/sdk/n;

    .line 4
    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->c:Lcom/clevertap/android/sdk/pushnotification/c;

    .line 5
    invoke-static {p2}, Lcom/clevertap/android/sdk/e0;->h(Landroid/content/Context;)Lcom/clevertap/android/sdk/e0;

    return-void
.end method

.method static synthetic a(Lcom/clevertap/android/sdk/pushnotification/fcm/c;)Lcom/clevertap/android/sdk/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->a:Lcom/clevertap/android/sdk/n;

    return-object p0
.end method

.method static synthetic b(Lcom/clevertap/android/sdk/pushnotification/fcm/c;)Lcom/clevertap/android/sdk/pushnotification/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->c:Lcom/clevertap/android/sdk/pushnotification/c;

    return-object p0
.end method


# virtual methods
.method c()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/firebase/h;->l()Lcom/google/firebase/h;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/google/firebase/h;->o()Lcom/google/firebase/j;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/firebase/j;->f()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getPushType()Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;->FCM:Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    return-object v0
.end method

.method public isAvailable()Z
    .locals 6

    const-string v0, "PushProvider"

    const/4 v1, 0x0

    .line 1
    :try_start_0
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->b:Landroid/content/Context;

    invoke-static {v2}, Lcom/clevertap/android/sdk/p0/d;->a(Landroid/content/Context;)Z

    move-result v2

    if-nez v2, :cond_0

    .line 2
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->a:Lcom/clevertap/android/sdk/n;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Lcom/clevertap/android/sdk/pushnotification/PushConstants;->a:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "Google Play services is currently unavailable."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v0, v3}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    return v1

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->c()Ljava/lang/String;

    move-result-object v2

    .line 4
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 5
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->a:Lcom/clevertap/android/sdk/n;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Lcom/clevertap/android/sdk/pushnotification/PushConstants;->a:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "The FCM sender ID is not set. Unable to register for FCM."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-virtual {v2, v0, v3}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v1

    :cond_1
    const/4 v0, 0x1

    return v0

    :catchall_0
    move-exception v2

    .line 7
    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->a:Lcom/clevertap/android/sdk/n;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v5, Lcom/clevertap/android/sdk/pushnotification/PushConstants;->a:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "Unable to register with FCM."

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v0, v4, v2}, Lcom/clevertap/android/sdk/n;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return v1
.end method

.method public isSupported()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->b:Landroid/content/Context;

    invoke-static {v0}, Lcom/clevertap/android/sdk/p0/d;->b(Landroid/content/Context;)Z

    move-result v0

    return v0
.end method

.method public requestToken()V
    .locals 5

    const-string v0, "PushProvider"

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->a:Lcom/clevertap/android/sdk/n;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v3, Lcom/clevertap/android/sdk/pushnotification/PushConstants;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "Requesting FCM token using googleservices.json"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/google/firebase/messaging/FirebaseMessaging;->g()Lcom/google/firebase/messaging/FirebaseMessaging;

    move-result-object v1

    .line 3
    invoke-virtual {v1}, Lcom/google/firebase/messaging/FirebaseMessaging;->j()Lcom/google/android/gms/tasks/Task;

    move-result-object v1

    new-instance v2, Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;

    invoke-direct {v2, p0}, Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;-><init>(Lcom/clevertap/android/sdk/pushnotification/fcm/c;)V

    .line 4
    invoke-virtual {v1, v2}, Lcom/google/android/gms/tasks/Task;->b(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    .line 5
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->a:Lcom/clevertap/android/sdk/n;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Lcom/clevertap/android/sdk/pushnotification/PushConstants;->a:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "Error requesting FCM token"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v0, v3, v1}, Lcom/clevertap/android/sdk/n;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->c:Lcom/clevertap/android/sdk/pushnotification/c;

    const/4 v1, 0x0

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->getPushType()Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/clevertap/android/sdk/pushnotification/c;->a(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;)V

    :goto_0
    return-void
.end method
