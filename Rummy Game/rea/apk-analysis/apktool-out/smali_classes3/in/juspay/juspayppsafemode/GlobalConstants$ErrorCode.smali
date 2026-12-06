.class public final enum Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lin/juspay/juspayppsafemode/GlobalConstants;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ErrorCode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic $VALUES:[Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

.field public static final enum API_FAILURE:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

.field public static final enum INVALID_REQUEST:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

.field public static final enum PENDING_ORDER_STATUS:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

.field public static final enum SOMETHING_WENT_WRONG:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

.field public static final enum USER_ABORTED:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;


# instance fields
.field public final message:Ljava/lang/String;

.field public final status:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 9

    new-instance v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    const-string v1, "USER_ABORTED"

    const/4 v2, 0x0

    const-string v3, "User aborted with a BackPress"

    const-string v4, "backpressed"

    invoke-direct {v0, v1, v2, v3, v4}, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->USER_ABORTED:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    new-instance v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    const-string v1, "INVALID_REQUEST"

    const/4 v3, 0x1

    const-string v4, "Please check if all the values were passed correctly while opening SDK"

    const-string v5, "invalidrequest"

    invoke-direct {v0, v1, v3, v4, v5}, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->INVALID_REQUEST:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    new-instance v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    const-string v1, "API_FAILURE"

    const/4 v4, 0x2

    const-string v5, "Either internet was down or API call was a failure"

    const-string v6, "apifailure"

    invoke-direct {v0, v1, v4, v5, v6}, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->API_FAILURE:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    new-instance v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    const-string v1, "PENDING_ORDER_STATUS"

    const/4 v5, 0x3

    const-string v6, "User completed the flow (return URL of the merchant was called). Please check the status at the server side."

    const-string v7, "pendingorderstatus"

    invoke-direct {v0, v1, v5, v6, v7}, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->PENDING_ORDER_STATUS:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    new-instance v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    const-string v1, "SOMETHING_WENT_WRONG"

    const/4 v6, 0x4

    const-string v7, "Something went wrong in SDK or at the Server. Please contact Juspay with the orderId"

    const-string v8, "somethingwentwrong"

    invoke-direct {v0, v1, v6, v7, v8}, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->SOMETHING_WENT_WRONG:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    const/4 v1, 0x5

    new-array v1, v1, [Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    sget-object v7, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->USER_ABORTED:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    aput-object v7, v1, v2

    sget-object v2, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->INVALID_REQUEST:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    aput-object v2, v1, v3

    sget-object v2, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->API_FAILURE:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    aput-object v2, v1, v4

    sget-object v2, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->PENDING_ORDER_STATUS:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    aput-object v2, v1, v5

    aput-object v0, v1, v6

    sput-object v1, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->$VALUES:[Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->message:Ljava/lang/String;

    iput-object p4, p0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->status:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;
    .locals 1

    const-class v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    return-object p0
.end method

.method public static values()[Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;
    .locals 1

    sget-object v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->$VALUES:[Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    invoke-virtual {v0}, [Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->message:Ljava/lang/String;

    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->status:Ljava/lang/String;

    return-object v0
.end method
