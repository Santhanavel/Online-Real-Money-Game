.class public Lc2$b/a/a/a/a/a/q$a;
.super Landroidx/room/g0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc2$b/a/a/a/a/a/q;-><init>(Landroidx/room/RoomDatabase;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/g0<",
        "Lc2$b/a/a/a/a/a/r;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc2$b/a/a/a/a/a/q;Landroidx/room/RoomDatabase;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Landroidx/room/g0;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "INSERT OR REPLACE INTO `work_data` (`id`,`notification`,`trigger`,`with_alarm_manager`) VALUES (?,?,?,?)"

    return-object v0
.end method

.method public g(Lu/g/a/f;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, Lc2$b/a/a/a/a/a/r;

    .line 2
    iget-object v0, p2, Lc2$b/a/a/a/a/a/r;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    .line 3
    invoke-interface {p1, v1}, Lu/g/a/d;->bindNull(I)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-interface {p1, v1, v0}, Lu/g/a/d;->bindString(ILjava/lang/String;)V

    .line 5
    :goto_0
    iget-object v0, p2, Lc2$b/a/a/a/a/a/r;->b:[B

    const/4 v1, 0x2

    if-nez v0, :cond_1

    .line 6
    invoke-interface {p1, v1}, Lu/g/a/d;->bindNull(I)V

    goto :goto_1

    .line 7
    :cond_1
    invoke-interface {p1, v1, v0}, Lu/g/a/d;->bindBlob(I[B)V

    .line 8
    :goto_1
    iget-object v0, p2, Lc2$b/a/a/a/a/a/r;->c:[B

    const/4 v1, 0x3

    if-nez v0, :cond_2

    .line 9
    invoke-interface {p1, v1}, Lu/g/a/d;->bindNull(I)V

    goto :goto_2

    .line 10
    :cond_2
    invoke-interface {p1, v1, v0}, Lu/g/a/d;->bindBlob(I[B)V

    .line 11
    :goto_2
    iget-object p2, p2, Lc2$b/a/a/a/a/a/r;->d:Ljava/lang/Boolean;

    if-nez p2, :cond_3

    const/4 p2, 0x0

    goto :goto_3

    .line 12
    :cond_3
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    :goto_3
    const/4 v0, 0x4

    if-nez p2, :cond_4

    .line 13
    invoke-interface {p1, v0}, Lu/g/a/d;->bindNull(I)V

    goto :goto_4

    .line 14
    :cond_4
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    int-to-long v1, p2

    invoke-interface {p1, v0, v1, v2}, Lu/g/a/d;->bindLong(IJ)V

    :goto_4
    return-void
.end method
