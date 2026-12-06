.class Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;
.super Ljava/lang/Object;
.source "FcmSdkHandlerImpl.java"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/pushnotification/fcm/c;->requestToken()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/google/android/gms/tasks/OnCompleteListener<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/pushnotification/fcm/c;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/pushnotification/fcm/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->r()Z

    move-result v0

    const/4 v1, 0x0

    const-string v2, "PushProvider"

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/c;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->a(Lcom/clevertap/android/sdk/pushnotification/fcm/c;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Lcom/clevertap/android/sdk/pushnotification/PushConstants;->a:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "FCM token using googleservices.json failed"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 3
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->m()Ljava/lang/Exception;

    move-result-object p1

    .line 4
    invoke-virtual {v0, v2, v3, p1}, Lcom/clevertap/android/sdk/n;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 5
    iget-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/c;

    invoke-static {p1}, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->b(Lcom/clevertap/android/sdk/pushnotification/fcm/c;)Lcom/clevertap/android/sdk/pushnotification/c;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/c;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->getPushType()Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Lcom/clevertap/android/sdk/pushnotification/c;->a(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;)V

    return-void

    .line 6
    :cond_0
    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->n()Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, Ljava/lang/String;

    .line 7
    :cond_1
    iget-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/c;

    invoke-static {p1}, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->a(Lcom/clevertap/android/sdk/pushnotification/fcm/c;)Lcom/clevertap/android/sdk/n;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v3, Lcom/clevertap/android/sdk/pushnotification/PushConstants;->a:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "FCM token using googleservices.json - "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v2, v0}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/c;

    invoke-static {p1}, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->b(Lcom/clevertap/android/sdk/pushnotification/fcm/c;)Lcom/clevertap/android/sdk/pushnotification/c;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/fcm/c$a;->a:Lcom/clevertap/android/sdk/pushnotification/fcm/c;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/pushnotification/fcm/c;->getPushType()Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Lcom/clevertap/android/sdk/pushnotification/c;->a(Ljava/lang/String;Lcom/clevertap/android/sdk/pushnotification/PushConstants$PushType;)V

    return-void
.end method
