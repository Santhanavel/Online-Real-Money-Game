.class public final Lokhttp3/k0/e/d;
.super Ljava/lang/Object;
.source "DiskLruCache.kt"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/io/Flushable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/k0/e/d$c;,
        Lokhttp3/k0/e/d$a;,
        Lokhttp3/k0/e/d$b;
    }
.end annotation


# static fields
.field public static final A:J = -0x1L

.field public static final B:Lkotlin/text/f;

.field public static final C:Ljava/lang/String;

.field public static final S:Ljava/lang/String;

.field public static final T:Ljava/lang/String;

.field public static final U:Ljava/lang/String;

.field public static final v:Ljava/lang/String; = "journal"

.field public static final w:Ljava/lang/String; = "journal.tmp"

.field public static final x:Ljava/lang/String; = "journal.bkp"

.field public static final y:Ljava/lang/String; = "libcore.io.DiskLruCache"

.field public static final z:Ljava/lang/String; = "1"


# instance fields
.field private a:J

.field private final b:Ljava/io/File;

.field private final c:Ljava/io/File;

.field private final d:Ljava/io/File;

.field private e:J

.field private f:Lf2/g;

.field private final g:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Lokhttp3/k0/e/d$b;",
            ">;"
        }
    .end annotation
.end field

.field private h:I

.field private i:Z

.field private j:Z

.field private k:Z

.field private l:Z

.field private m:Z

.field private n:Z

.field private o:J

.field private final p:Lokhttp3/k0/f/d;

.field private final q:Lokhttp3/k0/e/d$d;

.field private final r:Lokhttp3/k0/i/b;

.field private final s:Ljava/io/File;

.field private final t:I

