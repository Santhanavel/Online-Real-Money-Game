.class final Llive/hms/video/a/d/m$h;
.super Lkotlin/t/j/a/d;
.source "TrackDegradation.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/m;->a0(Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.degredation.TrackDegradation"
    f = "TrackDegradation.kt"
    l = {
        0x86
    }
    m = "getInitialVideosToDisplay"
.end annotation


# instance fields
.field synthetic a:Ljava/lang/Object;

.field final synthetic b:Llive/hms/video/a/d/m;

.field c:I


# direct methods
.method constructor <init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/m;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/m$h;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/a/d/m$h;->b:Llive/hms/video/a/d/m;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/a/d/m$h;->a:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/a/d/m$h;->c:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/a/d/m$h;->c:I

    iget-object p1, p0, Llive/hms/video/a/d/m$h;->b:Llive/hms/video/a/d/m;

    invoke-static {p1, p0}, Llive/hms/video/a/d/m;->w(Llive/hms/video/a/d/m;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
