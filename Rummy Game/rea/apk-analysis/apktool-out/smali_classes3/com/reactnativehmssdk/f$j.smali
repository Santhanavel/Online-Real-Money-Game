.class public final Lcom/reactnativehmssdk/f$j;
.super Ljava/lang/Object;
.source "HMSRNSDK.kt"

# interfaces
.implements Llive/hms/video/e/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/reactnativehmssdk/f;->B(Lcom/facebook/react/bridge/ReadableMap;)V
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

    iput-object p1, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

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

    iget-object v2, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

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

    iget-object v4, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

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
    iget-object p1, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

    invoke-static {p1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "id"

    invoke-interface {v3, p2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    iget-object p1, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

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

    iget-object v3, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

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

    iget-object v5, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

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

    iget-object v6, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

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
    iget-object p1, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

    invoke-static {p1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "id"

    invoke-interface {v5, p2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    iget-object p1, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object p1

    const-string p2, "ON_PEER_UPDATE"

    invoke-virtual {p1, p2, v5}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_4
    :goto_3
    return-void
.end method

.method public c(Llive/hms/video/sdk/models/q;[Llive/hms/video/media/tracks/i;)V
    .locals 4

    const-string v0, "room"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "localTracks"

    invoke-static {p2, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v1, p2}, Lcom/reactnativehmssdk/d;->K([Llive/hms/video/media/tracks/i;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p2

    .line 2
    sget-object v1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v1, p1}, Lcom/reactnativehmssdk/d;->C(Llive/hms/video/sdk/models/q;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    .line 3
    sget-object v1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v2, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v2}, Lcom/reactnativehmssdk/f;->r()Llive/hms/video/e/h;

    move-result-object v2

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v2

    :goto_0
    invoke-virtual {v1, v2}, Lcom/reactnativehmssdk/d;->p(Llive/hms/video/sdk/models/h;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    .line 4
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    const-string v3, "createMap()"

    invoke-static {v2, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "previewTracks"

    .line 5
    invoke-interface {v2, v3, p2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 6
    invoke-interface {v2, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "localPeer"

    .line 7
    invoke-interface {v2, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 8
    iget-object p1, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

    invoke-static {p1}, Lcom/reactnativehmssdk/f;->b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "id"

    invoke-interface {v2, p2, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    iget-object p1, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {p1}, Lcom/reactnativehmssdk/f;->q()Lcom/reactnativehmssdk/HMSManager;

    move-result-object p1

    const-string p2, "ON_PREVIEW"

    invoke-virtual {p1, p2, v2}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    .line 10
    iget-object p1, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lcom/reactnativehmssdk/f;->d(Lcom/reactnativehmssdk/f;Z)V

    return-void
.end method

.method public f(Llive/hms/video/error/HMSException;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v0}, Lcom/reactnativehmssdk/f;->c(Lcom/reactnativehmssdk/f;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    .line 2
    iget-object p1, p0, Lcom/reactnativehmssdk/f$j;->a:Lcom/reactnativehmssdk/f;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/reactnativehmssdk/f;->d(Lcom/reactnativehmssdk/f;Z)V

    return-void
.end method
