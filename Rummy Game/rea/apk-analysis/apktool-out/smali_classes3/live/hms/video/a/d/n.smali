.class public Llive/hms/video/a/d/n;
.super Ljava/lang/Object;
.source "TrackDegrader.kt"


# instance fields
.field private final a:Llive/hms/video/e/p;


# direct methods
.method public constructor <init>(Llive/hms/video/e/p;)V
    .locals 1

    const-string v0, "sdkStore"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llive/hms/video/a/d/n;->a:Llive/hms/video/e/p;

    return-void
.end method

.method private final d(Llive/hms/video/media/tracks/g;Z)Llive/hms/video/sdk/models/x$h;
    .locals 3

    if-eqz p2, :cond_0

    .line 1
    sget-object p2, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_DEGRADED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    goto :goto_0

    :cond_0
    sget-object p2, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_RESTORED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    .line 2
    :goto_0
    iget-object v0, p0, Llive/hms/video/a/d/n;->a:Llive/hms/video/e/p;

    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Llive/hms/video/e/p;->r(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .line 3
    iget-object v2, p0, Llive/hms/video/a/d/n;->a:Llive/hms/video/e/p;

    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Llive/hms/video/e/p;->y(Ljava/lang/String;)Llive/hms/video/media/tracks/i;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    new-instance v1, Llive/hms/video/sdk/models/x$h;

    invoke-direct {v1, p2, p1, v0}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    :cond_2
    :goto_1
    return-object v1
.end method

.method private final e(ZLlive/hms/video/media/tracks/k;)V
    .locals 1

    .line 1
    invoke-virtual {p2, p1}, Llive/hms/video/media/tracks/k;->r(Z)V

    .line 2
    instance-of v0, p2, Llive/hms/video/media/tracks/g;

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    .line 3
    check-cast p2, Llive/hms/video/media/tracks/g;

    sget-object p1, Llive/hms/video/media/settings/HMSSimulcastLayer;->NONE:Llive/hms/video/media/settings/HMSSimulcastLayer;

    invoke-virtual {p2, p1}, Llive/hms/video/media/tracks/g;->A(Llive/hms/video/media/settings/HMSSimulcastLayer;)V

    goto :goto_0

    .line 4
    :cond_0
    check-cast p2, Llive/hms/video/media/tracks/g;

    sget-object p1, Llive/hms/video/media/settings/HMSSimulcastLayer;->HIGH:Llive/hms/video/media/settings/HMSSimulcastLayer;

    invoke-virtual {p2, p1}, Llive/hms/video/media/tracks/g;->A(Llive/hms/video/media/settings/HMSSimulcastLayer;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private final f(ZLlive/hms/video/media/tracks/k;)Z
    .locals 0

    .line 1
    invoke-virtual {p2}, Llive/hms/video/media/tracks/k;->p()Z

    move-result p2

    if-eq p1, p2, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method


# virtual methods
.method public final c(ZLlive/hms/video/media/tracks/g;)Llive/hms/video/sdk/models/x$h;
    .locals 1

    const-string v0, "track"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2}, Llive/hms/video/a/d/n;->f(ZLlive/hms/video/media/tracks/k;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0, p1, p2}, Llive/hms/video/a/d/n;->e(ZLlive/hms/video/media/tracks/k;)V

    .line 3
    invoke-direct {p0, p2, p1}, Llive/hms/video/a/d/n;->d(Llive/hms/video/media/tracks/g;Z)Llive/hms/video/sdk/models/x$h;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method
