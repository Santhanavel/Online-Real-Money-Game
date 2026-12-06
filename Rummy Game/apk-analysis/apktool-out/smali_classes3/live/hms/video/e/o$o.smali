.class final Llive/hms/video/e/o$o;
.super Lkotlin/t/j/a/d;
.source "SDKDelegate.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->C0(Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.SDKDelegate"
    f = "SDKDelegate.kt"
    l = {
        0x3bc,
        0x3bd,
        0x3be
    }
    m = "leaveMeeting"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field synthetic b:Ljava/lang/Object;

.field final synthetic c:Llive/hms/video/e/o;

.field d:I


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$o;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$o;->c:Llive/hms/video/e/o;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/e/o$o;->b:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/e/o$o;->d:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/e/o$o;->d:I

    iget-object p1, p0, Llive/hms/video/e/o$o;->c:Llive/hms/video/e/o;

    invoke-virtual {p1, p0}, Llive/hms/video/e/o;->C0(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
