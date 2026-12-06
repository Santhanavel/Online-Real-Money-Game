.class public final Lcom/reactnativehmssdk/f$h$b;
.super Ljava/lang/Object;
.source "HMSRNSDK.kt"

# interfaces
.implements Llive/hms/video/e/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/reactnativehmssdk/f$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/reactnativehmssdk/f;


# direct methods
.method constructor <init>(Lcom/reactnativehmssdk/f;)V
    .locals 0

    iput-object p1, p0, Lcom/reactnativehmssdk/f$h$b;->a:Lcom/reactnativehmssdk/f;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a([Llive/hms/video/sdk/models/t;)V
    .locals 11

    const-string v0, "speakers"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "createMap()"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "event"

    const-string v4, "ON_SPEAKER"

    .line 2
    invoke-interface {v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v3

    const-string v5, "createArray()"

    invoke-static {v3, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    array-length v5, p1

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v5, :cond_0

    aget-object v7, p1, v6

    add-int/lit8 v6, v6, 0x1

    .line 5
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v8

    invoke-static {v8, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v9, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v7}, Llive/hms/video/sdk/models/t;->c()Llive/hms/video/sdk/models/l;

    move-result-object v10

    invoke-virtual {v9, v10}, Lcom/reactnativehmssdk/d;->t(Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v9

    const-string v10, "peer"

    invoke-interface {v8, v10, v9}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 7
    invoke-virtual {v7}, Llive/hms/video/sdk/models/t;->b()I

    move-result v9

    const-string v10, "level"

    invoke-interface {v8, v10, v9}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 8
    sget-object v9, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v7}, Llive/hms/video/sdk/models/t;->a()Llive/hms/video/media/tracks/i;

    move-result-object v7

    invoke-virtual {v9, v7}, Lcom/reactnativehmssdk/d;->F(Llive/hms/video/media/tracks/i;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v7

    const-string v9, "track"

    invoke-interface {v8, v9, v7}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 9
    invoke-interface {v3, v8}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {v1, v0, v3}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 11
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$b;->a:Lcom/reactnativehmssdk/f;

    invoke-static {p1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "id"

    invoke-interface {v1, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$b;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object p1

    invoke-virtual {p1, v4, v1}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method
