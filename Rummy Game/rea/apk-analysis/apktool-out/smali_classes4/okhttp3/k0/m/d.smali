.class public final Lokhttp3/k0/m/d;
.super Ljava/lang/Object;
.source "RealWebSocket.kt"

# interfaces
.implements Lokhttp3/i0;
.implements Lokhttp3/k0/m/g$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/k0/m/d$b;,
        Lokhttp3/k0/m/d$a;,
        Lokhttp3/k0/m/d$c;,
        Lokhttp3/k0/m/d$d;
    }
.end annotation


# static fields
.field private static final z:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokhttp3/Protocol;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Ljava/lang/String;

.field private b:Lokhttp3/f;

.field private c:Lokhttp3/k0/f/a;

.field private d:Lokhttp3/k0/m/g;

.field private e:Lokhttp3/k0/m/h;

.field private f:Lokhttp3/k0/f/d;

.field private g:Ljava/lang/String;

.field private h:Lokhttp3/k0/m/d$c;

.field private final i:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Lf2/i;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private k:J

.field private l:Z

.field private m:I

.field private n:Ljava/lang/String;

.field private o:Z

.field private p:I

.field private q:I

.field private r:I

.field private s:Z

.field private final t:Lokhttp3/d0;

.field private final u:Lokhttp3/j0;

.field private final v:Ljava/util/Random;

.field private final w:J

.field private x:Lokhttp3/k0/m/e;

