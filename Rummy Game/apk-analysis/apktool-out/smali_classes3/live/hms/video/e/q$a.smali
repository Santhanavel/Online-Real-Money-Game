.class final Llive/hms/video/e/q$a;
.super Lkotlin/t/j/a/d;
.source "SpeedTest.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/q;->a(Llive/hms/video/signal/c/d;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.SpeedTest"
    f = "SpeedTest.kt"
    l = {
        0x57
    }
    m = "getDownloadSpeedInKilobytesPerSecond"
.end annotation


# instance fields
.field synthetic a:Ljava/lang/Object;

.field final synthetic b:Llive/hms/video/e/q;

.field c:I


# direct methods
.method constructor <init>(Llive/hms/video/e/q;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/q;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/q$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/q$a;->b:Llive/hms/video/e/q;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/e/q$a;->a:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/e/q$a;->c:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/e/q$a;->c:I

    iget-object p1, p0, Llive/hms/video/e/q$a;->b:Llive/hms/video/e/q;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Llive/hms/video/e/q;->a(Llive/hms/video/signal/c/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
