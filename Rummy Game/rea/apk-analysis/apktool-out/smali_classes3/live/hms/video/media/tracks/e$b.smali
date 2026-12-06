.class final Llive/hms/video/media/tracks/e$b;
.super Lkotlin/t/j/a/d;
.source "HMSLocalVideoTrack.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/media/tracks/e;->A(Llive/hms/video/media/settings/HMSVideoTrackSettings;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.media.tracks.HMSLocalVideoTrack"
    f = "HMSLocalVideoTrack.kt"
    l = {
        0x59
    }
    m = "setSettings"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Llive/hms/video/media/tracks/e;

.field e:I


# direct methods
.method constructor <init>(Llive/hms/video/media/tracks/e;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/e;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/media/tracks/e$b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/media/tracks/e$b;->d:Llive/hms/video/media/tracks/e;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/media/tracks/e$b;->c:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/media/tracks/e$b;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/media/tracks/e$b;->e:I

    iget-object p1, p0, Llive/hms/video/media/tracks/e$b;->d:Llive/hms/video/media/tracks/e;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Llive/hms/video/media/tracks/e;->A(Llive/hms/video/media/settings/HMSVideoTrackSettings;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
