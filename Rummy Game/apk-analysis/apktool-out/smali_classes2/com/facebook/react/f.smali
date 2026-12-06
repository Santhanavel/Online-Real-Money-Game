.class public Lcom/facebook/react/f;
.super Ljava/lang/Object;
.source "PackageList.java"


# instance fields
.field private a:Landroid/app/Application;

.field private b:Lcom/facebook/react/n;

.field private c:Lcom/facebook/react/y/a;


# direct methods
.method public constructor <init>(Lcom/facebook/react/n;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/facebook/react/f;-><init>(Lcom/facebook/react/n;Lcom/facebook/react/y/a;)V

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/n;Lcom/facebook/react/y/a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/facebook/react/f;->b:Lcom/facebook/react/n;

    .line 4
    iput-object p2, p0, Lcom/facebook/react/f;->c:Lcom/facebook/react/y/a;

    return-void
.end method

.method private a()Landroid/app/Application;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/f;->b:Lcom/facebook/react/n;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/facebook/react/f;->a:Landroid/app/Application;

    return-object v0

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/facebook/react/n;->getApplication()Landroid/app/Application;

    move-result-object v0

    return-object v0
.end method

.method private b()Landroid/content/Context;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/f;->a()Landroid/app/Application;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Application;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method private d()Landroid/content/res/Resources;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/f;->a()Landroid/app/Application;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public c()Ljava/util/ArrayList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/facebook/react/o;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0x39

    new-array v1, v1, [Lcom/facebook/react/o;

    new-instance v2, Lcom/facebook/react/y/b;

    iget-object v3, p0, Lcom/facebook/react/f;->c:Lcom/facebook/react/y/a;

    invoke-direct {v2, v3}, Lcom/facebook/react/y/b;-><init>(Lcom/facebook/react/y/a;)V

    const/4 v3, 0x0

    aput-object v2, v1, v3

    new-instance v2, Lcom/reactnativehmssdk/h;

    invoke-direct {v2}, Lcom/reactnativehmssdk/h;-><init>()V

    const/4 v4, 0x1

    aput-object v2, v1, v4

    new-instance v2, Lio/invertase/notifee/NotifeePackage;

    invoke-direct {v2}, Lio/invertase/notifee/NotifeePackage;-><init>()V

    const/4 v4, 0x2

    aput-object v2, v1, v4

    new-instance v2, Lcom/reactnativecommunity/asyncstorage/d;

    invoke-direct {v2}, Lcom/reactnativecommunity/asyncstorage/d;-><init>()V

    const/4 v4, 0x3

    aput-object v2, v1, v4

    new-instance v2, Lcom/reactnativecommunity/clipboard/a;

    invoke-direct {v2}, Lcom/reactnativecommunity/clipboard/a;-><init>()V

    const/4 v4, 0x4

    aput-object v2, v1, v4

    new-instance v2, Lorg/reactnative/maskedview/b;

    invoke-direct {v2}, Lorg/reactnative/maskedview/b;-><init>()V

    const/4 v4, 0x5

    aput-object v2, v1, v4

    new-instance v2, Lcom/reactnativecommunity/netinfo/e;

    invoke-direct {v2}, Lcom/reactnativecommunity/netinfo/e;-><init>()V

    const/4 v4, 0x6

    aput-object v2, v1, v4

    new-instance v2, Lcom/reactnativecommunity/cookies/a;

    invoke-direct {v2}, Lcom/reactnativecommunity/cookies/a;-><init>()V

    const/4 v4, 0x7

    aput-object v2, v1, v4

    new-instance v2, Lio/invertase/firebase/analytics/ReactNativeFirebaseAnalyticsPackage;

    invoke-direct {v2}, Lio/invertase/firebase/analytics/ReactNativeFirebaseAnalyticsPackage;-><init>()V

    const/16 v4, 0x8

    aput-object v2, v1, v4

    new-instance v2, Lio/invertase/firebase/app/ReactNativeFirebaseAppPackage;

    invoke-direct {v2}, Lio/invertase/firebase/app/ReactNativeFirebaseAppPackage;-><init>()V

    const/16 v4, 0x9

    aput-object v2, v1, v4

    new-instance v2, Lio/invertase/firebase/crashlytics/ReactNativeFirebaseCrashlyticsPackage;

    invoke-direct {v2}, Lio/invertase/firebase/crashlytics/ReactNativeFirebaseCrashlyticsPackage;-><init>()V

    const/16 v4, 0xa

    aput-object v2, v1, v4

    new-instance v2, Lio/invertase/firebase/dynamiclinks/ReactNativeFirebaseDynamicLinksPackage;

    invoke-direct {v2}, Lio/invertase/firebase/dynamiclinks/ReactNativeFirebaseDynamicLinksPackage;-><init>()V

    const/16 v4, 0xb

    aput-object v2, v1, v4

    new-instance v2, Lio/invertase/firebase/messaging/ReactNativeFirebaseMessagingPackage;

    invoke-direct {v2}, Lio/invertase/firebase/messaging/ReactNativeFirebaseMessagingPackage;-><init>()V

    const/16 v4, 0xc

    aput-object v2, v1, v4

    new-instance v2, Lio/invertase/firebase/config/ReactNativeFirebaseConfigPackage;

    invoke-direct {v2}, Lio/invertase/firebase/config/ReactNativeFirebaseConfigPackage;-><init>()V

    const/16 v4, 0xd

    aput-object v2, v1, v4

    new-instance v2, Lio/sentry/react/RNSentryPackage;

    invoke-direct {v2}, Lio/sentry/react/RNSentryPackage;-><init>()V

    const/16 v4, 0xe

    aput-object v2, v1, v4

    new-instance v2, Lcom/sparkfabrikreactnativeidfaaaid/a;

    invoke-direct {v2}, Lcom/sparkfabrikreactnativeidfaaaid/a;-><init>()V

    const/16 v4, 0xf

    aput-object v2, v1, v4

    new-instance v2, Lcom/clevertap/react/a;

    invoke-direct {v2}, Lcom/clevertap/react/a;-><init>()V

    const/16 v4, 0x10

    aput-object v2, v1, v4

    new-instance v2, Lin/juspay/hypersdkreact/HyperSdkReactPackage;

    invoke-direct {v2}, Lin/juspay/hypersdkreact/HyperSdkReactPackage;-><init>()V

    const/16 v4, 0x11

    aput-object v2, v1, v4

    new-instance v2, Lcom/gantix/JailMonkey/d;

    invoke-direct {v2}, Lcom/gantix/JailMonkey/d;-><init>()V

    const/16 v4, 0x12

    aput-object v2, v1, v4

    new-instance v2, Lcom/airbnb/android/react/lottie/b;

    invoke-direct {v2}, Lcom/airbnb/android/react/lottie/b;-><init>()V

    const/16 v4, 0x13

    aput-object v2, v1, v4

    new-instance v2, Lcom/mixpanel/reactnative/b;

    invoke-direct {v2}, Lcom/mixpanel/reactnative/b;-><init>()V

    const/16 v4, 0x14

    aput-object v2, v1, v4

    new-instance v2, Lcom/appsflyer/reactnative/RNAppsFlyerPackage;

    invoke-direct {v2}, Lcom/appsflyer/reactnative/RNAppsFlyerPackage;-><init>()V

    const/16 v4, 0x15

    aput-object v2, v1, v4

    new-instance v2, Lcom/ismaeld/RNBuildConfig/a;

    const-class v4, Lcom/gameskraft/rummyculture/BuildConfig;

    invoke-direct {v2, v4}, Lcom/ismaeld/RNBuildConfig/a;-><init>(Ljava/lang/Class;)V

    const/16 v4, 0x16

    aput-object v2, v1, v4

    new-instance v2, Lcom/calendarevents/a;

    invoke-direct {v2}, Lcom/calendarevents/a;-><init>()V

    const/16 v4, 0x17

    aput-object v2, v1, v4

    new-instance v2, Lcom/microsoft/codepush/react/a;

    .line 2
    invoke-direct {p0}, Lcom/facebook/react/f;->d()Landroid/content/res/Resources;

    move-result-object v4

    const v5, 0x7f100001

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0}, Lcom/facebook/react/f;->b()Landroid/content/Context;

    move-result-object v5

    invoke-direct {v2, v4, v5, v3}, Lcom/microsoft/codepush/react/a;-><init>(Ljava/lang/String;Landroid/content/Context;Z)V

    const/16 v3, 0x18

    aput-object v2, v1, v3

    new-instance v2, Lcom/learnium/RNDeviceInfo/a;

    invoke-direct {v2}, Lcom/learnium/RNDeviceInfo/a;-><init>()V

    const/16 v3, 0x19

    aput-object v2, v1, v3

    new-instance v2, Lcom/reactnativedocumentpicker/a;

    invoke-direct {v2}, Lcom/reactnativedocumentpicker/a;-><init>()V

    const/16 v3, 0x1a

    aput-object v2, v1, v3

    new-instance v2, Lcom/dropShadow/a;

    invoke-direct {v2}, Lcom/dropShadow/a;-><init>()V

    const/16 v3, 0x1b

    aput-object v2, v1, v3

    new-instance v2, Lcom/dylanvann/fastimage/FastImageViewPackage;

    invoke-direct {v2}, Lcom/dylanvann/fastimage/FastImageViewPackage;-><init>()V

    const/16 v3, 0x1c

    aput-object v2, v1, v3

    new-instance v2, Lcom/vinzscam/reactnativefileviewer/a;

    invoke-direct {v2}, Lcom/vinzscam/reactnativefileviewer/a;-><init>()V

    const/16 v3, 0x1d

    aput-object v2, v1, v3

    new-instance v2, Lcom/rnfs/e;

    invoke-direct {v2}, Lcom/rnfs/e;-><init>()V

    const/16 v3, 0x1e

    aput-object v2, v1, v3

    new-instance v2, Lcom/agontuk/RNFusedLocation/g;

    invoke-direct {v2}, Lcom/agontuk/RNFusedLocation/g;-><init>()V

    const/16 v3, 0x1f

    aput-object v2, v1, v3

    new-instance v2, Lcom/swmansion/gesturehandler/s;

    invoke-direct {v2}, Lcom/swmansion/gesturehandler/s;-><init>()V

    const/16 v3, 0x20

    aput-object v2, v1, v3

    new-instance v2, Lorg/linusu/a;

    invoke-direct {v2}, Lorg/linusu/a;-><init>()V

    const/16 v3, 0x21

    aput-object v2, v1, v3

    new-instance v2, Lfr/snapp/imagebase64/a;

    invoke-direct {v2}, Lfr/snapp/imagebase64/a;-><init>()V

    const/16 v3, 0x22

    aput-object v2, v1, v3

    new-instance v2, Lcom/reactnative/ivpusic/imagepicker/d;

    invoke-direct {v2}, Lcom/reactnative/ivpusic/imagepicker/d;-><init>()V

    const/16 v3, 0x23

    aput-object v2, v1, v3

    new-instance v2, Lcom/imagepicker/b;

    invoke-direct {v2}, Lcom/imagepicker/b;-><init>()V

    const/16 v3, 0x24

    aput-object v2, v1, v3

    new-instance v2, Lcodes/simen/IMEI/a;

    invoke-direct {v2}, Lcodes/simen/IMEI/a;-><init>()V

    const/16 v3, 0x25

    aput-object v2, v1, v3

    new-instance v2, Lcom/rnimmersive/a;

    invoke-direct {v2}, Lcom/rnimmersive/a;-><init>()V

    const/16 v3, 0x26

    aput-object v2, v1, v3

    new-instance v2, Lcom/ibits/react_native_in_app_review/c;

    invoke-direct {v2}, Lcom/ibits/react_native_in_app_review/c;-><init>()V

    const/16 v3, 0x27

    aput-object v2, v1, v3

    new-instance v2, Lcom/corbt/keepawake/a;

    invoke-direct {v2}, Lcom/corbt/keepawake/a;-><init>()V

    const/16 v3, 0x28

    aput-object v2, v1, v3

    new-instance v2, Lcom/BV/LinearGradient/a;

    invoke-direct {v2}, Lcom/BV/LinearGradient/a;-><init>()V

    const/16 v3, 0x29

    aput-object v2, v1, v3

    new-instance v2, Lorg/wonday/orientation/c;

    invoke-direct {v2}, Lorg/wonday/orientation/c;-><init>()V

    const/16 v3, 0x2a

    aput-object v2, v1, v3

    new-instance v2, Lcom/reactnativepagerview/f;

    invoke-direct {v2}, Lcom/reactnativepagerview/f;-><init>()V

    const/16 v3, 0x2b

    aput-object v2, v1, v3

    new-instance v2, Lcom/zoontek/rnpermissions/a;

    invoke-direct {v2}, Lcom/zoontek/rnpermissions/a;-><init>()V

    const/16 v3, 0x2c

    aput-object v2, v1, v3

    new-instance v2, Lcom/swmansion/reanimated/c;

    invoke-direct {v2}, Lcom/swmansion/reanimated/c;-><init>()V

    const/16 v3, 0x2d

    aput-object v2, v1, v3

    new-instance v2, Lcom/th3rdwave/safeareacontext/d;

    invoke-direct {v2}, Lcom/th3rdwave/safeareacontext/d;-><init>()V

    const/16 v3, 0x2e

    aput-object v2, v1, v3

    new-instance v2, Lcom/swmansion/rnscreens/e;

    invoke-direct {v2}, Lcom/swmansion/rnscreens/e;-><init>()V

    const/16 v3, 0x2f

    aput-object v2, v1, v3

    new-instance v2, Lcl/json/a;

    invoke-direct {v2}, Lcl/json/a;-><init>()V

    const/16 v3, 0x30

    aput-object v2, v1, v3

    new-instance v2, Lme/furtado/smsretriever/c;

    invoke-direct {v2}, Lme/furtado/smsretriever/c;-><init>()V

    const/16 v3, 0x31

    aput-object v2, v1, v3

    new-instance v2, Lcom/zmxv/RNSound/a;

    invoke-direct {v2}, Lcom/zmxv/RNSound/a;-><init>()V

    const/16 v3, 0x32

    aput-object v2, v1, v3

    new-instance v2, Lcom/gaspardbruno/staticsafeareainsets/a;

    invoke-direct {v2}, Lcom/gaspardbruno/staticsafeareainsets/a;-><init>()V

    const/16 v3, 0x33

    aput-object v2, v1, v3

    new-instance v2, Lcom/horcrux/svg/SvgPackage;

    invoke-direct {v2}, Lcom/horcrux/svg/SvgPackage;-><init>()V

    const/16 v3, 0x34

    aput-object v2, v1, v3

    new-instance v2, Lcom/reactnativecommunity/webview/c;

    invoke-direct {v2}, Lcom/reactnativecommunity/webview/c;-><init>()V

    const/16 v3, 0x35

    aput-object v2, v1, v3

    new-instance v2, Lcom/RNFetchBlob/e;

    invoke-direct {v2}, Lcom/RNFetchBlob/e;-><init>()V

    const/16 v3, 0x36

    aput-object v2, v1, v3

    new-instance v2, Ltech/bam/rnperformance/flipper/b;

    invoke-direct {v2}, Ltech/bam/rnperformance/flipper/b;-><init>()V

    const/16 v3, 0x37

    aput-object v2, v1, v3

    new-instance v2, Lcom/facebook/flipper/reactnative/a;

    invoke-direct {v2}, Lcom/facebook/flipper/reactnative/a;-><init>()V

    const/16 v3, 0x38

    aput-object v2, v1, v3

    .line 3
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-object v0
.end method
