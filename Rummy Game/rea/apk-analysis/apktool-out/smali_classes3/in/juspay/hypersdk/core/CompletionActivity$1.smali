.class synthetic Lin/juspay/hypersdk/core/CompletionActivity$1;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lin/juspay/hypersdk/core/CompletionActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$com$amazon$apay$hardened$external$model$APayError$ErrorType:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->values()[Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, Lin/juspay/hypersdk/core/CompletionActivity$1;->$SwitchMap$com$amazon$apay$hardened$external$model$APayError$ErrorType:[I

    :try_start_0
    sget-object v1, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->AUTH_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, Lin/juspay/hypersdk/core/CompletionActivity$1;->$SwitchMap$com$amazon$apay$hardened$external$model$APayError$ErrorType:[I

    sget-object v1, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->PAYMENT_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v0, Lin/juspay/hypersdk/core/CompletionActivity$1;->$SwitchMap$com$amazon$apay$hardened$external$model$APayError$ErrorType:[I

    sget-object v1, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->BROWSING_EXPERIENCE:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    return-void
.end method
