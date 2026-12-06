.class public Lin/juspay/hypersdk/utils/IntegrationUtils;
.super Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getAppName(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    sget v0, Lin/juspay/hypersdk/R$string;->godel_app_name:I

    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getSdkInfo(Landroid/content/Context;)Lin/juspay/hypersdk/data/SdkInfo;
    .locals 4

    invoke-static {p0}, Lin/juspay/hypersdk/utils/IntegrationUtils;->getAppName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0}, Lin/juspay/hypersdk/utils/IntegrationUtils;->getVersion(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lin/juspay/hypersdk/data/SdkInfo;

    invoke-static {p0}, Lin/juspay/hypersdk/utils/IntegrationUtils;->isSdkDebuggable(Landroid/content/Context;)Z

    move-result v3

    invoke-static {p0}, Lin/juspay/hypersdk/utils/IntegrationUtils;->usesLocalAssets(Landroid/content/Context;)Z

    move-result p0

    invoke-direct {v2, v0, v1, v3, p0}, Lin/juspay/hypersdk/data/SdkInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZ)V

    return-object v2
.end method

.method private static getVersion(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    sget v0, Lin/juspay/hypersdk/R$string;->godel_version:I

    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static varargs isClassPresent([Ljava/lang/String;)Z
    .locals 4

    const/4 v0, 0x0

    :try_start_0
    array-length v1, p0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, p0, v2

    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x1

    return p0

    :catch_0
    return v0
.end method

.method private static isSdkDebuggable(Landroid/content/Context;)Z
    .locals 1

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v0, Lin/juspay/hypersdk/R$bool;->godel_debuggable:I

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p0

    return p0
.end method

.method private static usesLocalAssets(Landroid/content/Context;)Z
    .locals 1

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v0, Lin/juspay/hypersdk/R$bool;->use_local_assets:I

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p0

    return p0
.end method