.field private final u:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lkotlin/text/f;

    const-string v1, "[a-z0-9_-]{1,120}"

    invoke-direct {v0, v1}, Lkotlin/text/f;-><init>(Ljava/lang/String;)V

    sput-object v0, Lokhttp3/k0/e/d;->B:Lkotlin/text/f;

    const-string v0, "CLEAN"

    .line 2
    sput-object v0, Lokhttp3/k0/e/d;->C:Ljava/lang/String;

    const-string v0, "DIRTY"

    .line 3
    sput-object v0, Lokhttp3/k0/e/d;->S:Ljava/lang/String;

    const-string v0, "REMOVE"

    .line 4
    sput-object v0, Lokhttp3/k0/e/d;->T:Ljava/lang/String;

    const-string v0, "READ"

    .line 5
    sput-object v0, Lokhttp3/k0/e/d;->U:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lokhttp3/k0/i/b;Ljava/io/File;IIJLokhttp3/k0/f/e;)V
    .locals 2

    const-string v0, "fileSystem"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "directory"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "taskRunner"

    invoke-static {p7, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iput-object p2, p0, Lokhttp3/k0/e/d;->s:Ljava/io/File;

    iput p3, p0, Lokhttp3/k0/e/d;->t:I

    iput p4, p0, Lokhttp3/k0/e/d;->u:I

    .line 2
    iput-wide p5, p0, Lokhttp3/k0/e/d;->a:J

    .line 3
    new-instance p1, Ljava/util/LinkedHashMap;

    const/4 p2, 0x0

    const/high16 p3, 0x3f400000    # 0.75f

    const/4 p4, 0x1

    invoke-direct {p1, p2, p3, p4}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    iput-object p1, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    .line 4
    invoke-virtual {p7}, Lokhttp3/k0/f/e;->i()Lokhttp3/k0/f/d;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/k0/e/d;->p:Lokhttp3/k0/f/d;

    .line 5
    new-instance p1, Lokhttp3/k0/e/d$d;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object p7, Lokhttp3/k0/c;->h:Ljava/lang/String;

    invoke-virtual {p3, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p7, " Cache"

    invoke-virtual {p3, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p1, p0, p3}, Lokhttp3/k0/e/d$d;-><init>(Lokhttp3/k0/e/d;Ljava/lang/String;)V

    iput-object p1, p0, Lokhttp3/k0/e/d;->q:Lokhttp3/k0/e/d$d;

    const-wide/16 v0, 0x0

    cmp-long p1, p5, v0

    if-lez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_3

    .line 6
    iget p1, p0, Lokhttp3/k0/e/d;->u:I

    if-lez p1, :cond_1

    const/4 p2, 0x1

    :cond_1
    if-eqz p2, :cond_2

    .line 7
    new-instance p1, Ljava/io/File;

    iget-object p2, p0, Lokhttp3/k0/e/d;->s:Ljava/io/File;

    sget-object p3, Lokhttp3/k0/e/d;->v:Ljava/lang/String;

    invoke-direct {p1, p2, p3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object p1, p0, Lokhttp3/k0/e/d;->b:Ljava/io/File;

    .line 8
    new-instance p1, Ljava/io/File;

    iget-object p2, p0, Lokhttp3/k0/e/d;->s:Ljava/io/File;

    sget-object p3, Lokhttp3/k0/e/d;->w:Ljava/lang/String;

    invoke-direct {p1, p2, p3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object p1, p0, Lokhttp3/k0/e/d;->c:Ljava/io/File;

    .line 9
    new-instance p1, Ljava/io/File;

    iget-object p2, p0, Lokhttp3/k0/e/d;->s:Ljava/io/File;

    sget-object p3, Lokhttp3/k0/e/d;->x:Ljava/lang/String;

    invoke-direct {p1, p2, p3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object p1, p0, Lokhttp3/k0/e/d;->d:Ljava/io/File;

    return-void

    .line 10
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "valueCount <= 0"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "maxSize <= 0"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final L()Z
    .locals 2

    .line 1
    iget v0, p0, Lokhttp3/k0/e/d;->h:I

    const/16 v1, 0x7d0

    if-lt v0, v1, :cond_0

    iget-object v1, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->size()I

    move-result v1

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private final N()Lf2/g;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->b:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->g(Ljava/io/File;)Lf2/a0;

    move-result-object v0

    .line 2
    new-instance v1, Lokhttp3/k0/e/e;

    new-instance v2, Lokhttp3/k0/e/d$e;

    invoke-direct {v2, p0}, Lokhttp3/k0/e/d$e;-><init>(Lokhttp3/k0/e/d;)V

    invoke-direct {v1, v0, v2}, Lokhttp3/k0/e/e;-><init>(Lf2/a0;Lkotlin/u/c/l;)V

    .line 3
    invoke-static {v1}, Lf2/q;->c(Lf2/a0;)Lf2/g;

    move-result-object v0

    return-object v0
.end method

.method private final T()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->c:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->f(Ljava/io/File;)V

    .line 2
    iget-object v0, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    .line 3
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 4
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    const-string v2, "i.next()"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lokhttp3/k0/e/d$b;

    .line 5
    invoke-virtual {v1}, Lokhttp3/k0/e/d$b;->b()Lokhttp3/k0/e/d$a;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    .line 6
    iget v2, p0, Lokhttp3/k0/e/d;->u:I

    :goto_1
    if-ge v3, v2, :cond_0

    .line 7
    iget-wide v4, p0, Lokhttp3/k0/e/d;->e:J

    invoke-virtual {v1}, Lokhttp3/k0/e/d$b;->e()[J

    move-result-object v6

    aget-wide v7, v6, v3

    add-long/2addr v4, v7

    iput-wide v4, p0, Lokhttp3/k0/e/d;->e:J

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v1, v2}, Lokhttp3/k0/e/d$b;->l(Lokhttp3/k0/e/d$a;)V

    .line 9
    iget v2, p0, Lokhttp3/k0/e/d;->u:I

    :goto_2
    if-ge v3, v2, :cond_2

    .line 10
    iget-object v4, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    invoke-virtual {v1}, Lokhttp3/k0/e/d$b;->a()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/io/File;

    invoke-interface {v4, v5}, Lokhttp3/k0/i/b;->f(Ljava/io/File;)V

    .line 11
    iget-object v4, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    invoke-virtual {v1}, Lokhttp3/k0/e/d$b;->c()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/io/File;

    invoke-interface {v4, v5}, Lokhttp3/k0/i/b;->f(Ljava/io/File;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    .line 12
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_3
    return-void
.end method

.method private final W()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, ", "

    .line 1
    iget-object v1, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v2, p0, Lokhttp3/k0/e/d;->b:Ljava/io/File;

    invoke-interface {v1, v2}, Lokhttp3/k0/i/b;->a(Ljava/io/File;)Lf2/c0;

    move-result-object v1

    invoke-static {v1}, Lf2/q;->d(Lf2/c0;)Lf2/h;

    move-result-object v1

    .line 2
    :try_start_0
    invoke-interface {v1}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v2

    .line 3
    invoke-interface {v1}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v3

    .line 4
    invoke-interface {v1}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v4

    .line 5
    invoke-interface {v1}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v5

    .line 6
    invoke-interface {v1}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v6

    .line 7
    sget-object v7, Lokhttp3/k0/e/d;->y:Ljava/lang/String;

    invoke-static {v7, v2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    const/4 v8, 0x1

    xor-int/2addr v7, v8

    if-nez v7, :cond_2

    sget-object v7, Lokhttp3/k0/e/d;->z:Ljava/lang/String;

    invoke-static {v7, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    xor-int/2addr v7, v8

    if-nez v7, :cond_2

    .line 8
    iget v7, p0, Lokhttp3/k0/e/d;->t:I

    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v4}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    xor-int/2addr v4, v8

    if-nez v4, :cond_2

    .line 9
    iget v4, p0, Lokhttp3/k0/e/d;->u:I

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    xor-int/2addr v4, v8

    if-nez v4, :cond_2

    .line 10
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v7, 0x0

    if-lez v4, :cond_0

    goto :goto_0

    :cond_0
    const/4 v8, 0x0

    :goto_0
    if-nez v8, :cond_2

    .line 11
    :goto_1
    :try_start_1
    invoke-interface {v1}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lokhttp3/k0/e/d;->Y(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    .line 12
    :catch_0
    :try_start_2
    iget-object v0, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->size()I

    move-result v0

    sub-int/2addr v7, v0

    iput v7, p0, Lokhttp3/k0/e/d;->h:I

    .line 13
    invoke-interface {v1}, Lf2/h;->I()Z

    move-result v0

    if-nez v0, :cond_1

    .line 14
    invoke-virtual {p0}, Lokhttp3/k0/e/d;->a0()V

    goto :goto_2

    .line 15
    :cond_1
    invoke-direct {p0}, Lokhttp3/k0/e/d;->N()Lf2/g;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    .line 16
    :goto_2
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 v0, 0x0

    .line 17
    invoke-static {v1, v0}, Lkotlin/io/a;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-void

    .line 18
    :cond_2
    :try_start_3
    new-instance v4, Ljava/io/IOException;

    .line 19
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "unexpected journal header: ["

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x5d

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 20
    invoke-direct {v4, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catchall_0
    move-exception v0

    .line 21
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v2

    invoke-static {v1, v0}, Lkotlin/io/a;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
.end method

.method private final Y(Ljava/lang/String;)V
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    const/16 v2, 0x20

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x6

    const/4 v6, 0x0

    move-object/from16 v1, p1

    .line 1
    invoke-static/range {v1 .. v6}, Lkotlin/text/g;->Q(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    move-result v8

    const-string v9, "unexpected journal line: "

    const/4 v10, -0x1

    if-eq v8, v10, :cond_9

    add-int/lit8 v11, v8, 0x1

    const/16 v2, 0x20

    const/4 v4, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x0

    move-object/from16 v1, p1

    move v3, v11

    .line 2
    invoke-static/range {v1 .. v6}, Lkotlin/text/g;->Q(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    move-result v1

    const-string v2, "(this as java.lang.String).substring(startIndex)"

    const-string v3, "null cannot be cast to non-null type java.lang.String"

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-ne v1, v10, :cond_1

    if-eqz v7, :cond_0

    .line 3
    invoke-virtual {v7, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v11

    invoke-static {v11, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v12, Lokhttp3/k0/e/d;->T:Ljava/lang/String;

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v12

    if-ne v8, v12, :cond_2

    sget-object v12, Lokhttp3/k0/e/d;->T:Ljava/lang/String;

    invoke-static {v7, v12, v6, v4, v5}, Lkotlin/text/g;->B(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_2

    .line 5
    iget-object v1, v0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, v11}, Ljava/util/LinkedHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 6
    :cond_0
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    if-eqz v7, :cond_8

    .line 7
    invoke-virtual {v7, v11, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v11

    const-string v12, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"

    invoke-static {v11, v12}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    :cond_2
    iget-object v12, v0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v12, v11}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lokhttp3/k0/e/d$b;

    if-nez v12, :cond_3

    .line 9
    new-instance v12, Lokhttp3/k0/e/d$b;

    invoke-direct {v12, v0, v11}, Lokhttp3/k0/e/d$b;-><init>(Lokhttp3/k0/e/d;Ljava/lang/String;)V

    .line 10
    iget-object v13, v0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-interface {v13, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    if-eq v1, v10, :cond_5

    .line 11
    sget-object v11, Lokhttp3/k0/e/d;->C:Ljava/lang/String;

    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v11

    if-ne v8, v11, :cond_5

    sget-object v11, Lokhttp3/k0/e/d;->C:Ljava/lang/String;

    invoke-static {v7, v11, v6, v4, v5}, Lkotlin/text/g;->B(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_5

    const/4 v4, 0x1

    add-int/2addr v1, v4

    if-eqz v7, :cond_4

    .line 12
    invoke-virtual {v7, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v14, v4, [C

    const/16 v1, 0x20

    aput-char v1, v14, v6

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x6

    const/16 v18, 0x0

    .line 13
    invoke-static/range {v13 .. v18}, Lkotlin/text/g;->n0(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 14
    invoke-virtual {v12, v4}, Lokhttp3/k0/e/d$b;->o(Z)V

    .line 15
    invoke-virtual {v12, v5}, Lokhttp3/k0/e/d$b;->l(Lokhttp3/k0/e/d$a;)V

    .line 16
    invoke-virtual {v12, v1}, Lokhttp3/k0/e/d$b;->m(Ljava/util/List;)V

    goto :goto_0

    .line 17
    :cond_4
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_5
    if-ne v1, v10, :cond_6

    .line 18
    sget-object v2, Lokhttp3/k0/e/d;->S:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-ne v8, v2, :cond_6

    sget-object v2, Lokhttp3/k0/e/d;->S:Ljava/lang/String;

    invoke-static {v7, v2, v6, v4, v5}, Lkotlin/text/g;->B(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    .line 19
    new-instance v1, Lokhttp3/k0/e/d$a;

    invoke-direct {v1, v0, v12}, Lokhttp3/k0/e/d$a;-><init>(Lokhttp3/k0/e/d;Lokhttp3/k0/e/d$b;)V

    invoke-virtual {v12, v1}, Lokhttp3/k0/e/d$b;->l(Lokhttp3/k0/e/d$a;)V

    goto :goto_0

    :cond_6
    if-ne v1, v10, :cond_7

    .line 20
    sget-object v1, Lokhttp3/k0/e/d;->U:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-ne v8, v1, :cond_7

    sget-object v1, Lokhttp3/k0/e/d;->U:Ljava/lang/String;

    invoke-static {v7, v1, v6, v4, v5}, Lkotlin/text/g;->B(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    :goto_0
    return-void

    .line 21
    :cond_7
    new-instance v1, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 22
    :cond_8
    new-instance v1, Ljava/lang/NullPointerException;

    invoke-direct {v1, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 23
    :cond_9
    new-instance v1, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public static final synthetic a(Lokhttp3/k0/e/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lokhttp3/k0/e/d;->j:Z

    return p0
.end method

.method public static final synthetic b(Lokhttp3/k0/e/d;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lokhttp3/k0/e/d;->k:Z

    return p0
.end method

.method public static final synthetic c(Lokhttp3/k0/e/d;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lokhttp3/k0/e/d;->L()Z

    move-result p0

    return p0
.end method

.method public static final synthetic f(Lokhttp3/k0/e/d;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lokhttp3/k0/e/d;->i:Z

    return-void
.end method

.method public static final synthetic g(Lokhttp3/k0/e/d;Lf2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    return-void
.end method

.method public static final synthetic l(Lokhttp3/k0/e/d;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lokhttp3/k0/e/d;->n:Z

    return-void
.end method

.method public static final synthetic m(Lokhttp3/k0/e/d;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lokhttp3/k0/e/d;->m:Z

    return-void
.end method

.method private final m0()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lokhttp3/k0/e/d$b;

    .line 2
    invoke-virtual {v1}, Lokhttp3/k0/e/d$b;->i()Z

    move-result v2

    if-nez v2, :cond_0

    const-string v0, "toEvict"

    .line 3
    invoke-static {v1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Lokhttp3/k0/e/d;->j0(Lokhttp3/k0/e/d$b;)Z

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static final synthetic p(Lokhttp3/k0/e/d;I)V
    .locals 0

    .line 1
    iput p1, p0, Lokhttp3/k0/e/d;->h:I

    return-void
.end method

.method private final declared-synchronized s()V
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/k0/e/d;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    .line 2
    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    const-string v0, "cache is closed"

    .line 3
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private final x0(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lokhttp3/k0/e/d;->B:Lkotlin/text/f;

    invoke-virtual {v0, p1}, Lkotlin/text/f;->a(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "keys must match regex [a-z0-9_-]{1,120}: \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x22

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static synthetic z(Lokhttp3/k0/e/d;Ljava/lang/String;JILjava/lang/Object;)Lokhttp3/k0/e/d$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    .line 1
    sget-wide p2, Lokhttp3/k0/e/d;->A:J

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lokhttp3/k0/e/d;->y(Ljava/lang/String;J)Lokhttp3/k0/e/d$a;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final declared-synchronized D(Ljava/lang/String;)Lokhttp3/k0/e/d$c;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lokhttp3/k0/e/d;->J()V

    .line 2
    invoke-direct {p0}, Lokhttp3/k0/e/d;->s()V

    .line 3
    invoke-direct {p0, p1}, Lokhttp3/k0/e/d;->x0(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lokhttp3/k0/e/d$b;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    const-string v2, "lruEntries[key] ?: return null"

    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->r()Lokhttp3/k0/e/d$c;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 6
    iget v1, p0, Lokhttp3/k0/e/d;->h:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lokhttp3/k0/e/d;->h:I

    .line 7
    iget-object v1, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    sget-object v2, Lokhttp3/k0/e/d;->U:Ljava/lang/String;

    invoke-interface {v1, v2}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v1

    const/16 v2, 0x20

    .line 8
    invoke-interface {v1, v2}, Lf2/g;->K(I)Lf2/g;

    move-result-object v1

    .line 9
    invoke-interface {v1, p1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object p1

    const/16 v1, 0xa

    .line 10
    invoke-interface {p1, v1}, Lf2/g;->K(I)Lf2/g;

    .line 11
    invoke-direct {p0}, Lokhttp3/k0/e/d;->L()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 12
    iget-object v1, p0, Lokhttp3/k0/e/d;->p:Lokhttp3/k0/f/d;

    iget-object v2, p0, Lokhttp3/k0/e/d;->q:Lokhttp3/k0/e/d$d;

    const-wide/16 v3, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lokhttp3/k0/f/d;->j(Lokhttp3/k0/f/d;Lokhttp3/k0/f/a;JILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    :cond_0
    monitor-exit p0

    return-object v0

    .line 14
    :cond_1
    monitor-exit p0

    return-object v1

    .line 15
    :cond_2
    monitor-exit p0

    return-object v1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final E()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lokhttp3/k0/e/d;->l:Z

    return v0
.end method

.method public final F()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/d;->s:Ljava/io/File;

    return-object v0
.end method

.method public final G()Lokhttp3/k0/i/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    return-object v0
.end method

.method public final H()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/k0/e/d;->u:I

    return v0
.end method

.method public final declared-synchronized J()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    sget-boolean v0, Lokhttp3/k0/c;->g:Z

    if-eqz v0, :cond_1

    invoke-static {p0}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Thread "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    const-string v3, "Thread.currentThread()"

    invoke-static {v2, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " MUST hold lock on "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    .line 3
    :cond_1
    :goto_0
    iget-boolean v0, p0, Lokhttp3/k0/e/d;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_2

    .line 4
    monitor-exit p0

    return-void

    .line 5
    :cond_2
    :try_start_1
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->d:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->d(Ljava/io/File;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 6
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->b:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->d(Ljava/io/File;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 7
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->d:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->f(Ljava/io/File;)V

    goto :goto_1

    .line 8
    :cond_3
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->d:Ljava/io/File;

    iget-object v2, p0, Lokhttp3/k0/e/d;->b:Ljava/io/File;

    invoke-interface {v0, v1, v2}, Lokhttp3/k0/i/b;->e(Ljava/io/File;Ljava/io/File;)V

    .line 9
    :cond_4
    :goto_1
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->d:Ljava/io/File;

    invoke-static {v0, v1}, Lokhttp3/k0/c;->C(Lokhttp3/k0/i/b;Ljava/io/File;)Z

    move-result v0

    iput-boolean v0, p0, Lokhttp3/k0/e/d;->j:Z

    .line 10
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->b:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->d(Ljava/io/File;)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v1, 0x1

    if-eqz v0, :cond_5

    .line 11
    :try_start_2
    invoke-direct {p0}, Lokhttp3/k0/e/d;->W()V

    .line 12
    invoke-direct {p0}, Lokhttp3/k0/e/d;->T()V

    .line 13
    iput-boolean v1, p0, Lokhttp3/k0/e/d;->k:Z
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 14
    monitor-exit p0

    return-void

    :catch_0
    move-exception v0

    .line 15
    :try_start_3
    sget-object v2, Lokhttp3/k0/j/h;->c:Lokhttp3/k0/j/h$a;

    invoke-virtual {v2}, Lokhttp3/k0/j/h$a;->g()Lokhttp3/k0/j/h;

    move-result-object v2

    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "DiskLruCache "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Lokhttp3/k0/e/d;->s:Ljava/io/File;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " is corrupt: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ", removing"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x5

    .line 17
    invoke-virtual {v2, v3, v4, v0}, Lokhttp3/k0/j/h;->k(Ljava/lang/String;ILjava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    const/4 v0, 0x0

    .line 18
    :try_start_4
    invoke-virtual {p0}, Lokhttp3/k0/e/d;->x()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 19
    :try_start_5
    iput-boolean v0, p0, Lokhttp3/k0/e/d;->l:Z

    goto :goto_2

    :catchall_0
    move-exception v1

    iput-boolean v0, p0, Lokhttp3/k0/e/d;->l:Z

    throw v1

    .line 20
    :cond_5
    :goto_2
    invoke-virtual {p0}, Lokhttp3/k0/e/d;->a0()V

    .line 21
    iput-boolean v1, p0, Lokhttp3/k0/e/d;->k:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 22
    monitor-exit p0

    return-void

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized a0()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lf2/a0;->close()V

    .line 2
    :cond_0
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->c:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->b(Ljava/io/File;)Lf2/a0;

    move-result-object v0

    invoke-static {v0}, Lf2/q;->c(Lf2/a0;)Lf2/g;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    const/4 v1, 0x0

    .line 3
    :try_start_1
    sget-object v2, Lokhttp3/k0/e/d;->y:Ljava/lang/String;

    invoke-interface {v0, v2}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v2

    const/16 v3, 0xa

    invoke-interface {v2, v3}, Lf2/g;->K(I)Lf2/g;

    .line 4
    sget-object v2, Lokhttp3/k0/e/d;->z:Ljava/lang/String;

    invoke-interface {v0, v2}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v2

    invoke-interface {v2, v3}, Lf2/g;->K(I)Lf2/g;

    .line 5
    iget v2, p0, Lokhttp3/k0/e/d;->t:I

    int-to-long v4, v2

    invoke-interface {v0, v4, v5}, Lf2/g;->D0(J)Lf2/g;

    move-result-object v2

    invoke-interface {v2, v3}, Lf2/g;->K(I)Lf2/g;

    .line 6
    iget v2, p0, Lokhttp3/k0/e/d;->u:I

    int-to-long v4, v2

    invoke-interface {v0, v4, v5}, Lf2/g;->D0(J)Lf2/g;

    move-result-object v2

    invoke-interface {v2, v3}, Lf2/g;->K(I)Lf2/g;

    .line 7
    invoke-interface {v0, v3}, Lf2/g;->K(I)Lf2/g;

    .line 8
    iget-object v2, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lokhttp3/k0/e/d$b;

    .line 9
    invoke-virtual {v4}, Lokhttp3/k0/e/d$b;->b()Lokhttp3/k0/e/d$a;

    move-result-object v5

    const/16 v6, 0x20

    if-eqz v5, :cond_1

    .line 10
    sget-object v5, Lokhttp3/k0/e/d;->S:Ljava/lang/String;

    invoke-interface {v0, v5}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v5

    invoke-interface {v5, v6}, Lf2/g;->K(I)Lf2/g;

    .line 11
    invoke-virtual {v4}, Lokhttp3/k0/e/d$b;->d()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v4}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 12
    invoke-interface {v0, v3}, Lf2/g;->K(I)Lf2/g;

    goto :goto_0

    .line 13
    :cond_1
    sget-object v5, Lokhttp3/k0/e/d;->C:Ljava/lang/String;

    invoke-interface {v0, v5}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v5

    invoke-interface {v5, v6}, Lf2/g;->K(I)Lf2/g;

    .line 14
    invoke-virtual {v4}, Lokhttp3/k0/e/d$b;->d()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v5}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 15
    invoke-virtual {v4, v0}, Lokhttp3/k0/e/d$b;->s(Lf2/g;)V

    .line 16
    invoke-interface {v0, v3}, Lf2/g;->K(I)Lf2/g;

    goto :goto_0

    .line 17
    :cond_2
    sget-object v2, Lkotlin/q;->a:Lkotlin/q;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    :try_start_2
    invoke-static {v0, v1}, Lkotlin/io/a;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 19
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->b:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->d(Ljava/io/File;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 20
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->b:Ljava/io/File;

    iget-object v2, p0, Lokhttp3/k0/e/d;->d:Ljava/io/File;

    invoke-interface {v0, v1, v2}, Lokhttp3/k0/i/b;->e(Ljava/io/File;Ljava/io/File;)V

    .line 21
    :cond_3
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->c:Ljava/io/File;

    iget-object v2, p0, Lokhttp3/k0/e/d;->b:Ljava/io/File;

    invoke-interface {v0, v1, v2}, Lokhttp3/k0/i/b;->e(Ljava/io/File;Ljava/io/File;)V

    .line 22
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->d:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->f(Ljava/io/File;)V

    .line 23
    invoke-direct {p0}, Lokhttp3/k0/e/d;->N()Lf2/g;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    const/4 v0, 0x0

    .line 24
    iput-boolean v0, p0, Lokhttp3/k0/e/d;->i:Z

    .line 25
    iput-boolean v0, p0, Lokhttp3/k0/e/d;->n:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 26
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v1

    .line 27
    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v2

    :try_start_4
    invoke-static {v0, v1}, Lkotlin/io/a;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized close()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/k0/e/d;->k:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lokhttp3/k0/e/d;->l:Z

    if-eqz v0, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    iget-object v0, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    const-string v2, "lruEntries.values"

    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x0

    new-array v3, v2, [Lokhttp3/k0/e/d$b;

    .line 3
    invoke-interface {v0, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_3

    check-cast v0, [Lokhttp3/k0/e/d$b;

    array-length v3, v0

    :goto_0
    if-ge v2, v3, :cond_2

    .line 4
    aget-object v4, v0, v2

    .line 5
    invoke-virtual {v4}, Lokhttp3/k0/e/d$b;->b()Lokhttp3/k0/e/d$a;

    move-result-object v5

    if-eqz v5, :cond_1

    .line 6
    invoke-virtual {v4}, Lokhttp3/k0/e/d$b;->b()Lokhttp3/k0/e/d$a;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Lokhttp3/k0/e/d$a;->c()V

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 7
    :cond_2
    invoke-virtual {p0}, Lokhttp3/k0/e/d;->r0()V

    .line 8
    iget-object v0, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-interface {v0}, Lf2/a0;->close()V

    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    .line 10
    iput-boolean v1, p0, Lokhttp3/k0/e/d;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    monitor-exit p0

    return-void

    .line 12
    :cond_3
    :try_start_1
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "null cannot be cast to non-null type kotlin.Array<T>"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 13
    :cond_4
    :goto_1
    iput-boolean v1, p0, Lokhttp3/k0/e/d;->l:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized flush()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/k0/e/d;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    monitor-exit p0

    return-void

    .line 2
    :cond_0
    :try_start_1
    invoke-direct {p0}, Lokhttp3/k0/e/d;->s()V

    .line 3
    invoke-virtual {p0}, Lokhttp3/k0/e/d;->r0()V

    .line 4
    iget-object v0, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-interface {v0}, Lf2/g;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 5
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized i0(Ljava/lang/String;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lokhttp3/k0/e/d;->J()V

    .line 2
    invoke-direct {p0}, Lokhttp3/k0/e/d;->s()V

    .line 3
    invoke-direct {p0, p1}, Lokhttp3/k0/e/d;->x0(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lokhttp3/k0/e/d$b;

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    const-string v1, "lruEntries[key] ?: return false"

    invoke-static {p1, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p0, p1}, Lokhttp3/k0/e/d;->j0(Lokhttp3/k0/e/d$b;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 6
    iget-wide v1, p0, Lokhttp3/k0/e/d;->e:J

    iget-wide v3, p0, Lokhttp3/k0/e/d;->a:J

    cmp-long v5, v1, v3

    if-gtz v5, :cond_0

    iput-boolean v0, p0, Lokhttp3/k0/e/d;->m:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    :cond_0
    monitor-exit p0

    return p1

    .line 8
    :cond_1
    monitor-exit p0

    return v0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final j0(Lokhttp3/k0/e/d$b;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "entry"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Lokhttp3/k0/e/d;->j:Z

    const/16 v1, 0xa

    const/16 v2, 0x20

    const/4 v3, 0x1

    if-nez v0, :cond_2

    .line 2
    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->f()I

    move-result v0

    if-lez v0, :cond_0

    .line 3
    iget-object v0, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    if-eqz v0, :cond_0

    .line 4
    sget-object v4, Lokhttp3/k0/e/d;->S:Ljava/lang/String;

    invoke-interface {v0, v4}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 5
    invoke-interface {v0, v2}, Lf2/g;->K(I)Lf2/g;

    .line 6
    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->d()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v4}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 7
    invoke-interface {v0, v1}, Lf2/g;->K(I)Lf2/g;

    .line 8
    invoke-interface {v0}, Lf2/g;->flush()V

    .line 9
    :cond_0
    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->f()I

    move-result v0

    if-gtz v0, :cond_1

    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->b()Lokhttp3/k0/e/d$a;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 10
    :cond_1
    invoke-virtual {p1, v3}, Lokhttp3/k0/e/d$b;->q(Z)V

    return v3

    .line 11
    :cond_2
    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->b()Lokhttp3/k0/e/d$a;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lokhttp3/k0/e/d$a;->c()V

    :cond_3
    const/4 v0, 0x0

    .line 12
    iget v4, p0, Lokhttp3/k0/e/d;->u:I

    :goto_0
    if-ge v0, v4, :cond_4

    .line 13
    iget-object v5, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->a()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/io/File;

    invoke-interface {v5, v6}, Lokhttp3/k0/i/b;->f(Ljava/io/File;)V

    .line 14
    iget-wide v5, p0, Lokhttp3/k0/e/d;->e:J

    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->e()[J

    move-result-object v7

    aget-wide v8, v7, v0

    sub-long/2addr v5, v8

    iput-wide v5, p0, Lokhttp3/k0/e/d;->e:J

    .line 15
    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->e()[J

    move-result-object v5

    const-wide/16 v6, 0x0

    aput-wide v6, v5, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 16
    :cond_4
    iget v0, p0, Lokhttp3/k0/e/d;->h:I

    add-int/2addr v0, v3

    iput v0, p0, Lokhttp3/k0/e/d;->h:I

    .line 17
    iget-object v0, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    if-eqz v0, :cond_5

    .line 18
    sget-object v4, Lokhttp3/k0/e/d;->T:Ljava/lang/String;

    invoke-interface {v0, v4}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 19
    invoke-interface {v0, v2}, Lf2/g;->K(I)Lf2/g;

    .line 20
    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->d()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 21
    invoke-interface {v0, v1}, Lf2/g;->K(I)Lf2/g;

    .line 22
    :cond_5
    iget-object v0, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {p1}, Lokhttp3/k0/e/d$b;->d()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    invoke-direct {p0}, Lokhttp3/k0/e/d;->L()Z

    move-result p1

    if-eqz p1, :cond_6

    .line 24
    iget-object v4, p0, Lokhttp3/k0/e/d;->p:Lokhttp3/k0/f/d;

    iget-object v5, p0, Lokhttp3/k0/e/d;->q:Lokhttp3/k0/e/d$d;

    const-wide/16 v6, 0x0

    const/4 v8, 0x2

    const/4 v9, 0x0

    invoke-static/range {v4 .. v9}, Lokhttp3/k0/f/d;->j(Lokhttp3/k0/f/d;Lokhttp3/k0/f/a;JILjava/lang/Object;)V

    :cond_6
    return v3
.end method

.method public final r0()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    iget-wide v0, p0, Lokhttp3/k0/e/d;->e:J

    iget-wide v2, p0, Lokhttp3/k0/e/d;->a:J

    cmp-long v4, v0, v2

    if-lez v4, :cond_1

    .line 2
    invoke-direct {p0}, Lokhttp3/k0/e/d;->m0()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_1
    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lokhttp3/k0/e/d;->m:Z

    return-void
.end method

.method public final declared-synchronized w(Lokhttp3/k0/e/d$a;Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    const-string v0, "editor"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lokhttp3/k0/e/d$a;->d()Lokhttp3/k0/e/d$b;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->b()Lokhttp3/k0/e/d$a;

    move-result-object v1

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    const/4 v1, 0x0

    if-eqz p2, :cond_2

    .line 3
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->g()Z

    move-result v2

    if-nez v2, :cond_2

    .line 4
    iget v2, p0, Lokhttp3/k0/e/d;->u:I

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_2

    .line 5
    invoke-virtual {p1}, Lokhttp3/k0/e/d$a;->e()[Z

    move-result-object v4

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    aget-boolean v4, v4, v3

    if-eqz v4, :cond_1

    .line 6
    iget-object v4, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->c()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/io/File;

    invoke-interface {v4, v5}, Lokhttp3/k0/i/b;->d(Ljava/io/File;)Z

    move-result v4

    if-nez v4, :cond_0

    .line 7
    invoke-virtual {p1}, Lokhttp3/k0/e/d$a;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    return-void

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 9
    :cond_1
    :try_start_1
    invoke-virtual {p1}, Lokhttp3/k0/e/d$a;->a()V

    .line 10
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "Newly created entry didn\'t create value for index "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_2
    iget p1, p0, Lokhttp3/k0/e/d;->u:I

    :goto_1
    if-ge v1, p1, :cond_5

    .line 12
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->c()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/io/File;

    if-eqz p2, :cond_3

    .line 13
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->i()Z

    move-result v3

    if-nez v3, :cond_3

    .line 14
    iget-object v3, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    invoke-interface {v3, v2}, Lokhttp3/k0/i/b;->d(Ljava/io/File;)Z

    move-result v3

    if-eqz v3, :cond_4

    .line 15
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->a()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/io/File;

    .line 16
    iget-object v4, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    invoke-interface {v4, v2, v3}, Lokhttp3/k0/i/b;->e(Ljava/io/File;Ljava/io/File;)V

    .line 17
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->e()[J

    move-result-object v2

    aget-wide v4, v2, v1

    .line 18
    iget-object v2, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    invoke-interface {v2, v3}, Lokhttp3/k0/i/b;->h(Ljava/io/File;)J

    move-result-wide v2

    .line 19
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->e()[J

    move-result-object v6

    aput-wide v2, v6, v1

    .line 20
    iget-wide v6, p0, Lokhttp3/k0/e/d;->e:J

    sub-long/2addr v6, v4

    add-long/2addr v6, v2

    iput-wide v6, p0, Lokhttp3/k0/e/d;->e:J

    goto :goto_2

    .line 21
    :cond_3
    iget-object v3, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    invoke-interface {v3, v2}, Lokhttp3/k0/i/b;->f(Ljava/io/File;)V

    :cond_4
    :goto_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_5
    const/4 p1, 0x0

    .line 22
    invoke-virtual {v0, p1}, Lokhttp3/k0/e/d$b;->l(Lokhttp3/k0/e/d$a;)V

    .line 23
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->i()Z

    move-result p1

    if-eqz p1, :cond_6

    .line 24
    invoke-virtual {p0, v0}, Lokhttp3/k0/e/d;->j0(Lokhttp3/k0/e/d$b;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    monitor-exit p0

    return-void

    .line 26
    :cond_6
    :try_start_2
    iget p1, p0, Lokhttp3/k0/e/d;->h:I

    const/4 v1, 0x1

    add-int/2addr p1, v1

    iput p1, p0, Lokhttp3/k0/e/d;->h:I

    .line 27
    iget-object p1, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 28
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->g()Z

    move-result v2

    const/16 v3, 0xa

    const/16 v4, 0x20

    if-nez v2, :cond_8

    if-eqz p2, :cond_7

    goto :goto_3

    .line 29
    :cond_7
    iget-object p2, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/util/LinkedHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    sget-object p2, Lokhttp3/k0/e/d;->T:Ljava/lang/String;

    invoke-interface {p1, p2}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object p2

    invoke-interface {p2, v4}, Lf2/g;->K(I)Lf2/g;

    .line 31
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->d()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 32
    invoke-interface {p1, v3}, Lf2/g;->K(I)Lf2/g;

    goto :goto_4

    .line 33
    :cond_8
    :goto_3
    invoke-virtual {v0, v1}, Lokhttp3/k0/e/d$b;->o(Z)V

    .line 34
    sget-object v1, Lokhttp3/k0/e/d;->C:Ljava/lang/String;

    invoke-interface {p1, v1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v1

    invoke-interface {v1, v4}, Lf2/g;->K(I)Lf2/g;

    .line 35
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->d()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    .line 36
    invoke-virtual {v0, p1}, Lokhttp3/k0/e/d$b;->s(Lf2/g;)V

    .line 37
    invoke-interface {p1, v3}, Lf2/g;->K(I)Lf2/g;

    if-eqz p2, :cond_9

    .line 38
    iget-wide v1, p0, Lokhttp3/k0/e/d;->o:J

    const-wide/16 v3, 0x1

    add-long/2addr v3, v1

    iput-wide v3, p0, Lokhttp3/k0/e/d;->o:J

    invoke-virtual {v0, v1, v2}, Lokhttp3/k0/e/d$b;->p(J)V

    .line 39
    :cond_9
    :goto_4
    invoke-interface {p1}, Lf2/g;->flush()V

    .line 40
    iget-wide p1, p0, Lokhttp3/k0/e/d;->e:J

    iget-wide v0, p0, Lokhttp3/k0/e/d;->a:J

    cmp-long v2, p1, v0

    if-gtz v2, :cond_a

    invoke-direct {p0}, Lokhttp3/k0/e/d;->L()Z

    move-result p1

    if-eqz p1, :cond_b

    .line 41
    :cond_a
    iget-object v0, p0, Lokhttp3/k0/e/d;->p:Lokhttp3/k0/f/d;

    iget-object v1, p0, Lokhttp3/k0/e/d;->q:Lokhttp3/k0/e/d$d;

    const-wide/16 v2, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lokhttp3/k0/f/d;->j(Lokhttp3/k0/f/d;Lokhttp3/k0/f/a;JILjava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 42
    :cond_b
    monitor-exit p0

    return-void

    :cond_c
    :try_start_3
    const-string p1, "Check failed."

    .line 43
    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final x()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lokhttp3/k0/e/d;->close()V

    .line 2
    iget-object v0, p0, Lokhttp3/k0/e/d;->r:Lokhttp3/k0/i/b;

    iget-object v1, p0, Lokhttp3/k0/e/d;->s:Ljava/io/File;

    invoke-interface {v0, v1}, Lokhttp3/k0/i/b;->c(Ljava/io/File;)V

    return-void
.end method

.method public final declared-synchronized y(Ljava/lang/String;J)Lokhttp3/k0/e/d$a;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    :try_start_0
    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lokhttp3/k0/e/d;->J()V

    .line 2
    invoke-direct {p0}, Lokhttp3/k0/e/d;->s()V

    .line 3
    invoke-direct {p0, p1}, Lokhttp3/k0/e/d;->x0(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lokhttp3/k0/e/d$b;

    .line 5
    sget-wide v1, Lokhttp3/k0/e/d;->A:J

    const/4 v3, 0x0

    cmp-long v4, p2, v1

    if-eqz v4, :cond_1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->h()J

    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    cmp-long v4, v1, p2

    if-eqz v4, :cond_1

    .line 6
    :cond_0
    monitor-exit p0

    return-object v3

    :cond_1
    if-eqz v0, :cond_2

    .line 7
    :try_start_1
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->b()Lokhttp3/k0/e/d$a;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :cond_2
    move-object p2, v3

    :goto_0
    if-eqz p2, :cond_3

    .line 8
    monitor-exit p0

    return-object v3

    :cond_3
    if-eqz v0, :cond_4

    .line 9
    :try_start_2
    invoke-virtual {v0}, Lokhttp3/k0/e/d$b;->f()I

    move-result p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz p2, :cond_4

    .line 10
    monitor-exit p0

    return-object v3

    .line 11
    :cond_4
    :try_start_3
    iget-boolean p2, p0, Lokhttp3/k0/e/d;->m:Z

    if-nez p2, :cond_8

    iget-boolean p2, p0, Lokhttp3/k0/e/d;->n:Z

    if-eqz p2, :cond_5

    goto :goto_1

    .line 12
    :cond_5
    iget-object p2, p0, Lokhttp3/k0/e/d;->f:Lf2/g;

    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 13
    sget-object p3, Lokhttp3/k0/e/d;->S:Ljava/lang/String;

    invoke-interface {p2, p3}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object p3

    const/16 v1, 0x20

    .line 14
    invoke-interface {p3, v1}, Lf2/g;->K(I)Lf2/g;

    move-result-object p3

    .line 15
    invoke-interface {p3, p1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object p3

    const/16 v1, 0xa

    .line 16
    invoke-interface {p3, v1}, Lf2/g;->K(I)Lf2/g;

    .line 17
    invoke-interface {p2}, Lf2/g;->flush()V

    .line 18
    iget-boolean p2, p0, Lokhttp3/k0/e/d;->i:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz p2, :cond_6

    .line 19
    monitor-exit p0

    return-object v3

    :cond_6
    if-nez v0, :cond_7

    .line 20
    :try_start_4
    new-instance v0, Lokhttp3/k0/e/d$b;

    invoke-direct {v0, p0, p1}, Lokhttp3/k0/e/d$b;-><init>(Lokhttp3/k0/e/d;Ljava/lang/String;)V

    .line 21
    iget-object p2, p0, Lokhttp3/k0/e/d;->g:Ljava/util/LinkedHashMap;

    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    :cond_7
    new-instance p1, Lokhttp3/k0/e/d$a;

    invoke-direct {p1, p0, v0}, Lokhttp3/k0/e/d$a;-><init>(Lokhttp3/k0/e/d;Lokhttp3/k0/e/d$b;)V

    .line 23
    invoke-virtual {v0, p1}, Lokhttp3/k0/e/d$b;->l(Lokhttp3/k0/e/d$a;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 24
    monitor-exit p0

    return-object p1

    .line 25
    :cond_8
    :goto_1
    :try_start_5
    iget-object v4, p0, Lokhttp3/k0/e/d;->p:Lokhttp3/k0/f/d;

    iget-object v5, p0, Lokhttp3/k0/e/d;->q:Lokhttp3/k0/e/d$d;

    const-wide/16 v6, 0x0

    const/4 v8, 0x2

    const/4 v9, 0x0

    invoke-static/range {v4 .. v9}, Lokhttp3/k0/f/d;->j(Lokhttp3/k0/f/d;Lokhttp3/k0/f/a;JILjava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 26
    monitor-exit p0

    return-object v3

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
