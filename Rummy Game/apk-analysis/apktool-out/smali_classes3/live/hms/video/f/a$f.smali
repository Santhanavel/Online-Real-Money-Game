.class final Llive/hms/video/f/a$f;
.super Lkotlin/t/j/a/d;
.source "HMSTransport.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a;->W(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.transport.HMSTransport"
    f = "HMSTransport.kt"
    l = {
        0x1a9,
        0x1aa,
        0x1ac,
        0x1b3
    }
    m = "internalJoin"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:Ljava/lang/Object;

.field e:Ljava/lang/Object;

.field f:Ljava/lang/Object;

.field g:Ljava/lang/Object;

.field h:Z

.field synthetic i:Ljava/lang/Object;

.field final synthetic j:Llive/hms/video/f/a;

.field k:I


# direct methods
.method constructor <init>(Llive/hms/video/f/a;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/f/a;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/f/a$f;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/a$f;->j:Llive/hms/video/f/a;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iput-object p1, p0, Llive/hms/video/f/a$f;->i:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/f/a$f;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/f/a$f;->k:I

    iget-object v0, p0, Llive/hms/video/f/a$f;->j:Llive/hms/video/f/a;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v6, p0

    invoke-static/range {v0 .. v6}, Llive/hms/video/f/a;->L(Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
