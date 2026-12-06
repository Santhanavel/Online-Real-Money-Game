.class public final Lokhttp3/f0;
.super Ljava/lang/Object;
.source "Response.kt"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/f0$a;
    }
.end annotation


# instance fields
.field private a:Lokhttp3/e;

.field private final b:Lokhttp3/d0;

.field private final c:Lokhttp3/Protocol;

.field private final d:Ljava/lang/String;

.field private final e:I

.field private final f:Lokhttp3/v;

.field private final g:Lokhttp3/w;

.field private final h:Lokhttp3/g0;

.field private final i:Lokhttp3/f0;

.field private final j:Lokhttp3/f0;

.field private final k:Lokhttp3/f0;

.field private final l:J

.field private final m:J

.field private final n:Lokhttp3/internal/connection/c;


# direct methods
.method public constructor <init>(Lokhttp3/d0;Lokhttp3/Protocol;Ljava/lang/String;ILokhttp3/v;Lokhttp3/w;Lokhttp3/g0;Lokhttp3/f0;Lokhttp3/f0;Lokhttp3/f0;JJLokhttp3/internal/connection/c;)V
    .locals 6

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p6

    const-string v5, "request"

    invoke-static {p1, v5}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "protocol"

    invoke-static {p2, v5}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "message"

    invoke-static {p3, v5}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "headers"

    invoke-static {p6, v5}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lokhttp3/f0;->b:Lokhttp3/d0;

    iput-object v2, v0, Lokhttp3/f0;->c:Lokhttp3/Protocol;

    iput-object v3, v0, Lokhttp3/f0;->d:Ljava/lang/String;

    move v1, p4

    iput v1, v0, Lokhttp3/f0;->e:I

    move-object v1, p5

    iput-object v1, v0, Lokhttp3/f0;->f:Lokhttp3/v;

    iput-object v4, v0, Lokhttp3/f0;->g:Lokhttp3/w;

    move-object v1, p7

    iput-object v1, v0, Lokhttp3/f0;->h:Lokhttp3/g0;

    move-object v1, p8

    iput-object v1, v0, Lokhttp3/f0;->i:Lokhttp3/f0;

    move-object v1, p9

    iput-object v1, v0, Lokhttp3/f0;->j:Lokhttp3/f0;

    move-object/from16 v1, p10

    iput-object v1, v0, Lokhttp3/f0;->k:Lokhttp3/f0;

    move-wide/from16 v1, p11

    iput-wide v1, v0, Lokhttp3/f0;->l:J

    move-wide/from16 v1, p13

    iput-wide v1, v0, Lokhttp3/f0;->m:J

    move-object/from16 v1, p15

    iput-object v1, v0, Lokhttp3/f0;->n:Lokhttp3/internal/connection/c;

    return-void
.end method

.method public static synthetic w(Lokhttp3/f0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 1
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokhttp3/f0;->s(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final D()Lokhttp3/f0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->i:Lokhttp3/f0;

    return-object v0
.end method

.method public final E()Lokhttp3/f0$a;
    .locals 1

    .line 1
    new-instance v0, Lokhttp3/f0$a;

    invoke-direct {v0, p0}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    return-object v0
.end method

.method public final F()Lokhttp3/f0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->k:Lokhttp3/f0;

    return-object v0
.end method

.method public final G()Lokhttp3/Protocol;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->c:Lokhttp3/Protocol;

    return-object v0
.end method

.method public final H()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lokhttp3/f0;->m:J

    return-wide v0
.end method

.method public final J()Lokhttp3/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->b:Lokhttp3/d0;

    return-object v0
.end method

.method public final L()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lokhttp3/f0;->l:J

    return-wide v0
.end method

.method public final a()Lokhttp3/g0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->h:Lokhttp3/g0;

    return-object v0
.end method

.method public final b()Lokhttp3/e;
    .locals 2

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->a:Lokhttp3/e;

    if-nez v0, :cond_0

    .line 2
    sget-object v0, Lokhttp3/e;->n:Lokhttp3/e$b;

    iget-object v1, p0, Lokhttp3/f0;->g:Lokhttp3/w;

    invoke-virtual {v0, v1}, Lokhttp3/e$b;->b(Lokhttp3/w;)Lokhttp3/e;

    move-result-object v0

    .line 3
    iput-object v0, p0, Lokhttp3/f0;->a:Lokhttp3/e;

    :cond_0
    return-object v0
.end method

.method public final c()Lokhttp3/f0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->j:Lokhttp3/f0;

    return-object v0
.end method

.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->h:Lokhttp3/g0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lokhttp3/g0;->close()V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "response is not eligible for a body and must not be closed"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final f()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lokhttp3/i;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->g:Lokhttp3/w;

    .line 2
    iget v1, p0, Lokhttp3/f0;->e:I

    const/16 v2, 0x191

    if-eq v1, v2, :cond_1

    const/16 v2, 0x197

    if-eq v1, v2, :cond_0

    .line 3
    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_0
    const-string v1, "Proxy-Authenticate"

    goto :goto_0

    :cond_1
    const-string v1, "WWW-Authenticate"

    .line 4
    :goto_0
    invoke-static {v0, v1}, Lokhttp3/k0/g/e;->a(Lokhttp3/w;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final g()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/f0;->e:I

    return v0
.end method

.method public final l()Lokhttp3/internal/connection/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->n:Lokhttp3/internal/connection/c;

    return-object v0
.end method

.method public final m()Lokhttp3/v;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->f:Lokhttp3/v;

    return-object v0
.end method

.method public final p(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x2

    invoke-static {p0, p1, v0, v1, v0}, Lokhttp3/f0;->w(Lokhttp3/f0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final s(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->g:Lokhttp3/w;

    invoke-virtual {v0, p1}, Lokhttp3/w;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    move-object p2, p1

    :cond_0
    return-object p2
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Response{protocol="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lokhttp3/f0;->c:Lokhttp3/Protocol;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", code="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lokhttp3/f0;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", message="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lokhttp3/f0;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", url="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lokhttp3/f0;->b:Lokhttp3/d0;

    invoke-virtual {v1}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final x()Lokhttp3/w;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->g:Lokhttp3/w;

    return-object v0
.end method

.method public final y()Z
    .locals 2

    .line 1
    iget v0, p0, Lokhttp3/f0;->e:I

    const/16 v1, 0xc8

    if-le v1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/16 v1, 0x12b

    if-lt v1, v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x0

    :goto_1
    return v0
.end method

.method public final z()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/f0;->d:Ljava/lang/String;

    return-object v0
.end method
