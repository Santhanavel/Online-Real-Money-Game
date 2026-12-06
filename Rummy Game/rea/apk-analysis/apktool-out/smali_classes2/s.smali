.class public final Ls;
.super Lq;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq<",
        "Lah;",
        ">;"
    }
.end annotation


# static fields
.field private static final d:Ljava/lang/String; = "s"

.field private static final e:[Ljava/lang/String;

.field private static f:Ls;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lah;->j:[Ljava/lang/String;

    sput-object v0, Ls;->e:[Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    invoke-direct {p0, p1}, Lq;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    return-void
.end method

.method public static declared-synchronized t(Landroid/content/Context;)Ls;
    .locals 2

    const-class v0, Ls;

    monitor-enter v0

    :try_start_0
    sget-object v1, Ls;->f:Ls;

    if-nez v1, :cond_0

    new-instance v1, Ls;

    invoke-static {p0}, Lk1;->a(Landroid/content/Context;)Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p0

    invoke-direct {v1, p0}, Ls;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    sput-object v1, Ls;->f:Ls;

    :cond_0
    sget-object p0, Ls;->f:Ls;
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

    invoke-virtual {p0, p1}, Ls;->s(Landroid/database/Cursor;)Lah;

    move-result-object p1

    return-object p1
.end method

.method public i()Ljava/lang/String;
    .locals 1

    sget-object v0, Ls;->d:Ljava/lang/String;

    return-object v0
.end method

.method public p()[Ljava/lang/String;
    .locals 1

    sget-object v0, Ls;->e:[Ljava/lang/String;

    return-object v0
.end method

.method public q()Ljava/lang/String;
    .locals 1

    const-string v0, "AuthorizationToken"

    return-object v0
.end method

.method public r(J)Lah;
    .locals 0

    invoke-virtual {p0, p1, p2}, Lq;->e(J)Lo;

    move-result-object p1

    check-cast p1, Lah;

    return-object p1
.end method

.method public s(Landroid/database/Cursor;)Lah;
    .locals 4

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-interface {p1}, Landroid/database/Cursor;->getCount()I

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    :try_start_0
    invoke-static {}, Lah$a;->values()[Lah$a;

    move-result-object v1

    sget-object v2, Lah$b;->g:Lah$b;

    iget v2, v2, Lah$b;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v2

    aget-object v1, v1, v2

    invoke-static {v1}, Lp;->a(Lah$a;)Lah;

    move-result-object v1

    sget-object v2, Lah$b;->a:Lah$b;

    iget v2, v2, Lah$b;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lah;->s(J)V

    sget-object v2, Lah$b;->b:Lah$b;

    iget v2, v2, Lah$b;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lah;->m(Ljava/lang/String;)V

    sget-object v2, Lah$b;->c:Lah$b;

    iget v2, v2, Lah$b;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lah;->t(Ljava/lang/String;)V

    sget-object v2, Lah$b;->d:Lah$b;

    iget v2, v2, Lah$b;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lv;->b(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v2

    invoke-virtual {v1, v2}, Lah;->n(Ljava/util/Date;)V

    sget-object v2, Lah$b;->e:Lah$b;

    iget v2, v2, Lah$b;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lv;->b(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v2

    invoke-virtual {v1, v2}, Lah;->u(Ljava/util/Date;)V

    sget-object v2, Lah$b;->f:Lah$b;

    iget v2, v2, Lah$b;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v2

    invoke-virtual {v1, v2}, Lah;->o([B)V

    sget-object v2, Lah$b;->h:Lah$b;

    iget v2, v2, Lah$b;->a:I

    invoke-virtual {p0, p1, v2}, Lq;->b(Landroid/database/Cursor;I)I

    move-result v2

    invoke-interface {p1, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lah;->w(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    move-exception p1

    sget-object v1, Ls;->d:Ljava/lang/String;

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
