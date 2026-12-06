.class final Lokhttp3/k0/h/b$b;
.super Ljava/lang/Object;
.source "Http1ExchangeCodec.kt"

# interfaces
.implements Lf2/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/k0/h/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private final a:Lf2/m;

.field private b:Z

.field final synthetic c:Lokhttp3/k0/h/b;


# direct methods
.method public constructor <init>(Lokhttp3/k0/h/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lokhttp3/k0/h/b$b;->c:Lokhttp3/k0/h/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lf2/m;

    invoke-static {p1}, Lokhttp3/k0/h/b;->l(Lokhttp3/k0/h/b;)Lf2/g;

    move-result-object p1

    invoke-interface {p1}, Lf2/a0;->j()Lf2/d0;

    move-result-object p1

    invoke-direct {v0, p1}, Lf2/m;-><init>(Lf2/d0;)V

    iput-object v0, p0, Lokhttp3/k0/h/b$b;->a:Lf2/m;

    return-void
.end method


# virtual methods
.method public declared-synchronized close()V
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/k0/h/b$b;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 2
    :try_start_1
    iput-boolean v0, p0, Lokhttp3/k0/h/b$b;->b:Z

    .line 3
    iget-object v0, p0, Lokhttp3/k0/h/b$b;->c:Lokhttp3/k0/h/b;

    invoke-static {v0}, Lokhttp3/k0/h/b;->l(Lokhttp3/k0/h/b;)Lf2/g;

    move-result-object v0

    const-string v1, "0\r\n\r\n"

    invoke-interface {v0, v1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 4
    iget-object v0, p0, Lokhttp3/k0/h/b$b;->c:Lokhttp3/k0/h/b;

    iget-object v1, p0, Lokhttp3/k0/h/b$b;->a:Lf2/m;

    invoke-static {v0, v1}, Lokhttp3/k0/h/b;->i(Lokhttp3/k0/h/b;Lf2/m;)V

    .line 5
    iget-object v0, p0, Lokhttp3/k0/h/b$b;->c:Lokhttp3/k0/h/b;

    const/4 v1, 0x3

    invoke-static {v0, v1}, Lokhttp3/k0/h/b;->p(Lokhttp3/k0/h/b;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 6
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public e0(Lf2/f;J)V
    .locals 3

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Lokhttp3/k0/h/b$b;->b:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_1

    const-wide/16 v0, 0x0

    cmp-long v2, p2, v0

    if-nez v2, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lokhttp3/k0/h/b$b;->c:Lokhttp3/k0/h/b;

    invoke-static {v0}, Lokhttp3/k0/h/b;->l(Lokhttp3/k0/h/b;)Lf2/g;

    move-result-object v0

    invoke-interface {v0, p2, p3}, Lf2/g;->h0(J)Lf2/g;

    .line 3
    iget-object v0, p0, Lokhttp3/k0/h/b$b;->c:Lokhttp3/k0/h/b;

    invoke-static {v0}, Lokhttp3/k0/h/b;->l(Lokhttp3/k0/h/b;)Lf2/g;

    move-result-object v0

    const-string v1, "\r\n"

    invoke-interface {v0, v1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 4
    iget-object v0, p0, Lokhttp3/k0/h/b$b;->c:Lokhttp3/k0/h/b;

    invoke-static {v0}, Lokhttp3/k0/h/b;->l(Lokhttp3/k0/h/b;)Lf2/g;

    move-result-object v0

    invoke-interface {v0, p1, p2, p3}, Lf2/a0;->e0(Lf2/f;J)V

    .line 5
    iget-object p1, p0, Lokhttp3/k0/h/b$b;->c:Lokhttp3/k0/h/b;

    invoke-static {p1}, Lokhttp3/k0/h/b;->l(Lokhttp3/k0/h/b;)Lf2/g;

    move-result-object p1

    invoke-interface {p1, v1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    return-void

    .line 6
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public declared-synchronized flush()V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/k0/h/b$b;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    .line 2
    :cond_0
    :try_start_1
    iget-object v0, p0, Lokhttp3/k0/h/b$b;->c:Lokhttp3/k0/h/b;

    invoke-static {v0}, Lokhttp3/k0/h/b;->l(Lokhttp3/k0/h/b;)Lf2/g;

    move-result-object v0

    invoke-interface {v0}, Lf2/g;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public j()Lf2/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/h/b$b;->a:Lf2/m;

    return-object v0
.end method
