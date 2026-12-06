.class public abstract Lo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:J


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lo;->a:J

    return-void
.end method


# virtual methods
.method public a()J
    .locals 2

    iget-wide v0, p0, Lo;->a:J

    return-wide v0
.end method

.method public b(Landroid/content/Context;)J
    .locals 2

    invoke-virtual {p0, p1}, Lo;->c(Landroid/content/Context;)Lq;

    move-result-object p1

    invoke-virtual {p1, p0}, Lq;->d(Lo;)J

    move-result-wide v0

    return-wide v0
.end method

.method public abstract c(Landroid/content/Context;)Lq;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Lo;",
            ">(",
            "Landroid/content/Context;",
            ")",
            "Lq<",
            "TK;>;"
        }
    .end annotation
.end method

.method public abstract d()Landroid/content/ContentValues;
.end method

.method public e(J)V
    .locals 0

    iput-wide p1, p0, Lo;->a:J

    return-void
.end method

.method public f(Landroid/content/Context;)Z
    .locals 3

    invoke-virtual {p0, p1}, Lo;->c(Landroid/content/Context;)Lq;

    move-result-object p1

    invoke-virtual {p0}, Lo;->a()J

    move-result-wide v0

    invoke-virtual {p0}, Lo;->d()Landroid/content/ContentValues;

    move-result-object v2

    invoke-virtual {p1, v0, v1, v2}, Lq;->o(JLandroid/content/ContentValues;)Z

    move-result p1

    return p1
.end method

.method protected g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public h(Landroid/content/Context;)Z
    .locals 5

    invoke-virtual {p0}, Lo;->a()J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long v4, v0, v2

    invoke-virtual {p0, p1}, Lo;->c(Landroid/content/Context;)Lq;

    move-result-object p1

    if-nez v4, :cond_1

    invoke-virtual {p1, p0}, Lq;->d(Lo;)J

    move-result-wide v0

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1

    :cond_1
    invoke-virtual {p0}, Lo;->a()J

    move-result-wide v0

    invoke-virtual {p0}, Lo;->d()Landroid/content/ContentValues;

    move-result-object v2

    invoke-virtual {p1, v0, v1, v2}, Lq;->o(JLandroid/content/ContentValues;)Z

    move-result p1

    return p1
.end method

.method public i(Landroid/content/Context;)Z
    .locals 2

    invoke-virtual {p0, p1}, Lo;->c(Landroid/content/Context;)Lq;

    move-result-object p1

    invoke-virtual {p0}, Lo;->a()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lq;->n(J)Z

    move-result p1

    if-eqz p1, :cond_0

    const-wide/16 v0, -0x1

    invoke-virtual {p0, v0, v1}, Lo;->e(J)V

    :cond_0
    return p1
.end method
