.class final Llive/hms/video/a/f/a$b;
.super Lkotlin/t/j/a/d;
.source "HMSPublishConnection.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/f/a;->c(Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.publish.HMSPublishConnection"
    f = "HMSPublishConnection.kt"
    l = {
        0x5f
    }
    m = "close"
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field synthetic b:Ljava/lang/Object;

.field final synthetic c:Llive/hms/video/a/f/a;

.field d:I


# direct methods
.method constructor <init>(Llive/hms/video/a/f/a;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/f/a;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/f/a$b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/a/f/a$b;->c:Llive/hms/video/a/f/a;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/a/f/a$b;->b:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/a/f/a$b;->d:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/a/f/a$b;->d:I

    iget-object p1, p0, Llive/hms/video/a/f/a$b;->c:Llive/hms/video/a/f/a;

    invoke-virtual {p1, p0}, Llive/hms/video/a/f/a;->c(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
