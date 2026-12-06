.class public final enum Lin/juspay/hypersdk/core/MerchantViewType;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lin/juspay/hypersdk/core/MerchantViewType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lin/juspay/hypersdk/core/MerchantViewType;

.field public static final enum FOOTER:Lin/juspay/hypersdk/core/MerchantViewType;

.field public static final enum FOOTER_ATTACHED:Lin/juspay/hypersdk/core/MerchantViewType;

.field public static final enum HEADER:Lin/juspay/hypersdk/core/MerchantViewType;

.field public static final enum HEADER_ATTACHED:Lin/juspay/hypersdk/core/MerchantViewType;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lin/juspay/hypersdk/core/MerchantViewType;

    const-string v1, "HEADER"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lin/juspay/hypersdk/core/MerchantViewType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lin/juspay/hypersdk/core/MerchantViewType;->HEADER:Lin/juspay/hypersdk/core/MerchantViewType;

    new-instance v0, Lin/juspay/hypersdk/core/MerchantViewType;

    const-string v1, "HEADER_ATTACHED"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lin/juspay/hypersdk/core/MerchantViewType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lin/juspay/hypersdk/core/MerchantViewType;->HEADER_ATTACHED:Lin/juspay/hypersdk/core/MerchantViewType;

    new-instance v0, Lin/juspay/hypersdk/core/MerchantViewType;

    const-string v1, "FOOTER"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Lin/juspay/hypersdk/core/MerchantViewType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lin/juspay/hypersdk/core/MerchantViewType;->FOOTER:Lin/juspay/hypersdk/core/MerchantViewType;

    new-instance v0, Lin/juspay/hypersdk/core/MerchantViewType;

    const-string v1, "FOOTER_ATTACHED"

    const/4 v5, 0x3

    invoke-direct {v0, v1, v5}, Lin/juspay/hypersdk/core/MerchantViewType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lin/juspay/hypersdk/core/MerchantViewType;->FOOTER_ATTACHED:Lin/juspay/hypersdk/core/MerchantViewType;

    const/4 v1, 0x4

    new-array v1, v1, [Lin/juspay/hypersdk/core/MerchantViewType;

    sget-object v6, Lin/juspay/hypersdk/core/MerchantViewType;->HEADER:Lin/juspay/hypersdk/core/MerchantViewType;

    aput-object v6, v1, v2

    sget-object v2, Lin/juspay/hypersdk/core/MerchantViewType;->HEADER_ATTACHED:Lin/juspay/hypersdk/core/MerchantViewType;

    aput-object v2, v1, v3

    sget-object v2, Lin/juspay/hypersdk/core/MerchantViewType;->FOOTER:Lin/juspay/hypersdk/core/MerchantViewType;

    aput-object v2, v1, v4

    aput-object v0, v1, v5

    sput-object v1, Lin/juspay/hypersdk/core/MerchantViewType;->$VALUES:[Lin/juspay/hypersdk/core/MerchantViewType;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lin/juspay/hypersdk/core/MerchantViewType;
    .locals 1

    const-class v0, Lin/juspay/hypersdk/core/MerchantViewType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lin/juspay/hypersdk/core/MerchantViewType;

    return-object p0
.end method

.method public static values()[Lin/juspay/hypersdk/core/MerchantViewType;
    .locals 1

    sget-object v0, Lin/juspay/hypersdk/core/MerchantViewType;->$VALUES:[Lin/juspay/hypersdk/core/MerchantViewType;

    invoke-virtual {v0}, [Lin/juspay/hypersdk/core/MerchantViewType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lin/juspay/hypersdk/core/MerchantViewType;

    return-object v0
.end method
