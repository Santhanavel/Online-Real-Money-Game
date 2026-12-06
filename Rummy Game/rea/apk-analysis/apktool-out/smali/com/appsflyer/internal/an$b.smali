.class final enum Lcom/appsflyer/internal/an$b;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/an;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/appsflyer/internal/an$b;",
        ">;"
    }
.end annotation


# static fields
.field private static enum AFInAppEventParameterName:Lcom/appsflyer/internal/an$b;

.field private static enum AFInAppEventType:Lcom/appsflyer/internal/an$b;

.field public static final enum AFKeystoreWrapper:Lcom/appsflyer/internal/an$b;

.field private static enum AFLogger:Lcom/appsflyer/internal/an$b;

.field private static enum AFLogger$LogLevel:Lcom/appsflyer/internal/an$b;

.field private static enum AFVersionDeclaration:Lcom/appsflyer/internal/an$b;

.field private static enum afDebugLog:Lcom/appsflyer/internal/an$b;

.field private static enum afErrorLog:Lcom/appsflyer/internal/an$b;

.field private static enum afInfoLog:Lcom/appsflyer/internal/an$b;

.field private static enum afRDLog:Lcom/appsflyer/internal/an$b;

.field private static enum afWarnLog:Lcom/appsflyer/internal/an$b;

.field private static enum getLevel:Lcom/appsflyer/internal/an$b;

.field private static enum init:Lcom/appsflyer/internal/an$b;