.field private y:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;

    invoke-static {v0}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lokhttp3/k0/m/d;->z:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Lokhttp3/k0/f/e;Lokhttp3/d0;Lokhttp3/j0;Ljava/util/Random;JLokhttp3/k0/m/e;J)V
    .locals 1

    const-string v0, "taskRunner"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "originalRequest"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "random"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lokhttp3/k0/m/d;->t:Lokhttp3/d0;

    iput-object p3, p0, Lokhttp3/k0/m/d;->u:Lokhttp3/j0;

    iput-object p4, p0, Lokhttp3/k0/m/d;->v:Ljava/util/Random;

    iput-wide p5, p0, Lokhttp3/k0/m/d;->w:J

    iput-object p7, p0, Lokhttp3/k0/m/d;->x:Lokhttp3/k0/m/e;

    iput-wide p8, p0, Lokhttp3/k0/m/d;->y:J

    .line 2
    invoke-virtual {p1}, Lokhttp3/k0/f/e;->i()Lokhttp3/k0/f/d;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/k0/m/d;->f:Lokhttp3/k0/f/d;

    .line 3
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/m/d;->i:Ljava/util/ArrayDeque;

    .line 4
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/m/d;->j:Ljava/util/ArrayDeque;

    const/4 p1, -0x1

    .line 5
    iput p1, p0, Lokhttp3/k0/m/d;->m:I

    .line 6
    iget-object p1, p0, Lokhttp3/k0/m/d;->t:Lokhttp3/d0;

    invoke-virtual {p1}, Lokhttp3/d0;->h()Ljava/lang/String;

    move-result-object p1

    const-string p2, "GET"

    invoke-static {p2, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 7
    sget-object p2, Lf2/i;->e:Lf2/i$a;

    const/16 p1, 0x10

    new-array p3, p1, [B

    iget-object p1, p0, Lokhttp3/k0/m/d;->v:Ljava/util/Random;

    invoke-virtual {p1, p3}, Ljava/util/Random;->nextBytes([B)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    const/4 p4, 0x0

    const/4 p5, 0x0

    const/4 p6, 0x3

    const/4 p7, 0x0

    invoke-static/range {p2 .. p7}, Lf2/i$a;->g(Lf2/i$a;[BIIILjava/lang/Object;)Lf2/i;

    move-result-object p1

    invoke-virtual {p1}, Lf2/i;->a()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/k0/m/d;->a:Ljava/lang/String;

    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "Request must be GET: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Lokhttp3/k0/m/d;->t:Lokhttp3/d0;

    invoke-virtual {p2}, Lokhttp3/d0;->h()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 9
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public static final synthetic i(Lokhttp3/k0/m/d;)Ljava/util/ArrayDeque;
    .locals 0

    .line 1
    iget-object p0, p0, Lokhttp3/k0/m/d;->j:Ljava/util/ArrayDeque;

    return-object p0
.end method

.method public static final synthetic j(Lokhttp3/k0/m/d;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lokhttp3/k0/m/d;->g:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic k(Lokhttp3/k0/m/d;Lokhttp3/k0/m/e;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lokhttp3/k0/m/d;->t(Lokhttp3/k0/m/e;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic l(Lokhttp3/k0/m/d;Lokhttp3/k0/m/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lokhttp3/k0/m/d;->x:Lokhttp3/k0/m/e;

    return-void
.end method

.method private final t(Lokhttp3/k0/m/e;)Z
    .locals 3

    .line 1
    iget-boolean v0, p1, Lokhttp3/k0/m/e;->f:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    .line 2
    :cond_0
    iget-object v0, p1, Lokhttp3/k0/m/e;->b:Ljava/lang/Integer;

    if-eqz v0, :cond_1

    return v1

    .line 3
    :cond_1
    iget-object p1, p1, Lokhttp3/k0/m/e;->d:Ljava/lang/Integer;

    if-eqz p1, :cond_3

    const/16 v0, 0xf

    const/16 v2, 0x8

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-gt v2, p1, :cond_2

    if-ge v0, p1, :cond_3

    :cond_2
    return v1

    :cond_3
    const/4 p1, 0x1

    return p1
.end method

.method private final v()V
    .locals 8

    .line 1
    sget-boolean v0, Lokhttp3/k0/c;->g:Z

    if-eqz v0, :cond_1

    invoke-static {p0}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Thread "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    const-string v3, "Thread.currentThread()"

    invoke-static {v2, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " MUST hold lock on "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    .line 3
    :cond_1
    :goto_0
    iget-object v3, p0, Lokhttp3/k0/m/d;->c:Lokhttp3/k0/f/a;

    if-eqz v3, :cond_2

    .line 4
    iget-object v2, p0, Lokhttp3/k0/m/d;->f:Lokhttp3/k0/f/d;

    const-wide/16 v4, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x0

    invoke-static/range {v2 .. v7}, Lokhttp3/k0/f/d;->j(Lokhttp3/k0/f/d;Lokhttp3/k0/f/a;JILjava/lang/Object;)V

    :cond_2
    return-void
.end method

.method private final declared-synchronized w(Lf2/i;I)Z
    .locals 6

    monitor-enter p0

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/k0/m/d;->o:Z

    const/4 v1, 0x0

    if-nez v0, :cond_2

    iget-boolean v0, p0, Lokhttp3/k0/m/d;->l:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-wide v2, p0, Lokhttp3/k0/m/d;->k:J

    invoke-virtual {p1}, Lf2/i;->v()I

    move-result v0

    int-to-long v4, v0

    add-long/2addr v2, v4

    const-wide/32 v4, 0x1000000

    cmp-long v0, v2, v4

    if-lez v0, :cond_1

    const/16 p1, 0x3e9

    const/4 p2, 0x0

    .line 3
    invoke-virtual {p0, p1, p2}, Lokhttp3/k0/m/d;->f(ILjava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    return v1

    .line 5
    :cond_1
    :try_start_1
    iget-wide v0, p0, Lokhttp3/k0/m/d;->k:J

    invoke-virtual {p1}, Lf2/i;->v()I

    move-result v2

    int-to-long v2, v2

    add-long/2addr v0, v2

    iput-wide v0, p0, Lokhttp3/k0/m/d;->k:J

    .line 6
    iget-object v0, p0, Lokhttp3/k0/m/d;->j:Ljava/util/ArrayDeque;

    new-instance v1, Lokhttp3/k0/m/d$b;

    invoke-direct {v1, p2, p1}, Lokhttp3/k0/m/d$b;-><init>(ILf2/i;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 7
    invoke-direct {p0}, Lokhttp3/k0/m/d;->v()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 p1, 0x1

    .line 8
    monitor-exit p0

    return p1

    .line 9
    :cond_2
    :goto_0
    monitor-exit p0

    return v1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method


# virtual methods
.method public H()Lokhttp3/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d;->t:Lokhttp3/d0;

    return-object v0
.end method

.method public a(Lf2/i;)Z
    .locals 1

    const-string v0, "bytes"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    .line 1
    invoke-direct {p0, p1, v0}, Lokhttp3/k0/m/d;->w(Lf2/i;I)Z

    move-result p1

    return p1
.end method

.method public b(Ljava/lang/String;)Z
    .locals 1

    const-string v0, "text"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    invoke-virtual {v0, p1}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object p1

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Lokhttp3/k0/m/d;->w(Lf2/i;I)Z

    move-result p1

    return p1
.end method

.method public c(Lf2/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "bytes"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d;->u:Lokhttp3/j0;

    invoke-virtual {v0, p0, p1}, Lokhttp3/j0;->z(Lokhttp3/i0;Lf2/i;)V

    return-void
.end method

.method public d(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "text"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d;->u:Lokhttp3/j0;

    invoke-virtual {v0, p0, p1}, Lokhttp3/j0;->y(Lokhttp3/i0;Ljava/lang/String;)V

    return-void
.end method

.method public declared-synchronized e(Lf2/i;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "payload"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Lokhttp3/k0/m/d;->o:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lokhttp3/k0/m/d;->l:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lokhttp3/k0/m/d;->j:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lokhttp3/k0/m/d;->i:Ljava/util/ArrayDeque;

    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 3
    invoke-direct {p0}, Lokhttp3/k0/m/d;->v()V

    .line 4
    iget p1, p0, Lokhttp3/k0/m/d;->q:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lokhttp3/k0/m/d;->q:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    monitor-exit p0

    return-void

    .line 6
    :cond_1
    :goto_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public f(ILjava/lang/String;)Z
    .locals 2

    const-wide/32 v0, 0xea60

    .line 1
    invoke-virtual {p0, p1, p2, v0, v1}, Lokhttp3/k0/m/d;->o(ILjava/lang/String;J)Z

    move-result p1

    return p1
.end method

.method public declared-synchronized g(Lf2/i;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "payload"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget p1, p0, Lokhttp3/k0/m/d;->r:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lokhttp3/k0/m/d;->r:I

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lokhttp3/k0/m/d;->s:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public h(ILjava/lang/String;)V
    .locals 4

    const-string v0, "reason"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-eq p1, v2, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_b

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v3, p0, Lokhttp3/k0/m/d;->m:I

    if-ne v3, v2, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_a

    .line 3
    iput p1, p0, Lokhttp3/k0/m/d;->m:I

    .line 4
    iput-object p2, p0, Lokhttp3/k0/m/d;->n:Ljava/lang/String;

    .line 5
    iget-boolean v0, p0, Lokhttp3/k0/m/d;->l:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lokhttp3/k0/m/d;->j:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    iget-object v0, p0, Lokhttp3/k0/m/d;->h:Lokhttp3/k0/m/d$c;

    .line 7
    iput-object v1, p0, Lokhttp3/k0/m/d;->h:Lokhttp3/k0/m/d$c;

    .line 8
    iget-object v2, p0, Lokhttp3/k0/m/d;->d:Lokhttp3/k0/m/g;

    .line 9
    iput-object v1, p0, Lokhttp3/k0/m/d;->d:Lokhttp3/k0/m/g;

    .line 10
    iget-object v3, p0, Lokhttp3/k0/m/d;->e:Lokhttp3/k0/m/h;

    .line 11
    iput-object v1, p0, Lokhttp3/k0/m/d;->e:Lokhttp3/k0/m/h;

    .line 12
    iget-object v1, p0, Lokhttp3/k0/m/d;->f:Lokhttp3/k0/f/d;

    invoke-virtual {v1}, Lokhttp3/k0/f/d;->n()V

    move-object v1, v0

    goto :goto_2

    :cond_2
    move-object v2, v1

    move-object v3, v2

    .line 13
    :goto_2
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    monitor-exit p0

    .line 15
    :try_start_1
    iget-object v0, p0, Lokhttp3/k0/m/d;->u:Lokhttp3/j0;

    invoke-virtual {v0, p0, p1, p2}, Lokhttp3/j0;->w(Lokhttp3/i0;ILjava/lang/String;)V

    if-eqz v1, :cond_3

    .line 16
    iget-object v0, p0, Lokhttp3/k0/m/d;->u:Lokhttp3/j0;

    invoke-virtual {v0, p0, p1, p2}, Lokhttp3/j0;->v(Lokhttp3/i0;ILjava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_3
    if-eqz v1, :cond_4

    .line 17
    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_4
    if-eqz v2, :cond_5

    .line 18
    invoke-static {v2}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_5
    if-eqz v3, :cond_6

    .line 19
    invoke-static {v3}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_6
    return-void

    :catchall_0
    move-exception p1

    if-eqz v1, :cond_7

    .line 20
    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_7
    if-eqz v2, :cond_8

    .line 21
    invoke-static {v2}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_8
    if-eqz v3, :cond_9

    .line 22
    invoke-static {v3}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_9
    throw p1

    :cond_a
    :try_start_2
    const-string p1, "already closed"

    .line 23
    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p1

    .line 24
    monitor-exit p0

    throw p1

    :cond_b
    const-string p1, "Failed requirement."

    .line 25
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public m()V
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d;->b:Lokhttp3/f;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-interface {v0}, Lokhttp3/f;->cancel()V

    return-void
.end method

.method public final n(Lokhttp3/f0;Lokhttp3/internal/connection/c;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "response"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result v0

    const/16 v1, 0x27

    const/16 v2, 0x65

    if-ne v0, v2, :cond_4

    const-string v0, "Connection"

    const/4 v2, 0x0

    const/4 v3, 0x2

    .line 2
    invoke-static {p1, v0, v2, v3, v2}, Lokhttp3/f0;->w(Lokhttp3/f0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v4, "Upgrade"

    const/4 v5, 0x1

    .line 3
    invoke-static {v4, v0, v5}, Lkotlin/text/g;->o(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_3

    .line 4
    invoke-static {p1, v4, v2, v3, v2}, Lokhttp3/f0;->w(Lokhttp3/f0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v4, "websocket"

    .line 5
    invoke-static {v4, v0, v5}, Lkotlin/text/g;->o(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_2

    const-string v0, "Sec-WebSocket-Accept"

    .line 6
    invoke-static {p1, v0, v2, v3, v2}, Lokhttp3/f0;->w(Lokhttp3/f0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 7
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lokhttp3/k0/m/d;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object v0

    invoke-virtual {v0}, Lf2/i;->t()Lf2/i;

    move-result-object v0

    invoke-virtual {v0}, Lf2/i;->a()Ljava/lang/String;

    move-result-object v0

    .line 8
    invoke-static {v0, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    xor-int/2addr v2, v5

    if-nez v2, :cond_1

    if-eqz p2, :cond_0

    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/net/ProtocolException;

    const-string p2, "Web Socket exchange missing: bad interceptor?"

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 10
    :cond_1
    new-instance p2, Ljava/net/ProtocolException;

    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Expected \'Sec-WebSocket-Accept\' header value \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\' but was \'"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 12
    invoke-direct {p2, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 13
    :cond_2
    new-instance p1, Ljava/net/ProtocolException;

    .line 14
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Expected \'Upgrade\' header value \'websocket\' but was \'"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 15
    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_3
    new-instance p1, Ljava/net/ProtocolException;

    .line 17
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Expected \'Connection\' header value \'Upgrade\' but was \'"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 18
    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 19
    :cond_4
    new-instance p2, Ljava/net/ProtocolException;

    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Expected HTTP 101 response but was \'"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lokhttp3/f0;->z()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 21
    invoke-direct {p2, p1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final declared-synchronized o(ILjava/lang/String;J)Z
    .locals 8

    monitor-enter p0

    .line 1
    :try_start_0
    sget-object v0, Lokhttp3/k0/m/f;->a:Lokhttp3/k0/m/f;

    invoke-virtual {v0, p1}, Lokhttp3/k0/m/f;->c(I)V

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz p2, :cond_2

    .line 2
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    invoke-virtual {v0, p2}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lf2/i;->v()I

    move-result v3

    int-to-long v3, v3

    const-wide/16 v5, 0x7b

    cmp-long v7, v3, v5

    if-gtz v7, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_1

    goto :goto_1

    .line 4
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "reason.size() > 123: "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 5
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 6
    :cond_2
    :goto_1
    iget-boolean p2, p0, Lokhttp3/k0/m/d;->o:Z

    if-nez p2, :cond_4

    iget-boolean p2, p0, Lokhttp3/k0/m/d;->l:Z

    if-eqz p2, :cond_3

    goto :goto_2

    .line 7
    :cond_3
    iput-boolean v2, p0, Lokhttp3/k0/m/d;->l:Z

    .line 8
    iget-object p2, p0, Lokhttp3/k0/m/d;->j:Ljava/util/ArrayDeque;

    new-instance v1, Lokhttp3/k0/m/d$a;

    invoke-direct {v1, p1, v0, p3, p4}, Lokhttp3/k0/m/d$a;-><init>(ILf2/i;J)V

    invoke-virtual {p2, v1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 9
    invoke-direct {p0}, Lokhttp3/k0/m/d;->v()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit p0

    return v2

    .line 11
    :cond_4
    :goto_2
    monitor-exit p0

    return v1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final p(Lokhttp3/c0;)V
    .locals 4

    const-string v0, "client"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d;->t:Lokhttp3/d0;

    const-string v1, "Sec-WebSocket-Extensions"

    invoke-virtual {v0, v1}, Lokhttp3/d0;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    new-instance p1, Ljava/net/ProtocolException;

    const-string v0, "Request header not permitted: \'Sec-WebSocket-Extensions\'"

    invoke-direct {p1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lokhttp3/k0/m/d;->q(Ljava/lang/Exception;Lokhttp3/f0;)V

    return-void

    .line 3
    :cond_0
    invoke-virtual {p1}, Lokhttp3/c0;->y()Lokhttp3/c0$a;

    move-result-object p1

    .line 4
    sget-object v0, Lokhttp3/u;->a:Lokhttp3/u;

    invoke-virtual {p1, v0}, Lokhttp3/c0$a;->i(Lokhttp3/u;)Lokhttp3/c0$a;

    .line 5
    sget-object v0, Lokhttp3/k0/m/d;->z:Ljava/util/List;

    invoke-virtual {p1, v0}, Lokhttp3/c0$a;->R(Ljava/util/List;)Lokhttp3/c0$a;

    .line 6
    invoke-virtual {p1}, Lokhttp3/c0$a;->c()Lokhttp3/c0;

    move-result-object p1

    .line 7
    iget-object v0, p0, Lokhttp3/k0/m/d;->t:Lokhttp3/d0;

    invoke-virtual {v0}, Lokhttp3/d0;->i()Lokhttp3/d0$a;

    move-result-object v0

    const-string v2, "Upgrade"

    const-string v3, "websocket"

    .line 8
    invoke-virtual {v0, v2, v3}, Lokhttp3/d0$a;->e(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string v3, "Connection"

    .line 9
    invoke-virtual {v0, v3, v2}, Lokhttp3/d0$a;->e(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 10
    iget-object v2, p0, Lokhttp3/k0/m/d;->a:Ljava/lang/String;

    const-string v3, "Sec-WebSocket-Key"

    invoke-virtual {v0, v3, v2}, Lokhttp3/d0$a;->e(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string v2, "Sec-WebSocket-Version"

    const-string v3, "13"

    .line 11
    invoke-virtual {v0, v2, v3}, Lokhttp3/d0$a;->e(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string v2, "permessage-deflate"

    .line 12
    invoke-virtual {v0, v1, v2}, Lokhttp3/d0$a;->e(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 13
    invoke-virtual {v0}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object v0

    .line 14
    new-instance v1, Lokhttp3/internal/connection/e;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v0, v2}, Lokhttp3/internal/connection/e;-><init>(Lokhttp3/c0;Lokhttp3/d0;Z)V

    iput-object v1, p0, Lokhttp3/k0/m/d;->b:Lokhttp3/f;

    .line 15
    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    new-instance p1, Lokhttp3/k0/m/d$e;

    invoke-direct {p1, p0, v0}, Lokhttp3/k0/m/d$e;-><init>(Lokhttp3/k0/m/d;Lokhttp3/d0;)V

    invoke-interface {v1, p1}, Lokhttp3/f;->L(Lokhttp3/g;)V

    return-void
.end method

.method public final q(Ljava/lang/Exception;Lokhttp3/f0;)V
    .locals 4

    const-string v0, "e"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/k0/m/d;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 3
    :try_start_1
    iput-boolean v0, p0, Lokhttp3/k0/m/d;->o:Z

    .line 4
    iget-object v0, p0, Lokhttp3/k0/m/d;->h:Lokhttp3/k0/m/d$c;

    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lokhttp3/k0/m/d;->h:Lokhttp3/k0/m/d$c;

    .line 6
    iget-object v2, p0, Lokhttp3/k0/m/d;->d:Lokhttp3/k0/m/g;

    .line 7
    iput-object v1, p0, Lokhttp3/k0/m/d;->d:Lokhttp3/k0/m/g;

    .line 8
    iget-object v3, p0, Lokhttp3/k0/m/d;->e:Lokhttp3/k0/m/h;

    .line 9
    iput-object v1, p0, Lokhttp3/k0/m/d;->e:Lokhttp3/k0/m/h;

    .line 10
    iget-object v1, p0, Lokhttp3/k0/m/d;->f:Lokhttp3/k0/f/d;

    invoke-virtual {v1}, Lokhttp3/k0/f/d;->n()V

    .line 11
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 12
    monitor-exit p0

    .line 13
    :try_start_2
    iget-object v1, p0, Lokhttp3/k0/m/d;->u:Lokhttp3/j0;

    invoke-virtual {v1, p0, p1, p2}, Lokhttp3/j0;->x(Lokhttp3/i0;Ljava/lang/Throwable;Lokhttp3/f0;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v0, :cond_1

    .line 14
    invoke-static {v0}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_1
    if-eqz v2, :cond_2

    .line 15
    invoke-static {v2}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_2
    if-eqz v3, :cond_3

    .line 16
    invoke-static {v3}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_3
    return-void

    :catchall_0
    move-exception p1

    if-eqz v0, :cond_4

    .line 17
    invoke-static {v0}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_4
    if-eqz v2, :cond_5

    .line 18
    invoke-static {v2}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_5
    if-eqz v3, :cond_6

    .line 19
    invoke-static {v3}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_6
    throw p1

    :catchall_1
    move-exception p1

    .line 20
    monitor-exit p0

    throw p1
.end method

.method public final r()Lokhttp3/j0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d;->u:Lokhttp3/j0;

    return-object v0
.end method

.method public final s(Ljava/lang/String;Lokhttp3/k0/m/d$c;)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v10, p0

    move-object/from16 v0, p1

    move-object/from16 v11, p2

    const-string v1, "name"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "streams"

    invoke-static {v11, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v12, v10, Lokhttp3/k0/m/d;->x:Lokhttp3/k0/m/e;

    invoke-static {v12}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    iput-object v0, v10, Lokhttp3/k0/m/d;->g:Ljava/lang/String;

    .line 4
    iput-object v11, v10, Lokhttp3/k0/m/d;->h:Lokhttp3/k0/m/d$c;

    .line 5
    new-instance v9, Lokhttp3/k0/m/h;

    .line 6
    invoke-virtual/range {p2 .. p2}, Lokhttp3/k0/m/d$c;->a()Z

    move-result v2

    .line 7
    invoke-virtual/range {p2 .. p2}, Lokhttp3/k0/m/d$c;->b()Lf2/g;

    move-result-object v3

    .line 8
    iget-object v4, v10, Lokhttp3/k0/m/d;->v:Ljava/util/Random;

    .line 9
    iget-boolean v5, v12, Lokhttp3/k0/m/e;->a:Z

    .line 10
    invoke-virtual/range {p2 .. p2}, Lokhttp3/k0/m/d$c;->a()Z

    move-result v1

    invoke-virtual {v12, v1}, Lokhttp3/k0/m/e;->a(Z)Z

    move-result v6

    .line 11
    iget-wide v7, v10, Lokhttp3/k0/m/d;->y:J

    move-object v1, v9

    .line 12
    invoke-direct/range {v1 .. v8}, Lokhttp3/k0/m/h;-><init>(ZLf2/g;Ljava/util/Random;ZZJ)V

    iput-object v9, v10, Lokhttp3/k0/m/d;->e:Lokhttp3/k0/m/h;

    .line 13
    new-instance v1, Lokhttp3/k0/m/d$d;

    invoke-direct {v1, v10}, Lokhttp3/k0/m/d$d;-><init>(Lokhttp3/k0/m/d;)V

    iput-object v1, v10, Lokhttp3/k0/m/d;->c:Lokhttp3/k0/f/a;

    .line 14
    iget-wide v1, v10, Lokhttp3/k0/m/d;->w:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-eqz v5, :cond_0

    .line 15
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-wide v2, v10, Lokhttp3/k0/m/d;->w:J

    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v13

    .line 16
    iget-object v15, v10, Lokhttp3/k0/m/d;->f:Lokhttp3/k0/f/d;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " ping"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 17
    new-instance v9, Lokhttp3/k0/m/d$f;

    move-object v1, v9

    move-object v2, v3

    move-wide v4, v13

    move-object/from16 v6, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object v0, v9

    move-object v9, v12

    invoke-direct/range {v1 .. v9}, Lokhttp3/k0/m/d$f;-><init>(Ljava/lang/String;Ljava/lang/String;JLokhttp3/k0/m/d;Ljava/lang/String;Lokhttp3/k0/m/d$c;Lokhttp3/k0/m/e;)V

    invoke-virtual {v15, v0, v13, v14}, Lokhttp3/k0/f/d;->i(Lokhttp3/k0/f/a;J)V

    .line 18
    :cond_0
    iget-object v0, v10, Lokhttp3/k0/m/d;->j:Ljava/util/ArrayDeque;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_1

    .line 19
    invoke-direct/range {p0 .. p0}, Lokhttp3/k0/m/d;->v()V

    .line 20
    :cond_1
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    monitor-exit p0

    .line 22
    new-instance v0, Lokhttp3/k0/m/g;

    .line 23
    invoke-virtual/range {p2 .. p2}, Lokhttp3/k0/m/d$c;->a()Z

    move-result v2

    .line 24
    invoke-virtual/range {p2 .. p2}, Lokhttp3/k0/m/d$c;->c()Lf2/h;

    move-result-object v3

    .line 25
    iget-boolean v5, v12, Lokhttp3/k0/m/e;->a:Z

    .line 26
    invoke-virtual/range {p2 .. p2}, Lokhttp3/k0/m/d$c;->a()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-virtual {v12, v1}, Lokhttp3/k0/m/e;->a(Z)Z

    move-result v6

    move-object v1, v0

    move-object/from16 v4, p0

    .line 27
    invoke-direct/range {v1 .. v6}, Lokhttp3/k0/m/g;-><init>(ZLf2/h;Lokhttp3/k0/m/g$a;ZZ)V

    iput-object v0, v10, Lokhttp3/k0/m/d;->d:Lokhttp3/k0/m/g;

    return-void

    :catchall_0
    move-exception v0

    .line 28
    monitor-exit p0

    throw v0
.end method

.method public final u()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget v0, p0, Lokhttp3/k0/m/d;->m:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    .line 2
    iget-object v0, p0, Lokhttp3/k0/m/d;->d:Lokhttp3/k0/m/g;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lokhttp3/k0/m/g;->a()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final x()Z
    .locals 27
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v15, p0

    .line 1
    new-instance v0, Lkotlin/u/d/x;

    invoke-direct {v0}, Lkotlin/u/d/x;-><init>()V

    const/4 v1, 0x0

    iput-object v1, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 2
    new-instance v14, Lkotlin/u/d/v;

    invoke-direct {v14}, Lkotlin/u/d/v;-><init>()V

    const/4 v2, -0x1

    iput v2, v14, Lkotlin/u/d/v;->a:I

    .line 3
    new-instance v13, Lkotlin/u/d/x;

    invoke-direct {v13}, Lkotlin/u/d/x;-><init>()V

    iput-object v1, v13, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 4
    new-instance v12, Lkotlin/u/d/x;

    invoke-direct {v12}, Lkotlin/u/d/x;-><init>()V

    iput-object v1, v12, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 5
    new-instance v11, Lkotlin/u/d/x;

    invoke-direct {v11}, Lkotlin/u/d/x;-><init>()V

    iput-object v1, v11, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 6
    new-instance v10, Lkotlin/u/d/x;

    invoke-direct {v10}, Lkotlin/u/d/x;-><init>()V

    iput-object v1, v10, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-boolean v3, v15, Lokhttp3/k0/m/d;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    .line 9
    monitor-exit p0

    return v4

    .line 10
    :cond_0
    :try_start_1
    iget-object v9, v15, Lokhttp3/k0/m/d;->e:Lokhttp3/k0/m/h;

    .line 11
    iget-object v3, v15, Lokhttp3/k0/m/d;->i:Ljava/util/ArrayDeque;

    invoke-virtual {v3}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v3

    move-object v8, v3

    check-cast v8, Lf2/i;

    if-nez v8, :cond_4

    .line 12
    iget-object v3, v15, Lokhttp3/k0/m/d;->j:Ljava/util/ArrayDeque;

    invoke-virtual {v3}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v3

    iput-object v3, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 13
    instance-of v5, v3, Lokhttp3/k0/m/d$a;

    if-eqz v5, :cond_3

    .line 14
    iget v3, v15, Lokhttp3/k0/m/d;->m:I

    iput v3, v14, Lkotlin/u/d/v;->a:I

    .line 15
    iget-object v4, v15, Lokhttp3/k0/m/d;->n:Ljava/lang/String;

    iput-object v4, v13, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    if-eq v3, v2, :cond_1

    .line 16
    iget-object v2, v15, Lokhttp3/k0/m/d;->h:Lokhttp3/k0/m/d$c;

    iput-object v2, v12, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 17
    iput-object v1, v15, Lokhttp3/k0/m/d;->h:Lokhttp3/k0/m/d$c;

    .line 18
    iget-object v2, v15, Lokhttp3/k0/m/d;->d:Lokhttp3/k0/m/g;

    iput-object v2, v11, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 19
    iput-object v1, v15, Lokhttp3/k0/m/d;->d:Lokhttp3/k0/m/g;

    .line 20
    iget-object v2, v15, Lokhttp3/k0/m/d;->e:Lokhttp3/k0/m/h;

    iput-object v2, v10, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 21
    iput-object v1, v15, Lokhttp3/k0/m/d;->e:Lokhttp3/k0/m/h;

    .line 22
    iget-object v1, v15, Lokhttp3/k0/m/d;->f:Lokhttp3/k0/f/d;

    invoke-virtual {v1}, Lokhttp3/k0/f/d;->n()V

    goto/16 :goto_0

    .line 23
    :cond_1
    iget-object v1, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    if-eqz v1, :cond_2

    check-cast v1, Lokhttp3/k0/m/d$a;

    invoke-virtual {v1}, Lokhttp3/k0/m/d$a;->a()J

    move-result-wide v1

    .line 24
    iget-object v7, v15, Lokhttp3/k0/m/d;->f:Lokhttp3/k0/f/d;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v15, Lokhttp3/k0/m/d;->g:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " cancel"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v3, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v5

    const/16 v16, 0x1

    .line 25
    new-instance v3, Lokhttp3/k0/m/d$g;

    move-object v1, v3

    move-object v2, v4

    move-object/from16 v17, v3

    move/from16 v3, v16

    move-wide/from16 v18, v5

    move/from16 v5, v16

    move-object/from16 v6, p0

    move-object/from16 v20, v7

    move-object v7, v9

    move-object/from16 v16, v8

    move-object/from16 v21, v9

    move-object v9, v0

    move-object/from16 v22, v10

    move-object v10, v14

    move-object/from16 v23, v11

    move-object v11, v13

    move-object/from16 v24, v12

    move-object/from16 v25, v13

    move-object/from16 v13, v23

    move-object/from16 v26, v14

    move-object/from16 v14, v22

    invoke-direct/range {v1 .. v14}, Lokhttp3/k0/m/d$g;-><init>(Ljava/lang/String;ZLjava/lang/String;ZLokhttp3/k0/m/d;Lokhttp3/k0/m/h;Lf2/i;Lkotlin/u/d/x;Lkotlin/u/d/v;Lkotlin/u/d/x;Lkotlin/u/d/x;Lkotlin/u/d/x;Lkotlin/u/d/x;)V

    move-object/from16 v4, v17

    move-wide/from16 v2, v18

    move-object/from16 v1, v20

    invoke-virtual {v1, v4, v2, v3}, Lokhttp3/k0/f/d;->i(Lokhttp3/k0/f/a;J)V

    goto :goto_1

    .line 26
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    :cond_3
    move-object/from16 v16, v8

    move-object/from16 v21, v9

    move-object/from16 v22, v10

    move-object/from16 v23, v11

    move-object/from16 v24, v12

    move-object/from16 v25, v13

    move-object/from16 v26, v14

    if-nez v3, :cond_5

    .line 27
    monitor-exit p0

    return v4

    :cond_4
    :goto_0
    move-object/from16 v16, v8

    move-object/from16 v21, v9

    move-object/from16 v22, v10

    move-object/from16 v23, v11

    move-object/from16 v24, v12

    move-object/from16 v25, v13

    move-object/from16 v26, v14

    .line 28
    :cond_5
    :goto_1
    :try_start_2
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 29
    monitor-exit p0

    move-object/from16 v3, v16

    if-eqz v3, :cond_6

    .line 30
    :try_start_3
    invoke-static/range {v21 .. v21}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    move-object/from16 v1, v21

    invoke-virtual {v1, v3}, Lokhttp3/k0/m/h;->g(Lf2/i;)V

    :goto_2
    move-object/from16 v1, v24

    goto :goto_3

    :cond_6
    move-object/from16 v1, v21

    .line 31
    iget-object v2, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    instance-of v2, v2, Lokhttp3/k0/m/d$b;

    if-eqz v2, :cond_8

    .line 32
    iget-object v0, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    if-eqz v0, :cond_7

    check-cast v0, Lokhttp3/k0/m/d$b;

    .line 33
    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lokhttp3/k0/m/d$b;->b()I

    move-result v2

    invoke-virtual {v0}, Lokhttp3/k0/m/d$b;->a()Lf2/i;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lokhttp3/k0/m/h;->c(ILf2/i;)V

    .line 34
    monitor-enter p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 35
    :try_start_4
    iget-wide v1, v15, Lokhttp3/k0/m/d;->k:J

    invoke-virtual {v0}, Lokhttp3/k0/m/d$b;->a()Lf2/i;

    move-result-object v0

    invoke-virtual {v0}, Lf2/i;->v()I

    move-result v0

    int-to-long v3, v0

    sub-long/2addr v1, v3

    iput-wide v1, v15, Lokhttp3/k0/m/d;->k:J

    .line 36
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 37
    :try_start_5
    monitor-exit p0

    goto :goto_2

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0

    .line 38
    :cond_7
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Message"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 39
    :cond_8
    iget-object v2, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    instance-of v2, v2, Lokhttp3/k0/m/d$a;

    if-eqz v2, :cond_e

    .line 40
    iget-object v0, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    if-eqz v0, :cond_d

    check-cast v0, Lokhttp3/k0/m/d$a;

    .line 41
    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lokhttp3/k0/m/d$a;->b()I

    move-result v2

    invoke-virtual {v0}, Lokhttp3/k0/m/d$a;->c()Lf2/i;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lokhttp3/k0/m/h;->a(ILf2/i;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    move-object/from16 v1, v24

    .line 42
    :try_start_6
    iget-object v0, v1, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v0, Lokhttp3/k0/m/d$c;

    if-eqz v0, :cond_9

    .line 43
    iget-object v0, v15, Lokhttp3/k0/m/d;->u:Lokhttp3/j0;

    move-object/from16 v2, v26

    iget v2, v2, Lkotlin/u/d/v;->a:I

    move-object/from16 v3, v25

    iget-object v3, v3, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0, v15, v2, v3}, Lokhttp3/j0;->v(Lokhttp3/i0;ILjava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :cond_9
    :goto_3
    const/4 v0, 0x1

    .line 44
    iget-object v1, v1, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v1, Lokhttp3/k0/m/d$c;

    if-eqz v1, :cond_a

    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_a
    move-object/from16 v2, v23

    .line 45
    iget-object v1, v2, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v1, Lokhttp3/k0/m/g;

    if-eqz v1, :cond_b

    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_b
    move-object/from16 v3, v22

    .line 46
    iget-object v1, v3, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v1, Lokhttp3/k0/m/h;

    if-eqz v1, :cond_c

    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_c
    return v0

    :catchall_1
    move-exception v0

    move-object/from16 v3, v22

    move-object/from16 v2, v23

    goto :goto_4

    :cond_d
    move-object/from16 v3, v22

    move-object/from16 v2, v23

    move-object/from16 v1, v24

    .line 47
    :try_start_7
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v4, "null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close"

    invoke-direct {v0, v4}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_e
    move-object/from16 v3, v22

    move-object/from16 v2, v23

    move-object/from16 v1, v24

    .line 48
    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :catchall_2
    move-exception v0

    goto :goto_4

    :catchall_3
    move-exception v0

    move-object/from16 v3, v22

    move-object/from16 v2, v23

    move-object/from16 v1, v24

    .line 49
    :goto_4
    iget-object v1, v1, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v1, Lokhttp3/k0/m/d$c;

    if-eqz v1, :cond_f

    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    .line 50
    :cond_f
    iget-object v1, v2, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v1, Lokhttp3/k0/m/g;

    if-eqz v1, :cond_10

    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    .line 51
    :cond_10
    iget-object v1, v3, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v1, Lokhttp3/k0/m/h;

    if-eqz v1, :cond_11

    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_11
    throw v0

    :catchall_4
    move-exception v0

    .line 52
    monitor-exit p0

    throw v0
.end method

.method public final y()V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/k0/m/d;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    .line 3
    :cond_0
    :try_start_1
    iget-object v0, p0, Lokhttp3/k0/m/d;->e:Lokhttp3/k0/m/h;

    if-eqz v0, :cond_3

    .line 4
    iget-boolean v1, p0, Lokhttp3/k0/m/d;->s:Z

    const/4 v2, -0x1

    if-eqz v1, :cond_1

    iget v1, p0, Lokhttp3/k0/m/d;->p:I

    goto :goto_0

    :cond_1
    const/4 v1, -0x1

    .line 5
    :goto_0
    iget v3, p0, Lokhttp3/k0/m/d;->p:I

    const/4 v4, 0x1

    add-int/2addr v3, v4

    iput v3, p0, Lokhttp3/k0/m/d;->p:I

    .line 6
    iput-boolean v4, p0, Lokhttp3/k0/m/d;->s:Z

    .line 7
    sget-object v3, Lkotlin/q;->a:Lkotlin/q;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    monitor-exit p0

    const/4 v3, 0x0

    if-eq v1, v2, :cond_2

    .line 9
    new-instance v0, Ljava/net/SocketTimeoutException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "sent ping but didn\'t receive pong within "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    iget-wide v5, p0, Lokhttp3/k0/m/d;->w:J

    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v5, "ms (after "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sub-int/2addr v1, v4

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " successful ping/pongs)"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Ljava/net/SocketTimeoutException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0, v3}, Lokhttp3/k0/m/d;->q(Ljava/lang/Exception;Lokhttp3/f0;)V

    return-void

    .line 12
    :cond_2
    :try_start_2
    sget-object v1, Lf2/i;->d:Lf2/i;

    invoke-virtual {v0, v1}, Lokhttp3/k0/m/h;->f(Lf2/i;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 13
    invoke-virtual {p0, v0, v3}, Lokhttp3/k0/m/d;->q(Ljava/lang/Exception;Lokhttp3/f0;)V

    :goto_1
    return-void

    .line 14
    :cond_3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    .line 15
    monitor-exit p0

    throw v0
.end method
