.class public final Llive/hms/video/sdk/models/x$b;
.super Ljava/lang/Object;
.source "SDKUpdate.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/sdk/models/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Llive/hms/video/sdk/models/x$b;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/media/tracks/i;Llive/hms/video/e/p;)Llive/hms/video/sdk/models/x$h;
    .locals 2

    const-string v0, "changedTrack"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p2}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :cond_0
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_MUTED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    goto :goto_0

    .line 3
    :cond_1
    sget-object v0, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_UNMUTED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    .line 4
    :goto_0
    new-instance v1, Llive/hms/video/sdk/models/x$h;

    invoke-direct {v1, v0, p1, p2}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    return-object v1
.end method
