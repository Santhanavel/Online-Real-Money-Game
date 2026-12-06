.class final Lin/juspay/services/a$1;
.super Landroid/content/BroadcastReceiver;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/services/a;->a(Lin/juspay/hypersdk/ui/HyperPaymentsCallback;Landroidx/fragment/app/FragmentActivity;Lorg/json/JSONObject;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Lu/f/a/a;

.field final synthetic b:Lin/juspay/hypersdk/ui/HyperPaymentsCallback;

.field final synthetic c:Lorg/json/JSONObject;


# direct methods
.method constructor <init>(Lu/f/a/a;Lin/juspay/hypersdk/ui/HyperPaymentsCallback;Lorg/json/JSONObject;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/services/a$1;->a:Lu/f/a/a;

    iput-object p2, p0, Lin/juspay/services/a$1;->b:Lin/juspay/hypersdk/ui/HyperPaymentsCallback;

    iput-object p3, p0, Lin/juspay/services/a$1;->c:Lorg/json/JSONObject;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 7

    const-string p1, "PPSAFEMODE_RESULT"

    if-eqz p2, :cond_8

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto/16 :goto_5

    :cond_0
    :try_start_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const/4 v1, -0x1

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v2

    const v3, -0x3f1ac37b

    const/4 v4, 0x1

    if-eq v2, v3, :cond_2

    const v3, 0x3776ae8c

    if-eq v2, v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    const/4 v1, 0x0

    goto :goto_0

    :cond_2
    const-string v2, "PPSAFEMODE_LOGEVENT"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    :cond_3
    :goto_0
    if-eqz v1, :cond_5

    if-eq v1, v4, :cond_4

    goto :goto_1

    :cond_4
    invoke-static {p2}, Lin/juspay/services/a;->a(Landroid/content/Intent;)V

    goto :goto_1

    :cond_5
    const-string v0, "response"

    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lin/juspay/services/a$1;->a:Lu/f/a/a;

    invoke-virtual {v1, p0}, Lu/f/a/a;->e(Landroid/content/BroadcastReceiver;)V

    iget-object v1, p0, Lin/juspay/services/a$1;->b:Lin/juspay/hypersdk/ui/HyperPaymentsCallback;

    iget-object v2, p0, Lin/juspay/services/a$1;->c:Lorg/json/JSONObject;

    invoke-static {v1, v2, v0}, Lin/juspay/services/a;->a(Lin/juspay/hypersdk/ui/HyperPaymentsCallback;Lorg/json/JSONObject;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    :goto_2
    iget-object p1, p0, Lin/juspay/services/a$1;->a:Lu/f/a/a;

    invoke-virtual {p1, p0}, Lu/f/a/a;->e(Landroid/content/BroadcastReceiver;)V

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_4

    :catch_0
    move-exception v0

    move-object v6, v0

    :try_start_1
    const-string v1, "SafeModeSDK"

    const-string v2, "action"

    const-string v3, "system"

    const-string v4, "broadcast_receiving_error"

    const-string v5, "Error on receiving a local broadcast"

    invoke-static/range {v1 .. v6}, Lin/juspay/hypersdk/core/SdkTracker;->trackAndLogBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    goto :goto_2

    :cond_6
    :goto_3
    return-void

    :goto_4
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_7

    iget-object p1, p0, Lin/juspay/services/a$1;->a:Lu/f/a/a;

    invoke-virtual {p1, p0}, Lu/f/a/a;->e(Landroid/content/BroadcastReceiver;)V

    :cond_7
    throw v0

    :cond_8
    :goto_5
    return-void
.end method
