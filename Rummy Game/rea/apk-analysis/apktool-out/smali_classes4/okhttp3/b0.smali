.class public final Lokhttp3/b0;
.super Lokhttp3/e0;
.source "MultipartBody.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/b0$b;,
        Lokhttp3/b0$a;
    }
.end annotation


# static fields
.field public static final g:Lokhttp3/a0;

.field private static final h:[B

.field private static final i:[B

.field private static final j:[B


# instance fields
.field private final b:Lokhttp3/a0;

.field private c:J

.field private final d:Lf2/i;

.field private final e:Lokhttp3/a0;

.field private final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokhttp3/b0$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget-object v0, Lokhttp3/a0;->f:Lokhttp3/a0$a;

    const-string v1, "multipart/mixed"

    invoke-virtual {v0, v1}, Lokhttp3/a0$a;->a(Ljava/lang/String;)Lokhttp3/a0;

    move-result-object v0

    sput-object v0, Lokhttp3/b0;->g:Lokhttp3/a0;

    .line 2
    sget-object v0, Lokhttp3/a0;->f:Lokhttp3/a0$a;

    const-string v1, "multipart/alternative"

    invoke-virtual {v0, v1}, Lokhttp3/a0$a;->a(Ljava/lang/String;)Lokhttp3/a0;

    .line 3
    sget-object v0, Lokhttp3/a0;->f:Lokhttp3/a0$a;

    const-string v1, "multipart/digest"

    invoke-virtual {v0, v1}, Lokhttp3/a0$a;->a(Ljava/lang/String;)Lokhttp3/a0;

    .line 4
    sget-object v0, Lokhttp3/a0;->f:Lokhttp3/a0$a;

    const-string v1, "multipart/parallel"

    invoke-virtual {v0, v1}, Lokhttp3/a0$a;->a(Ljava/lang/String;)Lokhttp3/a0;

    .line 5
    sget-object v0, Lokhttp3/a0;->f:Lokhttp3/a0$a;

    const-string v1, "multipart/form-data"

    invoke-virtual {v0, v1}, Lokhttp3/a0$a;->a(Ljava/lang/String;)Lokhttp3/a0;

    const/4 v0, 0x2

    new-array v1, v0, [B

    const/16 v2, 0x3a

    int-to-byte v2, v2

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    const/16 v2, 0x20

    int-to-byte v2, v2

    const/4 v4, 0x1

    aput-byte v2, v1, v4

    .line 6
    sput-object v1, Lokhttp3/b0;->h:[B

    new-array v1, v0, [B

    const/16 v2, 0xd

    int-to-byte v2, v2

    aput-byte v2, v1, v3

    const/16 v2, 0xa

    int-to-byte v2, v2

    aput-byte v2, v1, v4

    .line 7
    sput-object v1, Lokhttp3/b0;->i:[B

    new-array v0, v0, [B

    const/16 v1, 0x2d

    int-to-byte v1, v1

    aput-byte v1, v0, v3

    aput-byte v1, v0, v4

    .line 8
    sput-object v0, Lokhttp3/b0;->j:[B

    return-void
.end method

.method public constructor <init>(Lf2/i;Lokhttp3/a0;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf2/i;",
            "Lokhttp3/a0;",
            "Ljava/util/List<",
            "Lokhttp3/b0$b;",
            ">;)V"
        }
    .end annotation

    const-string v0, "boundaryByteString"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "parts"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lokhttp3/e0;-><init>()V

    iput-object p1, p0, Lokhttp3/b0;->d:Lf2/i;

    iput-object p2, p0, Lokhttp3/b0;->e:Lokhttp3/a0;

    iput-object p3, p0, Lokhttp3/b0;->f:Ljava/util/List;

    .line 2
    sget-object p1, Lokhttp3/a0;->f:Lokhttp3/a0$a;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p3, p0, Lokhttp3/b0;->e:Lokhttp3/a0;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p3, "; boundary="

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lokhttp3/b0;->i()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lokhttp3/a0$a;->a(Ljava/lang/String;)Lokhttp3/a0;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/b0;->b:Lokhttp3/a0;

    const-wide/16 p1, -0x1

    .line 3
    iput-wide p1, p0, Lokhttp3/b0;->c:J

    return-void
.end method

.method private final j(Lf2/g;Z)J
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-eqz p2, :cond_0

    .line 1
    new-instance p1, Lf2/f;

    invoke-direct {p1}, Lf2/f;-><init>()V

    move-object v0, p1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lokhttp3/b0;->f:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    :goto_1
    if-ge v5, v1, :cond_6

    .line 3
    iget-object v6, p0, Lokhttp3/b0;->f:Ljava/util/List;

    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lokhttp3/b0$b;

    .line 4
    invoke-virtual {v6}, Lokhttp3/b0$b;->b()Lokhttp3/w;

    move-result-object v7

    .line 5
    invoke-virtual {v6}, Lokhttp3/b0$b;->a()Lokhttp3/e0;

    move-result-object v6

    .line 6
    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    sget-object v8, Lokhttp3/b0;->j:[B

    invoke-interface {p1, v8}, Lf2/g;->q0([B)Lf2/g;

    .line 7
    iget-object v8, p0, Lokhttp3/b0;->d:Lf2/i;

    invoke-interface {p1, v8}, Lf2/g;->s0(Lf2/i;)Lf2/g;

    .line 8
    sget-object v8, Lokhttp3/b0;->i:[B

    invoke-interface {p1, v8}, Lf2/g;->q0([B)Lf2/g;

    if-eqz v7, :cond_1

    .line 9
    invoke-virtual {v7}, Lokhttp3/w;->size()I

    move-result v8

    const/4 v9, 0x0

    :goto_2
    if-ge v9, v8, :cond_1

    .line 10
    invoke-virtual {v7, v9}, Lokhttp3/w;->b(I)Ljava/lang/String;

    move-result-object v10

    invoke-interface {p1, v10}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v10

    .line 11
    sget-object v11, Lokhttp3/b0;->h:[B

    invoke-interface {v10, v11}, Lf2/g;->q0([B)Lf2/g;

    move-result-object v10

    .line 12
    invoke-virtual {v7, v9}, Lokhttp3/w;->h(I)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v10, v11}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v10

    .line 13
    sget-object v11, Lokhttp3/b0;->i:[B

    invoke-interface {v10, v11}, Lf2/g;->q0([B)Lf2/g;

    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    .line 14
    :cond_1
    invoke-virtual {v6}, Lokhttp3/e0;->b()Lokhttp3/a0;

    move-result-object v7

    if-eqz v7, :cond_2

    const-string v8, "Content-Type: "

    .line 15
    invoke-interface {p1, v8}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v8

    .line 16
    invoke-virtual {v7}, Lokhttp3/a0;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v8, v7}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v7

    .line 17
    sget-object v8, Lokhttp3/b0;->i:[B

    invoke-interface {v7, v8}, Lf2/g;->q0([B)Lf2/g;

    .line 18
    :cond_2
    invoke-virtual {v6}, Lokhttp3/e0;->a()J

    move-result-wide v7

    const-wide/16 v9, -0x1

    cmp-long v11, v7, v9

    if-eqz v11, :cond_3

    const-string v9, "Content-Length: "

    .line 19
    invoke-interface {p1, v9}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v9

    .line 20
    invoke-interface {v9, v7, v8}, Lf2/g;->D0(J)Lf2/g;

    move-result-object v9

    .line 21
    sget-object v10, Lokhttp3/b0;->i:[B

    invoke-interface {v9, v10}, Lf2/g;->q0([B)Lf2/g;

    goto :goto_3

    :cond_3
    if-eqz p2, :cond_4

    .line 22
    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lf2/f;->a()V

    return-wide v9

    .line 23
    :cond_4
    :goto_3
    sget-object v9, Lokhttp3/b0;->i:[B

    invoke-interface {p1, v9}, Lf2/g;->q0([B)Lf2/g;

    if-eqz p2, :cond_5

    add-long/2addr v3, v7

    goto :goto_4

    .line 24
    :cond_5
    invoke-virtual {v6, p1}, Lokhttp3/e0;->h(Lf2/g;)V

    .line 25
    :goto_4
    sget-object v6, Lokhttp3/b0;->i:[B

    invoke-interface {p1, v6}, Lf2/g;->q0([B)Lf2/g;

    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_1

    .line 26
    :cond_6
    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    sget-object v1, Lokhttp3/b0;->j:[B

    invoke-interface {p1, v1}, Lf2/g;->q0([B)Lf2/g;

    .line 27
    iget-object v1, p0, Lokhttp3/b0;->d:Lf2/i;

    invoke-interface {p1, v1}, Lf2/g;->s0(Lf2/i;)Lf2/g;

    .line 28
    sget-object v1, Lokhttp3/b0;->j:[B

    invoke-interface {p1, v1}, Lf2/g;->q0([B)Lf2/g;

    .line 29
    sget-object v1, Lokhttp3/b0;->i:[B

    invoke-interface {p1, v1}, Lf2/g;->q0([B)Lf2/g;

    if-eqz p2, :cond_7

    .line 30
    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lf2/f;->J0()J

    move-result-wide p1

    add-long/2addr v3, p1

    .line 31
    invoke-virtual {v0}, Lf2/f;->a()V

    :cond_7
    return-wide v3
.end method


# virtual methods
.method public a()J
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lokhttp3/b0;->c:J

    const-wide/16 v2, -0x1

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    invoke-direct {p0, v0, v1}, Lokhttp3/b0;->j(Lf2/g;Z)J

    move-result-wide v0

    .line 3
    iput-wide v0, p0, Lokhttp3/b0;->c:J

    :cond_0
    return-wide v0
.end method

.method public b()Lokhttp3/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/b0;->b:Lokhttp3/a0;

    return-object v0
.end method

.method public h(Lf2/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lokhttp3/b0;->j(Lf2/g;Z)J

    return-void
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/b0;->d:Lf2/i;

    invoke-virtual {v0}, Lf2/i;->z()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
