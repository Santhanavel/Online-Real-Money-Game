.class public final Lokhttp3/k0/e/a;
.super Ljava/lang/Object;
.source "CacheInterceptor.kt"

# interfaces
.implements Lokhttp3/y;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/k0/e/a$a;
    }
.end annotation


# static fields
.field public static final b:Lokhttp3/k0/e/a$a;


# instance fields
.field private final a:Lokhttp3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lokhttp3/k0/e/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lokhttp3/k0/e/a$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lokhttp3/k0/e/a;->b:Lokhttp3/k0/e/a$a;

    return-void
.end method

.method public constructor <init>(Lokhttp3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/e/a;->a:Lokhttp3/d;

    return-void
.end method

.method private final b(Lokhttp3/k0/e/b;Lokhttp3/f0;)Lokhttp3/f0;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-nez p1, :cond_0

    return-object p2

    .line 1
    :cond_0
    invoke-interface {p1}, Lokhttp3/k0/e/b;->b()Lf2/a0;

    move-result-object v0

    .line 2
    invoke-virtual {p2}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v1

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lokhttp3/g0;->m()Lf2/h;

    move-result-object v1

    .line 3
    invoke-static {v0}, Lf2/q;->c(Lf2/a0;)Lf2/g;

    move-result-object v0

    .line 4
    new-instance v2, Lokhttp3/k0/e/a$b;

    invoke-direct {v2, v1, p1, v0}, Lokhttp3/k0/e/a$b;-><init>(Lf2/h;Lokhttp3/k0/e/b;Lf2/g;)V

    const/4 p1, 0x2

    const-string v0, "Content-Type"

    const/4 v1, 0x0

    .line 5
    invoke-static {p2, v0, v1, p1, v1}, Lokhttp3/f0;->w(Lokhttp3/f0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 6
    invoke-virtual {p2}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/g0;->f()J

    move-result-wide v0

    .line 7
    invoke-virtual {p2}, Lokhttp3/f0;->E()Lokhttp3/f0$a;

    move-result-object p2

    .line 8
    new-instance v3, Lokhttp3/k0/g/h;

    invoke-static {v2}, Lf2/q;->d(Lf2/c0;)Lf2/h;

    move-result-object v2

    invoke-direct {v3, p1, v0, v1, v2}, Lokhttp3/k0/g/h;-><init>(Ljava/lang/String;JLf2/h;)V

    invoke-virtual {p2, v3}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    .line 9
    invoke-virtual {p2}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public a(Lokhttp3/y$a;)Lokhttp3/f0;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "chain"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-interface {p1}, Lokhttp3/y$a;->call()Lokhttp3/f;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lokhttp3/k0/e/a;->a:Lokhttp3/d;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {p1}, Lokhttp3/y$a;->H()Lokhttp3/d0;

    move-result-object v3

    invoke-virtual {v1, v3}, Lokhttp3/d;->b(Lokhttp3/d0;)Lokhttp3/f0;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v2

    .line 3
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 4
    new-instance v5, Lokhttp3/k0/e/c$b;

    invoke-interface {p1}, Lokhttp3/y$a;->H()Lokhttp3/d0;

    move-result-object v6

    invoke-direct {v5, v3, v4, v6, v1}, Lokhttp3/k0/e/c$b;-><init>(JLokhttp3/d0;Lokhttp3/f0;)V

    invoke-virtual {v5}, Lokhttp3/k0/e/c$b;->b()Lokhttp3/k0/e/c;

    move-result-object v3

    .line 5
    invoke-virtual {v3}, Lokhttp3/k0/e/c;->b()Lokhttp3/d0;

    move-result-object v4

    .line 6
    invoke-virtual {v3}, Lokhttp3/k0/e/c;->a()Lokhttp3/f0;

    move-result-object v5

    .line 7
    iget-object v6, p0, Lokhttp3/k0/e/a;->a:Lokhttp3/d;

    if-eqz v6, :cond_1

    invoke-virtual {v6, v3}, Lokhttp3/d;->w(Lokhttp3/k0/e/c;)V

    .line 8
    :cond_1
    instance-of v3, v0, Lokhttp3/internal/connection/e;

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    move-object v2, v0

    :goto_1
    check-cast v2, Lokhttp3/internal/connection/e;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lokhttp3/internal/connection/e;->l()Lokhttp3/u;

    move-result-object v2

    if-eqz v2, :cond_3

    goto :goto_2

    :cond_3
    sget-object v2, Lokhttp3/u;->a:Lokhttp3/u;

    :goto_2
    if-eqz v1, :cond_4

    if-nez v5, :cond_4

    .line 9
    invoke-virtual {v1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-static {v3}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_4
    if-nez v4, :cond_5

    if-nez v5, :cond_5

    .line 10
    new-instance v1, Lokhttp3/f0$a;

    invoke-direct {v1}, Lokhttp3/f0$a;-><init>()V

    .line 11
    invoke-interface {p1}, Lokhttp3/y$a;->H()Lokhttp3/d0;

    move-result-object p1

    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->r(Lokhttp3/d0;)Lokhttp3/f0$a;

    .line 12
    sget-object p1, Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;

    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->p(Lokhttp3/Protocol;)Lokhttp3/f0$a;

    const/16 p1, 0x1f8

    .line 13
    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->g(I)Lokhttp3/f0$a;

    const-string p1, "Unsatisfiable Request (only-if-cached)"

    .line 14
    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->m(Ljava/lang/String;)Lokhttp3/f0$a;

    .line 15
    sget-object p1, Lokhttp3/k0/c;->c:Lokhttp3/g0;

    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    const-wide/16 v3, -0x1

    .line 16
    invoke-virtual {v1, v3, v4}, Lokhttp3/f0$a;->s(J)Lokhttp3/f0$a;

    .line 17
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {v1, v3, v4}, Lokhttp3/f0$a;->q(J)Lokhttp3/f0$a;

    .line 18
    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    move-result-object p1

    .line 19
    invoke-virtual {v2, v0, p1}, Lokhttp3/u;->A(Lokhttp3/f;Lokhttp3/f0;)V

    return-object p1

    :cond_5
    if-nez v4, :cond_6

    .line 20
    invoke-static {v5}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v5}, Lokhttp3/f0;->E()Lokhttp3/f0$a;

    move-result-object p1

    .line 21
    sget-object v1, Lokhttp3/k0/e/a;->b:Lokhttp3/k0/e/a$a;

    invoke-static {v1, v5}, Lokhttp3/k0/e/a$a;->b(Lokhttp3/k0/e/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    move-result-object v1

    invoke-virtual {p1, v1}, Lokhttp3/f0$a;->d(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 22
    invoke-virtual {p1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    move-result-object p1

    .line 23
    invoke-virtual {v2, v0, p1}, Lokhttp3/u;->b(Lokhttp3/f;Lokhttp3/f0;)V

    return-object p1

    :cond_6
    if-eqz v5, :cond_7

    .line 24
    invoke-virtual {v2, v0, v5}, Lokhttp3/u;->a(Lokhttp3/f;Lokhttp3/f0;)V

    goto :goto_3

    .line 25
    :cond_7
    iget-object v3, p0, Lokhttp3/k0/e/a;->a:Lokhttp3/d;

    if-eqz v3, :cond_8

    .line 26
    invoke-virtual {v2, v0}, Lokhttp3/u;->c(Lokhttp3/f;)V

    .line 27
    :cond_8
    :goto_3
    :try_start_0
    invoke-interface {p1, v4}, Lokhttp3/y$a;->a(Lokhttp3/d0;)Lokhttp3/f0;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p1, :cond_9

    if-eqz v1, :cond_9

    .line 28
    invoke-virtual {v1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v1

    if-eqz v1, :cond_9

    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_9
    if-eqz v5, :cond_b

    if-eqz p1, :cond_a

    .line 29
    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result v1

    const/16 v3, 0x130

    if-ne v1, v3, :cond_a

    .line 30
    invoke-virtual {v5}, Lokhttp3/f0;->E()Lokhttp3/f0$a;

    move-result-object v1

    .line 31
    sget-object v3, Lokhttp3/k0/e/a;->b:Lokhttp3/k0/e/a$a;

    invoke-virtual {v5}, Lokhttp3/f0;->x()Lokhttp3/w;

    move-result-object v4

    invoke-virtual {p1}, Lokhttp3/f0;->x()Lokhttp3/w;

    move-result-object v6

    invoke-static {v3, v4, v6}, Lokhttp3/k0/e/a$a;->a(Lokhttp3/k0/e/a$a;Lokhttp3/w;Lokhttp3/w;)Lokhttp3/w;

    move-result-object v3

    invoke-virtual {v1, v3}, Lokhttp3/f0$a;->k(Lokhttp3/w;)Lokhttp3/f0$a;

    .line 32
    invoke-virtual {p1}, Lokhttp3/f0;->L()J

    move-result-wide v3

    invoke-virtual {v1, v3, v4}, Lokhttp3/f0$a;->s(J)Lokhttp3/f0$a;

    .line 33
    invoke-virtual {p1}, Lokhttp3/f0;->H()J

    move-result-wide v3

    invoke-virtual {v1, v3, v4}, Lokhttp3/f0$a;->q(J)Lokhttp3/f0$a;

    .line 34
    sget-object v3, Lokhttp3/k0/e/a;->b:Lokhttp3/k0/e/a$a;

    invoke-static {v3, v5}, Lokhttp3/k0/e/a$a;->b(Lokhttp3/k0/e/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    move-result-object v3

    invoke-virtual {v1, v3}, Lokhttp3/f0$a;->d(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 35
    sget-object v3, Lokhttp3/k0/e/a;->b:Lokhttp3/k0/e/a$a;

    invoke-static {v3, p1}, Lokhttp3/k0/e/a$a;->b(Lokhttp3/k0/e/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    move-result-object v3

    invoke-virtual {v1, v3}, Lokhttp3/f0$a;->n(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 36
    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    move-result-object v1

    .line 37
    invoke-virtual {p1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lokhttp3/g0;->close()V

    .line 38
    iget-object p1, p0, Lokhttp3/k0/e/a;->a:Lokhttp3/d;

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lokhttp3/d;->s()V

    .line 39
    iget-object p1, p0, Lokhttp3/k0/e/a;->a:Lokhttp3/d;

    invoke-virtual {p1, v5, v1}, Lokhttp3/d;->x(Lokhttp3/f0;Lokhttp3/f0;)V

    .line 40
    invoke-virtual {v2, v0, v1}, Lokhttp3/u;->b(Lokhttp3/f;Lokhttp3/f0;)V

    return-object v1

    .line 41
    :cond_a
    invoke-virtual {v5}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v1

    if-eqz v1, :cond_b

    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    .line 42
    :cond_b
    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lokhttp3/f0;->E()Lokhttp3/f0$a;

    move-result-object v1

    .line 43
    sget-object v3, Lokhttp3/k0/e/a;->b:Lokhttp3/k0/e/a$a;

    invoke-static {v3, v5}, Lokhttp3/k0/e/a$a;->b(Lokhttp3/k0/e/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    move-result-object v3

    invoke-virtual {v1, v3}, Lokhttp3/f0$a;->d(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 44
    sget-object v3, Lokhttp3/k0/e/a;->b:Lokhttp3/k0/e/a$a;

    invoke-static {v3, p1}, Lokhttp3/k0/e/a$a;->b(Lokhttp3/k0/e/a$a;Lokhttp3/f0;)Lokhttp3/f0;

    move-result-object p1

    invoke-virtual {v1, p1}, Lokhttp3/f0$a;->n(Lokhttp3/f0;)Lokhttp3/f0$a;

    .line 45
    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    move-result-object p1

    .line 46
    iget-object v1, p0, Lokhttp3/k0/e/a;->a:Lokhttp3/d;

    if-eqz v1, :cond_e

    .line 47
    invoke-static {p1}, Lokhttp3/k0/g/e;->b(Lokhttp3/f0;)Z

    move-result v1

    if-eqz v1, :cond_d

    sget-object v1, Lokhttp3/k0/e/c;->c:Lokhttp3/k0/e/c$a;

    invoke-virtual {v1, p1, v4}, Lokhttp3/k0/e/c$a;->a(Lokhttp3/f0;Lokhttp3/d0;)Z

    move-result v1

    if-eqz v1, :cond_d

    .line 48
    iget-object v1, p0, Lokhttp3/k0/e/a;->a:Lokhttp3/d;

    invoke-virtual {v1, p1}, Lokhttp3/d;->g(Lokhttp3/f0;)Lokhttp3/k0/e/b;

    move-result-object v1

    .line 49
    invoke-direct {p0, v1, p1}, Lokhttp3/k0/e/a;->b(Lokhttp3/k0/e/b;Lokhttp3/f0;)Lokhttp3/f0;

    move-result-object p1

    if-eqz v5, :cond_c

    .line 50
    invoke-virtual {v2, v0}, Lokhttp3/u;->c(Lokhttp3/f;)V

    :cond_c
    return-object p1

    .line 51
    :cond_d
    sget-object v0, Lokhttp3/k0/g/f;->a:Lokhttp3/k0/g/f;

    invoke-virtual {v4}, Lokhttp3/d0;->h()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lokhttp3/k0/g/f;->a(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_e

    .line 52
    :try_start_1
    iget-object v0, p0, Lokhttp3/k0/e/a;->a:Lokhttp3/d;

    invoke-virtual {v0, v4}, Lokhttp3/d;->l(Lokhttp3/d0;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    :cond_e
    return-object p1

    :catchall_0
    move-exception p1

    if-eqz v1, :cond_f

    .line 53
    invoke-virtual {v1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-static {v0}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    :cond_f
    throw p1
.end method
