.class Lin/juspay/hypersdk/core/DuiInterface$8;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/hypersdk/core/DuiInterface;->runInJuspayWebView(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lin/juspay/hypersdk/core/DuiInterface;

.field final synthetic val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

.field final synthetic val$methodName:Ljava/lang/String;


# direct methods
.method constructor <init>(Lin/juspay/hypersdk/core/DuiInterface;Ljava/lang/String;Lin/juspay/hypersdk/ui/JuspayWebView;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->this$0:Lin/juspay/hypersdk/core/DuiInterface;

    iput-object p2, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$methodName:Ljava/lang/String;

    iput-object p3, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$methodName:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "loadFirstPage"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x6

    goto :goto_1

    :sswitch_1
    const-string v1, "goForward"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x5

    goto :goto_1

    :sswitch_2
    const-string v1, "reload"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x3

    goto :goto_1

    :sswitch_3
    const-string v1, "goBack"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_1

    :sswitch_4
    const-string v1, "requestPasswordKeyboardShow"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    goto :goto_1

    :sswitch_5
    const-string v1, "requestNumericKeyboardShow"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_1

    :sswitch_6
    const-string v1, "requestPhoneKeyboardShow"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_1

    :cond_0
    :goto_0
    const/4 v0, -0x1

    :goto_1
    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$methodName:Ljava/lang/String;

    const-string v1, "system"

    const-string v2, "error"

    const-string v3, "run_in_juspay_webview"

    const-string v4, "missing"

    invoke-static {v1, v2, v3, v4, v0}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootAction(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_2

    :pswitch_0
    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->this$0:Lin/juspay/hypersdk/core/DuiInterface;

    iget-object v0, v0, Lin/juspay/hypersdk/core/DuiInterface;->browserFragment:Lin/juspay/hypersdk/HyperFragment;

    invoke-virtual {v0}, Lin/juspay/hypersdk/HyperFragment;->loadPage()V

    goto :goto_2

    :pswitch_1
    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->goForward()V

    goto :goto_2

    :pswitch_2
    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    goto :goto_2

    :pswitch_3
    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    invoke-static {v0}, Lin/juspay/hypersdk/core/PaymentUtils;->refreshPage(Lin/juspay/hypersdk/ui/JuspayWebView;)V

    goto :goto_2

    :pswitch_4
    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    invoke-virtual {v0}, Lin/juspay/hypersdk/ui/JuspayWebView;->requestPasswordKeyboardShow()V

    goto :goto_2

    :pswitch_5
    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    invoke-virtual {v0}, Lin/juspay/hypersdk/ui/JuspayWebView;->requestPhoneKeyboardShow()V

    goto :goto_2

    :pswitch_6
    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$8;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    invoke-virtual {v0}, Lin/juspay/hypersdk/ui/JuspayWebView;->requestNumericKeyboardShow()V

    :goto_2
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x7a97cebd -> :sswitch_6
        -0x5df3efde -> :sswitch_5
        -0x4f114112 -> :sswitch_4
        -0x4a012e11 -> :sswitch_3
        -0x37b57e67 -> :sswitch_2
        -0x12f8b743 -> :sswitch_1
        0x4c034f19 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
