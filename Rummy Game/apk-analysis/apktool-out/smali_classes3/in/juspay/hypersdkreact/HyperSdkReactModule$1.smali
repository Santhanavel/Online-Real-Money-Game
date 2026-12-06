.class Lin/juspay/hypersdkreact/HyperSdkReactModule$1;
.super Ljava/util/HashMap;
.source "HyperSdkReactModule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/hypersdkreact/HyperSdkReactModule;->getConstants()Ljava/util/Map;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/HashMap<",
        "Ljava/lang/String;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lin/juspay/hypersdkreact/HyperSdkReactModule;


# direct methods
.method constructor <init>(Lin/juspay/hypersdkreact/HyperSdkReactModule;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lin/juspay/hypersdkreact/HyperSdkReactModule$1;->this$0:Lin/juspay/hypersdkreact/HyperSdkReactModule;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    const-string p1, "HyperEvent"

    .line 2
    invoke-virtual {p0, p1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
