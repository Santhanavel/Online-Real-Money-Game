.class public final Llive/hms/video/a/d/m;
.super Ljava/lang/Object;
.source "TrackDegradation.kt"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/a/d/m$a;
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/a/d/f;

.field private final b:Lkotlinx/coroutines/flow/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;"
        }
    .end annotation
.end field

.field private final c:J

.field private final d:J

.field private final e:Lkotlinx/coroutines/o0;

.field private final f:I

.field private final g:I

.field private final h:Lkotlinx/coroutines/flow/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/e<",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field private final k:Llive/hms/video/e/p;

.field private final l:Ljava/lang/String;

.field private final m:Lkotlinx/coroutines/z1;

.field private n:J

.field private o:Llive/hms/video/a/d/m$a;


# direct methods
.method public constructor <init>(Llive/hms/video/a/d/f;Lkotlinx/coroutines/flow/x;JJLkotlinx/coroutines/o0;IILkotlinx/coroutines/flow/e;Lkotlin/u/c/l;Lkotlin/u/c/l;Llive/hms/video/e/p;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/f;",
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;JJ",
            "Lkotlinx/coroutines/o0;",
            "II",
            "Lkotlinx/coroutines/flow/e<",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;",
            ">;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/q;",
            ">;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;",
            "Lkotlin/q;",
            ">;",
            "Llive/hms/video/e/p;",
            ")V"
        }
    .end annotation

    const-string v0, "videoTrackDegrader"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packetStatistics"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "givenScope"

    invoke-static {p7, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "trackEmitterFlow"

    invoke-static {p10, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "indicateSubscribeDegradationActive"

    invoke-static {p11, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fireUpdates"

    invoke-static {p12, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p13, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/a/d/m;->a:Llive/hms/video/a/d/f;

    .line 3
    iput-object p2, p0, Llive/hms/video/a/d/m;->b:Lkotlinx/coroutines/flow/x;

    .line 4
    iput-wide p3, p0, Llive/hms/video/a/d/m;->c:J

    .line 5
    iput-wide p5, p0, Llive/hms/video/a/d/m;->d:J

    .line 6
    iput-object p7, p0, Llive/hms/video/a/d/m;->e:Lkotlinx/coroutines/o0;

    .line 7
    iput p8, p0, Llive/hms/video/a/d/m;->f:I

    .line 8
    iput p9, p0, Llive/hms/video/a/d/m;->g:I

    .line 9
    iput-object p10, p0, Llive/hms/video/a/d/m;->h:Lkotlinx/coroutines/flow/e;

    .line 10
    iput-object p11, p0, Llive/hms/video/a/d/m;->i:Lkotlin/u/c/l;

    .line 11
    iput-object p12, p0, Llive/hms/video/a/d/m;->j:Lkotlin/u/c/l;

    .line 12
    iput-object p13, p0, Llive/hms/video/a/d/m;->k:Llive/hms/video/e/p;

    const-string p1, "TrackDegradation"

    .line 13
    iput-object p1, p0, Llive/hms/video/a/d/m;->l:Ljava/lang/String;

    .line 14
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object p1

    invoke-static {p1}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object p2

    iget-object p1, p0, Llive/hms/video/a/d/m;->l:Ljava/lang/String;

    invoke-static {p1}, Llive/hms/video/utils/f;->a(Ljava/lang/String;)Lkotlinx/coroutines/j0;

    move-result-object p3

    new-instance p5, Llive/hms/video/a/d/m$i;

    const/4 p1, 0x0

    invoke-direct {p5, p0, p1}, Llive/hms/video/a/d/m$i;-><init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    const/4 p4, 0x0

    const/4 p6, 0x2

    const/4 p7, 0x0

    invoke-static/range {p2 .. p7}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/a/d/m;->m:Lkotlinx/coroutines/z1;

    .line 15
    sget-object p1, Llive/hms/video/a/d/m$a$d;->a:Llive/hms/video/a/d/m$a$d;

    iput-object p1, p0, Llive/hms/video/a/d/m;->o:Llive/hms/video/a/d/m$a;

    return-void
.end method

.method public static final synthetic D(Llive/hms/video/a/d/m;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Llive/hms/video/a/d/m;->c:J

    return-wide v0
.end method

.method public static final synthetic E(Llive/hms/video/a/d/m;)Lkotlinx/coroutines/flow/e;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/m;->h:Lkotlinx/coroutines/flow/e;

    return-object p0
.end method

.method public static final synthetic F(Llive/hms/video/a/d/m;)Llive/hms/video/a/d/f;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/m;->a:Llive/hms/video/a/d/f;

    return-object p0
.end method

.method public static final synthetic G(Llive/hms/video/a/d/m;Llive/hms/video/a/d/d;)Llive/hms/video/a/d/d;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/a/d/m;->j0(Llive/hms/video/a/d/d;)Llive/hms/video/a/d/d;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic H(Llive/hms/video/a/d/m;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Llive/hms/video/a/d/m;->n:J

    return-void
.end method

.method public static final synthetic J(Llive/hms/video/a/d/m;Llive/hms/video/a/d/m$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/a/d/m;->o:Llive/hms/video/a/d/m$a;

    return-void
.end method

.method private final L(Lkotlinx/coroutines/flow/e;)Lkotlinx/coroutines/flow/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/e<",
            "Lkotlin/q;",
            ">;)",
            "Lkotlinx/coroutines/flow/e<",
            "Llive/hms/video/a/d/m$a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Llive/hms/video/a/d/m$b;

    invoke-direct {v0, p1, p0}, Llive/hms/video/a/d/m$b;-><init>(Lkotlinx/coroutines/flow/e;Llive/hms/video/a/d/m;)V

    return-object v0
.end method

.method private final N(Llive/hms/video/a/d/d;)Llive/hms/video/a/d/d;
    .locals 4

    .line 1
    invoke-virtual {p1}, Llive/hms/video/a/d/d;->d()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {p1, v1, v0, v2, v3}, Llive/hms/video/a/d/d;->b(Llive/hms/video/a/d/d;IIILjava/lang/Object;)Llive/hms/video/a/d/d;

    move-result-object p1

    return-object p1
.end method

.method public static final synthetic a(Llive/hms/video/a/d/m;Llive/hms/video/a/d/d;)Llive/hms/video/a/d/d;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/a/d/m;->N(Llive/hms/video/a/d/d;)Llive/hms/video/a/d/d;

    move-result-object p0

    return-object p0
.end method

.method private final a0(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/d;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Llive/hms/video/a/d/m$h;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/a/d/m$h;

    iget v1, v0, Llive/hms/video/a/d/m$h;->c:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/a/d/m$h;->c:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/a/d/m$h;

    invoke-direct {v0, p0, p1}, Llive/hms/video/a/d/m$h;-><init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Llive/hms/video/a/d/m$h;->a:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/a/d/m$h;->c:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/a/d/m;->a:Llive/hms/video/a/d/f;

    iput v3, v0, Llive/hms/video/a/d/m$h;->c:I

    invoke-interface {p1, v0}, Llive/hms/video/a/d/f;->b(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    .line 5
    new-instance v0, Llive/hms/video/a/d/d;

    invoke-direct {v0, p1, p1}, Llive/hms/video/a/d/d;-><init>(II)V

    return-object v0
.end method

.method public static final synthetic b(Llive/hms/video/a/d/m;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Llive/hms/video/a/d/m;->n:J

    return-wide v0
.end method

.method public static final synthetic c(Llive/hms/video/a/d/m;)Llive/hms/video/a/d/m$a;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/m;->o:Llive/hms/video/a/d/m$a;

    return-object p0
.end method

.method public static final synthetic f(Llive/hms/video/a/d/m;)Lkotlin/u/c/l;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/m;->j:Lkotlin/u/c/l;

    return-object p0
.end method

.method public static final synthetic g(Llive/hms/video/a/d/m;)Lkotlinx/coroutines/o0;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/m;->e:Lkotlinx/coroutines/o0;

    return-object p0
.end method

.method private final j0(Llive/hms/video/a/d/d;)Llive/hms/video/a/d/d;
    .locals 4

    .line 1
    invoke-virtual {p1}, Llive/hms/video/a/d/d;->c()I

    move-result v0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/a/d/d;->d()I

    move-result v1

    const/4 v2, 0x1

    add-int/2addr v1, v2

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    const/4 v1, 0x0

    const/4 v3, 0x0

    .line 4
    invoke-static {p1, v1, v0, v2, v3}, Llive/hms/video/a/d/d;->b(Llive/hms/video/a/d/d;IIILjava/lang/Object;)Llive/hms/video/a/d/d;

    move-result-object p1

    return-object p1
.end method

.method public static final synthetic l(Llive/hms/video/a/d/m;)Lkotlin/u/c/l;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/m;->i:Lkotlin/u/c/l;

    return-object p0
.end method

.method public static final synthetic m(Llive/hms/video/a/d/m;)I
    .locals 0

    .line 1
    iget p0, p0, Llive/hms/video/a/d/m;->f:I

    return p0
.end method

.method private final m0()Lkotlinx/coroutines/flow/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/e<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Llive/hms/video/a/d/m$j;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llive/hms/video/a/d/m$j;-><init>(Lkotlin/t/d;)V

    invoke-static {v0}, Lkotlinx/coroutines/flow/g;->m(Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/e;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic p(Llive/hms/video/a/d/m;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Llive/hms/video/a/d/m;->d:J

    return-wide v0
.end method

.method public static final synthetic s(Llive/hms/video/a/d/m;)I
    .locals 0

    .line 1
    iget p0, p0, Llive/hms/video/a/d/m;->g:I

    return p0
.end method

.method public static final synthetic w(Llive/hms/video/a/d/m;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/a/d/m;->a0(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic x(Llive/hms/video/a/d/m;)Lkotlinx/coroutines/flow/x;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/m;->b:Lkotlinx/coroutines/flow/x;

    return-object p0
.end method

.method public static final synthetic y(Llive/hms/video/a/d/m;)Llive/hms/video/e/p;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/m;->k:Llive/hms/video/e/p;

    return-object p0
.end method

.method public static final synthetic z(Llive/hms/video/a/d/m;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/a/d/m;->l:Ljava/lang/String;

    return-object p0
.end method


# virtual methods
.method public final T(Llive/hms/video/media/tracks/g;Llive/hms/video/e/p;)V
    .locals 7

    const-string v0, "track"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/a/d/m$c;

    const/4 v0, 0x0

    invoke-direct {v4, p1, p2, p0, v0}, Llive/hms/video/a/d/m$c;-><init>(Llive/hms/video/media/tracks/g;Llive/hms/video/e/p;Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final W(JLkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/u/c/a<",
            "+",
            "Llive/hms/video/sdk/managers/DegradationRunState;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlinx/coroutines/z1;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/m;->e:Lkotlinx/coroutines/o0;

    invoke-interface {v0}, Lkotlinx/coroutines/o0;->j()Lkotlin/t/g;

    move-result-object v0

    .line 2
    new-instance v7, Llive/hms/video/a/d/m$d;

    const/4 v6, 0x0

    move-object v1, v7

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, Llive/hms/video/a/d/m$d;-><init>(Llive/hms/video/a/d/m;JLkotlin/u/c/a;Lkotlin/t/d;)V

    .line 3
    invoke-static {v0, v7, p4}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final Y(JLkotlin/u/c/a;)Lkotlinx/coroutines/flow/e;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/u/c/a<",
            "+",
            "Llive/hms/video/sdk/managers/DegradationRunState;",
            ">;)",
            "Lkotlinx/coroutines/flow/e<",
            "Llive/hms/video/a/d/m$a;",
            ">;"
        }
    .end annotation

    const-string v0, "degradationRunState"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Llive/hms/video/a/d/m;->m0()Lkotlinx/coroutines/flow/e;

    move-result-object v0

    .line 2
    new-instance v1, Llive/hms/video/a/d/m$f;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p2, v2}, Llive/hms/video/a/d/m$f;-><init>(JLkotlin/t/d;)V

    invoke-static {v0, v1}, Lkotlinx/coroutines/flow/g;->u(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 3
    new-instance p2, Llive/hms/video/a/d/m$e;

    invoke-direct {p2, p1, p3}, Llive/hms/video/a/d/m$e;-><init>(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/a;)V

    .line 4
    invoke-direct {p0, p2}, Llive/hms/video/a/d/m;->L(Lkotlinx/coroutines/flow/e;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 5
    new-instance p2, Llive/hms/video/a/d/m$g;

    invoke-direct {p2, p0, v2}, Llive/hms/video/a/d/m$g;-><init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    invoke-static {p1, p2}, Lkotlinx/coroutines/flow/g;->u(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    return-object p1
.end method

.method public close()V
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/m;->m:Lkotlinx/coroutines/z1;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/z1$a;->a(Lkotlinx/coroutines/z1;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 2
    iget-object v0, p0, Llive/hms/video/a/d/m;->e:Lkotlinx/coroutines/o0;

    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/p0;->c(Lkotlinx/coroutines/o0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    return-void
.end method

.method public final i0(Llive/hms/video/a/d/d;)Z
    .locals 1

    const-string v0, "videosToDisplay"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/a/d/d;->d()I

    move-result v0

    invoke-virtual {p1}, Llive/hms/video/a/d/d;->c()I

    move-result p1

    if-ne v0, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
