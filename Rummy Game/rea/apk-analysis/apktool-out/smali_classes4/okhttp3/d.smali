.class public final Lokhttp3/d;
.super Ljava/lang/Object;
.source "Cache.kt"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/io/Flushable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/d$d;,
        Lokhttp3/d$c;,
        Lokhttp3/d$a;,
        Lokhttp3/d$b;
    }
.end annotation


# static fields
.field public static final g:Lokhttp3/d$b;


# instance fields
.field private final a:Lokhttp3/k0/e/d;

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lokhttp3/d$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lokhttp3/d$b;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lokhttp3/d;->g:Lokhttp3/d$b;

    return-void
.end method

.method public constructor <init>(Ljava/io/File;J)V
    .locals 1

    const-string v0, "directory"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    sget-object v0, Lokhttp3/k0/i/b;->a:Lokhttp3/k0/i/b;

    invoke-direct {p0, p1, p2, p3, v0}, Lokhttp3/d;-><init>(Ljava/io/File;JLokhttp3/k0/i/b;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;JLokhttp3/k0/i/b;)V
    .locals 9

    const-string v0, "directory"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fileSystem"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lokhttp3/k0/e/d;

    .line 3
    sget-object v8, Lokhttp3/k0/f/e;->h:Lokhttp3/k0/f/e;

    const v4, 0x31191

    const/4 v5, 0x2

    move-object v1, v0

    move-object v2, p4

    move-object v3, p1

    move-wide v6, p2

    .line 4
    invoke-direct/range {v1 .. v8}, Lokhttp3/k0/e/d;-><init>(Lokhttp3/k0/i/b;Ljava/io/File;IIJLokhttp3/k0/f/e;)V

    iput-object v0, p0, Lokhttp3/d;->a:Lokhttp3/k0/e/d;

    return-void
.end method

