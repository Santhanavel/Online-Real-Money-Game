.class final Llive/hms/video/e/r$a;
.super Lkotlin/t/j/a/d;
.source "SpeedTestUseCase.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/r;->b(Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.SpeedTestUseCase"
    f = "SpeedTestUseCase.kt"
    l = {
        0x30,
        0x3a
    }
    m = "run"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:Ljava/lang/Object;

.field f:Ljava/lang/Object;

.field g:I

.field synthetic h:Ljava/lang/Object;

.field final synthetic i:Llive/hms/video/e/r;

.field j:I


# direct methods
.method constructor <init>(Llive/hms/video/e/r;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/r;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/r$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/r$a;->i:Llive/hms/video/e/r;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iput-object p1, p0, Llive/hms/video/e/r$a;->h:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/e/r$a;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/e/r$a;->j:I

    iget-object v0, p0, Llive/hms/video/e/r$a;->i:Llive/hms/video/e/r;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v7, p0

    invoke-static/range {v0 .. v7}, Llive/hms/video/e/r;->a(Llive/hms/video/e/r;Llive/hms/video/sdk/models/b;Llive/hms/video/signal/c/d;Llive/hms/video/e/p;Llive/hms/video/e/g;Llive/hms/video/b/c;Lkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
