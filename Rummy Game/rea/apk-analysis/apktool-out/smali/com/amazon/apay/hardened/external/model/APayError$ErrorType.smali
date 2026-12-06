.class public final enum Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/amazon/apay/hardened/external/model/APayError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ErrorType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum AUTH_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

.field public static final enum BROWSING_EXPERIENCE:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

.field public static final enum PAYMENT_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

.field public static final synthetic a:[Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;


# direct methods
.method public static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    const-string v1, "AUTH_ERROR"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->AUTH_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    .line 2
    new-instance v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    const-string v1, "PAYMENT_ERROR"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->PAYMENT_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    .line 3
    new-instance v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    const-string v1, "BROWSING_EXPERIENCE"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->BROWSING_EXPERIENCE:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    const/4 v1, 0x3

    new-array v1, v1, [Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    .line 4
    sget-object v5, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->AUTH_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    aput-object v5, v1, v2

    sget-object v2, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->PAYMENT_ERROR:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    aput-object v2, v1, v3

    aput-object v0, v1, v4

    sput-object v1, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->a:[Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;
    .locals 1

    .line 1
    const-class v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    return-object p0
.end method

.method public static values()[Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;
    .locals 1

    .line 1
    sget-object v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->a:[Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    invoke-virtual {v0}, [Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    return-object v0
.end method
