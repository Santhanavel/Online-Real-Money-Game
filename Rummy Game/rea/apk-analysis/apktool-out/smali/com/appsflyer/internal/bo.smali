.class public final enum Lcom/appsflyer/internal/bo;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/appsflyer/internal/bo;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum AFInAppEventParameterName:Lcom/appsflyer/internal/bo;

.field public static final enum AFInAppEventType:Lcom/appsflyer/internal/bo;

.field public static final enum AFKeystoreWrapper:Lcom/appsflyer/internal/bo;

.field private static enum AFLogger:Lcom/appsflyer/internal/bo;

.field private static enum AFLogger$LogLevel:Lcom/appsflyer/internal/bo;

.field private static enum AFVersionDeclaration:Lcom/appsflyer/internal/bo;

.field private static enum AppsFlyer2dXConversionCallback:Lcom/appsflyer/internal/bo;

.field private static enum afDebugLog:Lcom/appsflyer/internal/bo;

.field private static enum afErrorLog:Lcom/appsflyer/internal/bo;

.field private static enum afInfoLog:Lcom/appsflyer/internal/bo;

.field private static enum afRDLog:Lcom/appsflyer/internal/bo;

.field private static enum afWarnLog:Lcom/appsflyer/internal/bo;

.field private static enum getLevel:Lcom/appsflyer/internal/bo;

.field private static enum init:Lcom/appsflyer/internal/bo;

.field private static enum onAppOpenAttributionNative:Lcom/appsflyer/internal/bo;

.field private static enum onAttributionFailureNative:Lcom/appsflyer/internal/bo;