.field private static final synthetic onAttributionFailureNative:[Lcom/appsflyer/internal/an$b;

.field private static enum valueOf:Lcom/appsflyer/internal/an$b;

.field private static enum values:Lcom/appsflyer/internal/an$b;


# instance fields
.field private final onInstallConversionDataLoadedNative:Ljava/lang/String;

.field private final onInstallConversionFailureNative:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "ADOBE_AIR"

    const/4 v2, 0x0

    const-string v3, "android_adobe_air"

    const-string v4, "com.appsflyer.adobeair.AppsFlyerExtension"

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->AFInAppEventType:Lcom/appsflyer/internal/an$b;

    .line 2
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "ADOBE_MOBILE_SDK"

    const/4 v3, 0x1

    const-string v4, "android_adobe_mobile"

    const-string v5, "com.appsflyer.adobeextension.AppsFlyerAdobeExtension"

    invoke-direct {v0, v1, v3, v4, v5}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->AFInAppEventParameterName:Lcom/appsflyer/internal/an$b;

    .line 3
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "COCOS2DX"

    const/4 v4, 0x2

    const-string v5, "android_cocos2dx"

    const-string v6, "org.cocos2dx.lib.Cocos2dxActivity"

    invoke-direct {v0, v1, v4, v5, v6}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->values:Lcom/appsflyer/internal/an$b;

    .line 4
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "CORDOVA"

    const/4 v5, 0x3

    const-string v6, "android_cordova"

    const-string v7, "com.appsflyer.cordova.plugin.AppsFlyerPlugin"

    invoke-direct {v0, v1, v5, v6, v7}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->valueOf:Lcom/appsflyer/internal/an$b;

    .line 5
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "DEFAULT"

    const/4 v6, 0x4

    const-string v7, "android_native"

    invoke-direct {v0, v1, v6, v7, v7}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->AFKeystoreWrapper:Lcom/appsflyer/internal/an$b;

    .line 6
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "FLUTTER"

    const/4 v7, 0x5

    const-string v8, "android_flutter"

    const-string v9, "com.appsflyer.appsflyersdk.AppsflyerSdkPlugin"

    invoke-direct {v0, v1, v7, v8, v9}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->afInfoLog:Lcom/appsflyer/internal/an$b;

    .line 7
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "M_PARTICLE"

    const/4 v8, 0x6

    const-string v9, "android_mparticle"

    const-string v10, "com.mparticle.kits.AppsFlyerKit"

    invoke-direct {v0, v1, v8, v9, v10}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->afErrorLog:Lcom/appsflyer/internal/an$b;

    .line 8
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "NATIVE_SCRIPT"

    const/4 v9, 0x7

    const-string v10, "android_native_script"

    const-string v11, "com.tns.NativeScriptActivity"

    invoke-direct {v0, v1, v9, v10, v11}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->AFLogger:Lcom/appsflyer/internal/an$b;

    .line 9
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "EXPO"

    const/16 v10, 0x8

    const-string v11, "android_expo"

    const-string v12, "expo.modules.devmenu.react.DevMenuAwareReactActivity"

    invoke-direct {v0, v1, v10, v11, v12}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->afDebugLog:Lcom/appsflyer/internal/an$b;

    .line 10
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "REACT_NATIVE"

    const/16 v11, 0x9

    const-string v12, "android_reactNative"

    const-string v13, "com.appsflyer.reactnative.RNAppsFlyerModule"

    invoke-direct {v0, v1, v11, v12, v13}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->afRDLog:Lcom/appsflyer/internal/an$b;

    .line 11
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "SEGMENT"

    const/16 v12, 0xa

    const-string v13, "android_segment"

    const-string v14, "com.segment.analytics.android.integrations.appsflyer.AppsflyerIntegration"

    invoke-direct {v0, v1, v12, v13, v14}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->init:Lcom/appsflyer/internal/an$b;

    .line 12
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "UNITY"

    const/16 v13, 0xb

    const-string v14, "android_unity"

    const-string v15, "com.appsflyer.unity.AppsFlyerAndroidWrapper"

    invoke-direct {v0, v1, v13, v14, v15}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->AFLogger$LogLevel:Lcom/appsflyer/internal/an$b;

    .line 13
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "UNREAL_ENGINE"

    const/16 v14, 0xc

    const-string v15, "android_unreal"

    const-string v13, "com.epicgames.ue4.GameActivity"

    invoke-direct {v0, v1, v14, v15, v13}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->afWarnLog:Lcom/appsflyer/internal/an$b;

    .line 14
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "XAMARIN"

    const/16 v13, 0xd

    const-string v15, "android_xamarin"

    const-string v14, "mono.android.Runtime"

    invoke-direct {v0, v1, v13, v15, v14}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->AFVersionDeclaration:Lcom/appsflyer/internal/an$b;

    .line 15
    new-instance v0, Lcom/appsflyer/internal/an$b;

    const-string v1, "CAPACITOR"

    const/16 v14, 0xe

    const-string v15, "android_capacitor"

    const-string v13, "capacitor.plugin.appsflyer.sdk.AppsFlyerPlugin"

    invoke-direct {v0, v1, v14, v15, v13}, Lcom/appsflyer/internal/an$b;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    sput-object v0, Lcom/appsflyer/internal/an$b;->getLevel:Lcom/appsflyer/internal/an$b;

    const/16 v1, 0xf

    new-array v1, v1, [Lcom/appsflyer/internal/an$b;

    .line 16
    sget-object v13, Lcom/appsflyer/internal/an$b;->AFInAppEventType:Lcom/appsflyer/internal/an$b;

    aput-object v13, v1, v2

    sget-object v2, Lcom/appsflyer/internal/an$b;->AFInAppEventParameterName:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v3

    sget-object v2, Lcom/appsflyer/internal/an$b;->values:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v4

    sget-object v2, Lcom/appsflyer/internal/an$b;->valueOf:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v5

    sget-object v2, Lcom/appsflyer/internal/an$b;->AFKeystoreWrapper:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v6

    sget-object v2, Lcom/appsflyer/internal/an$b;->afInfoLog:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v7

    sget-object v2, Lcom/appsflyer/internal/an$b;->afErrorLog:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v8

    sget-object v2, Lcom/appsflyer/internal/an$b;->AFLogger:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v9

    sget-object v2, Lcom/appsflyer/internal/an$b;->afDebugLog:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v10

    sget-object v2, Lcom/appsflyer/internal/an$b;->afRDLog:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v11

    sget-object v2, Lcom/appsflyer/internal/an$b;->init:Lcom/appsflyer/internal/an$b;

    aput-object v2, v1, v12

    sget-object v2, Lcom/appsflyer/internal/an$b;->AFLogger$LogLevel:Lcom/appsflyer/internal/an$b;

    const/16 v3, 0xb

    aput-object v2, v1, v3

    sget-object v2, Lcom/appsflyer/internal/an$b;->afWarnLog:Lcom/appsflyer/internal/an$b;

    const/16 v3, 0xc

    aput-object v2, v1, v3

    sget-object v2, Lcom/appsflyer/internal/an$b;->AFVersionDeclaration:Lcom/appsflyer/internal/an$b;

    const/16 v3, 0xd

    aput-object v2, v1, v3

    aput-object v0, v1, v14

    .line 17
    sput-object v1, Lcom/appsflyer/internal/an$b;->onAttributionFailureNative:[Lcom/appsflyer/internal/an$b;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput-object p3, p0, Lcom/appsflyer/internal/an$b;->onInstallConversionDataLoadedNative:Ljava/lang/String;

    .line 3
    iput-object p4, p0, Lcom/appsflyer/internal/an$b;->onInstallConversionFailureNative:Ljava/lang/String;

    return-void
.end method

.method static synthetic AFInAppEventParameterName(Lcom/appsflyer/internal/an$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/appsflyer/internal/an$b;->onInstallConversionFailureNative:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic AFKeystoreWrapper(Lcom/appsflyer/internal/an$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/appsflyer/internal/an$b;->onInstallConversionDataLoadedNative:Ljava/lang/String;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/an$b;
    .locals 1

    .line 1
    const-class v0, Lcom/appsflyer/internal/an$b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/appsflyer/internal/an$b;

    return-object p0
.end method

.method public static values()[Lcom/appsflyer/internal/an$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/appsflyer/internal/an$b;->onAttributionFailureNative:[Lcom/appsflyer/internal/an$b;

    invoke-virtual {v0}, [Lcom/appsflyer/internal/an$b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/appsflyer/internal/an$b;

    return-object v0
.end method
