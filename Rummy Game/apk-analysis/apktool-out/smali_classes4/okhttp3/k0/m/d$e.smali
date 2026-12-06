.class public final Lokhttp3/k0/m/d$e;
.super Ljava/lang/Object;
.source "RealWebSocket.kt"

# interfaces
.implements Lokhttp3/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/k0/m/d;->p(Lokhttp3/c0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lokhttp3/k0/m/d;

.field final synthetic b:Lokhttp3/d0;


# direct methods
.method constructor <init>(Lokhttp3/k0/m/d;Lokhttp3/d0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/d0;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    iput-object p2, p0, Lokhttp3/k0/m/d$e;->b:Lokhttp3/d0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lokhttp3/f;Lokhttp3/f0;)V
    .locals 4

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "response"

    invoke-static {p2, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p2}, Lokhttp3/f0;->l()Lokhttp3/internal/connection/c;

    move-result-object p1

    .line 2
    :try_start_0
    iget-object v0, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    invoke-virtual {v0, p2, p1}, Lokhttp3/k0/m/d;->n(Lokhttp3/f0;Lokhttp3/internal/connection/c;)V

    .line 3
    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lokhttp3/internal/connection/c;->m()Lokhttp3/k0/m/d$c;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 4
    sget-object v0, Lokhttp3/k0/m/e;->g:Lokhttp3/k0/m/e$a;

    invoke-virtual {p2}, Lokhttp3/f0;->x()Lokhttp3/w;

    move-result-object v1

    invoke-virtual {v0, v1}, Lokhttp3/k0/m/e$a;->a(Lokhttp3/w;)Lokhttp3/k0/m/e;

    move-result-object v0

    .line 5
    iget-object v1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    invoke-static {v1, v0}, Lokhttp3/k0/m/d;->l(Lokhttp3/k0/m/d;Lokhttp3/k0/m/e;)V

    .line 6
    iget-object v1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    invoke-static {v1, v0}, Lokhttp3/k0/m/d;->k(Lokhttp3/k0/m/d;Lokhttp3/k0/m/e;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    monitor-enter v0

    .line 8
    :try_start_1
    iget-object v1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    invoke-static {v1}, Lokhttp3/k0/m/d;->i(Lokhttp3/k0/m/d;)Ljava/util/ArrayDeque;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->clear()V

    .line 9
    iget-object v1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    const/16 v2, 0x3f2

    const-string v3, "unexpected Sec-WebSocket-Extensions in response header"

    invoke-virtual {v1, v2, v3}, Lokhttp3/k0/m/d;->f(ILjava/lang/String;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    .line 11
    :cond_0
    :goto_0
    :try_start_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lokhttp3/k0/c;->h:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " WebSocket "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lokhttp3/k0/m/d$e;->b:Lokhttp3/d0;

    invoke-virtual {v1}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/x;->o()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 12
    iget-object v1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    invoke-virtual {v1, v0, p1}, Lokhttp3/k0/m/d;->s(Ljava/lang/String;Lokhttp3/k0/m/d$c;)V

    .line 13
    iget-object p1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    invoke-virtual {p1}, Lokhttp3/k0/m/d;->r()Lokhttp3/j0;

    move-result-object p1

    iget-object v0, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    invoke-virtual {p1, v0, p2}, Lokhttp3/j0;->A(Lokhttp3/i0;Lokhttp3/f0;)V

    .line 14
    iget-object p1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    invoke-virtual {p1}, Lokhttp3/k0/m/d;->u()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    .line 15
    iget-object p2, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Lokhttp3/k0/m/d;->q(Ljava/lang/Exception;Lokhttp3/f0;)V

    :goto_1
    return-void

    :catch_1
    move-exception v0

    if-eqz p1, :cond_1

    .line 16
    invoke-virtual {p1}, Lokhttp3/internal/connection/c;->u()V

    .line 17
    :cond_1
    iget-object p1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    invoke-virtual {p1, v0, p2}, Lokhttp3/k0/m/d;->q(Ljava/lang/Exception;Lokhttp3/f0;)V

    .line 18
    invoke-static {p2}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    return-void
.end method

.method public d(Lokhttp3/f;Ljava/io/IOException;)V
    .locals 1

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "e"

    invoke-static {p2, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lokhttp3/k0/m/d$e;->a:Lokhttp3/k0/m/d;

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Lokhttp3/k0/m/d;->q(Ljava/lang/Exception;Lokhttp3/f0;)V

    return-void
.end method
