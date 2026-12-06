.class public Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;
.super Ljava/lang/Thread;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lin/juspay/hypersdk/core/UPIUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SendSmsThread"
.end annotation


# instance fields
.field callback:Ljava/lang/String;

.field counter:Ljava/lang/Integer;

.field length:Ljava/lang/Integer;

.field mobileNumber:Ljava/lang/String;

.field private sentSmsListener:Landroid/content/BroadcastReceiver;

.field simSlot:Ljava/lang/String;

.field final synthetic this$0:Lin/juspay/hypersdk/core/UPIUtils;

.field token:Ljava/lang/String;

.field tries:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Lin/juspay/hypersdk/core/UPIUtils;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    const/4 p1, 0x0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->counter:Ljava/lang/Integer;

    iput-object p2, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->simSlot:Ljava/lang/String;

    iput-object p3, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->mobileNumber:Ljava/lang/String;

    iput-object p4, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->token:Ljava/lang/String;

    iput-object p5, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->callback:Ljava/lang/String;

    iput-object p6, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->tries:Ljava/lang/Integer;

    iput-object p7, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->length:Ljava/lang/Integer;

    return-void
.end method

.method static synthetic access$000(Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;)Landroid/content/BroadcastReceiver;
    .locals 0

    iget-object p0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->sentSmsListener:Landroid/content/BroadcastReceiver;

    return-object p0
.end method


# virtual methods
.method public run()V
    .locals 7

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x0

    const/16 v2, 0x17

    if-lt v0, v2, :cond_0

    const/high16 v0, 0x4000000

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v2, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {v2}, Lin/juspay/hypersdk/core/UPIUtils;->getActivity()Landroid/app/Activity;

    move-result-object v2

    new-instance v3, Landroid/content/Intent;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "SMS_SENT"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->mobileNumber:Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {v2, v1, v3, v0}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v0

    new-instance v1, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;

    invoke-direct {v1, p0, v0}, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread$1;-><init>(Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;Landroid/app/PendingIntent;)V

    iput-object v1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->sentSmsListener:Landroid/content/BroadcastReceiver;

    iget-object v1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {v1}, Lin/juspay/hypersdk/core/UPIUtils;->getActivity()Landroid/app/Activity;

    move-result-object v1

    iget-object v2, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->sentSmsListener:Landroid/content/BroadcastReceiver;

    new-instance v3, Landroid/content/IntentFilter;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->mobileNumber:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2, v3}, Landroid/app/Activity;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->sendSMS(Landroid/app/PendingIntent;)V

    return-void
.end method

.method public sendCallback(Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const-string v1, "window.callUICallback(\""

    const/4 v2, -0x1

    if-ne v0, v2, :cond_0

    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {p1}, Lin/juspay/hypersdk/core/UPIUtils;->getDynamicUI()Lin/juspay/mystique/DynamicUI;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->callback:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\", \"SUCCESS\")"

    :goto_0
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    :goto_1
    invoke-virtual {p1, p2}, Lin/juspay/mystique/DynamicUI;->addJsToWebView(Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {p1}, Lin/juspay/hypersdk/core/UPIUtils;->getDynamicUI()Lin/juspay/mystique/DynamicUI;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->callback:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\", \"GENERIC_FAILURE"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-nez v1, :cond_1

    const-string p2, ""

    goto :goto_2

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "_"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    :goto_2
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\", \"837\")"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p2

    const/4 v0, 0x4

    if-ne p2, v0, :cond_3

    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {p1}, Lin/juspay/hypersdk/core/UPIUtils;->getDynamicUI()Lin/juspay/mystique/DynamicUI;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->callback:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\", \"NO_SERVICE\", \"838\")"

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p2

    const/4 v0, 0x3

    if-ne p2, v0, :cond_4

    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {p1}, Lin/juspay/hypersdk/core/UPIUtils;->getDynamicUI()Lin/juspay/mystique/DynamicUI;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->callback:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\", \"NULL_PDU\", \"839\")"

    goto/16 :goto_0

    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/4 p2, 0x2

    if-ne p1, p2, :cond_5

    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {p1}, Lin/juspay/hypersdk/core/UPIUtils;->getDynamicUI()Lin/juspay/mystique/DynamicUI;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->callback:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\", \"RADIO_OFF\", \"840\")"

    goto/16 :goto_0

    :cond_5
    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {p1}, Lin/juspay/hypersdk/core/UPIUtils;->getDynamicUI()Lin/juspay/mystique/DynamicUI;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->callback:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\", \"EXCEPTION\", \"837\")"

    goto/16 :goto_0

    :goto_3
    iget-object p1, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {p1}, Lin/juspay/hypersdk/core/UPIUtils;->getActivity()Landroid/app/Activity;

    move-result-object p1

    iget-object p2, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->sentSmsListener:Landroid/content/BroadcastReceiver;

    invoke-virtual {p1, p2}, Landroid/app/Activity;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    return-void
.end method

.method public sendSMS(Landroid/app/PendingIntent;)V
    .locals 9

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->counter:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->counter:Ljava/lang/Integer;

    new-instance v0, Lin/juspay/hypersdk/core/PaymentUtils;

    invoke-direct {v0}, Lin/juspay/hypersdk/core/PaymentUtils;-><init>()V

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {v0}, Lin/juspay/hypersdk/core/UPIUtils;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->this$0:Lin/juspay/hypersdk/core/UPIUtils;

    invoke-virtual {v0}, Lin/juspay/hypersdk/core/UPIUtils;->getHyperFragment()Lin/juspay/hypersdk/HyperFragment;

    move-result-object v2

    iget-object v0, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->simSlot:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    iget-object v4, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->mobileNumber:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->token:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lin/juspay/hypersdk/core/UPIUtils$SendSmsThread;->mobileNumber:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v5, 0x0

    const/4 v8, 0x0

    move-object v7, p1

    invoke-static/range {v1 .. v8}, Lin/juspay/hypersdk/core/PaymentUtils;->sendSMS(Landroid/content/Context;Lin/juspay/hypersdk/HyperFragment;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)Z

    return-void
.end method
