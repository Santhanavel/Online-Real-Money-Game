.class final enum Lcom/clevertap/react/CleverTapModule$ErrorMessages;
.super Ljava/lang/Enum;
.source "CleverTapModule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/clevertap/react/CleverTapModule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401a
    name = "ErrorMessages"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/clevertap/react/CleverTapModule$ErrorMessages;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/clevertap/react/CleverTapModule$ErrorMessages;

.field public static final enum CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

.field public static final enum FF_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

.field public static final enum PRODUCTCONFIG_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;


# instance fields
.field private final errorMessage:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    const-string v1, "CLEVERTAP_NOT_INITIALIZED"

    const/4 v2, 0x0

    const-string v3, "CleverTap not initialized"

    invoke-direct {v0, v1, v2, v3}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    .line 2
    new-instance v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    const-string v1, "PRODUCTCONFIG_NOT_INITIALIZED"

    const/4 v3, 0x1

    const-string v4, "Product Config not initialized"

    invoke-direct {v0, v1, v3, v4}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->PRODUCTCONFIG_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    .line 3
    new-instance v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    const-string v1, "FF_NOT_INITIALIZED"

    const/4 v4, 0x2

    const-string v5, "Feature Flags not initialized"

    invoke-direct {v0, v1, v4, v5}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->FF_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    const/4 v1, 0x3

    new-array v1, v1, [Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    .line 4
    sget-object v5, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    aput-object v5, v1, v2

    sget-object v2, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->PRODUCTCONFIG_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    aput-object v2, v1, v3

    aput-object v0, v1, v4

    sput-object v1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->$VALUES:[Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput-object p3, p0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->errorMessage:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/clevertap/react/CleverTapModule$ErrorMessages;
    .locals 1

    .line 1
    const-class v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    return-object p0
.end method

.method public static values()[Lcom/clevertap/react/CleverTapModule$ErrorMessages;
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->$VALUES:[Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {v0}, [Lcom/clevertap/react/CleverTapModule$ErrorMessages;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    return-object v0
.end method


# virtual methods
.method public getErrorMessage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->errorMessage:Ljava/lang/String;

    return-object v0
.end method
