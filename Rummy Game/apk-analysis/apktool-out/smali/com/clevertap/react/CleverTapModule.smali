.class public Lcom/clevertap/react/CleverTapModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "CleverTapModule.java"

# interfaces
.implements Lcom/clevertap/android/sdk/h0;
.implements Lcom/clevertap/android/sdk/z;
.implements Lcom/clevertap/android/sdk/h;
.implements Lcom/clevertap/android/sdk/a0;
.implements Lcom/clevertap/android/sdk/y;
.implements Lcom/clevertap/android/sdk/displayunits/b;
.implements Lcom/clevertap/android/sdk/product_config/c;
.implements Lcom/clevertap/android/sdk/g;
.implements Lcom/clevertap/android/sdk/pushnotification/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/clevertap/react/CleverTapModule$ErrorMessages;,
        Lcom/clevertap/react/CleverTapModule$InBoxMessages;
    }
.end annotation


# static fields
.field private static final BPS:Ljava/lang/String; = "BPS"

.field private static final CLEVERTAP_FEATURE_FLAGS_DID_UPDATE:Ljava/lang/String; = "CleverTapFeatureFlagsDidUpdate"

.field private static final CLEVERTAP_INBOX_DID_INITIALIZE:Ljava/lang/String; = "CleverTapInboxDidInitialize"

.field private static final CLEVERTAP_INBOX_MESSAGES_DID_UPDATE:Ljava/lang/String; = "CleverTapInboxMessagesDidUpdate"

.field private static final CLEVERTAP_IN_APP_NOTIFICATION_DISMISSED:Ljava/lang/String; = "CleverTapInAppNotificationDismissed"

.field private static final CLEVERTAP_ON_DISPLAY_UNITS_LOADED:Ljava/lang/String; = "CleverTapDisplayUnitsLoaded"

.field private static final CLEVERTAP_ON_INAPP_BUTTON_CLICK:Ljava/lang/String; = "CleverTapInAppNotificationButtonTapped"

.field private static final CLEVERTAP_ON_INBOX_BUTTON_CLICK:Ljava/lang/String; = "CleverTapInboxMessageButtonTapped"

.field private static final CLEVERTAP_PRODUCT_CONFIG_DID_ACTIVATE:Ljava/lang/String; = "CleverTapProductConfigDidActivate"

.field private static final CLEVERTAP_PRODUCT_CONFIG_DID_FETCH:Ljava/lang/String; = "CleverTapProductConfigDidFetch"

.field private static final CLEVERTAP_PRODUCT_CONFIG_DID_INITIALIZE:Ljava/lang/String; = "CleverTapProductConfigDidInitialize"

.field private static final CLEVERTAP_PROFILE_DID_INITIALIZE:Ljava/lang/String; = "CleverTapProfileDidInitialize"

.field private static final CLEVERTAP_PROFILE_SYNC:Ljava/lang/String; = "CleverTapProfileSync"

.field private static final CLEVERTAP_PUSH_NOTIFICATION_CLICKED:Ljava/lang/String; = "CleverTapPushNotificationClicked"

.field private static final FCM:Ljava/lang/String; = "FCM"

.field private static final HPS:Ljava/lang/String; = "HPS"

.field private static final REACT_MODULE_NAME:Ljava/lang/String; = "CleverTapReact"

.field private static final TAG:Ljava/lang/String; = "CleverTapReact"

.field private static final XPS:Ljava/lang/String; = "XPS"

.field private static mlaunchURI:Landroid/net/Uri;


# instance fields
.field private final context:Lcom/facebook/react/bridge/ReactApplicationContext;

.field private mCleverTap:Lcom/clevertap/android/sdk/CleverTapAPI;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    iput-object p1, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 3
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    return-void
.end method

