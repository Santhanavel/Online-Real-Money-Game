.class public final Lokhttp3/internal/http2/f$b;
.super Ljava/lang/Object;
.source "Http2Reader.kt"

# interfaces
.implements Lf2/c0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/internal/http2/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private final f:Lf2/h;


# direct methods
.method public constructor <init>(Lf2/h;)V
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lokhttp3/internal/http2/f$b;->f:Lf2/h;

    return-void
.end method

.method private final b()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lokhttp3/internal/http2/f$b;->c:I

    .line 2
    iget-object v1, p0, Lokhttp3/internal/http2/f$b;->f:Lf2/h;

    invoke-static {v1}, Lokhttp3/k0/c;->G(Lf2/h;)I

    move-result v1

    iput v1, p0, Lokhttp3/internal/http2/f$b;->d:I

    .line 3
    iput v1, p0, Lokhttp3/internal/http2/f$b;->a:I

    .line 4
    iget-object v1, p0, Lokhttp3/internal/http2/f$b;->f:Lf2/h;

    invoke-interface {v1}, Lf2/h;->readByte()B

    move-result v1

    const/16 v2, 0xff

    invoke-static {v1, v2}, Lokhttp3/k0/c;->b(BI)I

    move-result v1

    .line 5
    iget-object v3, p0, Lokhttp3/internal/http2/f$b;->f:Lf2/h;

    invoke-interface {v3}, Lf2/h;->readByte()B

    move-result v3

    invoke-static {v3, v2}, Lokhttp3/k0/c;->b(BI)I

    move-result v2

    iput v2, p0, Lokhttp3/internal/http2/f$b;->b:I

    .line 6
    sget-object v2, Lokhttp3/internal/http2/f;->f:Lokhttp3/internal/http2/f$a;

    invoke-virtual {v2}, Lokhttp3/internal/http2/f$a;->a()Ljava/util/logging/Logger;

    move-result-object v2

    sget-object v3, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    invoke-virtual {v2, v3}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v2

    if-eqz v2, :cond_0

    sget-object v2, Lokhttp3/internal/http2/f;->f:Lokhttp3/internal/http2/f$a;

    invoke-virtual {v2}, Lokhttp3/internal/http2/f$a;->a()Ljava/util/logging/Logger;

    move-result-object v2

    sget-object v3, Lokhttp3/internal/http2/c;->e:Lokhttp3/internal/http2/c;

    const/4 v4, 0x1

    iget v5, p0, Lokhttp3/internal/http2/f$b;->c:I

    iget v6, p0, Lokhttp3/internal/http2/f$b;->a:I

    iget v8, p0, Lokhttp3/internal/http2/f$b;->b:I

    move v7, v1

    invoke-virtual/range {v3 .. v8}, Lokhttp3/internal/http2/c;->c(ZIIII)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 7
    :cond_0
    iget-object v2, p0, Lokhttp3/internal/http2/f$b;->f:Lf2/h;

    invoke-interface {v2}, Lf2/h;->readInt()I

    move-result v2

    const v3, 0x7fffffff

    and-int/2addr v2, v3

    iput v2, p0, Lokhttp3/internal/http2/f$b;->c:I

    const/16 v3, 0x9

    if-ne v1, v3, :cond_2

    if-ne v2, v0, :cond_1

    return-void

    .line 8
    :cond_1
    new-instance v0, Ljava/io/IOException;

    const-string v1, "TYPE_CONTINUATION streamId changed"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 9
    :cond_2
    new-instance v0, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " != TYPE_CONTINUATION"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/internal/http2/f$b;->d:I

    return v0
.end method

.method public final c(I)V
    .locals 0

    .line 1
    iput p1, p0, Lokhttp3/internal/http2/f$b;->b:I

    return-void
.end method

.method public close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    return-void
.end method

.method public final f(I)V
    .locals 0

    .line 1
    iput p1, p0, Lokhttp3/internal/http2/f$b;->d:I

    return-void
.end method

.method public final g(I)V
    .locals 0

    .line 1
    iput p1, p0, Lokhttp3/internal/http2/f$b;->a:I

    return-void
.end method

.method public j()Lf2/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/internal/http2/f$b;->f:Lf2/h;

    invoke-interface {v0}, Lf2/c0;->j()Lf2/d0;

    move-result-object v0

    return-object v0
.end method

.method public final l(I)V
    .locals 0

    .line 1
    iput p1, p0, Lokhttp3/internal/http2/f$b;->e:I

    return-void
.end method

.method public final m(I)V
    .locals 0

    .line 1
    iput p1, p0, Lokhttp3/internal/http2/f$b;->c:I

    return-void
.end method

.method public u0(Lf2/f;J)J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :goto_0
    iget v0, p0, Lokhttp3/internal/http2/f$b;->d:I

    const-wide/16 v1, -0x1

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lokhttp3/internal/http2/f$b;->f:Lf2/h;

    iget v3, p0, Lokhttp3/internal/http2/f$b;->e:I

    int-to-long v3, v3

    invoke-interface {v0, v3, v4}, Lf2/h;->e(J)V

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lokhttp3/internal/http2/f$b;->e:I

    .line 4
    iget v0, p0, Lokhttp3/internal/http2/f$b;->b:I

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_0

    return-wide v1

    .line 5
    :cond_0
    invoke-direct {p0}, Lokhttp3/internal/http2/f$b;->b()V

    goto :goto_0

    .line 6
    :cond_1
    iget-object v3, p0, Lokhttp3/internal/http2/f$b;->f:Lf2/h;

    int-to-long v4, v0

    invoke-static {p2, p3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p2

    invoke-interface {v3, p1, p2, p3}, Lf2/c0;->u0(Lf2/f;J)J

    move-result-wide p1

    cmp-long p3, p1, v1

    if-nez p3, :cond_2

    return-wide v1

    .line 7
    :cond_2
    iget p3, p0, Lokhttp3/internal/http2/f$b;->d:I

    long-to-int v0, p1

    sub-int/2addr p3, v0

    iput p3, p0, Lokhttp3/internal/http2/f$b;->d:I

    return-wide p1
.end method
