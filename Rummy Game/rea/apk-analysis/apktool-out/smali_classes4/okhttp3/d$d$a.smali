.class public final Lokhttp3/d$d$a;
.super Lf2/k;
.source "Cache.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/d$d;-><init>(Lokhttp3/d;Lokhttp3/k0/e/d$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Lokhttp3/d$d;


# direct methods
.method constructor <init>(Lokhttp3/d$d;Lf2/a0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf2/a0;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lokhttp3/d$d$a;->b:Lokhttp3/d$d;

    invoke-direct {p0, p2}, Lf2/k;-><init>(Lf2/a0;)V

    return-void
.end method


# virtual methods
.method public close()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/d$d$a;->b:Lokhttp3/d$d;

    iget-object v0, v0, Lokhttp3/d$d;->e:Lokhttp3/d;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lokhttp3/d$d$a;->b:Lokhttp3/d$d;

    invoke-virtual {v1}, Lokhttp3/d$d;->d()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    monitor-exit v0

    return-void

    .line 3
    :cond_0
    :try_start_1
    iget-object v1, p0, Lokhttp3/d$d$a;->b:Lokhttp3/d$d;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lokhttp3/d$d;->e(Z)V

    .line 4
    iget-object v1, p0, Lokhttp3/d$d$a;->b:Lokhttp3/d$d;

    iget-object v1, v1, Lokhttp3/d$d;->e:Lokhttp3/d;

    invoke-virtual {v1}, Lokhttp3/d;->f()I

    move-result v3

    add-int/2addr v3, v2

    invoke-virtual {v1, v3}, Lokhttp3/d;->p(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 5
    monitor-exit v0

    .line 6
    invoke-super {p0}, Lf2/k;->close()V

    .line 7
    iget-object v0, p0, Lokhttp3/d$d$a;->b:Lokhttp3/d$d;

    invoke-static {v0}, Lokhttp3/d$d;->c(Lokhttp3/d$d;)Lokhttp3/k0/e/d$a;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/k0/e/d$a;->b()V

    return-void

    :catchall_0
    move-exception v1

    .line 8
    monitor-exit v0

    throw v1
.end method