.method private final a(Lokhttp3/k0/e/d$a;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 1
    :try_start_0
    invoke-virtual {p1}, Lokhttp3/k0/e/d$a;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-void
.end method


# virtual methods
.method public final b(Lokhttp3/d0;)Lokhttp3/f0;
    .locals 4

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lokhttp3/d;->g:Lokhttp3/d$b;

    invoke-virtual {p1}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object v1

    invoke-virtual {v0, v1}, Lokhttp3/d$b;->b(Lokhttp3/x;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    .line 2
    :try_start_0
    iget-object v2, p0, Lokhttp3/d;->a:Lokhttp3/k0/e/d;

    invoke-virtual {v2, v0}, Lokhttp3/k0/e/d;->D(Ljava/lang/String;)Lokhttp3/k0/e/d$c;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    if-eqz v0, :cond_2

    .line 3
    :try_start_1
    new-instance v2, Lokhttp3/d$c;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Lokhttp3/k0/e/d$c;->b(I)Lf2/c0;

    move-result-object v3

    invoke-direct {v2, v3}, Lokhttp3/d$c;-><init>(Lf2/c0;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 4
    invoke-virtual {v2, v0}, Lokhttp3/d$c;->d(Lokhttp3/k0/e/d$c;)Lokhttp3/f0;

    move-result-object v0

    .line 5
    invoke-virtual {v2, p1, v0}, Lokhttp3/d$c;->b(Lokhttp3/d0;Lokhttp3/f0;)Z

    move-result p1

    if-nez p1, :cond_1

    .line 6
    invoke-virtual {v0}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_0
    return-object v1

    :cond_1
    return-object v0

    .line 7
    :catch_0
    invoke-static {v0}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :catch_1
    :cond_2
    return-object v1
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/d;->c:I

    return v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/d;->a:Lokhttp3/k0/e/d;

    invoke-virtual {v0}, Lokhttp3/k0/e/d;->close()V

    return-void
.end method

.method public final f()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/d;->b:I

    return v0
.end method

.method public flush()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/d;->a:Lokhttp3/k0/e/d;

    invoke-virtual {v0}, Lokhttp3/k0/e/d;->flush()V

    return-void
.end method

.method public final g(Lokhttp3/f0;)Lokhttp3/k0/e/b;
    .locals 9

    const-string v0, "response"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lokhttp3/f0;->J()Lokhttp3/d0;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/d0;->h()Ljava/lang/String;

    move-result-object v0

    .line 2
    sget-object v1, Lokhttp3/k0/g/f;->a:Lokhttp3/k0/g/f;

    invoke-virtual {p1}, Lokhttp3/f0;->J()Lokhttp3/d0;

    move-result-object v2

    invoke-virtual {v2}, Lokhttp3/d0;->h()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lokhttp3/k0/g/f;->a(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lokhttp3/f0;->J()Lokhttp3/d0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lokhttp3/d;->l(Lokhttp3/d0;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-object v2

    :cond_0
    const-string v1, "GET"

    .line 4
    invoke-static {v0, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_1

    return-object v2

    .line 5
    :cond_1
    sget-object v0, Lokhttp3/d;->g:Lokhttp3/d$b;

    invoke-virtual {v0, p1}, Lokhttp3/d$b;->a(Lokhttp3/f0;)Z

    move-result v0

    if-eqz v0, :cond_2

    return-object v2

    .line 6
    :cond_2
    new-instance v0, Lokhttp3/d$c;

    invoke-direct {v0, p1}, Lokhttp3/d$c;-><init>(Lokhttp3/f0;)V

    .line 7
    :try_start_1
    iget-object v3, p0, Lokhttp3/d;->a:Lokhttp3/k0/e/d;

    sget-object v1, Lokhttp3/d;->g:Lokhttp3/d$b;

    invoke-virtual {p1}, Lokhttp3/f0;->J()Lokhttp3/d0;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object p1

    invoke-virtual {v1, p1}, Lokhttp3/d$b;->b(Lokhttp3/x;)Ljava/lang/String;

    move-result-object v4

    const-wide/16 v5, 0x0

    const/4 v7, 0x2

    const/4 v8, 0x0

    invoke-static/range {v3 .. v8}, Lokhttp3/k0/e/d;->z(Lokhttp3/k0/e/d;Ljava/lang/String;JILjava/lang/Object;)Lokhttp3/k0/e/d$a;

    move-result-object p1
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz p1, :cond_3

    .line 8
    :try_start_2
    invoke-virtual {v0, p1}, Lokhttp3/d$c;->f(Lokhttp3/k0/e/d$a;)V

    .line 9
    new-instance v0, Lokhttp3/d$d;

    invoke-direct {v0, p0, p1}, Lokhttp3/d$d;-><init>(Lokhttp3/d;Lokhttp3/k0/e/d$a;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    return-object v0

    :cond_3
    return-object v2

    :catch_1
    move-object p1, v2

    .line 10
    :catch_2
    invoke-direct {p0, p1}, Lokhttp3/d;->a(Lokhttp3/k0/e/d$a;)V

    return-object v2
.end method

.method public final l(Lokhttp3/d0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/d;->a:Lokhttp3/k0/e/d;

    sget-object v1, Lokhttp3/d;->g:Lokhttp3/d$b;

    invoke-virtual {p1}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object p1

    invoke-virtual {v1, p1}, Lokhttp3/d$b;->b(Lokhttp3/x;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lokhttp3/k0/e/d;->i0(Ljava/lang/String;)Z

    return-void
.end method

.method public final m(I)V
    .locals 0

    .line 1
    iput p1, p0, Lokhttp3/d;->c:I

    return-void
.end method

.method public final p(I)V
    .locals 0

    .line 1
    iput p1, p0, Lokhttp3/d;->b:I

    return-void
.end method

.method public final declared-synchronized s()V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget v0, p0, Lokhttp3/d;->e:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lokhttp3/d;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized w(Lokhttp3/k0/e/c;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    const-string v0, "cacheStrategy"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget v0, p0, Lokhttp3/d;->f:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lokhttp3/d;->f:I

    .line 2
    invoke-virtual {p1}, Lokhttp3/k0/e/c;->b()Lokhttp3/d0;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget p1, p0, Lokhttp3/d;->d:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lokhttp3/d;->d:I

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Lokhttp3/k0/e/c;->a()Lokhttp3/f0;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 5
    iget p1, p0, Lokhttp3/d;->e:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lokhttp3/d;->e:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :cond_1
    :goto_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final x(Lokhttp3/f0;Lokhttp3/f0;)V
    .locals 1

    const-string v0, "cached"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "network"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lokhttp3/d$c;

    invoke-direct {v0, p2}, Lokhttp3/d$c;-><init>(Lokhttp3/f0;)V

    .line 2
    invoke-virtual {p1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object p1

    if-eqz p1, :cond_1

    check-cast p1, Lokhttp3/d$a;

    invoke-virtual {p1}, Lokhttp3/d$a;->s()Lokhttp3/k0/e/d$c;

    move-result-object p1

    const/4 p2, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p1}, Lokhttp3/k0/e/d$c;->a()Lokhttp3/k0/e/d$a;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 4
    invoke-virtual {v0, p2}, Lokhttp3/d$c;->f(Lokhttp3/k0/e/d$a;)V

    .line 5
    invoke-virtual {p2}, Lokhttp3/k0/e/d$a;->b()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    return-void

    .line 6
    :catch_0
    invoke-direct {p0, p2}, Lokhttp3/d;->a(Lokhttp3/k0/e/d$a;)V

    :goto_0
    return-void

    .line 7
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
