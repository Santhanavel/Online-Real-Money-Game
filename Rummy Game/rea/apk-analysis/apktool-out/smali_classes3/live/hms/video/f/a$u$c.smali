.class final Llive/hms/video/f/a$u$c;
.super Lkotlin/t/j/a/d;
.source "HMSTransport.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a$u;->e(Llive/hms/video/connection/models/HMSSessionDescription;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.transport.HMSTransport$signalObserver$1"
    f = "HMSTransport.kt"
    l = {
        0xe1,
        0xe7,
        0xe8
    }
    m = "onOffer"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field synthetic e:Ljava/lang/Object;

.field final synthetic f:Llive/hms/video/f/a$u;

.field g:I


# direct methods
.method constructor <init>(Llive/hms/video/f/a$u;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/f/a$u;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/f/a$u$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/a$u$c;->f:Llive/hms/video/f/a$u;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/f/a$u$c;->e:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/f/a$u$c;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/f/a$u$c;->g:I

    iget-object p1, p0, Llive/hms/video/f/a$u$c;->f:Llive/hms/video/f/a$u;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Llive/hms/video/f/a$u;->e(Llive/hms/video/connection/models/HMSSessionDescription;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
