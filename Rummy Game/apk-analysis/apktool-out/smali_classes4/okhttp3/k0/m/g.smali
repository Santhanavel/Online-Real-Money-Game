.class public final Lokhttp3/k0/m/g;
.super Ljava/lang/Object;
.source "WebSocketReader.kt"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/k0/m/g$a;
    }
.end annotation


# instance fields
.field private a:Z

.field private b:I

.field private c:J

.field private d:Z

.field private e:Z

.field private f:Z

.field private final g:Lf2/f;

.field private final h:Lf2/f;

.field private i:Lokhttp3/k0/m/c;

.field private final j:[B

.field private final k:Lf2/f$a;

.field private final l:Z

.field private final m:Lf2/h;

.field private final n:Lokhttp3/k0/m/g$a;

.field private final o:Z

.field private final p:Z


# direct methods
.method public constructor <init>(ZLf2/h;Lokhttp3/k0/m/g$a;ZZ)V
    .locals 1

    const-string v0, "source"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "frameCallback"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lokhttp3/k0/m/g;->l:Z

    iput-object p2, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    iput-object p3, p0, Lokhttp3/k0/m/g;->n:Lokhttp3/k0/m/g$a;

    iput-boolean p4, p0, Lokhttp3/k0/m/g;->o:Z

    iput-boolean p5, p0, Lokhttp3/k0/m/g;->p:Z

    .line 2
    new-instance p1, Lf2/f;

    invoke-direct {p1}, Lf2/f;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/m/g;->g:Lf2/f;

    .line 3
    new-instance p1, Lf2/f;

    invoke-direct {p1}, Lf2/f;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/m/g;->h:Lf2/f;

    .line 4
    iget-boolean p1, p0, Lokhttp3/k0/m/g;->l:Z

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    move-object p1, p2

    goto :goto_0

    :cond_0
    const/4 p1, 0x4

    new-array p1, p1, [B

    :goto_0
    iput-object p1, p0, Lokhttp3/k0/m/g;->j:[B

    .line 5
    iget-boolean p1, p0, Lokhttp3/k0/m/g;->l:Z

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    new-instance p2, Lf2/f$a;

    invoke-direct {p2}, Lf2/f$a;-><init>()V

    :goto_1
    iput-object p2, p0, Lokhttp3/k0/m/g;->k:Lf2/f$a;

    return-void
.end method

.method private final b()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lokhttp3/k0/m/g;->c:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-lez v4, :cond_0

    .line 2
    iget-object v4, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    iget-object v5, p0, Lokhttp3/k0/m/g;->g:Lf2/f;

    invoke-interface {v4, v5, v0, v1}, Lf2/h;->P(Lf2/f;J)V

    .line 3
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->l:Z

    if-nez v0, :cond_0

    .line 4
    iget-object v0, p0, Lokhttp3/k0/m/g;->g:Lf2/f;

    iget-object v1, p0, Lokhttp3/k0/m/g;->k:Lf2/f$a;

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lf2/f;->J(Lf2/f$a;)Lf2/f$a;

    .line 5
    iget-object v0, p0, Lokhttp3/k0/m/g;->k:Lf2/f$a;

    invoke-virtual {v0, v2, v3}, Lf2/f$a;->c(J)I

    .line 6
    sget-object v0, Lokhttp3/k0/m/f;->a:Lokhttp3/k0/m/f;

    iget-object v1, p0, Lokhttp3/k0/m/g;->k:Lf2/f$a;

    iget-object v4, p0, Lokhttp3/k0/m/g;->j:[B

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0, v1, v4}, Lokhttp3/k0/m/f;->b(Lf2/f$a;[B)V

    .line 7
    iget-object v0, p0, Lokhttp3/k0/m/g;->k:Lf2/f$a;

    invoke-virtual {v0}, Lf2/f$a;->close()V

    .line 8
    :cond_0
    iget v0, p0, Lokhttp3/k0/m/g;->b:I

    packed-switch v0, :pswitch_data_0

    .line 9
    new-instance v0, Ljava/net/ProtocolException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unknown control opcode: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lokhttp3/k0/m/g;->b:I

    invoke-static {v2}, Lokhttp3/k0/c;->M(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 10
    :pswitch_0
    iget-object v0, p0, Lokhttp3/k0/m/g;->n:Lokhttp3/k0/m/g$a;

    iget-object v1, p0, Lokhttp3/k0/m/g;->g:Lf2/f;

    invoke-virtual {v1}, Lf2/f;->W()Lf2/i;

    move-result-object v1

    invoke-interface {v0, v1}, Lokhttp3/k0/m/g$a;->g(Lf2/i;)V

    goto :goto_1

    .line 11
    :pswitch_1
    iget-object v0, p0, Lokhttp3/k0/m/g;->n:Lokhttp3/k0/m/g$a;

    iget-object v1, p0, Lokhttp3/k0/m/g;->g:Lf2/f;

    invoke-virtual {v1}, Lf2/f;->W()Lf2/i;

    move-result-object v1

    invoke-interface {v0, v1}, Lokhttp3/k0/m/g$a;->e(Lf2/i;)V

    goto :goto_1

    :pswitch_2
    const/16 v0, 0x3ed

    .line 12
    iget-object v1, p0, Lokhttp3/k0/m/g;->g:Lf2/f;

    invoke-virtual {v1}, Lf2/f;->J0()J

    move-result-wide v4

    const-wide/16 v6, 0x1

    cmp-long v1, v4, v6

    if-eqz v1, :cond_3

    cmp-long v1, v4, v2

    if-eqz v1, :cond_2

    .line 13
    iget-object v0, p0, Lokhttp3/k0/m/g;->g:Lf2/f;

    invoke-virtual {v0}, Lf2/f;->readShort()S

    move-result v0

    .line 14
    iget-object v1, p0, Lokhttp3/k0/m/g;->g:Lf2/f;

    invoke-virtual {v1}, Lf2/f;->z0()Ljava/lang/String;

    move-result-object v1

    .line 15
    sget-object v2, Lokhttp3/k0/m/f;->a:Lokhttp3/k0/m/f;

    invoke-virtual {v2, v0}, Lokhttp3/k0/m/f;->a(I)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_0

    .line 16
    :cond_1
    new-instance v0, Ljava/net/ProtocolException;

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    const-string v1, ""

    .line 17
    :goto_0
    iget-object v2, p0, Lokhttp3/k0/m/g;->n:Lokhttp3/k0/m/g$a;

    invoke-interface {v2, v0, v1}, Lokhttp3/k0/m/g$a;->h(ILjava/lang/String;)V

    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lokhttp3/k0/m/g;->a:Z

    :goto_1
    return-void

    .line 19
    :cond_3
    new-instance v0, Ljava/net/ProtocolException;

    const-string v1, "Malformed close payload length of 1."

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final c()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/net/ProtocolException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->a:Z

    if-nez v0, :cond_16

    .line 2
    iget-object v0, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    invoke-interface {v0}, Lf2/c0;->j()Lf2/d0;

    move-result-object v0

    invoke-virtual {v0}, Lf2/d0;->h()J

    move-result-wide v0

    .line 3
    iget-object v2, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    invoke-interface {v2}, Lf2/c0;->j()Lf2/d0;

    move-result-object v2

    invoke-virtual {v2}, Lf2/d0;->b()Lf2/d0;

    .line 4
    :try_start_0
    iget-object v2, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    invoke-interface {v2}, Lf2/h;->readByte()B

    move-result v2

    const/16 v3, 0xff

    invoke-static {v2, v3}, Lokhttp3/k0/c;->b(BI)I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    iget-object v4, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    invoke-interface {v4}, Lf2/c0;->j()Lf2/d0;

    move-result-object v4

    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v4, v0, v1, v5}, Lf2/d0;->g(JLjava/util/concurrent/TimeUnit;)Lf2/d0;

    and-int/lit8 v0, v2, 0xf

    .line 6
    iput v0, p0, Lokhttp3/k0/m/g;->b:I

    and-int/lit16 v0, v2, 0x80

    const/4 v1, 0x0

    const/4 v4, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    iput-boolean v0, p0, Lokhttp3/k0/m/g;->d:Z

    and-int/lit8 v0, v2, 0x8

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    .line 8
    :goto_1
    iput-boolean v0, p0, Lokhttp3/k0/m/g;->e:Z

    if-eqz v0, :cond_3

    .line 9
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->d:Z

    if-eqz v0, :cond_2

    goto :goto_2

    .line 10
    :cond_2
    new-instance v0, Ljava/net/ProtocolException;

    const-string v1, "Control frames must be final."

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    :goto_2
    and-int/lit8 v0, v2, 0x40

    if-eqz v0, :cond_4

    const/4 v0, 0x1

    goto :goto_3

    :cond_4
    const/4 v0, 0x0

    .line 11
    :goto_3
    iget v5, p0, Lokhttp3/k0/m/g;->b:I

    const-string v6, "Unexpected rsv1 flag"

    if-eq v5, v4, :cond_6

    const/4 v7, 0x2

    if-eq v5, v7, :cond_6

    if-nez v0, :cond_5

    goto :goto_5

    .line 12
    :cond_5
    new-instance v0, Ljava/net/ProtocolException;

    invoke-direct {v0, v6}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    if-eqz v0, :cond_8

    .line 13
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->o:Z

    if-eqz v0, :cond_7

    const/4 v0, 0x1

    goto :goto_4

    :cond_7
    new-instance v0, Ljava/net/ProtocolException;

    invoke-direct {v0, v6}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    const/4 v0, 0x0

    .line 14
    :goto_4
    iput-boolean v0, p0, Lokhttp3/k0/m/g;->f:Z

    :goto_5
    and-int/lit8 v0, v2, 0x20

    if-eqz v0, :cond_9

    const/4 v0, 0x1

    goto :goto_6

    :cond_9
    const/4 v0, 0x0

    :goto_6
    if-nez v0, :cond_15

    and-int/lit8 v0, v2, 0x10

    if-eqz v0, :cond_a

    const/4 v0, 0x1

    goto :goto_7

    :cond_a
    const/4 v0, 0x0

    :goto_7
    if-nez v0, :cond_14

    .line 15
    iget-object v0, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    invoke-interface {v0}, Lf2/h;->readByte()B

    move-result v0

    invoke-static {v0, v3}, Lokhttp3/k0/c;->b(BI)I

    move-result v0

    and-int/lit16 v2, v0, 0x80

    if-eqz v2, :cond_b

    const/4 v1, 0x1

    .line 16
    :cond_b
    iget-boolean v2, p0, Lokhttp3/k0/m/g;->l:Z

    if-ne v1, v2, :cond_d

    .line 17
    new-instance v0, Ljava/net/ProtocolException;

    iget-boolean v1, p0, Lokhttp3/k0/m/g;->l:Z

    if-eqz v1, :cond_c

    const-string v1, "Server-sent frames must not be masked."

    goto :goto_8

    :cond_c
    const-string v1, "Client-sent frames must be masked."

    :goto_8
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_d
    const/16 v2, 0x7f

    and-int/2addr v0, v2

    int-to-long v3, v0

    .line 18
    iput-wide v3, p0, Lokhttp3/k0/m/g;->c:J

    const/16 v0, 0x7e

    int-to-long v5, v0

    cmp-long v0, v3, v5

    if-nez v0, :cond_e

    .line 19
    iget-object v0, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    invoke-interface {v0}, Lf2/h;->readShort()S

    move-result v0

    const v2, 0xffff

    invoke-static {v0, v2}, Lokhttp3/k0/c;->c(SI)I

    move-result v0

    int-to-long v2, v0

    iput-wide v2, p0, Lokhttp3/k0/m/g;->c:J

    goto :goto_9

    :cond_e
    int-to-long v5, v2

    cmp-long v0, v3, v5

    if-nez v0, :cond_10

    .line 20
    iget-object v0, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    invoke-interface {v0}, Lf2/h;->readLong()J

    move-result-wide v2

    iput-wide v2, p0, Lokhttp3/k0/m/g;->c:J

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-ltz v0, :cond_f

    goto :goto_9

    .line 21
    :cond_f
    new-instance v0, Ljava/net/ProtocolException;

    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Frame length 0x"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p0, Lokhttp3/k0/m/g;->c:J

    invoke-static {v2, v3}, Lokhttp3/k0/c;->N(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " > 0x7FFFFFFFFFFFFFFF"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 24
    :cond_10
    :goto_9
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->e:Z

    if-eqz v0, :cond_12

    iget-wide v2, p0, Lokhttp3/k0/m/g;->c:J

    const-wide/16 v4, 0x7d

    cmp-long v0, v2, v4

    if-gtz v0, :cond_11

    goto :goto_a

    .line 25
    :cond_11
    new-instance v0, Ljava/net/ProtocolException;

    const-string v1, "Control frame must be less than 125B."

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_12
    :goto_a
    if-eqz v1, :cond_13

    .line 26
    iget-object v0, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    iget-object v1, p0, Lokhttp3/k0/m/g;->j:[B

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Lf2/h;->readFully([B)V

    :cond_13
    return-void

    .line 27
    :cond_14
    new-instance v0, Ljava/net/ProtocolException;

    const-string v1, "Unexpected rsv3 flag"

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 28
    :cond_15
    new-instance v0, Ljava/net/ProtocolException;

    const-string v1, "Unexpected rsv2 flag"

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_0
    move-exception v2

    .line 29
    iget-object v3, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    invoke-interface {v3}, Lf2/c0;->j()Lf2/d0;

    move-result-object v3

    sget-object v4, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v3, v0, v1, v4}, Lf2/d0;->g(JLjava/util/concurrent/TimeUnit;)Lf2/d0;

    throw v2

    .line 30
    :cond_16
    new-instance v0, Ljava/io/IOException;

    const-string v1, "closed"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private final f()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->a:Z

    if-nez v0, :cond_3

    .line 2
    iget-wide v0, p0, Lokhttp3/k0/m/g;->c:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-lez v4, :cond_0

    .line 3
    iget-object v2, p0, Lokhttp3/k0/m/g;->m:Lf2/h;

    iget-object v3, p0, Lokhttp3/k0/m/g;->h:Lf2/f;

    invoke-interface {v2, v3, v0, v1}, Lf2/h;->P(Lf2/f;J)V

    .line 4
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->l:Z

    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lokhttp3/k0/m/g;->h:Lf2/f;

    iget-object v1, p0, Lokhttp3/k0/m/g;->k:Lf2/f$a;

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lf2/f;->J(Lf2/f$a;)Lf2/f$a;

    .line 6
    iget-object v0, p0, Lokhttp3/k0/m/g;->k:Lf2/f$a;

    iget-object v1, p0, Lokhttp3/k0/m/g;->h:Lf2/f;

    invoke-virtual {v1}, Lf2/f;->J0()J

    move-result-wide v1

    iget-wide v3, p0, Lokhttp3/k0/m/g;->c:J

    sub-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Lf2/f$a;->c(J)I

    .line 7
    sget-object v0, Lokhttp3/k0/m/f;->a:Lokhttp3/k0/m/f;

    iget-object v1, p0, Lokhttp3/k0/m/g;->k:Lf2/f$a;

    iget-object v2, p0, Lokhttp3/k0/m/g;->j:[B

    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0, v1, v2}, Lokhttp3/k0/m/f;->b(Lf2/f$a;[B)V

    .line 8
    iget-object v0, p0, Lokhttp3/k0/m/g;->k:Lf2/f$a;

    invoke-virtual {v0}, Lf2/f$a;->close()V

    .line 9
    :cond_0
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->d:Z

    if-eqz v0, :cond_1

    return-void

    .line 10
    :cond_1
    invoke-direct {p0}, Lokhttp3/k0/m/g;->l()V

    .line 11
    iget v0, p0, Lokhttp3/k0/m/g;->b:I

    if-nez v0, :cond_2

    goto :goto_0

    .line 12
    :cond_2
    new-instance v0, Ljava/net/ProtocolException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Expected continuation opcode. Got: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lokhttp3/k0/m/g;->b:I

    invoke-static {v2}, Lokhttp3/k0/c;->M(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 13
    :cond_3
    new-instance v0, Ljava/io/IOException;

    const-string v1, "closed"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private final g()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lokhttp3/k0/m/g;->b:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v2, 0x2

    if-ne v0, v2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v1, Ljava/net/ProtocolException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Unknown opcode: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lokhttp3/k0/c;->M(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 3
    :cond_1
    :goto_0
    invoke-direct {p0}, Lokhttp3/k0/m/g;->f()V

    .line 4
    iget-boolean v2, p0, Lokhttp3/k0/m/g;->f:Z

    if-eqz v2, :cond_3

    .line 5
    iget-object v2, p0, Lokhttp3/k0/m/g;->i:Lokhttp3/k0/m/c;

    if-eqz v2, :cond_2

    goto :goto_1

    .line 6
    :cond_2
    new-instance v2, Lokhttp3/k0/m/c;

    iget-boolean v3, p0, Lokhttp3/k0/m/g;->p:Z

    invoke-direct {v2, v3}, Lokhttp3/k0/m/c;-><init>(Z)V

    iput-object v2, p0, Lokhttp3/k0/m/g;->i:Lokhttp3/k0/m/c;

    .line 7
    :goto_1
    iget-object v3, p0, Lokhttp3/k0/m/g;->h:Lf2/f;

    invoke-virtual {v2, v3}, Lokhttp3/k0/m/c;->a(Lf2/f;)V

    :cond_3
    if-ne v0, v1, :cond_4

    .line 8
    iget-object v0, p0, Lokhttp3/k0/m/g;->n:Lokhttp3/k0/m/g$a;

    iget-object v1, p0, Lokhttp3/k0/m/g;->h:Lf2/f;

    invoke-virtual {v1}, Lf2/f;->z0()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lokhttp3/k0/m/g$a;->d(Ljava/lang/String;)V

    goto :goto_2

    .line 9
    :cond_4
    iget-object v0, p0, Lokhttp3/k0/m/g;->n:Lokhttp3/k0/m/g$a;

    iget-object v1, p0, Lokhttp3/k0/m/g;->h:Lf2/f;

    invoke-virtual {v1}, Lf2/f;->W()Lf2/i;

    move-result-object v1

    invoke-interface {v0, v1}, Lokhttp3/k0/m/g$a;->c(Lf2/i;)V

    :goto_2
    return-void
.end method

.method private final l()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :goto_0
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->a:Z

    if-nez v0, :cond_1

    .line 2
    invoke-direct {p0}, Lokhttp3/k0/m/g;->c()V

    .line 3
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->e:Z

    if-nez v0, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    invoke-direct {p0}, Lokhttp3/k0/m/g;->b()V

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lokhttp3/k0/m/g;->c()V

    .line 2
    iget-boolean v0, p0, Lokhttp3/k0/m/g;->e:Z

    if-eqz v0, :cond_0

    .line 3
    invoke-direct {p0}, Lokhttp3/k0/m/g;->b()V

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lokhttp3/k0/m/g;->g()V

    :goto_0
    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/g;->i:Lokhttp3/k0/m/c;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lokhttp3/k0/m/c;->close()V

    :cond_0
    return-void
.end method