.method static synthetic access$000(Lcom/clevertap/react/CleverTapModule;Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private static arrayListStringFromReadableArray(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/ArrayList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReadableArray;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    if-ge v1, v2, :cond_3

    .line 3
    sget-object v2, Lcom/clevertap/react/CleverTapModule$b;->a:[I

    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    const/4 v3, 0x2

    if-eq v2, v3, :cond_2

    const/4 v3, 0x3

    if-eq v2, v3, :cond_1

    const/4 v3, 0x4

    if-eq v2, v3, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 5
    :cond_1
    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 6
    :cond_2
    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-object v0
.end method

.method private callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 3

    const-string v0, "CleverTapReact"

    if-nez p1, :cond_0

    const-string p1, "CleverTap callback is null"

    .line 1
    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    const/4 v1, 0x2

    :try_start_0
    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p2, v1, v2

    const/4 p2, 0x1

    aput-object p3, v1, p2

    .line 2
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method private checkKitkatVersion(Ljava/lang/String;)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x13

    if-ge v0, v1, :cond_0

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Call requires API level 19 (current min is "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "):"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CleverTapReact"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method private static eventDetailToWritableMap(Lcom/clevertap/android/sdk/events/b;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-eqz p0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/b;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "name"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/b;->b()I

    move-result v1

    const-string v2, "firstTime"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 4
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/b;->c()I

    move-result v1

    const-string v2, "lastTime"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 5
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/b;->a()I

    move-result p0

    const-string v1, "count"

    invoke-interface {v0, v1, p0}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    :cond_0
    return-object v0
.end method

.method private static eventHistoryToWritableMap(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/clevertap/android/sdk/events/b;",
            ">;)",
            "Lcom/facebook/react/bridge/WritableMap;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-eqz p0, :cond_0

    .line 2
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 3
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/clevertap/android/sdk/events/b;

    invoke-static {v3}, Lcom/clevertap/react/CleverTapModule;->eventDetailToWritableMap(Lcom/clevertap/android/sdk/events/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-interface {v0, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method private eventPropsFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/Class;)Ljava/util/HashMap;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/facebook/react/bridge/ReadableMap;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "TT;>;"
        }
    .end annotation

    const-string v0, "CleverTapReact"

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v2

    .line 3
    :goto_0
    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v3

    if-eqz v3, :cond_4

    .line 4
    :try_start_0
    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v3

    .line 5
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v4

    .line 6
    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_1

    .line 7
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p2, v4}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 8
    :cond_1
    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->Boolean:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_2

    .line 9
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {p2, v4}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 10
    :cond_2
    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-ne v4, v5, :cond_3

    .line 11
    :try_start_1
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-virtual {p2, v4}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    .line 12
    :catchall_0
    :try_start_2
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {p2, v4}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_0

    :catchall_1
    :try_start_3
    const-string v3, "Unhandled ReadableType.Number from ReadableMap"

    .line 13
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_3
    const-string v3, "Unhandled event property ReadableType"

    .line 14
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v3

    .line 15
    invoke-virtual {v3}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_4
    return-object v1
.end method

.method private getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/react/CleverTapModule;->mCleverTap:Lcom/clevertap/android/sdk/CleverTapAPI;

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->T(Landroid/content/Context;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->i1(Lcom/clevertap/android/sdk/pushnotification/a;)V

    .line 4
    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->n1(Lcom/clevertap/android/sdk/z;)V

    .line 5
    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->u1(Lcom/clevertap/android/sdk/h0;)V

    .line 6
    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->g1(Lcom/clevertap/android/sdk/h;)V

    .line 7
    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->o1(Lcom/clevertap/android/sdk/a0;)V

    .line 8
    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->m1(Lcom/clevertap/android/sdk/y;)V

    .line 9
    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->l1(Lcom/clevertap/android/sdk/displayunits/b;)V

    .line 10
    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->h1(Lcom/clevertap/android/sdk/product_config/c;)V

    .line 11
    invoke-virtual {v0, p0}, Lcom/clevertap/android/sdk/CleverTapAPI;->f1(Lcom/clevertap/android/sdk/g;)V

    const-string v1, "React-Native"

    .line 12
    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->p1(Ljava/lang/String;)V

    .line 13
    :cond_0
    iput-object v0, p0, Lcom/clevertap/react/CleverTapModule;->mCleverTap:Lcom/clevertap/android/sdk/CleverTapAPI;

    .line 14
    :cond_1
    iget-object v0, p0, Lcom/clevertap/react/CleverTapModule;->mCleverTap:Lcom/clevertap/android/sdk/CleverTapAPI;

    return-object v0
.end method

.method private getCtProductConfigController()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->H0()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    return-object v0
.end method

.method private getInboxMessages(Lcom/facebook/react/bridge/Callback;Lcom/clevertap/react/CleverTapModule$InBoxMessages;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v1

    .line 3
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v2

    if-eqz v2, :cond_4

    .line 4
    sget-object v3, Lcom/clevertap/react/CleverTapModule$InBoxMessages;->ALL:Lcom/clevertap/react/CleverTapModule$InBoxMessages;

    if-ne p2, v3, :cond_0

    .line 5
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->I()Ljava/util/ArrayList;

    move-result-object v0

    goto :goto_0

    .line 6
    :cond_0
    sget-object v3, Lcom/clevertap/react/CleverTapModule$InBoxMessages;->UNREAD:Lcom/clevertap/react/CleverTapModule$InBoxMessages;

    if-ne p2, v3, :cond_1

    .line 7
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->o0()Ljava/util/ArrayList;

    move-result-object v0

    .line 8
    :cond_1
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_2
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/inbox/i;

    if-eqz v0, :cond_2

    .line 9
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inbox/i;->c()Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 10
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/inbox/i;->c()Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/WritableArray;->pushString(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    const/4 p2, 0x0

    goto :goto_2

    :cond_4
    const-string p2, "CleverTap not initialized"

    .line 11
    :goto_2
    invoke-direct {p0, p1, p2, v1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private getWritableArrayFromList(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/clevertap/android/sdk/displayunits/c/a;",
            ">;)",
            "Lcom/facebook/react/bridge/WritableArray;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    if-eqz p1, :cond_1

    .line 2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/clevertap/android/sdk/displayunits/c/a;

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/displayunits/c/a;->b()Lorg/json/JSONObject;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 4
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/displayunits/c/a;->b()Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/WritableArray;->pushString(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method private static jsonArrayFromReadableArray(Lcom/facebook/react/bridge/ReadableArray;)Lorg/json/JSONArray;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    const/4 v1, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v2

    if-ge v1, v2, :cond_5

    .line 3
    sget-object v2, Lcom/clevertap/react/CleverTapModule$b;->a:[I

    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getType(I)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    const/4 v3, 0x2

    if-eq v2, v3, :cond_4

    const/4 v3, 0x3

    if-eq v2, v3, :cond_3

    const/4 v3, 0x4

    if-eq v2, v3, :cond_2

    const/4 v3, 0x5

    if-eq v2, v3, :cond_1

    const/4 v3, 0x6

    if-eq v2, v3, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getArray(I)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v2

    invoke-static {v2}, Lcom/clevertap/react/CleverTapModule;->jsonArrayFromReadableArray(Lcom/facebook/react/bridge/ReadableArray;)Lorg/json/JSONArray;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_1

    .line 5
    :cond_1
    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v2

    invoke-static {v2}, Lcom/clevertap/react/CleverTapModule;->jsonObjectFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_1

    .line 6
    :cond_2
    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_1

    .line 7
    :cond_3
    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONArray;->put(D)Lorg/json/JSONArray;

    goto :goto_1

    .line 8
    :cond_4
    invoke-interface {p0, v1}, Lcom/facebook/react/bridge/ReadableArray;->getBoolean(I)Z

    move-result v2

    invoke-virtual {v0, v2}, Lorg/json/JSONArray;->put(Z)Lorg/json/JSONArray;

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_5
    return-object v0
.end method

.method private static jsonObjectFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 2
    invoke-interface {p0}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v1

    .line 3
    :goto_0
    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 4
    invoke-interface {v1}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v2

    .line 5
    sget-object v3, Lcom/clevertap/react/CleverTapModule$b;->a:[I

    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v3, v3, v4

    packed-switch v3, :pswitch_data_0

    goto :goto_0

    .line 6
    :pswitch_0
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v3

    invoke-static {v3}, Lcom/clevertap/react/CleverTapModule;->jsonArrayFromReadableArray(Lcom/facebook/react/bridge/ReadableArray;)Lorg/json/JSONArray;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    .line 7
    :pswitch_1
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v3

    invoke-static {v3}, Lcom/clevertap/react/CleverTapModule;->jsonObjectFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    .line 8
    :pswitch_2
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    .line 9
    :pswitch_3
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v3

    invoke-virtual {v0, v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    goto :goto_0

    .line 10
    :pswitch_4
    invoke-interface {p0, v2}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v3

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    goto :goto_0

    .line 11
    :pswitch_5
    sget-object v3, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    :cond_0
    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private profileFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReadableMap;",
            ")",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    const-string v0, "CleverTapReact"

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v2

    .line 3
    :goto_0
    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v3

    if-eqz v3, :cond_6

    .line 4
    :try_start_0
    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v3

    .line 5
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v4

    const-string v5, "DOB"

    .line 6
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_1

    .line 7
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 8
    new-instance v5, Ljava/text/SimpleDateFormat;

    const-string v6, "yyyy-MM-dd"

    sget-object v7, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-direct {v5, v6, v7}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 9
    :try_start_1
    invoke-virtual {v5, v4}, Ljava/text/SimpleDateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v4

    .line 10
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v3

    .line 11
    :try_start_2
    invoke-virtual {v3}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 12
    :cond_1
    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_2

    .line 13
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 14
    :cond_2
    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->Boolean:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_3

    .line 15
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 16
    :cond_3
    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    if-ne v4, v5, :cond_4

    .line 17
    :try_start_3
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    .line 18
    :catchall_1
    :try_start_4
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_0

    :catchall_2
    :try_start_5
    const-string v3, "Unhandled ReadableType.Number from ReadableMap"

    .line 19
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 20
    :cond_4
    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->Array:Lcom/facebook/react/bridge/ReadableType;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    if-ne v4, v5, :cond_5

    .line 21
    :try_start_6
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v4

    invoke-static {v4}, Lcom/clevertap/react/CleverTapModule;->arrayListStringFromReadableArray(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/ArrayList;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto/16 :goto_0

    :catchall_3
    :try_start_7
    const-string v3, "Unhandled ReadableType.Array from ReadableMap"

    .line 22
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_0

    :cond_5
    const-string v3, "Unhandled profile property ReadableType"

    .line 23
    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    goto/16 :goto_0

    :catchall_4
    move-exception v3

    .line 24
    invoke-virtual {v3}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_0

    :cond_6
    return-object v1
.end method

.method private sendEvent(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 2
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p1

    const-string p2, "CleverTapReact"

    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public static setInitialUri(Landroid/net/Uri;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/clevertap/react/CleverTapModule;->mlaunchURI:Landroid/net/Uri;

    return-void
.end method

.method private styleConfigFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;)Lcom/clevertap/android/sdk/i;
    .locals 6

    const-string v0, "CleverTapReact"

    if-nez p1, :cond_0

    .line 1
    new-instance p1, Lcom/clevertap/android/sdk/i;

    invoke-direct {p1}, Lcom/clevertap/android/sdk/i;-><init>()V

    return-object p1

    .line 2
    :cond_0
    new-instance v1, Lcom/clevertap/android/sdk/i;

    invoke-direct {v1}, Lcom/clevertap/android/sdk/i;-><init>()V

    .line 3
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v2

    .line 4
    :cond_1
    :goto_0
    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v3

    if-eqz v3, :cond_d

    .line 5
    :try_start_0
    invoke-interface {v2}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    move-result-object v4

    const-string v5, "navBarTitle"

    .line 7
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_2

    .line 8
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 9
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->r(Ljava/lang/String;)V

    :cond_2
    const-string v5, "navBarTitleColor"

    .line 10
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_3

    .line 11
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 12
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->s(Ljava/lang/String;)V

    :cond_3
    const-string v5, "navBarColor"

    .line 13
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_4

    .line 14
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 15
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->q(Ljava/lang/String;)V

    :cond_4
    const-string v5, "inboxBackgroundColor"

    .line 16
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_5

    .line 17
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 18
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->p(Ljava/lang/String;)V

    :cond_5
    const-string v5, "backButtonColor"

    .line 19
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_6

    .line 20
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 21
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->o(Ljava/lang/String;)V

    :cond_6
    const-string v5, "unselectedTabColor"

    .line 22
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_7

    .line 23
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 24
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->A(Ljava/lang/String;)V

    :cond_7
    const-string v5, "selectedTabColor"

    .line 25
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_8

    .line 26
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 27
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->v(Ljava/lang/String;)V

    :cond_8
    const-string v5, "selectedTabIndicatorColor"

    .line 28
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_9

    .line 29
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 30
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->w(Ljava/lang/String;)V

    :cond_9
    const-string v5, "tabBackgroundColor"

    .line 31
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_a

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_a

    .line 32
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 33
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->y(Ljava/lang/String;)V

    :cond_a
    const-string v5, "tabs"

    .line 34
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->Array:Lcom/facebook/react/bridge/ReadableType;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-ne v4, v5, :cond_b

    .line 35
    :try_start_1
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v5

    .line 36
    invoke-static {v5}, Lcom/clevertap/react/CleverTapModule;->arrayListStringFromReadableArray(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/ArrayList;

    move-result-object v5

    .line 37
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->z(Ljava/util/ArrayList;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    :try_start_2
    const-string v5, "Unhandled ReadableType.Array from ReadableMap"

    .line 38
    invoke-static {v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_b
    :goto_1
    const-string v5, "noMessageText"

    .line 39
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_c

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_c

    .line 40
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 41
    invoke-virtual {v1, v5}, Lcom/clevertap/android/sdk/i;->t(Ljava/lang/String;)V

    :cond_c
    const-string v5, "noMessageTextColor"

    .line 42
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    sget-object v5, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v4, v5, :cond_1

    .line 43
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 44
    invoke-virtual {v1, v3}, Lcom/clevertap/android/sdk/i;->u(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto/16 :goto_0

    :catchall_1
    move-exception p1

    .line 45
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    new-instance p1, Lcom/clevertap/android/sdk/i;

    invoke-direct {p1}, Lcom/clevertap/android/sdk/i;-><init>()V

    return-object p1

    :cond_d
    return-object v1
.end method

.method private static utmDetailsToWritableMap(Lcom/clevertap/android/sdk/i0;)Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-eqz p0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/i0;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "campaign"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/i0;->c()Ljava/lang/String;

    move-result-object v1

    const-string v2, "source"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/i0;->b()Ljava/lang/String;

    move-result-object p0

    const-string v1, "medium"

    invoke-interface {v0, v1, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method


# virtual methods
.method public activate()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCtProductConfigController()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->f()V

    return-void
.end method

.method public beforeShow(Ljava/util/Map;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    const/4 p1, 0x1

    return p1
.end method

.method public createNotification(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 4
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    :try_start_0
    invoke-static {p1}, Lcom/clevertap/react/CleverTapModule;->jsonObjectFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p1

    .line 3
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 5
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 6
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 7
    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 8
    :cond_1
    iget-object p1, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->l(Landroid/content/Context;Landroid/os/Bundle;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    .line 9
    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V

    :goto_1
    return-void
.end method

.method public createNotificationChannel(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V
    .locals 7
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    if-eqz p2, :cond_1

    if-nez p3, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v1, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    move v6, p5

    invoke-static/range {v1 .. v6}, Lcom/clevertap/android/sdk/CleverTapAPI;->p(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;IZ)V

    .line 3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Notification Channel "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " created"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "CleverTapReact"

    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    return-void
.end method

.method public createNotificationChannelGroup(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    if-nez p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1, p2}, Lcom/clevertap/android/sdk/CleverTapAPI;->r(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Notification Channel Group "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " created"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "CleverTapReact"

    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    return-void
.end method

.method public createNotificationChannelWithGroupId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)V
    .locals 8
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    if-eqz p2, :cond_1

    if-eqz p3, :cond_1

    if-nez p5, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v1, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    move-object v6, p5

    move v7, p6

    invoke-static/range {v1 .. v7}, Lcom/clevertap/android/sdk/CleverTapAPI;->n(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/String;Z)V

    .line 3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Notification Channel "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " with Group Id "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " created"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "CleverTapReact"

    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    return-void
.end method

.method public createNotificationChannelWithGroupIdAndSound(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;)V
    .locals 12
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    move-object v8, p2

    move-object/from16 v9, p5

    move-object/from16 v10, p7

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    if-eqz v8, :cond_1

    if-eqz p3, :cond_1

    if-eqz v9, :cond_1

    if-nez v10, :cond_0

    goto :goto_0

    :cond_0
    move-object v11, p0

    .line 2
    iget-object v0, v11, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move-object/from16 v7, p7

    invoke-static/range {v0 .. v7}, Lcom/clevertap/android/sdk/CleverTapAPI;->o(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;)V

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Notification Channel "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " with Group Id "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " and sound file "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " created"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "CleverTapReact"

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    :goto_0
    move-object v11, p0

    return-void
.end method

.method public createNotificationChannelWithSound(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;)V
    .locals 8
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_1

    if-eqz p2, :cond_1

    if-eqz p3, :cond_1

    if-nez p6, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v1, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    move v6, p5

    move-object v7, p6

    invoke-static/range {v1 .. v7}, Lcom/clevertap/android/sdk/CleverTapAPI;->q(Landroid/content/Context;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;IZLjava/lang/String;)V

    .line 3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Notification Channel "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " with sound file "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " created"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "CleverTapReact"

    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    return-void
.end method

.method public deleteInboxMessageForId(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->u(Ljava/lang/String;)V

    goto :goto_0

    .line 3
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CleverTapReact"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public deleteNotificationChannel(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->v(Landroid/content/Context;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Notification Channel Id "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " deleted"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CleverTapReact"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    return-void
.end method

.method public deleteNotificationChannelGroup(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/react/CleverTapModule;->context:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->w(Landroid/content/Context;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Notification Channel Group Id "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " deleted"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CleverTapReact"

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    return-void
.end method

.method public disablePersonalization()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->y()V

    return-void
.end method

.method public discardInAppNotifications()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->z()V

    :cond_0
    return-void
.end method

.method public enableDeviceNetworkInfoReporting(Z)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->A(Z)V

    return-void
.end method

.method public enablePersonalization()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->B()V

    return-void
.end method

.method public eventGetDetail(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->W(Ljava/lang/String;)Lcom/clevertap/android/sdk/events/b;

    move-result-object p1

    .line 3
    invoke-static {p1}, Lcom/clevertap/react/CleverTapModule;->eventDetailToWritableMap(Lcom/clevertap/android/sdk/events/b;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    goto :goto_0

    :cond_0
    const-string p1, "CleverTap not initialized"

    move-object v2, v1

    move-object v1, p1

    move-object p1, v2

    .line 4
    :goto_0
    invoke-direct {p0, p2, v1, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public eventGetFirstTime(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->Y(Ljava/lang/String;)I

    move-result p1

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    const-string v0, "CleverTap not initialized"

    .line 3
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-direct {p0, p2, v0, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public eventGetLastTime(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->e0(Ljava/lang/String;)I

    move-result p1

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    const-string v0, "CleverTap not initialized"

    .line 3
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-direct {p0, p2, v0, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public eventGetOccurrences(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->Q(Ljava/lang/String;)I

    move-result p1

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    const-string v0, "CleverTap not initialized"

    .line 3
    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-direct {p0, p2, v0, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public featureFlagsUpdated()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "CleverTapFeatureFlagsDidUpdate"

    .line 2
    invoke-direct {p0, v1, v0}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public fetch()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCtProductConfigController()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->j()V

    return-void
.end method

.method public fetchAndActivate()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCtProductConfigController()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->l()V

    return-void
.end method

.method public fetchWithMinimumFetchIntervalInSeconds(I)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCtProductConfigController()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    int-to-long v1, p1

    .line 2
    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->k(J)V

    return-void
.end method

.method public getAllDisplayUnits(Lcom/facebook/react/bridge/Callback;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    .line 2
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->H()Ljava/util/ArrayList;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/clevertap/react/CleverTapModule;->getWritableArrayFromList(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const/4 v1, 0x0

    goto :goto_0

    .line 4
    :cond_0
    sget-object v1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {v1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object v1

    .line 5
    :goto_0
    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getAllInboxMessages(Lcom/facebook/react/bridge/Callback;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    sget-object v0, Lcom/clevertap/react/CleverTapModule$InBoxMessages;->ALL:Lcom/clevertap/react/CleverTapModule$InBoxMessages;

    invoke-direct {p0, p1, v0}, Lcom/clevertap/react/CleverTapModule;->getInboxMessages(Lcom/facebook/react/bridge/Callback;Lcom/clevertap/react/CleverTapModule$InBoxMessages;)V

    return-void
.end method

.method public getBoolean(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->H0()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->o(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    goto :goto_1

    .line 4
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->PRODUCTCONFIG_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_1
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    :goto_0
    move-object v2, v1

    move-object v1, p1

    move-object p1, v2

    .line 6
    :goto_1
    invoke-direct {p0, p2, v1, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getCleverTapID(Lcom/facebook/react/bridge/Callback;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    new-instance v1, Lcom/clevertap/react/CleverTapModule$a;

    invoke-direct {v1, p0, p1}, Lcom/clevertap/react/CleverTapModule$a;-><init>(Lcom/clevertap/react/CleverTapModule;Lcom/facebook/react/bridge/Callback;)V

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->M(Lcom/clevertap/android/sdk/l0/d;)V

    goto :goto_0

    .line 3
    :cond_0
    sget-object v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {v0}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p1, v0, v1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public getConstants()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "CleverTapProfileDidInitialize"

    .line 2
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapProfileSync"

    .line 3
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapInAppNotificationDismissed"

    .line 4
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "FCM"

    .line 5
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "XPS"

    .line 6
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "BPS"

    .line 7
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "HPS"

    .line 8
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapInboxDidInitialize"

    .line 9
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapInboxMessagesDidUpdate"

    .line 10
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapInboxMessageButtonTapped"

    .line 11
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapDisplayUnitsLoaded"

    .line 12
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapInAppNotificationButtonTapped"

    .line 13
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapFeatureFlagsDidUpdate"

    .line 14
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapProductConfigDidInitialize"

    .line 15
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapProductConfigDidFetch"

    .line 16
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapProductConfigDidActivate"

    .line 17
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "CleverTapPushNotificationClicked"

    .line 18
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public getDisplayUnitForId(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->X(Ljava/lang/String;)Lcom/clevertap/android/sdk/displayunits/c/a;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/displayunits/c/a;->b()Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/displayunits/c/a;->b()Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v1

    goto :goto_0

    .line 5
    :cond_1
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    move-object v2, v1

    move-object v1, p1

    move-object p1, v2

    .line 6
    :goto_0
    invoke-direct {p0, p2, v1, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getDouble(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->H0()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->p(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p1

    goto :goto_1

    .line 4
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->PRODUCTCONFIG_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_1
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    :goto_0
    move-object v2, v1

    move-object v1, p1

    move-object p1, v2

    .line 6
    :goto_1
    invoke-direct {p0, p2, v1, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getEventHistory(Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->a0()Ljava/util/Map;

    move-result-object v0

    .line 3
    invoke-static {v0}, Lcom/clevertap/react/CleverTapModule;->eventHistoryToWritableMap(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, "CleverTap not initialized"

    move-object v2, v1

    move-object v1, v0

    move-object v0, v2

    .line 4
    :goto_0
    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getFeatureFlag(Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->C()Lcom/clevertap/android/sdk/k0/a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/k0/a;->f(Ljava/lang/String;Z)Ljava/lang/Boolean;

    move-result-object p1

    goto :goto_1

    .line 4
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->FF_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_1
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    :goto_0
    move-object v2, v1

    move-object v1, p1

    move-object p1, v2

    .line 6
    :goto_1
    invoke-direct {p0, p3, v1, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getInboxMessageCount(Lcom/facebook/react/bridge/Callback;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->b0()I

    move-result v0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    const-string v1, "CleverTap not initialized"

    .line 3
    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getInboxMessageForId(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->c0(Ljava/lang/String;)Lcom/clevertap/android/sdk/inbox/i;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/i;->c()Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/i;->c()Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v1

    goto :goto_0

    .line 5
    :cond_1
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    move-object v2, v1

    move-object v1, p1

    move-object p1, v2

    .line 6
    :goto_0
    invoke-direct {p0, p2, v1, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getInboxMessageUnreadCount(Lcom/facebook/react/bridge/Callback;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->d0()I

    move-result v0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    const-string v1, "CleverTap not initialized"

    .line 3
    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getInitialUrl(Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    sget-object v0, Lcom/clevertap/react/CleverTapModule;->mlaunchURI:Landroid/net/Uri;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const-string v0, "CleverTap InitialUrl is null"

    move-object v2, v1

    move-object v1, v0

    move-object v0, v2

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    .line 3
    :goto_0
    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getLastFetchTimeStampInMillis(Lcom/facebook/react/bridge/Callback;)V
    .locals 5
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->H0()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->q()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 4
    :cond_0
    sget-object v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->PRODUCTCONFIG_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {v0}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 5
    :cond_1
    sget-object v0, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {v0}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object v0

    :goto_0
    move-object v4, v1

    move-object v1, v0

    move-object v0, v4

    .line 6
    :goto_1
    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "CleverTapReact"

    return-object v0
.end method

.method public getString(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->H0()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->u(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    .line 4
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->PRODUCTCONFIG_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_1
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    :goto_0
    move-object v2, v1

    move-object v1, p1

    move-object p1, v2

    .line 6
    :goto_1
    invoke-direct {p0, p2, v1, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public getUnreadInboxMessages(Lcom/facebook/react/bridge/Callback;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    sget-object v0, Lcom/clevertap/react/CleverTapModule$InBoxMessages;->UNREAD:Lcom/clevertap/react/CleverTapModule$InBoxMessages;

    invoke-direct {p0, p1, v0}, Lcom/clevertap/react/CleverTapModule;->getInboxMessages(Lcom/facebook/react/bridge/Callback;Lcom/clevertap/react/CleverTapModule$InBoxMessages;)V

    return-void
.end method

.method public inboxDidInitialize()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "CleverTapInboxDidInitialize"

    .line 2
    invoke-direct {p0, v1, v0}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public inboxMessagesDidUpdate()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "CleverTapInboxMessagesDidUpdate"

    .line 2
    invoke-direct {p0, v1, v0}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public initializeInbox()V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->r0()V

    const-string v0, "CleverTapReact"

    const-string v1, "initializeInbox Called"

    .line 3
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    return-void
.end method

.method public markReadInboxMessageForId(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->y0(Ljava/lang/String;)V

    goto :goto_0

    .line 3
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CleverTapReact"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public onActivated()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "CleverTapProductConfigDidActivate"

    .line 2
    invoke-direct {p0, v1, v0}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onDismissed(Ljava/util/Map;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/clevertap/react/b;->a(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    .line 2
    invoke-static {p2}, Lcom/clevertap/react/b;->a(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    .line 3
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "extras"

    .line 4
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "actionExtras"

    .line 5
    invoke-interface {v0, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "CleverTapInAppNotificationDismissed"

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onDisplayUnitsLoaded(Ljava/util/ArrayList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/clevertap/android/sdk/displayunits/c/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    .line 2
    invoke-direct {p0, p1}, Lcom/clevertap/react/CleverTapModule;->getWritableArrayFromList(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    const-string v1, "displayUnits"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    const-string p1, "CleverTapDisplayUnitsLoaded"

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onFetched()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "CleverTapProductConfigDidFetch"

    .line 2
    invoke-direct {p0, v1, v0}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onInAppButtonClick(Ljava/util/HashMap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/clevertap/react/b;->a(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "CleverTapInAppNotificationButtonTapped"

    invoke-direct {p0, v0, p1}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onInboxButtonClick(Ljava/util/HashMap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/clevertap/react/b;->a(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "CleverTapInboxMessageButtonTapped"

    invoke-direct {p0, v0, p1}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onInit()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "CleverTapProductConfigDidInitialize"

    .line 2
    invoke-direct {p0, v1, v0}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onNotificationClickedPayloadReceived(Ljava/util/HashMap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/clevertap/react/b;->a(Ljava/util/Map;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "CleverTapPushNotificationClicked"

    invoke-direct {p0, v0, p1}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public onUserLogin(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-direct {p0, p1}, Lcom/clevertap/react/CleverTapModule;->profileFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;

    move-result-object p1

    .line 3
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->E0(Ljava/util/Map;)V

    return-void
.end method

.method public profileAddMultiValue(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0, p2, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->h(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public profileAddMultiValues(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {p1}, Lcom/clevertap/react/CleverTapModule;->arrayListStringFromReadableArray(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/ArrayList;

    move-result-object p1

    .line 3
    invoke-virtual {v0, p2, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->i(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void
.end method

.method public profileDataUpdated(Lorg/json/JSONObject;)V
    .locals 7

    if-nez p1, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    .line 2
    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    .line 3
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 4
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    .line 5
    :try_start_0
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v3

    .line 6
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v4

    const/4 v5, 0x0

    .line 7
    :goto_1
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    move-result v6

    if-ge v5, v6, :cond_1

    .line 8
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v6

    .line 9
    invoke-virtual {v6}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v4, v6}, Lcom/facebook/react/bridge/WritableArray;->pushString(Ljava/lang/String;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    .line 10
    :cond_1
    invoke-interface {v0, v2, v4}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 11
    :catchall_0
    :try_start_1
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    .line 12
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v2

    .line 13
    invoke-virtual {v2}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "CleverTapReact"

    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    .line 14
    :cond_2
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "updates"

    .line 15
    invoke-interface {p1, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "CleverTapProfileSync"

    .line 16
    invoke-direct {p0, v0, p1}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public profileDecrementValueForKey(Ljava/lang/Double;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p2, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->s(Ljava/lang/String;Ljava/lang/Number;)V

    :cond_0
    return-void
.end method

.method public profileDidInitialize(Ljava/lang/String;)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    .line 1
    :cond_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "CleverTapID"

    .line 2
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "CleverTapProfileDidInitialize"

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/clevertap/react/CleverTapModule;->sendEvent(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public profileGetCleverTapAttributionIdentifier(Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->K()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, "CleverTap not initialized"

    move-object v2, v1

    move-object v1, v0

    move-object v0, v2

    .line 3
    :goto_0
    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public profileGetCleverTapID(Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->L()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, "CleverTap not initialized"

    move-object v2, v1

    move-object v1, v0

    move-object v0, v2

    .line 3
    :goto_0
    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public profileGetProperty(Ljava/lang/String;Lcom/facebook/react/bridge/Callback;)V
    .locals 5
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->i0(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    .line 3
    instance-of v0, p1, Lorg/json/JSONArray;

    if-eqz v0, :cond_2

    .line 4
    check-cast p1, Lorg/json/JSONArray;

    .line 5
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const/4 v2, 0x0

    .line 6
    :goto_0
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v3

    if-ge v2, v3, :cond_0

    .line 7
    :try_start_0
    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v3}, Lcom/facebook/react/bridge/WritableArray;->pushString(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    move-object p1, v0

    goto :goto_1

    :cond_1
    const-string p1, "CleverTap not initialized"

    move-object v4, v1

    move-object v1, p1

    move-object p1, v4

    .line 8
    :cond_2
    :goto_1
    invoke-direct {p0, p2, v1, p1}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public profileIncrementValueForKey(Ljava/lang/Double;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p2, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->q0(Ljava/lang/String;Ljava/lang/Number;)V

    :cond_0
    return-void
.end method

.method public profileRemoveMultiValue(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0, p2, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->Y0(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public profileRemoveMultiValues(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {p1}, Lcom/clevertap/react/CleverTapModule;->arrayListStringFromReadableArray(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/ArrayList;

    move-result-object p1

    .line 3
    invoke-virtual {v0, p2, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->Z0(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void
.end method

.method public profileRemoveValueForKey(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->a1(Ljava/lang/String;)V

    return-void
.end method

.method public profileSet(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-direct {p0, p1}, Lcom/clevertap/react/CleverTapModule;->profileFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/HashMap;

    move-result-object p1

    .line 3
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->V0(Ljava/util/Map;)V

    return-void
.end method

.method public profileSetMultiValues(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {p1}, Lcom/clevertap/react/CleverTapModule;->arrayListStringFromReadableArray(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/ArrayList;

    move-result-object p1

    .line 3
    invoke-virtual {v0, p2, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->r1(Ljava/lang/String;Ljava/util/ArrayList;)V

    return-void
.end method

.method public pushDisplayUnitClickedEventForID(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->K0(Ljava/lang/String;)V

    goto :goto_0

    .line 3
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CleverTapReact"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public pushDisplayUnitViewedEventForID(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->L0(Ljava/lang/String;)V

    goto :goto_0

    .line 3
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CleverTapReact"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public pushInboxNotificationClickedEventForId(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->Q0(Ljava/lang/String;)V

    goto :goto_0

    .line 3
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CleverTapReact"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public pushInboxNotificationViewedEventForId(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->R0(Ljava/lang/String;)V

    goto :goto_0

    .line 3
    :cond_0
    sget-object p1, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->CLEVERTAP_NOT_INITIALIZED:Lcom/clevertap/react/CleverTapModule$ErrorMessages;

    invoke-virtual {p1}, Lcom/clevertap/react/CleverTapModule$ErrorMessages;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CleverTapReact"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public pushInstallReferrer(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/CleverTapAPI;->S0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public recordChargedEvent(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 6
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    const-class v0, Ljava/lang/Object;

    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v1

    if-eqz v1, :cond_2

    if-nez p1, :cond_0

    goto :goto_2

    .line 2
    :cond_0
    invoke-direct {p0, p1, v0}, Lcom/clevertap/react/CleverTapModule;->eventPropsFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/Class;)Ljava/util/HashMap;

    move-result-object p1

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const-string v3, "CleverTapReact"

    if-eqz p2, :cond_1

    const/4 v4, 0x0

    .line 4
    :goto_0
    invoke-interface {p2}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v5

    if-ge v4, v5, :cond_1

    .line 5
    :try_start_0
    invoke-interface {p2, v4}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v5

    invoke-direct {p0, v5, v0}, Lcom/clevertap/react/CleverTapModule;->eventPropsFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/Class;)Ljava/util/HashMap;

    move-result-object v5

    .line 6
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v5

    .line 7
    invoke-virtual {v5}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 8
    :cond_1
    :try_start_1
    invoke-virtual {v1, p1, v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->J0(Ljava/util/HashMap;Ljava/util/ArrayList;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    :goto_2
    return-void
.end method

.method public recordEvent(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    const-class v1, Ljava/lang/Object;

    invoke-direct {p0, p2, v1}, Lcom/clevertap/react/CleverTapModule;->eventPropsFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/Class;)Ljava/util/HashMap;

    move-result-object p2

    if-nez p2, :cond_1

    .line 3
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->M0(Ljava/lang/String;)V

    goto :goto_0

    .line 4
    :cond_1
    invoke-virtual {v0, p1, p2}, Lcom/clevertap/android/sdk/CleverTapAPI;->N0(Ljava/lang/String;Ljava/util/Map;)V

    :goto_0
    return-void
.end method

.method public recordScreenView(Ljava/lang/String;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    :try_start_0
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->X0(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "CleverTapReact"

    const-string v1, "Something went wrong in native SDK!"

    .line 3
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 4
    invoke-virtual {p1}, Ljava/lang/NullPointerException;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public registerForPush()V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "CleverTapReact"

    const-string v1, "CleverTap.registerForPush is a no-op in Android"

    .line 1
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public reset()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCtProductConfigController()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->D()V

    return-void
.end method

.method public resumeInAppNotifications()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->c1()V

    :cond_0
    return-void
.end method

.method public sessionGetPreviousVisitTime(Lcom/facebook/react/bridge/Callback;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->h0()I

    move-result v0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    const-string v1, "CleverTap not initialized"

    .line 3
    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public sessionGetScreenCount(Lcom/facebook/react/bridge/Callback;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->j0()I

    move-result v0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    const-string v1, "CleverTap not initialized"

    .line 3
    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public sessionGetTimeElapsed(Lcom/facebook/react/bridge/Callback;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->l0()I

    move-result v0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    const-string v1, "CleverTap not initialized"

    .line 3
    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public sessionGetTotalVisits(Lcom/facebook/react/bridge/Callback;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->m0()I

    move-result v0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    const-string v1, "CleverTap not initialized"

    .line 3
    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public sessionGetUTMDetails(Lcom/facebook/react/bridge/Callback;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->n0()Lcom/clevertap/android/sdk/i0;

    move-result-object v0

    .line 3
    invoke-static {v0}, Lcom/clevertap/react/CleverTapModule;->utmDetailsToWritableMap(Lcom/clevertap/android/sdk/i0;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, "CleverTap not initialized"

    move-object v2, v1

    move-object v1, v0

    move-object v0, v2

    .line 4
    :goto_0
    invoke-direct {p0, p1, v1, v0}, Lcom/clevertap/react/CleverTapModule;->callbackWithErrorAndResult(Lcom/facebook/react/bridge/Callback;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public setDebugLevel(I)V
    .locals 0
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->k1(I)V

    return-void
.end method

.method public setDefaultsMap(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCtProductConfigController()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    const-class v1, Ljava/lang/Object;

    invoke-direct {p0, p1, v1}, Lcom/clevertap/react/CleverTapModule;->eventPropsFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/Class;)Ljava/util/HashMap;

    move-result-object p1

    .line 3
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->H(Ljava/util/HashMap;)V

    return-void
.end method

.method public setLocation(DD)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v1, Landroid/location/Location;

    const-string v2, "CleverTapReact"

    invoke-direct {v1, v2}, Landroid/location/Location;-><init>(Ljava/lang/String;)V

    .line 3
    invoke-virtual {v1, p1, p2}, Landroid/location/Location;->setLatitude(D)V

    .line 4
    invoke-virtual {v1, p3, p4}, Landroid/location/Location;->setLongitude(D)V

    .line 5
    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->q1(Landroid/location/Location;)V

    return-void
.end method

.method public setMinimumFetchIntervalInSeconds(I)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCtProductConfigController()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    int-to-long v1, p1

    .line 2
    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->J(J)V

    return-void
.end method

.method public setOffline(Z)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->s1(Z)V

    return-void
.end method

.method public setOptOut(Z)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->t1(Z)V

    return-void
.end method

.method public setPushTokenAsString(Ljava/lang/String;Ljava/lang/String;)V
    .locals 6
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_6

    if-eqz p1, :cond_6

    if-nez p2, :cond_0

    goto :goto_1

    :cond_0
    const/4 v1, -0x1

    .line 2
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    move-result v2

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    sparse-switch v2, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v2, "XPS"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :sswitch_1
    const-string v2, "HPS"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v1, 0x3

    goto :goto_0

    :sswitch_2
    const-string v2, "FCM"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v1, 0x0

    goto :goto_0

    :sswitch_3
    const-string v2, "BPS"

    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v1, 0x2

    :cond_1
    :goto_0
    if-eqz v1, :cond_5

    if-eq v1, v5, :cond_4

    if-eq v1, v4, :cond_3

    if-eq v1, v3, :cond_2

    .line 3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Unknown push token type "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "CleverTapReact"

    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 4
    :cond_2
    invoke-virtual {v0, p1, v5}, Lcom/clevertap/android/sdk/CleverTapAPI;->P0(Ljava/lang/String;Z)V

    goto :goto_1

    .line 5
    :cond_3
    invoke-virtual {v0, p1, v5}, Lcom/clevertap/android/sdk/CleverTapAPI;->I0(Ljava/lang/String;Z)V

    goto :goto_1

    .line 6
    :cond_4
    invoke-virtual {v0, p1, v5}, Lcom/clevertap/android/sdk/CleverTapAPI;->W0(Ljava/lang/String;Z)V

    goto :goto_1

    .line 7
    :cond_5
    invoke-virtual {v0, p1, v5}, Lcom/clevertap/android/sdk/CleverTapAPI;->O0(Ljava/lang/String;Z)V

    :cond_6
    :goto_1
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x101c5 -> :sswitch_3
        0x10f30 -> :sswitch_2
        0x1184b -> :sswitch_1
        0x1545b -> :sswitch_0
    .end sparse-switch
.end method

.method public showInbox(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/clevertap/react/CleverTapModule;->styleConfigFromReadableMap(Lcom/facebook/react/bridge/ReadableMap;)Lcom/clevertap/android/sdk/i;

    move-result-object p1

    .line 2
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/CleverTapAPI;->v1(Lcom/clevertap/android/sdk/i;)V

    :cond_0
    return-void
.end method

.method public suspendInAppNotifications()V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/clevertap/react/CleverTapModule;->getCleverTapAPI()Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->w1()V

    :cond_0
    return-void
.end method