.field private static final synthetic onConversionDataSuccess:[Lcom/appsflyer/internal/bo;

.field private static enum onInstallConversionDataLoadedNative:Lcom/appsflyer/internal/bo;

.field private static enum onInstallConversionFailureNative:Lcom/appsflyer/internal/bo;

.field public static final enum valueOf:Lcom/appsflyer/internal/bo;


# instance fields
.field public final values:I


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "RC_CDN"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->AFInAppEventParameterName:Lcom/appsflyer/internal/bo;

    .line 2
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "LOAD_CACHE"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v3, v4}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->afErrorLog:Lcom/appsflyer/internal/bo;

    .line 3
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "CACHED_EVENT"

    invoke-direct {v0, v1, v4, v4}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->afRDLog:Lcom/appsflyer/internal/bo;

    .line 4
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "CONVERSION"

    const/4 v5, 0x3

    invoke-direct {v0, v1, v5, v4}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->afInfoLog:Lcom/appsflyer/internal/bo;

    .line 5
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "ONELINK"

    const/4 v6, 0x4

    invoke-direct {v0, v1, v6, v4}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->AFKeystoreWrapper:Lcom/appsflyer/internal/bo;

    .line 6
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "DLSDK"

    const/4 v7, 0x5

    invoke-direct {v0, v1, v7, v4}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->AFLogger:Lcom/appsflyer/internal/bo;

    .line 7
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "RESOLVE_ESP"

    const/4 v8, 0x6

    invoke-direct {v0, v1, v8, v4}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->valueOf:Lcom/appsflyer/internal/bo;

    .line 8
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "ATTR"

    const/4 v9, 0x7

    invoke-direct {v0, v1, v9, v4}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->afDebugLog:Lcom/appsflyer/internal/bo;

    .line 9
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "GCDSDK"

    const/16 v10, 0x8

    invoke-direct {v0, v1, v10, v5}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->AFLogger$LogLevel:Lcom/appsflyer/internal/bo;

    .line 10
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "REGISTER"

    const/16 v11, 0x9

    invoke-direct {v0, v1, v11, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->init:Lcom/appsflyer/internal/bo;

    .line 11
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "LAUNCH"

    const/16 v12, 0xa

    invoke-direct {v0, v1, v12, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->AFVersionDeclaration:Lcom/appsflyer/internal/bo;

    .line 12
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "INAPP"

    const/16 v13, 0xb

    invoke-direct {v0, v1, v13, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->getLevel:Lcom/appsflyer/internal/bo;

    .line 13
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "PURCHASE_VALIDATE"

    const/16 v14, 0xc

    invoke-direct {v0, v1, v14, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->afWarnLog:Lcom/appsflyer/internal/bo;

    .line 14
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "SDK_SERVICES"

    const/16 v15, 0xd

    invoke-direct {v0, v1, v15, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->onInstallConversionFailureNative:Lcom/appsflyer/internal/bo;

    .line 15
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "STATS"

    const/16 v15, 0xe

    invoke-direct {v0, v1, v15, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->AppsFlyer2dXConversionCallback:Lcom/appsflyer/internal/bo;

    .line 16
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "IMPRESSIONS"

    const/16 v15, 0xf

    invoke-direct {v0, v1, v15, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->AFInAppEventType:Lcom/appsflyer/internal/bo;

    .line 17
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "MONITORSDK"

    const/16 v15, 0x10

    invoke-direct {v0, v1, v15, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->onAttributionFailureNative:Lcom/appsflyer/internal/bo;

    .line 18
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "ARS_VALIDATE"

    const/16 v15, 0x11

    invoke-direct {v0, v1, v15, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->onAppOpenAttributionNative:Lcom/appsflyer/internal/bo;

    .line 19
    new-instance v0, Lcom/appsflyer/internal/bo;

    const-string v1, "ADREVENUE"

    const/16 v15, 0x12

    invoke-direct {v0, v1, v15, v6}, Lcom/appsflyer/internal/bo;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/appsflyer/internal/bo;->onInstallConversionDataLoadedNative:Lcom/appsflyer/internal/bo;

    const/16 v1, 0x13

    new-array v1, v1, [Lcom/appsflyer/internal/bo;

    .line 20
    sget-object v16, Lcom/appsflyer/internal/bo;->AFInAppEventParameterName:Lcom/appsflyer/internal/bo;

    aput-object v16, v1, v2

    sget-object v2, Lcom/appsflyer/internal/bo;->afErrorLog:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v3

    sget-object v2, Lcom/appsflyer/internal/bo;->afRDLog:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v4

    sget-object v2, Lcom/appsflyer/internal/bo;->afInfoLog:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v5

    sget-object v2, Lcom/appsflyer/internal/bo;->AFKeystoreWrapper:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v6

    sget-object v2, Lcom/appsflyer/internal/bo;->AFLogger:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v7

    sget-object v2, Lcom/appsflyer/internal/bo;->valueOf:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v8

    sget-object v2, Lcom/appsflyer/internal/bo;->afDebugLog:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v9

    sget-object v2, Lcom/appsflyer/internal/bo;->AFLogger$LogLevel:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v10

    sget-object v2, Lcom/appsflyer/internal/bo;->init:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v11

    sget-object v2, Lcom/appsflyer/internal/bo;->AFVersionDeclaration:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v12

    sget-object v2, Lcom/appsflyer/internal/bo;->getLevel:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v13

    sget-object v2, Lcom/appsflyer/internal/bo;->afWarnLog:Lcom/appsflyer/internal/bo;

    aput-object v2, v1, v14

    sget-object v2, Lcom/appsflyer/internal/bo;->onInstallConversionFailureNative:Lcom/appsflyer/internal/bo;

    const/16 v3, 0xd

    aput-object v2, v1, v3

    sget-object v2, Lcom/appsflyer/internal/bo;->AppsFlyer2dXConversionCallback:Lcom/appsflyer/internal/bo;

    const/16 v3, 0xe

    aput-object v2, v1, v3

    sget-object v2, Lcom/appsflyer/internal/bo;->AFInAppEventType:Lcom/appsflyer/internal/bo;

    const/16 v3, 0xf

    aput-object v2, v1, v3

    sget-object v2, Lcom/appsflyer/internal/bo;->onAttributionFailureNative:Lcom/appsflyer/internal/bo;

    const/16 v3, 0x10

    aput-object v2, v1, v3

    sget-object v2, Lcom/appsflyer/internal/bo;->onAppOpenAttributionNative:Lcom/appsflyer/internal/bo;

    const/16 v3, 0x11

    aput-object v2, v1, v3

    aput-object v0, v1, v15

    .line 21
    sput-object v1, Lcom/appsflyer/internal/bo;->onConversionDataSuccess:[Lcom/appsflyer/internal/bo;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput p3, p0, Lcom/appsflyer/internal/bo;->values:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/bo;
    .locals 1

    .line 1
    const-class v0, Lcom/appsflyer/internal/bo;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/appsflyer/internal/bo;

    return-object p0
.end method

.method public static values()[Lcom/appsflyer/internal/bo;
    .locals 1

    .line 1
    sget-object v0, Lcom/appsflyer/internal/bo;->onConversionDataSuccess:[Lcom/appsflyer/internal/bo;

    invoke-virtual {v0}, [Lcom/appsflyer/internal/bo;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/appsflyer/internal/bo;

    return-object v0
.end method
