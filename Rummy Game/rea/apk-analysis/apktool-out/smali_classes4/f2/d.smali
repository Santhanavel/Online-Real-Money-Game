.class public Lf2/d;
.super Lf2/d0;
.source "AsyncTimeout.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf2/d$b;,
        Lf2/d$a;
    }
.end annotation


# static fields
.field private static final h:J

.field private static final i:J

.field private static j:Lf2/d;

.field public static final k:Lf2/d$a;


# instance fields
.field private e:Z

.field private f:Lf2/d;

.field private g:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lf2/d$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lf2/d$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lf2/d;->k:Lf2/d$a;

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x3c

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    sput-wide v0, Lf2/d;->h:J

    .line 2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    sget-wide v1, Lf2/d;->h:J

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v0

    sput-wide v0, Lf2/d;->i:J

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lf2/d0;-><init>()V

    return-void
.end method

.method public static final synthetic i()Lf2/d;
    .locals 1

    .line 1
    sget-object v0, Lf2/d;->j:Lf2/d;

    return-object v0
.end method

.method public static final synthetic j()J
    .locals 2

    .line 1
    sget-wide v0, Lf2/d;->h:J

    return-wide v0
.end method

.method public static final synthetic k()J
    .locals 2

    .line 1
    sget-wide v0, Lf2/d;->i:J

    return-wide v0
.end method

.method public static final synthetic l(Lf2/d;)Lf2/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/d;->f:Lf2/d;

    return-object p0
.end method

.method public static final synthetic n(Lf2/d;J)J
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lf2/d;->u(J)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final synthetic o(Lf2/d;)V
    .locals 0

    .line 1
    sput-object p0, Lf2/d;->j:Lf2/d;

    return-void
.end method

.method public static final synthetic p(Lf2/d;Lf2/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/d;->f:Lf2/d;

    return-void
.end method

.method public static final synthetic q(Lf2/d;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lf2/d;->g:J

    return-void
.end method

.method private final u(J)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lf2/d;->g:J

    sub-long/2addr v0, p1

    return-wide v0
.end method


# virtual methods
.method public final m(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lf2/d;->t(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    return-object p1
.end method

.method public final r()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lf2/d;->e:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Lf2/d0;->h()J

    move-result-wide v2

    .line 3
    invoke-virtual {p0}, Lf2/d0;->e()Z

    move-result v0

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-nez v6, :cond_0

    if-nez v0, :cond_0

    return-void

    .line 4
    :cond_0
    iput-boolean v1, p0, Lf2/d;->e:Z

    .line 5
    sget-object v1, Lf2/d;->k:Lf2/d$a;

    invoke-static {v1, p0, v2, v3, v0}, Lf2/d$a;->b(Lf2/d$a;Lf2/d;JZ)V

    return-void

    .line 6
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unbalanced enter/exit"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final s()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lf2/d;->e:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 2
    :cond_0
    iput-boolean v1, p0, Lf2/d;->e:Z

    .line 3
    sget-object v0, Lf2/d;->k:Lf2/d$a;

    invoke-static {v0, p0}, Lf2/d$a;->a(Lf2/d$a;Lf2/d;)Z

    move-result v0

    return v0
.end method

.method protected t(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/InterruptedIOException;

    const-string v1, "timeout"

    invoke-direct {v0, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Ljava/io/InterruptedIOException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    :cond_0
    return-object v0
.end method

.method public final v(Lf2/a0;)Lf2/a0;
    .locals 1

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lf2/d$c;

    invoke-direct {v0, p0, p1}, Lf2/d$c;-><init>(Lf2/d;Lf2/a0;)V

    return-object v0
.end method

.method public final w(Lf2/c0;)Lf2/c0;
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lf2/d$d;

    invoke-direct {v0, p0, p1}, Lf2/d$d;-><init>(Lf2/d;Lf2/c0;)V

    return-object v0
.end method

.method protected x()V
    .locals 0

    return-void
.end method
