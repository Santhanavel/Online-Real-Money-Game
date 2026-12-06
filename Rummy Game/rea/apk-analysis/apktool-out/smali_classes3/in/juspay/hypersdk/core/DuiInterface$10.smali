.class Lin/juspay/hypersdk/core/DuiInterface$10;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/hypersdk/core/DuiInterface;->loadUrl(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lin/juspay/hypersdk/core/DuiInterface;

.field final synthetic val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

.field final synthetic val$postData:Ljava/lang/String;

.field final synthetic val$url:Ljava/lang/String;


# direct methods
.method constructor <init>(Lin/juspay/hypersdk/core/DuiInterface;Ljava/lang/String;Lin/juspay/hypersdk/ui/JuspayWebView;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/hypersdk/core/DuiInterface$10;->this$0:Lin/juspay/hypersdk/core/DuiInterface;

    iput-object p2, p0, Lin/juspay/hypersdk/core/DuiInterface$10;->val$postData:Ljava/lang/String;

    iput-object p3, p0, Lin/juspay/hypersdk/core/DuiInterface$10;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    iput-object p4, p0, Lin/juspay/hypersdk/core/DuiInterface$10;->val$url:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$10;->val$postData:Ljava/lang/String;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lin/juspay/hypersdk/core/DuiInterface$10;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    iget-object v2, p0, Lin/juspay/hypersdk/core/DuiInterface$10;->val$url:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Landroid/webkit/WebView;->postUrl(Ljava/lang/String;[B)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lin/juspay/hypersdk/core/DuiInterface$10;->val$juspayWebView:Lin/juspay/hypersdk/ui/JuspayWebView;

    iget-object v1, p0, Lin/juspay/hypersdk/core/DuiInterface$10;->val$url:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    :goto_0
    return-void
.end method
