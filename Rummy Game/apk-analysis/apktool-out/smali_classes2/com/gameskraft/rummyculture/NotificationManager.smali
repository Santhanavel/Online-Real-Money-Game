.class public Lcom/gameskraft/rummyculture/NotificationManager;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "NotificationManager.java"


# instance fields
.field private context:Landroid/content/Context;


# direct methods
.method constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/gameskraft/rummyculture/NotificationManager;->context:Landroid/content/Context;

    .line 3
    iput-object p1, p0, Lcom/gameskraft/rummyculture/NotificationManager;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "NotificationManager"

    return-object v0
.end method

.method public onMessageReceived(Ljava/lang/String;)V
    .locals 6
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    new-instance v0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    invoke-direct {v0}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;-><init>()V

    .line 2
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 3
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 4
    invoke-virtual {v1}, Lorg/json/JSONObject;->names()Lorg/json/JSONArray;

    move-result-object v2

    const/4 v3, 0x0

    .line 5
    :goto_0
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v4

    if-ge v3, v4, :cond_0

    .line 6
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 7
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 8
    invoke-interface {p1, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 9
    :cond_0
    new-instance v1, Lcom/google/firebase/messaging/v0$b;

    const-string v2, "notification"

    invoke-direct {v1, v2}, Lcom/google/firebase/messaging/v0$b;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Lcom/google/firebase/messaging/v0$b;->d(Ljava/util/Map;)Lcom/google/firebase/messaging/v0$b;

    invoke-virtual {v1}, Lcom/google/firebase/messaging/v0$b;->b()Lcom/google/firebase/messaging/v0;

    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;->onMessageReceived(Lcom/google/firebase/messaging/v0;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    .line 11
    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V

    :goto_1
    return-void
.end method
