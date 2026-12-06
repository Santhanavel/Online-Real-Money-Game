.class public final Lf2/o;
.super Ljava/lang/Object;
.source "InflaterSource.kt"

# interfaces
.implements Lf2/c0;


# instance fields
.field private a:I

.field private b:Z

.field private final c:Lf2/h;

.field private final d:Ljava/util/zip/Inflater;


# direct methods
.method public constructor <init>(Lf2/c0;Ljava/util/zip/Inflater;)V
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inflater"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lf2/q;->d(Lf2/c0;)Lf2/h;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Lf2/o;-><init>(Lf2/h;Ljava/util/zip/Inflater;)V

    return-void
.end method

.method public constructor <init>(Lf2/h;Ljava/util/zip/Inflater;)V
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inflater"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/o;->c:Lf2/h;

    iput-object p2, p0, Lf2/o;->d:Ljava/util/zip/Inflater;

    return-void
.end method

.method private final c()V
    .locals 4

    .line 1
    iget v0, p0, Lf2/o;->a:I

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v1, p0, Lf2/o;->d:Ljava/util/zip/Inflater;

    invoke-virtual {v1}, Ljava/util/zip/Inflater;->getRemaining()I

    move-result v1

    sub-int/2addr v0, v1

    .line 3
    iget v1, p0, Lf2/o;->a:I

    sub-int/2addr v1, v0

    iput v1, p0, Lf2/o;->a:I

    .line 4
    iget-object v1, p0, Lf2/o;->c:Lf2/h;

    int-to-long v2, v0

    invoke-interface {v1, v2, v3}, Lf2/h;->e(J)V

    return-void
.end method


# virtual methods
.method public final a(Lf2/f;J)J
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    const-wide/16 v1, 0x0

    cmp-long v3, p2, v1

    if-ltz v3, :cond_0

    const/4 v4, 0x1

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_5

    .line 1
    iget-boolean v4, p0, Lf2/o;->b:Z

    xor-int/2addr v4, v0

    if-eqz v4, :cond_4

    if-nez v3, :cond_1

    return-wide v1

    .line 2
    :cond_1
    :try_start_0
    invoke-virtual {p1, v0}, Lf2/f;->M0(I)Lf2/x;

    move-result-object v0

    .line 3
    iget v3, v0, Lf2/x;->c:I

    rsub-int v3, v3, 0x2000

    int-to-long v3, v3

    .line 4
    invoke-static {p2, p3, v3, v4}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p2

    long-to-int p3, p2

    .line 5
    invoke-virtual {p0}, Lf2/o;->b()Z

    .line 6
    iget-object p2, p0, Lf2/o;->d:Ljava/util/zip/Inflater;

    iget-object v3, v0, Lf2/x;->a:[B

    iget v4, v0, Lf2/x;->c:I

    invoke-virtual {p2, v3, v4, p3}, Ljava/util/zip/Inflater;->inflate([BII)I

    move-result p2

    .line 7
    invoke-direct {p0}, Lf2/o;->c()V

    if-lez p2, :cond_2

    .line 8
    iget p3, v0, Lf2/x;->c:I

    add-int/2addr p3, p2

    iput p3, v0, Lf2/x;->c:I

    .line 9
    invoke-virtual {p1}, Lf2/f;->J0()J

    move-result-wide v0

    int-to-long p2, p2

    add-long/2addr v0, p2

    invoke-virtual {p1, v0, v1}, Lf2/f;->F0(J)V

    return-wide p2

    .line 10
    :cond_2
    iget p2, v0, Lf2/x;->b:I

    iget p3, v0, Lf2/x;->c:I

    if-ne p2, p3, :cond_3

    .line 11
    invoke-virtual {v0}, Lf2/x;->b()Lf2/x;

    move-result-object p2

    iput-object p2, p1, Lf2/f;->a:Lf2/x;

    .line 12
    invoke-static {v0}, Lf2/y;->b(Lf2/x;)V
    :try_end_0
    .catch Ljava/util/zip/DataFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_3
    return-wide v1

    :catch_0
    move-exception p1

    .line 13
    new-instance p2, Ljava/io/IOException;

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    .line 14
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 15
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "byteCount < 0: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final b()Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf2/o;->d:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->needsInput()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 2
    :cond_0
    iget-object v0, p0, Lf2/o;->c:Lf2/h;

    invoke-interface {v0}, Lf2/h;->I()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    return v0

    .line 3
    :cond_1
    iget-object v0, p0, Lf2/o;->c:Lf2/h;

    invoke-interface {v0}, Lf2/h;->i()Lf2/f;

    move-result-object v0

    iget-object v0, v0, Lf2/f;->a:Lf2/x;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 4
    iget v2, v0, Lf2/x;->c:I

    iget v3, v0, Lf2/x;->b:I

    sub-int/2addr v2, v3

    iput v2, p0, Lf2/o;->a:I

    .line 5
    iget-object v4, p0, Lf2/o;->d:Ljava/util/zip/Inflater;

    iget-object v0, v0, Lf2/x;->a:[B

    invoke-virtual {v4, v0, v3, v2}, Ljava/util/zip/Inflater;->setInput([BII)V

    return v1
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lf2/o;->b:Z

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lf2/o;->d:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->end()V

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lf2/o;->b:Z

    .line 4
    iget-object v0, p0, Lf2/o;->c:Lf2/h;

    invoke-interface {v0}, Lf2/c0;->close()V

    return-void
.end method

.method public j()Lf2/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/o;->c:Lf2/h;

    invoke-interface {v0}, Lf2/c0;->j()Lf2/d0;

    move-result-object v0

    return-object v0
.end method

.method public u0(Lf2/f;J)J
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :goto_0
    invoke-virtual {p0, p1, p2, p3}, Lf2/o;->a(Lf2/f;J)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-lez v4, :cond_0

    return-wide v0

    .line 2
    :cond_0
    iget-object v0, p0, Lf2/o;->d:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->finished()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lf2/o;->d:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->needsDictionary()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    iget-object v0, p0, Lf2/o;->c:Lf2/h;

    invoke-interface {v0}, Lf2/h;->I()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/io/EOFException;

    const-string p2, "source exhausted prematurely"

    invoke-direct {p1, p2}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_1
    const-wide/16 p1, -0x1

    return-wide p1
.end method
