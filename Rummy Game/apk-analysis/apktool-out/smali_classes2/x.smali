.class public final Lx;
.super Lq;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq<",
        "Lak;",
        ">;"
    }
.end annotation


# static fields
.field private static final d:Ljava/lang/String; = "x"

.field private static final e:[Ljava/lang/String;

.field private static f:Lx;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lak;->h:[Ljava/lang/String;

    sput-object v0, Lx;->e:[Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    invoke-direct {p0, p1}, Lq;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    return-void
.end method

.method public static declared-synchronized t(Landroid/content/Context;)Lx;
    .locals 2

    const-class v0, Lx;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lx;->f:Lx;

    if-nez v1, :cond_0

    new-instance v1, Lx;

    invoke-static {p0}, Lk1;->a(Landroid/content/Context;)Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p0

    invoke-direct {v1, p0}, Lx;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    sput-object v1, Lx;->f:Lx;

    :cond_0
    sget-object p0, Lx;->f:Lx;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public bridge synthetic f(Landroid/database/Cursor;)Lo;
    .locals 0

    invoke-virtual {p0, p1}, Lx;->r(Landroid/database/Cursor;)Lak;

    move-result-object p1

    return-object p1
.end method

.method public i()Ljava/lang/String;
    .locals 1

    sget-object v0, Lx;->d:Ljava/lang/String;

    return-object v0
.end method

.method public p()[Ljava/lang/String;
    .locals 1

    sget-object v0, Lx;->e:[Ljava/lang/String;

    return-object v0
.end method

.method public q()Ljava/lang/String;
    .locals 1

    const-string v0, "RequestedScope"

    return-object v0
.end method

.method public r(Landroid/database/Cursor;)Lak;
    .locals 4

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance v1, Lak;

    invoke-direct {v1}, Lak;-><init>()V

    sget-object v2, Lak$a;->a:Lak$a;

    iget v2, v2, Lak$a;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lo;->e(J)V

    sget-object v2, Lak$a;->b:Lak$a;

    iget v2, v2, Lak$a;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lak;->m(Ljava/lang/String;)V

    sget-object v2, Lak$a;->c:Lak$a;

    iget v2, v2, Lak$a;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lak;->q(Ljava/lang/String;)V

    sget-object v2, Lak$a;->d:Lak$a;

    iget v2, v2, Lak$a;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lak;->u(Ljava/lang/String;)V

    sget-object v2, Lak$a;->e:Lak$a;

    iget v2, v2, Lak$a;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lak;->p(J)V

    sget-object v2, Lak$a;->f:Lak$a;

    iget v2, v2, Lak$a;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lak;->t(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    move-exception p1

    sget-object v1, Lx;->d:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, p1}, Lq1;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1
    :goto_0
    return-object v0
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lak;
    .locals 6

    const/4 v0, 0x3

    new-array v1, v0, [Ljava/lang/String;

    sget-object v2, Lx;->e:[Ljava/lang/String;

    sget-object v3, Lak$a;->b:Lak$a;

    iget v3, v3, Lak$a;->a:I

    aget-object v2, v2, v3

    const/4 v3, 0x0

    aput-object v2, v1, v3

    sget-object v2, Lx;->e:[Ljava/lang/String;

    sget-object v4, Lak$a;->c:Lak$a;

    iget v4, v4, Lak$a;->a:I

    aget-object v2, v2, v4

    const/4 v4, 0x1

    aput-object v2, v1, v4

    sget-object v2, Lx;->e:[Ljava/lang/String;

    sget-object v5, Lak$a;->d:Lak$a;

    iget v5, v5, Lak$a;->a:I

    aget-object v2, v2, v5

    const/4 v5, 0x2

    aput-object v2, v1, v5

    new-array v0, v0, [Ljava/lang/String;

    aput-object p1, v0, v3

    aput-object p2, v0, v4

    aput-object p3, v0, v5

    invoke-virtual {p0, v1, v0}, Lq;->h([Ljava/lang/String;[Ljava/lang/String;)Lo;

    move-result-object p1

    check-cast p1, Lak;

    return-object p1
.end method

.method public u(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lak;",
            ">;"
        }
    .end annotation

    sget-object v0, Lx;->e:[Ljava/lang/String;

    sget-object v1, Lak$a;->c:Lak$a;

    iget v1, v1, Lak$a;->a:I

    aget-object v0, v0, v1

    invoke-virtual {p0, v0, p1}, Lq;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
