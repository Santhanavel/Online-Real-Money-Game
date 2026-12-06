.class Lin/juspay/hypersdkreact/HyperSdkReactModule$2;
.super Lin/juspay/hypersdk/ui/HyperPaymentsCallbackAdapter;
.source "HyperSdkReactModule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/hypersdkreact/HyperSdkReactModule;->initiate(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lin/juspay/hypersdkreact/HyperSdkReactModule;


# direct methods
.method constructor <init>(Lin/juspay/hypersdkreact/HyperSdkReactModule;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule$2;->this$0:Lin/juspay/hypersdkreact/HyperSdkReactModule;

    invoke-direct {p0}, Lin/juspay/hypersdk/ui/HyperPaymentsCallbackAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onEvent(Lorg/json/JSONObject;Lin/juspay/hypersdk/data/JuspayResponseHandler;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule$2;->this$0:Lin/juspay/hypersdkreact/HyperSdkReactModule;

    invoke-static {p2}, Lin/juspay/hypersdkreact/HyperSdkReactModule;->access$100(Lin/juspay/hypersdkreact/HyperSdkReactModule;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p2

    const-class v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 2
    invoke-virtual {p2, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p2

    check-cast p2, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 3
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "HyperEvent"

    invoke-interface {p2, v0, p1}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method
