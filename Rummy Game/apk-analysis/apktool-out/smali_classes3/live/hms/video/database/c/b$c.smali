.class Llive/hms/video/database/c/b$c;
.super Landroidx/room/f0;
.source "AnalyticsEventsDao_Impl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/database/c/b;-><init>(Landroidx/room/RoomDatabase;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/f0<",
        "Llive/hms/video/database/d/a;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>(Llive/hms/video/database/c/b;Landroidx/room/RoomDatabase;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Landroidx/room/f0;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "DELETE FROM `analytics_table` WHERE `eventId` = ?"

    return-object v0
.end method

.method public bridge synthetic g(Lu/g/a/f;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Llive/hms/video/database/d/a;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/database/c/b$c;->i(Lu/g/a/f;Llive/hms/video/database/d/a;)V

    return-void
.end method

.method public i(Lu/g/a/f;Llive/hms/video/database/d/a;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Llive/hms/video/database/d/a;->a()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    .line 2
    invoke-interface {p1, v1}, Lu/g/a/d;->bindNull(I)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p2}, Llive/hms/video/database/d/a;->a()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, v1, p2}, Lu/g/a/d;->bindString(ILjava/lang/String;)V

    :goto_0
    return-void
.end method
