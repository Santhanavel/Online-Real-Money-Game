.class public final Lokhttp3/k0/e/a$b;
.super Ljava/lang/Object;
.source "CacheInterceptor.kt"

# interfaces
.implements Lf2/c0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/k0/e/a;->b(Lokhttp3/k0/e/b;Lokhttp3/f0;)Lokhttp3/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private a:Z

.field final synthetic b:Lf2/h;

.field final synthetic c:Lokhttp3/k0/e/b;

.field final synthetic d:Lf2/g;


# direct methods
.method constructor <init>(Lf2/h;Lokhttp3/k0/e/b;Lf2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lokhttp3/k0/e/a$b;->b:Lf2/h;

    iput-object p2, p0, Lokhttp3/k0/e/a$b;->c:Lokhttp3/k0/e/b;

    iput-object p3, p0, Lokhttp3/k0/e/a$b;->d:Lf2/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lokhttp3/k0/e/a$b;->a:Z

    if-nez v0, :cond_0

    const/16 v0, 0x64

    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {p0, v0, v1}, Lokhttp3/k0/c;->p(Lf2/c0;ILjava/util/concurrent/TimeUnit;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lokhttp3/k0/e/a$b;->a:Z

    .line 3
    iget-object v0, p0, Lokhttp3/k0/e/a$b;->c:Lokhttp3/k0/e/b;

    invoke-interface {v0}, Lokhttp3/k0/e/b;->a()V

    .line 4
    :cond_0
    iget-object v0, p0, Lokhttp3/k0/e/a$b;->b:Lf2/h;

    invoke-interface {v0}, Lf2/c0;->close()V

    return-void
.end method

.method public j()Lf2/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/a$b;->b:Lf2/h;

    invoke-interface {v0}, Lf2/c0;->j()Lf2/d0;

    move-result-object v0

    return-object v0
.end method

.method public u0(Lf2/f;J)J
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 1
    :try_start_0
    iget-object v1, p0, Lokhttp3/k0/e/a$b;->b:Lf2/h;

    invoke-interface {v1, p1, p2, p3}, Lf2/c0;->u0(Lf2/f;J)J

    move-result-wide p2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    const-wide/16 v1, -0x1

    cmp-long v3, p2, v1

    if-nez v3, :cond_1

    .line 2
    iget-boolean p1, p0, Lokhttp3/k0/e/a$b;->a:Z

    if-nez p1, :cond_0

    .line 3
    iput-boolean v0, p0, Lokhttp3/k0/e/a$b;->a:Z

    .line 4
    iget-object p1, p0, Lokhttp3/k0/e/a$b;->d:Lf2/g;

    invoke-interface {p1}, Lf2/a0;->close()V

    :cond_0
    return-wide v1

    .line 5
    :cond_1
    iget-object v0, p0, Lokhttp3/k0/e/a$b;->d:Lf2/g;

    invoke-interface {v0}, Lf2/g;->i()Lf2/f;

    move-result-object v3

    invoke-virtual {p1}, Lf2/f;->J0()J

    move-result-wide v0

    sub-long v4, v0, p2

    move-object v2, p1

    move-wide v6, p2

    invoke-virtual/range {v2 .. v7}, Lf2/f;->g(Lf2/f;JJ)Lf2/f;

    .line 6
    iget-object p1, p0, Lokhttp3/k0/e/a$b;->d:Lf2/g;

    invoke-interface {p1}, Lf2/g;->R()Lf2/g;

    return-wide p2

    :catch_0
    move-exception p1

    .line 7
    iget-boolean p2, p0, Lokhttp3/k0/e/a$b;->a:Z

    if-nez p2, :cond_2

    .line 8
    iput-boolean v0, p0, Lokhttp3/k0/e/a$b;->a:Z

    .line 9
    iget-object p2, p0, Lokhttp3/k0/e/a$b;->c:Lokhttp3/k0/e/b;

    invoke-interface {p2}, Lokhttp3/k0/e/b;->a()V

    .line 10
    :cond_2
    throw p1
.end method
