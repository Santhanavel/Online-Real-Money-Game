.class Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;
.super Landroid/content/BroadcastReceiver;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

.field final synthetic val$sentPI:Landroid/app/PendingIntent;


# direct methods
.method constructor <init>(Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;Landroid/app/PendingIntent;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    iput-object p2, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->val$sentPI:Landroid/app/PendingIntent;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 5

    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->getResultCode()I

    move-result p1

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p2

    const-string v0, "errorCode"

    invoke-virtual {p2, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    const/4 v0, 0x1

    const/4 v1, -0x1

    if-ne p1, v1, :cond_1

    iget-object v2, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    iget-object v3, v2, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    iget-boolean v4, v3, Lin/juspay/hypersdk/core/UPIUtils;->isBindStarted:Z

    if-nez v4, :cond_1

    iput-boolean v0, v3, Lin/juspay/hypersdk/core/UPIUtils;->isBindStarted:Z

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v2, p1, p2}, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->sendCallback(Ljava/lang/Integer;Ljava/lang/Integer;)V

    goto :goto_1

    :cond_1
    if-eq p1, v1, :cond_2

    iget-object v1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    iget-object v1, v1, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->counter:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object v2, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    iget-object v2, v2, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->tries:Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ge v1, v2, :cond_2

    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    iget-object p2, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->val$sentPI:Landroid/app/PendingIntent;

    invoke-virtual {p1, p2}, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->sendSMS(Landroid/app/PendingIntent;)V

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    iget-object v2, v1, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    iget-boolean v3, v2, Lin/juspay/hypersdk/core/UPIUtils;->isBindStarted:Z

    if-nez v3, :cond_3

    iget v2, v2, Lin/juspay/hypersdk/core/UPIUtils;->smsSendingTryCount:I

    iget-object v1, v1, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->length:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v2, v1, :cond_3

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->sendCallback(Ljava/lang/Integer;Ljava/lang/Integer;)V

    goto :goto_1

    :cond_3
    monitor-enter p0

    :try_start_0
    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    iget-object p1, p1, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    iget p2, p1, Lin/juspay/hypersdk/core/UPIUtils;->smsSendingTryCount:I

    add-int/2addr p2, v0

    iput p2, p1, Lin/juspay/hypersdk/core/UPIUtils;->smsSendingTryCount:I

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    iget-object p1, p1, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {p1}, Lin/juspay/hypersdk/core/UPIUtils;->getActivity()Landroid/app/Activity;

    move-result-object p1

    iget-object p2, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;->this$1:Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;

    invoke-static {p2}, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->access$000(Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;)Landroid/content/BroadcastReceiver;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/app/Activity;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    :goto_1
    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
