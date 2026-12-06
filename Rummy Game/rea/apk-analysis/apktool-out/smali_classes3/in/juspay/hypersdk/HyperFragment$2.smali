.class Lin/juspay/hypersdk/HyperFragment$2;
.super Ljava/lang/Thread;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/hypersdk/HyperFragment;->doHeadCalls()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lin/juspay/hypersdk/HyperFragment;


# direct methods
.method constructor <init>(Lin/juspay/hypersdk/HyperFragment;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/hypersdk/HyperFragment$2;->this$0:Lin/juspay/hypersdk/HyperFragment;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    const-string v0, "sandbox"

    const-string v1, "production"

    :try_start_0
    iget-object v2, p0, Lin/juspay/hypersdk/HyperFragment$2;->this$0:Lin/juspay/hypersdk/HyperFragment;

    invoke-static {v2}, Lin/juspay/hypersdk/HyperFragment;->access$000(Lin/juspay/hypersdk/HyperFragment;)Lorg/json/JSONObject;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    iget-object v2, p0, Lin/juspay/hypersdk/HyperFragment$2;->this$0:Lin/juspay/hypersdk/HyperFragment;

    invoke-static {v2}, Lin/juspay/hypersdk/HyperFragment;->access$000(Lin/juspay/hypersdk/HyperFragment;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v4, "payload"

    invoke-virtual {v2, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    iget-object v4, p0, Lin/juspay/hypersdk/HyperFragment$2;->this$0:Lin/juspay/hypersdk/HyperFragment;

    invoke-static {v4}, Lin/juspay/hypersdk/HyperFragment;->access$100(Lin/juspay/hypersdk/HyperFragment;)Lin/juspay/hypersdk/core/JuspayServices;

    move-result-object v4

    invoke-virtual {v4}, Lin/juspay/hypersdk/core/JuspayServices;->getSdkConfigService()Lin/juspay/hypersdk/services/SdkConfigService;

    move-result-object v4

    invoke-virtual {v4}, Lin/juspay/hypersdk/services/SdkConfigService;->getSdkConfig()Lorg/json/JSONObject;

    move-result-object v4

    const-string v5, "headURLs"

    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    if-eqz v2, :cond_4

    if-nez v4, :cond_1

    goto :goto_3

    :cond_1
    const-string v5, "environment"

    invoke-virtual {v2, v5, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v4, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    goto :goto_1

    :cond_2
    invoke-virtual {v4, v1}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v0

    :goto_1
    if-nez v0, :cond_3

    return-void

    :cond_3
    iget-object v1, p0, Lin/juspay/hypersdk/HyperFragment$2;->this$0:Lin/juspay/hypersdk/HyperFragment;

    invoke-static {v1}, Lin/juspay/hypersdk/HyperFragment;->access$200(Lin/juspay/hypersdk/HyperFragment;)Lin/juspay/hypersdk/core/DuiInterface;

    move-result-object v1

    instance-of v1, v1, Lin/juspay/hypersdk/core/JBridge;

    if-eqz v1, :cond_5

    iget-object v1, p0, Lin/juspay/hypersdk/HyperFragment$2;->this$0:Lin/juspay/hypersdk/HyperFragment;

    invoke-static {v1}, Lin/juspay/hypersdk/HyperFragment;->access$200(Lin/juspay/hypersdk/HyperFragment;)Lin/juspay/hypersdk/core/DuiInterface;

    move-result-object v1

    check-cast v1, Lin/juspay/hypersdk/core/JBridge;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lin/juspay/hypersdk/core/JBridge;->getNetUtils(Z)Lin/juspay/hypersdk/utils/network/NetUtils;

    move-result-object v1

    :goto_2
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    move-result v4

    if-ge v2, v4, :cond_5

    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4, v3, v3}, Lin/juspay/hypersdk/utils/network/NetUtils;->doHead(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_4
    :goto_3
    return-void

    :catch_0
    move-exception v0

    move-object v6, v0

    const-string v1, "HyperFragment"

    const-string v2, "api_call"

    const-string v3, "network"

    const-string v4, "hyper_fragment"

    const-string v5, "Exception while trying to make head calls to urls"

    invoke-static/range {v1 .. v6}, Lin/juspay/hypersdk/core/SdkTracker;->trackAndLogBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_5
    return-void
.end method
