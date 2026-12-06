.class public Lin/juspay/juspayppsafemode/GlobalConstants;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;
    }
.end annotation


# static fields
.field public static final BASE_URL_PROD:Ljava/lang/String; = "https://api.juspay.in"

.field public static final BASE_URL_SANDBOX:Ljava/lang/String; = "https://sandbox.juspay.in"

.field public static ENVIRONMENT:Ljava/lang/String; = "prod"

.field public static final INTENT_LOG_ACTION:Ljava/lang/String; = "PPSAFEMODE_LOGEVENT"

.field public static final INTENT_RESULT_ACTION:Ljava/lang/String; = "PPSAFEMODE_RESULT"

.field public static final NON_TERMINAL_STATUS:[Ljava/lang/String;

.field public static final ORDER_CREATE_URL_V2:Ljava/lang/String; = "/v2/orders"

.field public static final ORDER_STATUS_URL:Ljava/lang/String; = "/order/payment-status"


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    const-string v0, "NEW"

    const-string v1, "CREATED"

    const-string v2, "STARTED"

    const-string v3, "PENDING_VBV"

    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lin/juspay/juspayppsafemode/GlobalConstants;->NON_TERMINAL_STATUS:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getBaseURL()Ljava/lang/String;
    .locals 2

    invoke-static {}, Lin/juspay/juspayppsafemode/GlobalConstants;->getEnv()Ljava/lang/String;

    move-result-object v0

    const-string v1, "prod"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "https://api.juspay.in"

    return-object v0

    :cond_0
    const-string v0, "https://sandbox.juspay.in"

    return-object v0
.end method

.method public static getEnv()Ljava/lang/String;
    .locals 4

    const-string v0, "sandbox"

    const-string v1, "pre_prod"

    const-string v2, "prod"

    const-string v3, "dev"

    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Lin/juspay/juspayppsafemode/GlobalConstants;->ENVIRONMENT:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lin/juspay/juspayppsafemode/GlobalConstants;->ENVIRONMENT:Ljava/lang/String;

    return-object v0

    :cond_0
    return-object v2
.end method

.method public static setEnv(Ljava/lang/String;)V
    .locals 0

    sput-object p0, Lin/juspay/juspayppsafemode/GlobalConstants;->ENVIRONMENT:Ljava/lang/String;

    return-void
.end method
