.class Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;
.super Ljava/lang/Object;
.source "MyFirebaseMessagingService.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;->onMessageReceived(Lcom/google/firebase/messaging/v0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

.field final synthetic val$extras:Landroid/os/Bundle;

.field final synthetic val$notificationHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper;


# direct methods
.method constructor <init>(Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;Landroid/os/Bundle;Lcom/gameskraft/rummyculture/utils/NotificationHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    iput-object p2, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    iput-object p3, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$notificationHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "??? = payload came = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "MyFirebaseMsgService"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 2
    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$notificationHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper;

    iget-object v2, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    invoke-virtual {v0, v2}, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->isNotificationPresent(Landroid/os/Bundle;)Z

    move-result v0

    if-nez v0, :cond_2

    .line 3
    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$notificationHelper:Lcom/gameskraft/rummyculture/utils/NotificationHelper;

    iget-object v1, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    invoke-virtual {v0, v1}, Lcom/gameskraft/rummyculture/utils/NotificationHelper;->saveNotification(Landroid/os/Bundle;)V

    .line 4
    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    const-string v1, "enableCustomNotification"

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "true"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    const-string v1, "imageLink"

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 6
    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    iget-object v2, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    invoke-virtual {v2, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    const-string v3, ""

    invoke-virtual {v0, v1, v3, v2}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;->imageShowNotification(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    const/4 v1, 0x0

    iget-object v2, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    invoke-virtual {v0, v1, v2}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;->showNotification(Landroid/graphics/Bitmap;Landroid/os/Bundle;)V

    goto :goto_0

    .line 8
    :cond_1
    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    invoke-virtual {v0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->val$extras:Landroid/os/Bundle;

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->l(Landroid/content/Context;Landroid/os/Bundle;)V

    goto :goto_0

    .line 9
    :cond_2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v2, "source"

    const-string v3, "Fcm Push"

    .line 10
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    iget-object v2, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$1;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    invoke-virtual {v2}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lcom/gameskraft/rummyculture/utils/AppUtil;->getClevertapInstancefromContext(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v2

    const-string v3, "AndroidNotificationRejected"

    invoke-virtual {v2, v3, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->N0(Ljava/lang/String;Ljava/util/Map;)V

    const-string v0, "??? rejecting notification"

    .line 12
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method
