.class public Lcom/mixpanel/reactnative/MixpanelReactNativeModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "MixpanelReactNativeModule.java"


# instance fields
.field private final mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    iput-object p1, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-void
.end method


# virtual methods
.method public addGroup(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->l(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public alias(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->m(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public append(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-interface {v0, p2, p3}, Lcom/mixpanel/android/mpmetrics/g$h;->h(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public clearCharges(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0}, Lcom/mixpanel/android/mpmetrics/g$h;->f()V

    const/4 v0, 0x0

    .line 4
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public clearSuperProperties(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->p()V

    const/4 v0, 0x0

    .line 4
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public deleteGroup(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->y(Ljava/lang/String;Ljava/lang/Object;)Lcom/mixpanel/android/mpmetrics/g$e;

    move-result-object p2

    invoke-interface {p2}, Lcom/mixpanel/android/mpmetrics/g$e;->f()V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public deleteUser(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0}, Lcom/mixpanel/android/mpmetrics/g$h;->l()V

    const/4 v0, 0x0

    .line 4
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public eventElapsedTime(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->r(Ljava/lang/String;)D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 4
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public flush(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->s()V

    const/4 v0, 0x0

    .line 4
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public getDeviceId(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->v()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 4
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public getDistinctId(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->x()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 4
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "MixpanelReactNative"

    return-object v0
.end method

.method public getSuperProperties(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->D()Lorg/json/JSONObject;

    move-result-object v0

    invoke-static {v0}, Lcom/mixpanel/reactnative/c;->b(Lorg/json/JSONObject;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 4
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public groupRemovePropertyValue(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->y(Ljava/lang/String;Ljava/lang/Object;)Lcom/mixpanel/android/mpmetrics/g$e;

    move-result-object p2

    invoke-static {p5}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-interface {p2, p4, p3}, Lcom/mixpanel/android/mpmetrics/g$e;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p6, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public groupSetProperties(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p4}, Lcom/mixpanel/reactnative/c;->e(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p4

    .line 4
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->y(Ljava/lang/String;Ljava/lang/Object;)Lcom/mixpanel/android/mpmetrics/g$e;

    move-result-object p2

    invoke-interface {p2, p4}, Lcom/mixpanel/android/mpmetrics/g$e;->c(Lorg/json/JSONObject;)V

    const/4 p2, 0x0

    .line 5
    invoke-interface {p5, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 6
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public groupSetPropertyOnce(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p4}, Lcom/mixpanel/reactnative/c;->e(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p4

    .line 4
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->y(Ljava/lang/String;Ljava/lang/Object;)Lcom/mixpanel/android/mpmetrics/g$e;

    move-result-object p2

    invoke-interface {p2, p4}, Lcom/mixpanel/android/mpmetrics/g$e;->d(Lorg/json/JSONObject;)V

    const/4 p2, 0x0

    .line 5
    invoke-interface {p5, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 6
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public groupUnionProperty(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p5}, Lcom/mixpanel/reactnative/c;->d(Lcom/facebook/react/bridge/ReadableArray;)Lorg/json/JSONArray;

    move-result-object p5

    .line 4
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->y(Ljava/lang/String;Ljava/lang/Object;)Lcom/mixpanel/android/mpmetrics/g$e;

    move-result-object p2

    invoke-interface {p2, p4, p5}, Lcom/mixpanel/android/mpmetrics/g$e;->b(Ljava/lang/String;Lorg/json/JSONArray;)V

    const/4 p2, 0x0

    .line 5
    invoke-interface {p6, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 6
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public groupUnsetProperty(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->y(Ljava/lang/String;Ljava/lang/Object;)Lcom/mixpanel/android/mpmetrics/g$e;

    move-result-object p2

    invoke-interface {p2, p4}, Lcom/mixpanel/android/mpmetrics/g$e;->a(Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p5, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public hasOptedOutTracking(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->F()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 4
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public identify(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->G(Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public increment(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/mixpanel/reactnative/c;->g(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/Map;

    move-result-object p2

    .line 2
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0, p2}, Lcom/mixpanel/android/mpmetrics/g$h;->i(Ljava/util/Map;)V

    const/4 p2, 0x0

    .line 5
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 6
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public initialize(Ljava/lang/String;ZLcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->e(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p3

    .line 2
    invoke-static {p3}, Lcom/mixpanel/reactnative/a;->b(Lorg/json/JSONObject;)V

    .line 3
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->A(Landroid/content/Context;Ljava/lang/String;ZLorg/json/JSONObject;)Lcom/mixpanel/android/mpmetrics/g;

    const/4 p1, 0x0

    .line 4
    invoke-interface {p4, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public optInTracking(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->N()V

    const/4 v0, 0x0

    .line 4
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public optOutTracking(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->P()V

    const/4 v0, 0x0

    .line 4
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public registerSuperProperties(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p2}, Lcom/mixpanel/reactnative/c;->e(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p2

    .line 4
    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->V(Lorg/json/JSONObject;)V

    const/4 p2, 0x0

    .line 5
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 6
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public registerSuperPropertiesOnce(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p2}, Lcom/mixpanel/reactnative/c;->e(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p2

    .line 4
    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->W(Lorg/json/JSONObject;)V

    const/4 p2, 0x0

    .line 5
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 6
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public remove(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-interface {v0, p2, p3}, Lcom/mixpanel/android/mpmetrics/g$h;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public removeGroup(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->X(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public reset(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->Y()V

    const/4 v0, 0x0

    .line 4
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public set(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p2}, Lcom/mixpanel/reactnative/c;->e(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p2

    .line 4
    invoke-static {p2}, Lcom/mixpanel/reactnative/a;->a(Lorg/json/JSONObject;)V

    .line 5
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0, p2}, Lcom/mixpanel/android/mpmetrics/g$h;->c(Lorg/json/JSONObject;)V

    const/4 p2, 0x0

    .line 6
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 7
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public setGroup(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Dynamic;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->c(Lcom/facebook/react/bridge/Dynamic;)Ljava/lang/Object;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->c0(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public setGroups(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->f(Lcom/facebook/react/bridge/ReadableArray;)[Ljava/lang/Object;

    move-result-object p3

    invoke-static {p3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->d0(Ljava/lang/String;Ljava/util/List;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public setLoggingEnabled(Ljava/lang/String;ZLcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->b0(Z)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public setOnce(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p2}, Lcom/mixpanel/reactnative/c;->e(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p2

    .line 4
    invoke-static {p2}, Lcom/mixpanel/reactnative/a;->a(Lorg/json/JSONObject;)V

    .line 5
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0, p2}, Lcom/mixpanel/android/mpmetrics/g$h;->d(Lorg/json/JSONObject;)V

    const/4 p2, 0x0

    .line 6
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 7
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public setServerURL(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->e0(Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public setUseIpAddressForGeolocation(Ljava/lang/String;ZLcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->f0(Z)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public timeEvent(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->g0(Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public track(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->e(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p3

    .line 4
    invoke-static {p3}, Lcom/mixpanel/reactnative/a;->a(Lorg/json/JSONObject;)V

    .line 5
    invoke-virtual {p1, p2, p3}, Lcom/mixpanel/android/mpmetrics/g;->h0(Ljava/lang/String;Lorg/json/JSONObject;)V

    const/4 p2, 0x0

    .line 6
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 7
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public trackCharge(Ljava/lang/String;DLcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p4}, Lcom/mixpanel/reactnative/c;->e(Lcom/facebook/react/bridge/ReadableMap;)Lorg/json/JSONObject;

    move-result-object p4

    .line 4
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0, p2, p3, p4}, Lcom/mixpanel/android/mpmetrics/g$h;->g(DLorg/json/JSONObject;)V

    const/4 p2, 0x0

    .line 5
    invoke-interface {p5, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 6
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public trackWithGroups(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->g(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/Map;

    move-result-object p3

    .line 4
    invoke-static {p4}, Lcom/mixpanel/reactnative/c;->g(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/Map;

    move-result-object p4

    .line 5
    invoke-virtual {p1, p2, p3, p4}, Lcom/mixpanel/android/mpmetrics/g;->n0(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V

    const/4 p2, 0x0

    .line 6
    invoke-interface {p5, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 7
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public union(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-static {p3}, Lcom/mixpanel/reactnative/c;->d(Lcom/facebook/react/bridge/ReadableArray;)Lorg/json/JSONArray;

    move-result-object p3

    .line 4
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0, p2, p3}, Lcom/mixpanel/android/mpmetrics/g$h;->b(Ljava/lang/String;Lorg/json/JSONArray;)V

    const/4 p2, 0x0

    .line 5
    invoke-interface {p4, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 6
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public unregisterSuperProperty(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1, p2}, Lcom/mixpanel/android/mpmetrics/g;->o0(Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public unset(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/mixpanel/reactnative/MixpanelReactNativeModule;->mReactContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, p1}, Lcom/mixpanel/android/mpmetrics/g;->z(Landroid/content/Context;Ljava/lang/String;)Lcom/mixpanel/android/mpmetrics/g;

    move-result-object p1

    .line 2
    monitor-enter p1

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lcom/mixpanel/android/mpmetrics/g;->B()Lcom/mixpanel/android/mpmetrics/g$h;

    move-result-object v0

    invoke-interface {v0, p2}, Lcom/mixpanel/android/mpmetrics/g$h;->a(Ljava/lang/String;)V

    const/4 p2, 0x0

    .line 4
    invoke-interface {p3, p2}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    .line 5
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method
