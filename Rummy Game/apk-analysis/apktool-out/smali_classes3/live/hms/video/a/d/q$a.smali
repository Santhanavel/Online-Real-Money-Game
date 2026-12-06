.class final Llive/hms/video/a/d/q$a;
.super Lkotlin/t/j/a/d;
.source "WebRtcStatsMonitor.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/q;->o(Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.degredation.WebRtcStatsMonitor"
    f = "WebRtcStatsMonitor.kt"
    l = {
        0x24,
        0x25
    }
    m = "retrieveStats"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Llive/hms/video/a/d/q;

.field e:I


# direct methods
.method constructor <init>(Llive/hms/video/a/d/q;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/q;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/q$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/a/d/q$a;->d:Llive/hms/video/a/d/q;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/a/d/q$a;->c:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/a/d/q$a;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/a/d/q$a;->e:I

    iget-object p1, p0, Llive/hms/video/a/d/q$a;->d:Llive/hms/video/a/d/q;

    invoke-static {p1, p0}, Llive/hms/video/a/d/q;->b(Llive/hms/video/a/d/q;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
