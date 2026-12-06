.class public final Lcom/reactnativehmssdk/f$h$a;
.super Ljava/lang/Object;
.source "HMSRNSDK.kt"

# interfaces
.implements Llive/hms/video/e/i;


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

    iput-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;Llive/hms/video/sdk/models/q;)V
    .locals 5

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "hmsRoom"

    invoke-static {p2, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    .line 2
    sget-object v1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v1, p2}, Lcom/reactnativehmssdk/d;->C(Llive/hms/video/sdk/models/q;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    .line 3
    sget-object v1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v2, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v2}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    move-object v2, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v2

    :goto_0
    invoke-virtual {v1, v2}, Lcom/reactnativehmssdk/d;->p(Llive/hms/video/sdk/models/h;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    .line 4
    sget-object v2, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v4, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v4}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v4

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v4}, Llive/hms/video/e/h;->l()[Llive/hms/video/sdk/models/n;

    move-result-object v3

    :goto_1
    invoke-virtual {v2, v3}, Lcom/reactnativehmssdk/d;->y([Llive/hms/video/sdk/models/n;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v2

    .line 5
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    const-string v4, "createMap()"

    invoke-static {v3, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {v3, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "room"

    .line 7
    invoke-interface {v3, p1, p2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "localPeer"

    .line 8
    invoke-interface {v3, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "remotePeers"

    .line 9
    invoke-interface {v3, p1, v2}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 10
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {p1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "id"

    invoke-interface {v3, p2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object p1

    const-string p2, "ON_ROOM_UPDATE"

    invoke-virtual {p1, p2, v3}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public b(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V
    .locals 7

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "peer"

    invoke-static {p2, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->AUDIO_TOGGLED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    if-eq p1, v2, :cond_4

    .line 2
    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->VIDEO_TOGGLED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    if-eq p1, v2, :cond_4

    .line 3
    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->BECAME_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    if-eq p1, v2, :cond_4

    .line 4
    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->NO_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    if-eq p1, v2, :cond_4

    .line 5
    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->RESIGNED_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    if-eq p1, v2, :cond_4

    .line 6
    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->STARTED_SPEAKING:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    if-eq p1, v2, :cond_4

    .line 7
    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->STOPPED_SPEAKING:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    if-ne p1, v2, :cond_0

    goto/16 :goto_3

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    .line 9
    sget-object v2, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v3, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v3}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v3

    const/4 v4, 0x0

    if-nez v3, :cond_1

    move-object v3, v4

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v3

    :goto_0
    invoke-virtual {v2, v3}, Lcom/reactnativehmssdk/d;->C(Llive/hms/video/sdk/models/q;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    .line 10
    sget-object v3, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v5, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v5}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v5

    if-nez v5, :cond_2

    move-object v5, v4

    goto :goto_1

    :cond_2
    invoke-virtual {v5}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v5

    :goto_1
    invoke-virtual {v3, v5}, Lcom/reactnativehmssdk/d;->p(Llive/hms/video/sdk/models/h;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    .line 11
    sget-object v5, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v6, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v6}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v6

    if-nez v6, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v6}, Llive/hms/video/e/h;->l()[Llive/hms/video/sdk/models/n;

    move-result-object v4

    :goto_2
    invoke-virtual {v5, v4}, Lcom/reactnativehmssdk/d;->y([Llive/hms/video/sdk/models/n;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v4

    .line 12
    sget-object v5, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v5, p2}, Lcom/reactnativehmssdk/d;->t(Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    .line 13
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v5

    const-string v6, "createMap()"

    invoke-static {v5, v6}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-interface {v5, v1, p2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p2, "room"

    .line 15
    invoke-interface {v5, p2, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 16
    invoke-interface {v5, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "localPeer"

    .line 17
    invoke-interface {v5, p1, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "remotePeers"

    .line 18
    invoke-interface {v5, p1, v4}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 19
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {p1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "id"

    invoke-interface {v5, p2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object p1

    const-string p2, "ON_PEER_UPDATE"

    invoke-virtual {p1, p2, v5}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_4
    :goto_3
    return-void
.end method

.method public d(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V
    .locals 8

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "track"

    invoke-static {p2, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "peer"

    invoke-static {p3, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    .line 2
    sget-object v3, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v4, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v4}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v4

    const/4 v5, 0x0

    if-nez v4, :cond_0

    move-object v4, v5

    goto :goto_0

    :cond_0
    invoke-virtual {v4}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v4

    :goto_0
    invoke-virtual {v3, v4}, Lcom/reactnativehmssdk/d;->p(Llive/hms/video/sdk/models/h;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    .line 3
    sget-object v4, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v6, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v6}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v6

    if-nez v6, :cond_1

    move-object v6, v5

    goto :goto_1

    :cond_1
    invoke-virtual {v6}, Llive/hms/video/e/h;->l()[Llive/hms/video/sdk/models/n;

    move-result-object v6

    :goto_1
    invoke-virtual {v4, v6}, Lcom/reactnativehmssdk/d;->y([Llive/hms/video/sdk/models/n;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v4

    .line 4
    sget-object v6, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v7, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v7}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v7

    if-nez v7, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v7}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v5

    :goto_2
    invoke-virtual {v6, v5}, Lcom/reactnativehmssdk/d;->C(Llive/hms/video/sdk/models/q;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v5

    .line 5
    sget-object v6, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v6, p3}, Lcom/reactnativehmssdk/d;->t(Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p3

    .line 6
    sget-object v6, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v6, p2}, Lcom/reactnativehmssdk/d;->F(Llive/hms/video/media/tracks/i;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    .line 7
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v6

    const-string v7, "createMap()"

    invoke-static {v6, v7}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-interface {v6, v2, p3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 9
    invoke-interface {v6, v1, p2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p2, "room"

    .line 10
    invoke-interface {v6, p2, v5}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 11
    invoke-interface {v6, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "localPeer"

    .line 12
    invoke-interface {v6, p1, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "remotePeers"

    .line 13
    invoke-interface {v6, p1, v4}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 14
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {p1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "id"

    invoke-interface {v6, p2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object p1

    const-string p2, "ON_TRACK_UPDATE"

    invoke-virtual {p1, p2, v6}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public e(Llive/hms/video/error/HMSException;)V
    .locals 3

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "createMap()"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "event"

    const-string v1, "RECONNECTING"

    .line 2
    invoke-interface {p1, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v0}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "id"

    invoke-interface {p1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v0}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object v0

    invoke-virtual {v0, v1, p1}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public f(Llive/hms/video/error/HMSException;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v0}, Lcom/reactnativehmssdk/f;->c(Lcom/reactnativehmssdk/f;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    return-void
.end method

.method public g(Llive/hms/video/sdk/models/i;)V
    .locals 4

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "createMap()"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v2, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/i;->c()Llive/hms/video/sdk/models/l;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/reactnativehmssdk/d;->t(Llive/hms/video/sdk/models/l;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "sender"

    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/i;->a()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/i;->e()Ljava/lang/String;

    move-result-object v0

    const-string v2, "type"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/i;->d()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    const-string v2, "time"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v0}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "id"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    sget-object v0, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/i;->b()Llive/hms/video/sdk/models/j;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/d;->r(Llive/hms/video/sdk/models/j;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v0, "recipient"

    invoke-interface {v1, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 8
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object p1

    const-string v0, "ON_MESSAGE"

    invoke-virtual {p1, v0, v1}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public h(Llive/hms/video/sdk/models/q;)V
    .locals 6

    const-string v0, "room"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v1, p1}, Lcom/reactnativehmssdk/d;->C(Llive/hms/video/sdk/models/q;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    .line 2
    sget-object v1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v2, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v2}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    move-object v2, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v2

    :goto_0
    invoke-virtual {v1, v2}, Lcom/reactnativehmssdk/d;->p(Llive/hms/video/sdk/models/h;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    .line 3
    sget-object v2, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v4, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v4}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v4

    if-nez v4, :cond_1

    move-object v4, v3

    goto :goto_1

    :cond_1
    invoke-virtual {v4}, Llive/hms/video/e/h;->l()[Llive/hms/video/sdk/models/n;

    move-result-object v4

    :goto_1
    invoke-virtual {v2, v4}, Lcom/reactnativehmssdk/d;->y([Llive/hms/video/sdk/models/n;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v2

    .line 4
    sget-object v4, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v5, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v5}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v5

    if-nez v5, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v5}, Llive/hms/video/e/h;->m()Ljava/util/List;

    move-result-object v3

    :goto_2
    invoke-virtual {v4, v3}, Lcom/reactnativehmssdk/d;->b(Ljava/util/List;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v3

    .line 5
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    const-string v5, "createMap()"

    invoke-static {v4, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {v4, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "localPeer"

    .line 7
    invoke-interface {v4, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "remotePeers"

    .line 8
    invoke-interface {v4, p1, v2}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    const-string p1, "roles"

    .line 9
    invoke-interface {v4, p1, v3}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 10
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {p1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "id"

    invoke-interface {v4, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object p1

    const-string v0, "ON_JOIN"

    invoke-virtual {p1, v0, v4}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public i(Llive/hms/video/sdk/models/o;)V
    .locals 4

    const-string v0, "notification"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p0, p1}, Llive/hms/video/e/i$a;->a(Llive/hms/video/e/i;Llive/hms/video/sdk/models/o;)V

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/o;->a()Llive/hms/video/sdk/models/l;

    move-result-object v2

    check-cast v2, Llive/hms/video/sdk/models/n;

    invoke-virtual {v1, v2}, Lcom/reactnativehmssdk/d;->x(Llive/hms/video/sdk/models/n;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/o;->c()Z

    move-result v2

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/o;->b()Ljava/lang/String;

    move-result-object p1

    const-string v3, "requestedBy"

    .line 6
    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v1, "roomEnded"

    .line 7
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    const-string v1, "reason"

    .line 8
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {p1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "id"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    iget-object p1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object p1

    const-string v1, "ON_REMOVED_FROM_ROOM"

    invoke-virtual {p1, v1, v0}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public j(Llive/hms/video/sdk/models/p;)V
    .locals 3

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/d;->B(Llive/hms/video/sdk/models/p;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object v1

    const-string v2, "ON_ROLE_CHANGE_REQUEST"

    invoke-virtual {v1, v2, v0}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    .line 3
    iget-object v0, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v0, p1}, Lcom/reactnativehmssdk/f;->e(Lcom/reactnativehmssdk/f;Llive/hms/video/sdk/models/p;)V

    return-void
.end method

.method public k(Llive/hms/video/sdk/models/a0/a;)V
    .locals 2

    const-string v0, "details"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/d;->n(Llive/hms/video/sdk/models/a0/a;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v0}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object v0

    const-string v1, "ON_CHANGE_TRACK_STATE_REQUEST"

    invoke-virtual {v0, v1, p1}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public m()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "event"

    const-string v2, "RECONNECTED"

    .line 2
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "id"

    invoke-interface {v0, v3, v1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object v1, p0, Lcom/reactnativehmssdk/f$h$a;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object v1

    invoke-virtual {v1, v2, v0}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method
