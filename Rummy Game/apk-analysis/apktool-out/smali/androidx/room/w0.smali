.class Landroidx/room/w0;
.super Ljava/lang/Object;
.source "SQLiteCopyOpenHelperFactory.java"

# interfaces
.implements Lu/g/a/c$c;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/io/File;

.field private final c:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lu/g/a/c$c;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Lu/g/a/c$c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/io/File;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/io/InputStream;",
            ">;",
            "Lu/g/a/c$c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/room/w0;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Landroidx/room/w0;->b:Ljava/io/File;

    .line 4
    iput-object p3, p0, Landroidx/room/w0;->c:Ljava/util/concurrent/Callable;

    .line 5
    iput-object p4, p0, Landroidx/room/w0;->d:Lu/g/a/c$c;

    return-void
.end method


# virtual methods
.method public a(Lu/g/a/c$b;)Lu/g/a/c;
    .locals 8

    .line 1
    new-instance v7, Landroidx/room/v0;

    iget-object v1, p1, Lu/g/a/c$b;->a:Landroid/content/Context;

    iget-object v2, p0, Landroidx/room/w0;->a:Ljava/lang/String;

    iget-object v3, p0, Landroidx/room/w0;->b:Ljava/io/File;

    iget-object v4, p0, Landroidx/room/w0;->c:Ljava/util/concurrent/Callable;

    iget-object v0, p1, Lu/g/a/c$b;->c:Lu/g/a/c$a;

    iget v5, v0, Lu/g/a/c$a;->a:I

    iget-object v0, p0, Landroidx/room/w0;->d:Lu/g/a/c$c;

    .line 2
    invoke-interface {v0, p1}, Lu/g/a/c$c;->a(Lu/g/a/c$b;)Lu/g/a/c;

    move-result-object v6

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Landroidx/room/v0;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILu/g/a/c;)V

    return-object v7
.end method
