.class final Landroidx/room/z;
.super Ljava/lang/Object;
.source "AutoClosingRoomOpenHelper.java"

# interfaces
.implements Lu/g/a/c;
.implements Landroidx/room/e0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/room/z$b;,
        Landroidx/room/z$c;,
        Landroidx/room/z$a;
    }
.end annotation


# instance fields
.field private final a:Lu/g/a/c;

.field private final b:Landroidx/room/z$a;

.field private final c:Landroidx/room/y;


# direct methods
.method constructor <init>(Lu/g/a/c;Landroidx/room/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/room/z;->a:Lu/g/a/c;

    .line 3
    iput-object p2, p0, Landroidx/room/z;->c:Landroidx/room/y;

    .line 4
    invoke-virtual {p2, p1}, Landroidx/room/y;->f(Lu/g/a/c;)V

    .line 5
    new-instance p1, Landroidx/room/z$a;

    iget-object p2, p0, Landroidx/room/z;->c:Landroidx/room/y;

    invoke-direct {p1, p2}, Landroidx/room/z$a;-><init>(Landroidx/room/y;)V

    iput-object p1, p0, Landroidx/room/z;->b:Landroidx/room/z$a;

    return-void
.end method


# virtual methods
.method public V()Lu/g/a/b;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/z;->b:Landroidx/room/z$a;

    invoke-virtual {v0}, Landroidx/room/z$a;->g()V

    .line 2
    iget-object v0, p0, Landroidx/room/z;->b:Landroidx/room/z$a;

    return-object v0
.end method

.method public Z()Lu/g/a/b;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/z;->b:Landroidx/room/z$a;

    invoke-virtual {v0}, Landroidx/room/z$a;->g()V

    .line 2
    iget-object v0, p0, Landroidx/room/z;->b:Landroidx/room/z$a;

    return-object v0
.end method

.method public a()Lu/g/a/c;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/z;->a:Lu/g/a/c;

    return-object v0
.end method

.method b()Landroidx/room/y;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/z;->c:Landroidx/room/y;

    return-object v0
.end method

.method public close()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/room/z;->b:Landroidx/room/z$a;

    invoke-virtual {v0}, Landroidx/room/z$a;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    .line 2
    invoke-static {v0}, Landroidx/room/b1/e;->a(Ljava/lang/Exception;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/z;->a:Lu/g/a/c;

    invoke-interface {v0}, Lu/g/a/c;->getDatabaseName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/room/z;->a:Lu/g/a/c;

    invoke-interface {v0, p1}, Lu/g/a/c;->setWriteAheadLoggingEnabled(Z)V

    return-void
.end method
