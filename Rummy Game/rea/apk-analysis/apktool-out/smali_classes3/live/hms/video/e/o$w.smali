.class final Llive/hms/video/e/o$w;
.super Lkotlin/t/j/a/d;
.source "SDKDelegate.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->H0(Llive/hms/video/media/tracks/i;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.SDKDelegate"
    f = "SDKDelegate.kt"
    l = {
        0x37f
    }
    m = "publishScreenShareTrack"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field synthetic d:Ljava/lang/Object;

.field final synthetic e:Llive/hms/video/e/o;

.field f:I


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$w;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$w;->e:Llive/hms/video/e/o;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/e/o$w;->d:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/e/o$w;->f:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/e/o$w;->f:I

    iget-object p1, p0, Llive/hms/video/e/o$w;->e:Llive/hms/video/e/o;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0, p0}, Llive/hms/video/e/o;->Y(Llive/hms/video/e/o;Llive/hms/video/media/tracks/i;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
