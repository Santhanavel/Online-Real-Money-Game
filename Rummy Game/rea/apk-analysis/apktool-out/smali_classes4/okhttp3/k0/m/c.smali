.class public final Lokhttp3/k0/m/c;
.super Ljava/lang/Object;
.source "MessageInflater.kt"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private final a:Lf2/f;

.field private final b:Ljava/util/zip/Inflater;

.field private final c:Lf2/o;

.field private final d:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lokhttp3/k0/m/c;->d:Z

    .line 2
    new-instance p1, Lf2/f;

    invoke-direct {p1}, Lf2/f;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/m/c;->a:Lf2/f;

    .line 3
    new-instance p1, Ljava/util/zip/Inflater;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ljava/util/zip/Inflater;-><init>(Z)V

    iput-object p1, p0, Lokhttp3/k0/m/c;->b:Ljava/util/zip/Inflater;

    .line 4
    new-instance v0, Lf2/o;

    iget-object v1, p0, Lokhttp3/k0/m/c;->a:Lf2/f;

    invoke-direct {v0, v1, p1}, Lf2/o;-><init>(Lf2/c0;Ljava/util/zip/Inflater;)V

    iput-object v0, p0, Lokhttp3/k0/m/c;->c:Lf2/o;

    return-void
.end method


# virtual methods
.method public final a(Lf2/f;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "buffer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/c;->a:Lf2/f;

    invoke-virtual {v0}, Lf2/f;->J0()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    .line 2
    iget-boolean v0, p0, Lokhttp3/k0/m/c;->d:Z

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p0, Lokhttp3/k0/m/c;->b:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->reset()V

    .line 4
    :cond_1
    iget-object v0, p0, Lokhttp3/k0/m/c;->a:Lf2/f;

    invoke-virtual {v0, p1}, Lf2/f;->g0(Lf2/c0;)J

    .line 5
    iget-object v0, p0, Lokhttp3/k0/m/c;->a:Lf2/f;

    const v1, 0xffff

    invoke-virtual {v0, v1}, Lf2/f;->T0(I)Lf2/f;

    .line 6
    iget-object v0, p0, Lokhttp3/k0/m/c;->b:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->getBytesRead()J

    move-result-wide v0

    iget-object v2, p0, Lokhttp3/k0/m/c;->a:Lf2/f;

    invoke-virtual {v2}, Lf2/f;->J0()J

    move-result-wide v2

    add-long/2addr v0, v2

    .line 7
    :cond_2
    iget-object v2, p0, Lokhttp3/k0/m/c;->c:Lf2/o;

    const-wide v3, 0x7fffffffffffffffL

    invoke-virtual {v2, p1, v3, v4}, Lf2/o;->a(Lf2/f;J)J

    .line 8
    iget-object v2, p0, Lokhttp3/k0/m/c;->b:Ljava/util/zip/Inflater;

    invoke-virtual {v2}, Ljava/util/zip/Inflater;->getBytesRead()J

    move-result-wide v2

    cmp-long v4, v2, v0

    if-ltz v4, :cond_2

    return-void

    .line 9
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Failed requirement."

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/c;->c:Lf2/o;

    invoke-virtual {v0}, Lf2/o;->close()V

    return-void
.end method
