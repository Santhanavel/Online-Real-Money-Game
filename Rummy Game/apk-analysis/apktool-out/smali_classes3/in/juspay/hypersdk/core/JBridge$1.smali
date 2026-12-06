.class Lin/juspay/hypersdk/core/JBridge$1;
.super Lin/juspay/hypersdk/core/UPIUtils;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/hypersdk/core/JBridge;-><init>(Lin/juspay/hypersdk/core/JuspayServices;Landroid/app/Activity;Lin/juspay/hypersdk/HyperFragment;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lin/juspay/hypersdk/core/JBridge;


# direct methods
.method constructor <init>(Lin/juspay/hypersdk/core/JBridge;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/hypersdk/core/JBridge$1;->this$0:Lin/juspay/hypersdk/core/JBridge;

    invoke-direct {p0}, Lin/juspay/hypersdk/core/UPIUtils;-><init>()V

    return-void
.end method


# virtual methods
.method public getActivity()Landroid/app/Activity;
    .locals 1

    iget-object v0, p0, Lin/juspay/hypersdk/core/JBridge$1;->this$0:Lin/juspay/hypersdk/core/JBridge;

    invoke-static {v0}, Lin/juspay/hypersdk/core/JBridge;->access$000(Lin/juspay/hypersdk/core/JBridge;)Landroid/app/Activity;

    move-result-object v0

    return-object v0
.end method

.method public getContext()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lin/juspay/hypersdk/core/JBridge$1;->this$0:Lin/juspay/hypersdk/core/JBridge;

    invoke-static {v0}, Lin/juspay/hypersdk/core/JBridge;->access$000(Lin/juspay/hypersdk/core/JBridge;)Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method public getDynamicUI()Lin/juspay/mystique/DynamicUI;
    .locals 1

    iget-object v0, p0, Lin/juspay/hypersdk/core/JBridge$1;->this$0:Lin/juspay/hypersdk/core/JBridge;

    invoke-static {v0}, Lin/juspay/hypersdk/core/JBridge;->access$100(Lin/juspay/hypersdk/core/JBridge;)Lin/juspay/hypersdk/core/JuspayServices;

    move-result-object v0

    invoke-virtual {v0}, Lin/juspay/hypersdk/core/JuspayServices;->getDynamicUI()Lin/juspay/mystique/DynamicUI;

    move-result-object v0

    return-object v0
.end method

.method public getHyperFragment()Lin/juspay/hypersdk/HyperFragment;
    .locals 1

    iget-object v0, p0, Lin/juspay/hypersdk/core/JBridge$1;->this$0:Lin/juspay/hypersdk/core/JBridge;

    iget-object v0, v0, Lin/juspay/hypersdk/core/DuiInterface;->browserFragment:Lin/juspay/hypersdk/HyperFragment;

    return-object v0
.end method
