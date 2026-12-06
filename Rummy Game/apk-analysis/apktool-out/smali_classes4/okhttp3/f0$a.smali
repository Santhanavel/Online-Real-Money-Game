.class public Lokhttp3/f0$a;
.super Ljava/lang/Object;
.source "Response.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private a:Lokhttp3/d0;

.field private b:Lokhttp3/Protocol;

.field private c:I

.field private d:Ljava/lang/String;

.field private e:Lokhttp3/v;

.field private f:Lokhttp3/w$a;

.field private g:Lokhttp3/g0;

.field private h:Lokhttp3/f0;

.field private i:Lokhttp3/f0;

.field private j:Lokhttp3/f0;

.field private k:J

.field private l:J

.field private m:Lokhttp3/internal/connection/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lokhttp3/f0$a;->c:I

    .line 3
    new-instance v0, Lokhttp3/w$a;

    invoke-direct {v0}, Lokhttp3/w$a;-><init>()V

    iput-object v0, p0, Lokhttp3/f0$a;->f:Lokhttp3/w$a;

    return-void
.end method

.method public constructor <init>(Lokhttp3/f0;)V
    .locals 2

    const-string v0, "response"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lokhttp3/f0$a;->c:I

    .line 6
    invoke-virtual {p1}, Lokhttp3/f0;->J()Lokhttp3/d0;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/f0$a;->a:Lokhttp3/d0;

    .line 7
    invoke-virtual {p1}, Lokhttp3/f0;->G()Lokhttp3/Protocol;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/f0$a;->b:Lokhttp3/Protocol;

    .line 8
    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result v0

    iput v0, p0, Lokhttp3/f0$a;->c:I

    .line 9
    invoke-virtual {p1}, Lokhttp3/f0;->z()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/f0$a;->d:Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Lokhttp3/f0;->m()Lokhttp3/v;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/f0$a;->e:Lokhttp3/v;

    .line 11
    invoke-virtual {p1}, Lokhttp3/f0;->x()Lokhttp3/w;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/w;->d()Lokhttp3/w$a;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/f0$a;->f:Lokhttp3/w$a;

    .line 12
    invoke-virtual {p1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/f0$a;->g:Lokhttp3/g0;

    .line 13
    invoke-virtual {p1}, Lokhttp3/f0;->D()Lokhttp3/f0;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/f0$a;->h:Lokhttp3/f0;

    .line 14
    invoke-virtual {p1}, Lokhttp3/f0;->c()Lokhttp3/f0;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/f0$a;->i:Lokhttp3/f0;

    .line 15
    invoke-virtual {p1}, Lokhttp3/f0;->F()Lokhttp3/f0;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/f0$a;->j:Lokhttp3/f0;

    .line 16
    invoke-virtual {p1}, Lokhttp3/f0;->L()J

    move-result-wide v0

    iput-wide v0, p0, Lokhttp3/f0$a;->k:J

    .line 17
    invoke-virtual {p1}, Lokhttp3/f0;->H()J

    move-result-wide v0

    iput-wide v0, p0, Lokhttp3/f0$a;->l:J

    .line 18
    invoke-virtual {p1}, Lokhttp3/f0;->l()Lokhttp3/internal/connection/c;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/f0$a;->m:Lokhttp3/internal/connection/c;

    return-void
.end method

.method private final e(Lokhttp3/f0;)V
    .locals 1

    if-eqz p1, :cond_2

    .line 1
    invoke-virtual {p1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "priorResponse.body != null"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_1
    return-void
.end method

.method private final f(Ljava/lang/String;Lokhttp3/f0;)V
    .locals 3

    if-eqz p2, :cond_8

    .line 1
    invoke-virtual {p2}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_7

    .line 2
    invoke-virtual {p2}, Lokhttp3/f0;->D()Lokhttp3/f0;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_6

    .line 3
    invoke-virtual {p2}, Lokhttp3/f0;->c()Lokhttp3/f0;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_5

    .line 4
    invoke-virtual {p2}, Lokhttp3/f0;->F()Lokhttp3/f0;

    move-result-object p2

    if-nez p2, :cond_3

    goto :goto_3

    :cond_3
    const/4 v1, 0x0

    :goto_3
    if-eqz v1, :cond_4

    goto :goto_4

    :cond_4
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".priorResponse != null"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 5
    :cond_5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".cacheResponse != null"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 6
    :cond_6
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".networkResponse != null"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 7
    :cond_7
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".body != null"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_8
    :goto_4
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/f0$a;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/f0$a;->f:Lokhttp3/w$a;

    invoke-virtual {v0, p1, p2}, Lokhttp3/w$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/w$a;

    return-object p0
.end method

.method public b(Lokhttp3/g0;)Lokhttp3/f0$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lokhttp3/f0$a;->g:Lokhttp3/g0;

    return-object p0
.end method

.method public c()Lokhttp3/f0;
    .locals 19

    move-object/from16 v0, p0

    .line 1
    iget v1, v0, Lokhttp3/f0$a;->c:I

    if-ltz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_4

    .line 2
    iget-object v3, v0, Lokhttp3/f0$a;->a:Lokhttp3/d0;

    if-eqz v3, :cond_3

    .line 3
    iget-object v4, v0, Lokhttp3/f0$a;->b:Lokhttp3/Protocol;

    if-eqz v4, :cond_2

    .line 4
    iget-object v5, v0, Lokhttp3/f0$a;->d:Ljava/lang/String;

    if-eqz v5, :cond_1

    .line 5
    iget v6, v0, Lokhttp3/f0$a;->c:I

    .line 6
    iget-object v7, v0, Lokhttp3/f0$a;->e:Lokhttp3/v;

    .line 7
    iget-object v1, v0, Lokhttp3/f0$a;->f:Lokhttp3/w$a;

    invoke-virtual {v1}, Lokhttp3/w$a;->d()Lokhttp3/w;

    move-result-object v8

    .line 8
    iget-object v9, v0, Lokhttp3/f0$a;->g:Lokhttp3/g0;

    .line 9
    iget-object v10, v0, Lokhttp3/f0$a;->h:Lokhttp3/f0;

    .line 10
    iget-object v11, v0, Lokhttp3/f0$a;->i:Lokhttp3/f0;

    .line 11
    iget-object v12, v0, Lokhttp3/f0$a;->j:Lokhttp3/f0;

    .line 12
    iget-wide v13, v0, Lokhttp3/f0$a;->k:J

    .line 13
    iget-wide v1, v0, Lokhttp3/f0$a;->l:J

    .line 14
    iget-object v15, v0, Lokhttp3/f0$a;->m:Lokhttp3/internal/connection/c;

    .line 15
    new-instance v18, Lokhttp3/f0;

    move-wide/from16 v16, v1

    move-object/from16 v2, v18

    move-object v1, v15

    move-wide/from16 v15, v16

    move-object/from16 v17, v1

    invoke-direct/range {v2 .. v17}, Lokhttp3/f0;-><init>(Lokhttp3/d0;Lokhttp3/Protocol;Ljava/lang/String;ILokhttp3/v;Lokhttp3/w;Lokhttp3/g0;Lokhttp3/f0;Lokhttp3/f0;Lokhttp3/f0;JJLokhttp3/internal/connection/c;)V

    return-object v18

    .line 16
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "message == null"

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 17
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "protocol == null"

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 18
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "request == null"

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 19
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "code < 0: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v0, Lokhttp3/f0$a;->c:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public d(Lokhttp3/f0;)Lokhttp3/f0$a;
    .locals 1

    const-string v0, "cacheResponse"

    .line 1
    invoke-direct {p0, v0, p1}, Lokhttp3/f0$a;->f(Ljava/lang/String;Lokhttp3/f0;)V

    .line 2
    iput-object p1, p0, Lokhttp3/f0$a;->i:Lokhttp3/f0;

    return-object p0
.end method

.method public g(I)Lokhttp3/f0$a;
    .locals 0

    .line 1
    iput p1, p0, Lokhttp3/f0$a;->c:I

    return-object p0
.end method

.method public final h()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/f0$a;->c:I

    return v0
.end method

.method public i(Lokhttp3/v;)Lokhttp3/f0$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lokhttp3/f0$a;->e:Lokhttp3/v;

    return-object p0
.end method

.method public j(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/f0$a;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/f0$a;->f:Lokhttp3/w$a;

    invoke-virtual {v0, p1, p2}, Lokhttp3/w$a;->h(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/w$a;

    return-object p0
.end method

.method public k(Lokhttp3/w;)Lokhttp3/f0$a;
    .locals 1

    const-string v0, "headers"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lokhttp3/w;->d()Lokhttp3/w$a;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/f0$a;->f:Lokhttp3/w$a;

    return-object p0
.end method

.method public final l(Lokhttp3/internal/connection/c;)V
    .locals 1

    const-string v0, "deferredTrailers"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lokhttp3/f0$a;->m:Lokhttp3/internal/connection/c;

    return-void
.end method

.method public m(Ljava/lang/String;)Lokhttp3/f0$a;
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lokhttp3/f0$a;->d:Ljava/lang/String;

    return-object p0
.end method

.method public n(Lokhttp3/f0;)Lokhttp3/f0$a;
    .locals 1

    const-string v0, "networkResponse"

    .line 1
    invoke-direct {p0, v0, p1}, Lokhttp3/f0$a;->f(Ljava/lang/String;Lokhttp3/f0;)V

    .line 2
    iput-object p1, p0, Lokhttp3/f0$a;->h:Lokhttp3/f0;

    return-object p0
.end method

.method public o(Lokhttp3/f0;)Lokhttp3/f0$a;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lokhttp3/f0$a;->e(Lokhttp3/f0;)V

    .line 2
    iput-object p1, p0, Lokhttp3/f0$a;->j:Lokhttp3/f0;

    return-object p0
.end method

.method public p(Lokhttp3/Protocol;)Lokhttp3/f0$a;
    .locals 1

    const-string v0, "protocol"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lokhttp3/f0$a;->b:Lokhttp3/Protocol;

    return-object p0
.end method

.method public q(J)Lokhttp3/f0$a;
    .locals 0

    .line 1
    iput-wide p1, p0, Lokhttp3/f0$a;->l:J

    return-object p0
.end method

.method public r(Lokhttp3/d0;)Lokhttp3/f0$a;
    .locals 1

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lokhttp3/f0$a;->a:Lokhttp3/d0;

    return-object p0
.end method

.method public s(J)Lokhttp3/f0$a;
    .locals 0

    .line 1
    iput-wide p1, p0, Lokhttp3/f0$a;->k:J

    return-object p0
.end method
