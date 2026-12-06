.class public Lc2$b/a/a/a/a/a/q$b;
.super Landroidx/room/f0;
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
        "Landroidx/room/f0<",
        "Lc2$b/a/a/a/a/a/r;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc2$b/a/a/a/a/a/q;Landroidx/room/RoomDatabase;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Landroidx/room/f0;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "UPDATE OR REPLACE `work_data` SET `id` = ?,`notification` = ?,`trigger` = ?,`with_alarm_manager` = ? WHERE `id` = ?"

    return-object v0
.end method

.method public g(Lu/g/a/f;Ljava/lang/Object;)V
    .locals 4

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
    iget-object v0, p2, Lc2$b/a/a/a/a/a/r;->d:Ljava/lang/Boolean;

    if-nez v0, :cond_3

    const/4 v0, 0x0

    goto :goto_3

    .line 12
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    :goto_3
    const/4 v1, 0x4

    if-nez v0, :cond_4

    .line 13
    invoke-interface {p1, v1}, Lu/g/a/d;->bindNull(I)V

    goto :goto_4

    .line 14
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-long v2, v0

    invoke-interface {p1, v1, v2, v3}, Lu/g/a/d;->bindLong(IJ)V

    .line 15
    :goto_4
    iget-object p2, p2, Lc2$b/a/a/a/a/a/r;->a:Ljava/lang/String;

    const/4 v0, 0x5

    if-nez p2, :cond_5

    .line 16
    invoke-interface {p1, v0}, Lu/g/a/d;->bindNull(I)V

    goto :goto_5

    .line 17
    :cond_5
    invoke-interface {p1, v0, p2}, Lu/g/a/d;->bindString(ILjava/lang/String;)V

    :goto_5
    return-void
.end method
