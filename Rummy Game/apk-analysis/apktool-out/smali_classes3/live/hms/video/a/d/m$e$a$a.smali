.class public final Llive/hms/video/a/d/m$e$a$a;
.super Lkotlin/t/j/a/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/m$e$a;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.degredation.TrackDegradation$getDegradationStatesForFlow$$inlined$filter$1$2"
    f = "TrackDegradation.kt"
    l = {
        0xe0
    }
    m = "emit"
.end annotation


# instance fields
.field synthetic a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Llive/hms/video/a/d/m$e$a;


# direct methods
.method public constructor <init>(Llive/hms/video/a/d/m$e$a;Lkotlin/t/d;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/a/d/m$e$a$a;->c:Llive/hms/video/a/d/m$e$a;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/a/d/m$e$a$a;->a:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/a/d/m$e$a$a;->b:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/a/d/m$e$a$a;->b:I

    iget-object p1, p0, Llive/hms/video/a/d/m$e$a$a;->c:Llive/hms/video/a/d/m$e$a;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Llive/hms/video/a/d/m$e$a;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
