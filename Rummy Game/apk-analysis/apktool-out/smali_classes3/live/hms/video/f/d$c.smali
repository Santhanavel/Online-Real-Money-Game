.class final Llive/hms/video/f/d$c;
.super Lkotlin/t/j/a/d;
.source "RetryScheduler.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/d;->e(Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JJZLkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.transport.RetryScheduler"
    f = "RetryScheduler.kt"
    l = {
        0x79,
        0x90,
        0xdf
    }
    m = "schedule"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:Ljava/lang/Object;

.field f:Ljava/lang/Object;

.field g:Ljava/lang/Object;

.field h:Ljava/lang/Object;

.field i:Z

.field j:J

.field k:J

.field l:I

.field m:I

.field n:I

.field synthetic o:Ljava/lang/Object;

.field final synthetic p:Llive/hms/video/f/d;

.field q:I


# direct methods
.method constructor <init>(Llive/hms/video/f/d;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/f/d;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/f/d$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/d$c;->p:Llive/hms/video/f/d;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iput-object p1, p0, Llive/hms/video/f/d$c;->o:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/f/d$c;->q:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/f/d$c;->q:I

    iget-object v0, p0, Llive/hms/video/f/d$c;->p:Llive/hms/video/f/d;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    move-object v10, p0

    invoke-static/range {v0 .. v10}, Llive/hms/video/f/d;->c(Llive/hms/video/f/d;Llive/hms/video/transport/models/TransportFailureCategory;Llive/hms/video/error/HMSException;ZLkotlin/u/c/l;JJZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
