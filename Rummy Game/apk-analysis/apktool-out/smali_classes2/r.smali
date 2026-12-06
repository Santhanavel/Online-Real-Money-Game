.class public final Lr;
.super Lq;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq<",
        "Lag;",
        ">;"
    }
.end annotation


# static fields
.field private static final d:Ljava/lang/String; = "r"

.field private static final e:[Ljava/lang/String;

.field private static f:Lr;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lag;->l:[Ljava/lang/String;

    sput-object v0, Lr;->e:[Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    invoke-direct {p0, p1}, Lq;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    return-void
.end method

.method public static declared-synchronized s(Landroid/content/Context;)Lr;
    .locals 2

    const-class v0, Lr;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lr;->f:Lr;

    if-nez v1, :cond_0

    new-instance v1, Lr;

    invoke-static {p0}, Lk1;->a(Landroid/content/Context;)Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p0

    invoke-direct {v1, p0}, Lr;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    sput-object v1, Lr;->f:Lr;

    :cond_0
    sget-object p0, Lr;->f:Lr;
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

    invoke-virtual {p0, p1}, Lr;->r(Landroid/database/Cursor;)Lag;

    move-result-object p1

    return-object p1
.end method

.method public i()Ljava/lang/String;
    .locals 1

    sget-object v0, Lr;->d:Ljava/lang/String;

    return-object v0
.end method

.method public p()[Ljava/lang/String;
    .locals 1

    sget-object v0, Lr;->e:[Ljava/lang/String;

    return-object v0
.end method

.method public q()Ljava/lang/String;
    .locals 1

    const-string v0, "AppInfo"

    return-object v0
.end method

.method public r(Landroid/database/Cursor;)Lag;
    .locals 5

    const-string v0, ","

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v2

    if-nez v2, :cond_0

    goto/16 :goto_0

    :cond_0
    :try_start_0
    new-instance v2, Lag;

    invoke-direct {v2}, Lag;-><init>()V

    sget-object v3, Lag$a;->a:Lag$a;

    iget v3, v3, Lag$a;->a:I

    invoke-virtual {p0, p1, v3}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v3

    invoke-interface {p1, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Lo;->e(J)V

    sget-object v3, Lag$a;->b:Lag$a;

    iget v3, v3, Lag$a;->a:I

    invoke-virtual {p0, p1, v3}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v3

    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lag;->n(Ljava/lang/String;)V

    sget-object v3, Lag$a;->g:Lag$a;

    iget v3, v3, Lag$a;->a:I

    invoke-virtual {p0, p1, v3}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v3

    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lag;->s(Ljava/lang/String;)V

    sget-object v3, Lag$a;->c:Lag$a;

    iget v3, v3, Lag$a;->a:I

    invoke-virtual {p0, p1, v3}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v3

    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lag;->w(Ljava/lang/String;)V

    sget-object v3, Lag$a;->d:Lag$a;

    iget v3, v3, Lag$a;->a:I

    invoke-virtual {p0, p1, v3}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v3

    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v0}, Lk1;->g(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lag;->o([Ljava/lang/String;)V

    sget-object v3, Lag$a;->e:Lag$a;

    iget v3, v3, Lag$a;->a:I

    invoke-virtual {p0, p1, v3}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v3

    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v0}, Lk1;->g(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lag;->t([Ljava/lang/String;)V

    sget-object v0, Lag$a;->f:Lag$a;

    iget v0, v0, Lag$a;->a:I

    invoke-virtual {p0, p1, v0}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v0

    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lag;->z(Ljava/lang/String;)V

    sget-object v0, Lag$a;->h:Lag$a;

    iget v0, v0, Lag$a;->a:I

    invoke-virtual {p0, p1, v0}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v0

    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lag;->B(Ljava/lang/String;)V

    sget-object v0, Lag$a;->i:Lag$a;

    iget v0, v0, Lag$a;->a:I

    invoke-virtual {p0, p1, v0}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v0

    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lag;->D(Ljava/lang/String;)V

    sget-object v0, Lag$a;->j:Lag$a;

    iget v0, v0, Lag$a;->a:I

    invoke-virtual {p0, p1, v0}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v0

    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Lag;->E(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    move-exception p1

    sget-object v0, Lr;->d:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, p1}, Lq1;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_1
    :goto_0
    return-object v1
.end method
