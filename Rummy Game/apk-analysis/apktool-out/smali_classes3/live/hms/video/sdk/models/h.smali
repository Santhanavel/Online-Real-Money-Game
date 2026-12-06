.class public final Llive/hms/video/sdk/models/h;
.super Llive/hms/video/sdk/models/l;
.source "HMSLocalPeer.kt"


# instance fields
.field private i:Llive/hms/video/media/tracks/c;

.field private j:Llive/hms/video/media/tracks/e;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/z/b;Ljava/lang/String;)V
    .locals 8

    const-string v0, "customerUserId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "role"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "description"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/utils/o;->a:Llive/hms/video/utils/o;

    invoke-virtual {v0}, Llive/hms/video/utils/o;->c()Ljava/lang/String;

    move-result-object v2

    const/4 v5, 0x1

    move-object v1, p0

    move-object v3, p1

    move-object v4, p2

    move-object v6, p3

    move-object v7, p4

    .line 2
    invoke-direct/range {v1 .. v7}, Llive/hms/video/sdk/models/l;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLlive/hms/video/sdk/models/z/b;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic b()Llive/hms/video/media/tracks/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic k()Llive/hms/video/media/tracks/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v0

    return-object v0
.end method

.method public q()Llive/hms/video/media/tracks/c;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/h;->i:Llive/hms/video/media/tracks/c;

    return-object v0
.end method

.method public r()Llive/hms/video/media/tracks/e;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/h;->j:Llive/hms/video/media/tracks/e;

    return-object v0
.end method

.method public s(Llive/hms/video/media/tracks/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/h;->i:Llive/hms/video/media/tracks/c;

    return-void
.end method

.method public t(Llive/hms/video/media/tracks/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/h;->j:Llive/hms/video/media/tracks/e;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    invoke-super {p0}, Llive/hms/video/sdk/models/l;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "HMSPeer"

    const-string v2, "HMSLocalPeer"

    const/4 v3, 0x0

    const/4 v4, 0x4

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlin/text/g;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
