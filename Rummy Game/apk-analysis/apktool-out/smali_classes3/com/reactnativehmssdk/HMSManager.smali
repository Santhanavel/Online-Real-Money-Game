.class public final Lcom/reactnativehmssdk/HMSManager;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "HMSManager.kt"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# annotations
.annotation runtime Lcom/facebook/react/x/a/a;
    name = "HMSManager"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/reactnativehmssdk/HMSManager$a;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/reactnativehmssdk/HMSManager$a;

.field public static final REACT_CLASS:Ljava/lang/String; = "HMSManager"

.field private static hmsCollection:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/reactnativehmssdk/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/reactnativehmssdk/HMSManager$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/reactnativehmssdk/HMSManager$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/reactnativehmssdk/HMSManager;->Companion:Lcom/reactnativehmssdk/HMSManager$a;

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    return-void
.end method

.method public static final synthetic access$getHmsCollection$cp()Ljava/util/Map;
    .locals 1

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    return-object v0
.end method

.method public static final synthetic access$setHmsCollection$cp(Ljava/util/Map;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final acceptRoleChange(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1, p2}, Lcom/reactnativehmssdk/f;->a(Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final build(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 4
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    const-string v1, "12345"

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const-string v2, "reactApplicationContext"

    if-eqz v0, :cond_1

    .line 2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "uuid.toString()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v1, Lcom/reactnativehmssdk/f;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v3

    invoke-static {v3, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, p1, p0, v0, v3}, Lcom/reactnativehmssdk/f;-><init>(Lcom/facebook/react/bridge/ReadableMap;Lcom/reactnativehmssdk/HMSManager;Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 5
    sget-object p1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p2, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_0

    .line 7
    :cond_1
    new-instance v0, Lcom/reactnativehmssdk/f;

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v3

    invoke-static {v3, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, p1, p0, v1, v3}, Lcom/reactnativehmssdk/f;-><init>(Lcom/facebook/react/bridge/ReadableMap;Lcom/reactnativehmssdk/HMSManager;Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 8
    sget-object p1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p2, :cond_2

    goto :goto_0

    .line 9
    :cond_2
    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public final changeMetadata(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->f(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final changeName(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->g(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final changeRole(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->h(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final changeTrackState(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->i(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final changeTrackStateForRoles(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->j(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final destroy(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "id"

    .line 1
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 2
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "success"

    const/4 v2, 0x1

    .line 4
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    const-string v1, " removed"

    .line 5
    invoke-static {p1, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "message"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    if-nez p2, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public final emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 2

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "data"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 2
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;->emit(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final endRoom(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->p(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final getHmsInstance()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/reactnativehmssdk/f;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "HMSManager"

    return-object v0
.end method

.method public final getRoom(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1, p2}, Lcom/reactnativehmssdk/f;->s(Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final getVolume(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->u(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final isMute(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->v(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final isPlaybackAllowed(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->w(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final isScreenShared(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1, p2}, Lcom/reactnativehmssdk/f;->x(Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final join(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "credentials"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->y(Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    return-void
.end method

.method public final leave(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1, p2}, Lcom/reactnativehmssdk/f;->A(Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    const-string p2, "activity"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .locals 3

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :try_start_0
    invoke-virtual {p1}, Landroid/app/Activity;->getComponentName()Landroid/content/ComponentName;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/ComponentName;->getShortClassName()Ljava/lang/String;

    move-result-object p1

    const-string v0, ".MainActivity"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_7

    .line 2
    sget-object p1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 3
    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/reactnativehmssdk/f;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    :goto_1
    move-object v1, v2

    goto :goto_2

    :cond_1
    invoke-virtual {v1}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v1

    :goto_2
    if-eqz v1, :cond_0

    .line 4
    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/reactnativehmssdk/f;

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v0, v2}, Lcom/reactnativehmssdk/f;->A(Lcom/facebook/react/bridge/Promise;)V

    goto :goto_0

    .line 5
    :cond_4
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    if-nez p1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object p1

    if-nez p1, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {p1, p0}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 6
    :goto_3
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object p1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_7
    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "outState"

    invoke-static {p2, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final preview(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "credentials"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->B(Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    return-void
.end method

.method public final remoteMuteAllAudio(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->D()V

    :goto_0
    return-void
.end method

.method public final removePeer(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->E(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final resetVolume(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->F()V

    :goto_0
    return-void
.end method

.method public final sendBroadcastMessage(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->G(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final sendDirectMessage(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->H(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final sendGroupMessage(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->I(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final setLocalMute(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->J(Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    return-void
.end method

.method public final setLocalVideoMute(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->K(Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    return-void
.end method

.method public final setPlaybackAllowed(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->L(Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    return-void
.end method

.method public final setPlaybackForAllAudio(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->M(Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    return-void
.end method

.method public final setVolume(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->O(Lcom/facebook/react/bridge/ReadableMap;)V

    :goto_0
    return-void
.end method

.method public final startHLSStreaming(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->P(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final startRTMPOrRecording(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/reactnativehmssdk/f;->Q(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final startScreenshare(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 2
    :goto_0
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_1

    .line 3
    :cond_2
    invoke-virtual {p1, p2}, Lcom/reactnativehmssdk/f;->R(Lcom/facebook/react/bridge/Promise;)V

    :goto_1
    return-void
.end method

.method public final stopHLSStreaming(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1, p2}, Lcom/reactnativehmssdk/f;->T(Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final stopRtmpAndRecording(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1, p2}, Lcom/reactnativehmssdk/f;->U(Lcom/facebook/react/bridge/Promise;)V

    :goto_0
    return-void
.end method

.method public final stopScreenshare(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0, p0}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    :goto_0
    if-nez p1, :cond_2

    goto :goto_1

    .line 3
    :cond_2
    invoke-virtual {p1, p2}, Lcom/reactnativehmssdk/f;->V(Lcom/facebook/react/bridge/Promise;)V

    :goto_1
    return-void
.end method

.method public final switchCamera(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    sget-object v1, Lcom/reactnativehmssdk/HMSManager;->hmsCollection:Ljava/util/Map;

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->j(Lcom/facebook/react/bridge/ReadableMap;Ljava/util/Map;)Lcom/reactnativehmssdk/f;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->W()V

    :goto_0
    return-void
.end method
