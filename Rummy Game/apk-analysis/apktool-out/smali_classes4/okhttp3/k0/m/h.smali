.class public final Lokhttp3/k0/m/h;
.super Ljava/lang/Object;
.source "WebSocketWriter.kt"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private final a:Lf2/f;

.field private final b:Lf2/f;

.field private c:Z

.field private d:Lokhttp3/k0/m/a;

.field private final e:[B

.field private final f:Lf2/f$a;

.field private final g:Z

.field private final h:Lf2/g;

.field private final i:Ljava/util/Random;

.field private final j:Z

.field private final k:Z

.field private final l:J


# direct methods
.method public constructor <init>(ZLf2/g;Ljava/util/Random;ZZJ)V
    .locals 1

    const-string v0, "sink"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "random"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lokhttp3/k0/m/h;->g:Z

    iput-object p2, p0, Lokhttp3/k0/m/h;->h:Lf2/g;

    iput-object p3, p0, Lokhttp3/k0/m/h;->i:Ljava/util/Random;

    iput-boolean p4, p0, Lokhttp3/k0/m/h;->j:Z

    iput-boolean p5, p0, Lokhttp3/k0/m/h;->k:Z

    iput-wide p6, p0, Lokhttp3/k0/m/h;->l:J

    .line 2
    new-instance p1, Lf2/f;

    invoke-direct {p1}, Lf2/f;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/m/h;->a:Lf2/f;

    .line 3
    iget-object p1, p0, Lokhttp3/k0/m/h;->h:Lf2/g;

    invoke-interface {p1}, Lf2/g;->i()Lf2/f;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    .line 4
    iget-boolean p1, p0, Lokhttp3/k0/m/h;->g:Z

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    new-array p1, p1, [B

    goto :goto_0

    :cond_0
    move-object p1, p2

    :goto_0
    iput-object p1, p0, Lokhttp3/k0/m/h;->e:[B

    .line 5
    iget-boolean p1, p0, Lokhttp3/k0/m/h;->g:Z

    if-eqz p1, :cond_1

    new-instance p2, Lf2/f$a;

    invoke-direct {p2}, Lf2/f$a;-><init>()V

    :cond_1
    iput-object p2, p0, Lokhttp3/k0/m/h;->f:Lf2/f$a;

    return-void
.end method

.method private final b(ILf2/i;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lokhttp3/k0/m/h;->c:Z

    if-nez v0, :cond_4

    .line 2
    invoke-virtual {p2}, Lf2/i;->v()I

    move-result v0

    int-to-long v1, v0

    const-wide/16 v3, 0x7d

    cmp-long v5, v1, v3

    if-gtz v5, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_3

    or-int/lit16 p1, p1, 0x80

    .line 3
    iget-object v1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {v1, p1}, Lf2/f;->Q0(I)Lf2/f;

    .line 4
    iget-boolean p1, p0, Lokhttp3/k0/m/h;->g:Z

    if-eqz p1, :cond_1

    or-int/lit16 p1, v0, 0x80

    .line 5
    iget-object v1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {v1, p1}, Lf2/f;->Q0(I)Lf2/f;

    .line 6
    iget-object p1, p0, Lokhttp3/k0/m/h;->i:Ljava/util/Random;

    iget-object v1, p0, Lokhttp3/k0/m/h;->e:[B

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, Ljava/util/Random;->nextBytes([B)V

    .line 7
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    iget-object v1, p0, Lokhttp3/k0/m/h;->e:[B

    invoke-virtual {p1, v1}, Lf2/f;->O0([B)Lf2/f;

    if-lez v0, :cond_2

    .line 8
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {p1}, Lf2/f;->J0()J

    move-result-wide v0

    .line 9
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {p1, p2}, Lf2/f;->N0(Lf2/i;)Lf2/f;

    .line 10
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    iget-object p2, p0, Lokhttp3/k0/m/h;->f:Lf2/f$a;

    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1, p2}, Lf2/f;->J(Lf2/f$a;)Lf2/f$a;

    .line 11
    iget-object p1, p0, Lokhttp3/k0/m/h;->f:Lf2/f$a;

    invoke-virtual {p1, v0, v1}, Lf2/f$a;->c(J)I

    .line 12
    sget-object p1, Lokhttp3/k0/m/f;->a:Lokhttp3/k0/m/f;

    iget-object p2, p0, Lokhttp3/k0/m/h;->f:Lf2/f$a;

    iget-object v0, p0, Lokhttp3/k0/m/h;->e:[B

    invoke-virtual {p1, p2, v0}, Lokhttp3/k0/m/f;->b(Lf2/f$a;[B)V

    .line 13
    iget-object p1, p0, Lokhttp3/k0/m/h;->f:Lf2/f$a;

    invoke-virtual {p1}, Lf2/f$a;->close()V

    goto :goto_1

    .line 14
    :cond_1
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {p1, v0}, Lf2/f;->Q0(I)Lf2/f;

    .line 15
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {p1, p2}, Lf2/f;->N0(Lf2/i;)Lf2/f;

    .line 16
    :cond_2
    :goto_1
    iget-object p1, p0, Lokhttp3/k0/m/h;->h:Lf2/g;

    invoke-interface {p1}, Lf2/g;->flush()V

    return-void

    .line 17
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Payload size must be less than or equal to 125"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 18
    :cond_4
    new-instance p1, Ljava/io/IOException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(ILf2/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lf2/i;->d:Lf2/i;

    if-nez p1, :cond_0

    if-eqz p2, :cond_3

    :cond_0
    if-eqz p1, :cond_1

    .line 2
    sget-object v0, Lokhttp3/k0/m/f;->a:Lokhttp3/k0/m/f;

    invoke-virtual {v0, p1}, Lokhttp3/k0/m/f;->c(I)V

    .line 3
    :cond_1
    new-instance v0, Lf2/f;

    invoke-direct {v0}, Lf2/f;-><init>()V

    .line 4
    invoke-virtual {v0, p1}, Lf2/f;->V0(I)Lf2/f;

    if-eqz p2, :cond_2

    .line 5
    invoke-virtual {v0, p2}, Lf2/f;->N0(Lf2/i;)Lf2/f;

    .line 6
    :cond_2
    invoke-virtual {v0}, Lf2/f;->W()Lf2/i;

    move-result-object v0

    :cond_3
    const/16 p1, 0x8

    const/4 p2, 0x1

    .line 7
    :try_start_0
    invoke-direct {p0, p1, v0}, Lokhttp3/k0/m/h;->b(ILf2/i;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iput-boolean p2, p0, Lokhttp3/k0/m/h;->c:Z

    return-void

    :catchall_0
    move-exception p1

    iput-boolean p2, p0, Lokhttp3/k0/m/h;->c:Z

    throw p1
.end method

.method public final c(ILf2/i;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "data"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Lokhttp3/k0/m/h;->c:Z

    if-nez v0, :cond_6

    .line 2
    iget-object v0, p0, Lokhttp3/k0/m/h;->a:Lf2/f;

    invoke-virtual {v0, p2}, Lf2/f;->N0(Lf2/i;)Lf2/f;

    const/16 v0, 0x80

    or-int/2addr p1, v0

    .line 3
    iget-boolean v1, p0, Lokhttp3/k0/m/h;->j:Z

    if-eqz v1, :cond_1

    invoke-virtual {p2}, Lf2/i;->v()I

    move-result p2

    int-to-long v1, p2

    iget-wide v3, p0, Lokhttp3/k0/m/h;->l:J

    cmp-long p2, v1, v3

    if-ltz p2, :cond_1

    .line 4
    iget-object p2, p0, Lokhttp3/k0/m/h;->d:Lokhttp3/k0/m/a;

    if-eqz p2, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance p2, Lokhttp3/k0/m/a;

    iget-boolean v1, p0, Lokhttp3/k0/m/h;->k:Z

    invoke-direct {p2, v1}, Lokhttp3/k0/m/a;-><init>(Z)V

    iput-object p2, p0, Lokhttp3/k0/m/h;->d:Lokhttp3/k0/m/a;

    .line 6
    :goto_0
    iget-object v1, p0, Lokhttp3/k0/m/h;->a:Lf2/f;

    invoke-virtual {p2, v1}, Lokhttp3/k0/m/a;->a(Lf2/f;)V

    or-int/lit8 p1, p1, 0x40

    .line 7
    :cond_1
    iget-object p2, p0, Lokhttp3/k0/m/h;->a:Lf2/f;

    invoke-virtual {p2}, Lf2/f;->J0()J

    move-result-wide v1

    .line 8
    iget-object p2, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {p2, p1}, Lf2/f;->Q0(I)Lf2/f;

    const/4 p1, 0x0

    .line 9
    iget-boolean p2, p0, Lokhttp3/k0/m/h;->g:Z

    if-eqz p2, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    const-wide/16 p1, 0x7d

    cmp-long v3, v1, p1

    if-gtz v3, :cond_3

    long-to-int p1, v1

    or-int/2addr p1, v0

    .line 10
    iget-object p2, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {p2, p1}, Lf2/f;->Q0(I)Lf2/f;

    goto :goto_2

    :cond_3
    const-wide/32 p1, 0xffff

    cmp-long v3, v1, p1

    if-gtz v3, :cond_4

    or-int/lit8 p1, v0, 0x7e

    .line 11
    iget-object p2, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {p2, p1}, Lf2/f;->Q0(I)Lf2/f;

    .line 12
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    long-to-int p2, v1

    invoke-virtual {p1, p2}, Lf2/f;->V0(I)Lf2/f;

    goto :goto_2

    :cond_4
    or-int/lit8 p1, v0, 0x7f

    .line 13
    iget-object p2, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {p2, p1}, Lf2/f;->Q0(I)Lf2/f;

    .line 14
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    invoke-virtual {p1, v1, v2}, Lf2/f;->U0(J)Lf2/f;

    .line 15
    :goto_2
    iget-boolean p1, p0, Lokhttp3/k0/m/h;->g:Z

    if-eqz p1, :cond_5

    .line 16
    iget-object p1, p0, Lokhttp3/k0/m/h;->i:Ljava/util/Random;

    iget-object p2, p0, Lokhttp3/k0/m/h;->e:[B

    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1, p2}, Ljava/util/Random;->nextBytes([B)V

    .line 17
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    iget-object p2, p0, Lokhttp3/k0/m/h;->e:[B

    invoke-virtual {p1, p2}, Lf2/f;->O0([B)Lf2/f;

    const-wide/16 p1, 0x0

    cmp-long v0, v1, p1

    if-lez v0, :cond_5

    .line 18
    iget-object v0, p0, Lokhttp3/k0/m/h;->a:Lf2/f;

    iget-object v3, p0, Lokhttp3/k0/m/h;->f:Lf2/f$a;

    invoke-static {v3}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0, v3}, Lf2/f;->J(Lf2/f$a;)Lf2/f$a;

    .line 19
    iget-object v0, p0, Lokhttp3/k0/m/h;->f:Lf2/f$a;

    invoke-virtual {v0, p1, p2}, Lf2/f$a;->c(J)I

    .line 20
    sget-object p1, Lokhttp3/k0/m/f;->a:Lokhttp3/k0/m/f;

    iget-object p2, p0, Lokhttp3/k0/m/h;->f:Lf2/f$a;

    iget-object v0, p0, Lokhttp3/k0/m/h;->e:[B

    invoke-virtual {p1, p2, v0}, Lokhttp3/k0/m/f;->b(Lf2/f$a;[B)V

    .line 21
    iget-object p1, p0, Lokhttp3/k0/m/h;->f:Lf2/f$a;

    invoke-virtual {p1}, Lf2/f$a;->close()V

    .line 22
    :cond_5
    iget-object p1, p0, Lokhttp3/k0/m/h;->b:Lf2/f;

    iget-object p2, p0, Lokhttp3/k0/m/h;->a:Lf2/f;

    invoke-virtual {p1, p2, v1, v2}, Lf2/f;->e0(Lf2/f;J)V

    .line 23
    iget-object p1, p0, Lokhttp3/k0/m/h;->h:Lf2/g;

    invoke-interface {p1}, Lf2/g;->q()Lf2/g;

    return-void

    .line 24
    :cond_6
    new-instance p1, Ljava/io/IOException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/h;->d:Lokhttp3/k0/m/a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lokhttp3/k0/m/a;->close()V

    :cond_0
    return-void
.end method

.method public final f(Lf2/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "payload"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x9

    .line 1
    invoke-direct {p0, v0, p1}, Lokhttp3/k0/m/h;->b(ILf2/i;)V

    return-void
.end method

.method public final g(Lf2/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "payload"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0xa

    .line 1
    invoke-direct {p0, v0, p1}, Lokhttp3/k0/m/h;->b(ILf2/i;)V

    return-void
.end method
