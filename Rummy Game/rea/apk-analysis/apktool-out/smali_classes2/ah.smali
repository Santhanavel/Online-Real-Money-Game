.class public abstract Lah;
.super Lo;
.source "SourceFile"

# interfaces
.implements Lr1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lah$a;,
        Lah$b;
    }
.end annotation


# static fields
.field private static final i:Ljava/lang/String; = "ah"

.field public static final j:[Ljava/lang/String;


# instance fields
.field protected b:Ljava/lang/String;

.field protected c:Ljava/lang/String;

.field protected d:Ljava/util/Date;

.field protected e:Ljava/util/Date;

.field protected f:[B

.field protected g:Lah$a;

.field private h:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    const-string v0, "Id"

    const-string v1, "AppId"

    const-string v2, "Token"

    const-string v3, "CreationTime"

    const-string v4, "ExpirationTime"

    const-string v5, "MiscData"

    const-string v6, "type"

    const-string v7, "directedId"

    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lah;->j:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lo;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;[BLah$a;)V
    .locals 0

    invoke-direct {p0}, Lo;-><init>()V

    iput-object p1, p0, Lah;->b:Ljava/lang/String;

    iput-object p3, p0, Lah;->c:Ljava/lang/String;

    invoke-static {p4}, Lv;->c(Ljava/util/Date;)Ljava/util/Date;

    move-result-object p1

    iput-object p1, p0, Lah;->d:Ljava/util/Date;

    invoke-static {p5}, Lv;->c(Ljava/util/Date;)Ljava/util/Date;

    move-result-object p1

    iput-object p1, p0, Lah;->e:Ljava/util/Date;

    iput-object p6, p0, Lah;->f:[B

    iput-object p7, p0, Lah;->g:Lah$a;

    iput-object p2, p0, Lah;->h:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public bridge synthetic c(Landroid/content/Context;)Lq;
    .locals 0

    invoke-virtual {p0, p1}, Lah;->j(Landroid/content/Context;)Ls;

    move-result-object p1

    return-object p1
.end method

.method public d()Landroid/content/ContentValues;
    .locals 4

    new-instance v0, Landroid/content/ContentValues;

    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    invoke-static {}, Lv;->a()Ljava/text/SimpleDateFormat;

    move-result-object v1

    sget-object v2, Lah;->j:[Ljava/lang/String;

    sget-object v3, Lah$b;->b:Lah$b;

    iget v3, v3, Lah$b;->a:I

    aget-object v2, v2, v3

    iget-object v3, p0, Lah;->b:Ljava/lang/String;

    invoke-virtual {v0, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v2, Lah;->j:[Ljava/lang/String;

    sget-object v3, Lah$b;->c:Lah$b;

    iget v3, v3, Lah$b;->a:I

    aget-object v2, v2, v3

    iget-object v3, p0, Lah;->c:Ljava/lang/String;

    invoke-virtual {v0, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v2, Lah;->j:[Ljava/lang/String;

    sget-object v3, Lah$b;->d:Lah$b;

    iget v3, v3, Lah$b;->a:I

    aget-object v2, v2, v3

    iget-object v3, p0, Lah;->d:Ljava/util/Date;

    invoke-virtual {v1, v3}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v2, Lah;->j:[Ljava/lang/String;

    sget-object v3, Lah$b;->e:Lah$b;

    iget v3, v3, Lah$b;->a:I

    aget-object v2, v2, v3

    iget-object v3, p0, Lah;->e:Ljava/util/Date;

    invoke-virtual {v1, v3}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lah;->j:[Ljava/lang/String;

    sget-object v2, Lah$b;->f:Lah$b;

    iget v2, v2, Lah$b;->a:I

    aget-object v1, v1, v2

    iget-object v2, p0, Lah;->f:[B

    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    sget-object v1, Lah;->j:[Ljava/lang/String;

    sget-object v2, Lah$b;->g:Lah$b;

    iget v2, v2, Lah$b;->a:I

    aget-object v1, v1, v2

    iget-object v2, p0, Lah;->g:Lah$a;

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    sget-object v1, Lah;->j:[Ljava/lang/String;

    sget-object v2, Lah$b;->h:Lah$b;

    iget v2, v2, Lah$b;->a:I

    aget-object v1, v1, v2

    iget-object v2, p0, Lah;->h:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    instance-of v1, p1, Lah;

    if-eqz v1, :cond_1

    :try_start_0
    check-cast p1, Lah;

    iget-object v1, p0, Lah;->b:Ljava/lang/String;

    invoke-virtual {p1}, Lah;->k()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lah;->c:Ljava/lang/String;

    invoke-virtual {p1}, Lah;->q()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lah;->d:Ljava/util/Date;

    invoke-virtual {p1}, Lah;->l()Ljava/util/Date;

    move-result-object v2

    invoke-virtual {p0, v1, v2}, Lo;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lah;->e:Ljava/util/Date;

    invoke-virtual {p1}, Lah;->r()Ljava/util/Date;

    move-result-object v2

    invoke-virtual {p0, v1, v2}, Lo;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lah;->v()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lah;->v()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lah;->h:Ljava/lang/String;

    invoke-virtual {p1}, Lah;->y()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    :cond_0
    return v0

    :catch_0
    move-exception p1

    sget-object v1, Lah;->i:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/NullPointerException;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lq1;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    return v0
.end method

.method public j(Landroid/content/Context;)Ls;
    .locals 0

    invoke-static {p1}, Ls;->t(Landroid/content/Context;)Ls;

    move-result-object p1

    return-object p1
.end method

.method public k()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lah;->b:Ljava/lang/String;

    return-object v0
.end method

.method public l()Ljava/util/Date;
    .locals 1

    iget-object v0, p0, Lah;->d:Ljava/util/Date;

    return-object v0
.end method

.method public m(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lah;->b:Ljava/lang/String;

    return-void
.end method

.method public n(Ljava/util/Date;)V
    .locals 0

    invoke-static {p1}, Lv;->c(Ljava/util/Date;)Ljava/util/Date;

    move-result-object p1

    iput-object p1, p0, Lah;->d:Ljava/util/Date;

    return-void
.end method

.method public o([B)V
    .locals 0

    iput-object p1, p0, Lah;->f:[B

    return-void
.end method

.method public p(I)Z
    .locals 4

    iget-object v0, p0, Lah;->e:Ljava/util/Date;

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v2

    sub-long/2addr v0, v2

    mul-int/lit16 p1, p1, 0x3e8

    int-to-long v2, p1

    cmp-long p1, v0, v2

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public q()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lah;->c:Ljava/lang/String;

    return-object v0
.end method

.method public r()Ljava/util/Date;
    .locals 1

    iget-object v0, p0, Lah;->e:Ljava/util/Date;

    return-object v0
.end method

.method public s(J)V
    .locals 0

    invoke-virtual {p0, p1, p2}, Lo;->e(J)V

    return-void
.end method

.method public t(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lah;->c:Ljava/lang/String;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lah;->c:Ljava/lang/String;

    return-object v0
.end method

.method public u(Ljava/util/Date;)V
    .locals 0

    invoke-static {p1}, Lv;->c(Ljava/util/Date;)Ljava/util/Date;

    move-result-object p1

    iput-object p1, p0, Lah;->e:Ljava/util/Date;

    return-void
.end method

.method public v()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lah;->g:Lah$a;

    invoke-virtual {v0}, Lah$a;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public w(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lah;->h:Ljava/lang/String;

    return-void
.end method

.method public y()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lah;->h:Ljava/lang/String;

    return-object v0
.end method
