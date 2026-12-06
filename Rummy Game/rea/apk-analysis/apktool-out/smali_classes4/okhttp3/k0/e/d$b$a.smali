.class public final Lokhttp3/k0/e/d$b$a;
.super Lf2/l;
.source "DiskLruCache.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/k0/e/d$b;->k(I)Lf2/c0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private b:Z

.field final synthetic c:Lokhttp3/k0/e/d$b;


# direct methods
.method constructor <init>(Lokhttp3/k0/e/d$b;Lf2/c0;Lf2/c0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf2/c0;",
            "Lf2/c0;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lokhttp3/k0/e/d$b$a;->c:Lokhttp3/k0/e/d$b;

    invoke-direct {p0, p3}, Lf2/l;-><init>(Lf2/c0;)V

    return-void
.end method


# virtual methods
.method public close()V
    .locals 3

    .line 1
    invoke-super {p0}, Lf2/l;->close()V

    .line 2
    iget-boolean v0, p0, Lokhttp3/k0/e/d$b$a;->b:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lokhttp3/k0/e/d$b$a;->b:Z

    .line 4
    iget-object v0, p0, Lokhttp3/k0/e/d$b$a;->c:Lokhttp3/k0/e/d$b;

    iget-object v0, v0, Lokhttp3/k0/e/d$b;->j:Lokhttp3/k0/e/d;

    monitor-enter v0

    .line 5
    :try_start_0
    iget-object v1, p0, Lokhttp3/k0/e/d$b$a;->c:Lokhttp3/k0/e/d$b;

    invoke-virtual {v1}, Lokhttp3/k0/e/d$b;->f()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    invoke-virtual {v1, v2}, Lokhttp3/k0/e/d$b;->n(I)V

    .line 6
    iget-object v1, p0, Lokhttp3/k0/e/d$b$a;->c:Lokhttp3/k0/e/d$b;

    invoke-virtual {v1}, Lokhttp3/k0/e/d$b;->f()I

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lokhttp3/k0/e/d$b$a;->c:Lokhttp3/k0/e/d$b;

    invoke-virtual {v1}, Lokhttp3/k0/e/d$b;->i()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 7
    iget-object v1, p0, Lokhttp3/k0/e/d$b$a;->c:Lokhttp3/k0/e/d$b;

    iget-object v1, v1, Lokhttp3/k0/e/d$b;->j:Lokhttp3/k0/e/d;

    iget-object v2, p0, Lokhttp3/k0/e/d$b$a;->c:Lokhttp3/k0/e/d$b;

    invoke-virtual {v1, v2}, Lokhttp3/k0/e/d;->j0(Lokhttp3/k0/e/d$b;)Z

    .line 8
    :cond_0
    sget-object v1, Lkotlin/q;->a:Lkotlin/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_1
    :goto_0
    return-void
.end method
