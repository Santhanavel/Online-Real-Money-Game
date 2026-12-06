.class public final Llive/hms/video/sdk/models/n;
.super Llive/hms/video/sdk/models/l;
.source "HMSRemotePeer.kt"


# instance fields
.field private i:Llive/hms/video/media/tracks/f;

.field private j:Llive/hms/video/media/tracks/g;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/z/b;Ljava/lang/String;)V
    .locals 8

    const-string v0, "peerId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customerUserId"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "role"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "description"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    move-object v7, p5

    .line 1
    invoke-direct/range {v1 .. v7}, Llive/hms/video/sdk/models/l;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLlive/hms/video/sdk/models/z/b;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic b()Llive/hms/video/media/tracks/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/models/n;->q()Llive/hms/video/media/tracks/f;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic k()Llive/hms/video/media/tracks/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/models/n;->r()Llive/hms/video/media/tracks/g;

    move-result-object v0

    return-object v0
.end method

.method public q()Llive/hms/video/media/tracks/f;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/n;->i:Llive/hms/video/media/tracks/f;

    return-object v0
.end method

.method public r()Llive/hms/video/media/tracks/g;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/n;->j:Llive/hms/video/media/tracks/g;

    return-object v0
.end method

.method public s(Llive/hms/video/media/tracks/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/n;->i:Llive/hms/video/media/tracks/f;

    return-void
.end method

.method public t(Llive/hms/video/media/tracks/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/n;->j:Llive/hms/video/media/tracks/g;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-super {p0}, Llive/hms/video/sdk/models/l;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "HMSPeer"

    const-string v2, "HMSRemotePeer"

    const/4 v3, 0x0

    const/4 v4, 0x4

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlin/text/g;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
