.class final Landroidx/room/a0;
.super Ljava/lang/Object;
.source "AutoClosingRoomOpenHelperFactory.java"

# interfaces
.implements Lu/g/a/c$c;


# instance fields
.field private final a:Lu/g/a/c$c;

.field private final b:Landroidx/room/y;


# direct methods
.method constructor <init>(Lu/g/a/c$c;Landroidx/room/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/room/a0;->a:Lu/g/a/c$c;

    .line 3
    iput-object p2, p0, Landroidx/room/a0;->b:Landroidx/room/y;

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lu/g/a/c$b;)Lu/g/a/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/room/a0;->b(Lu/g/a/c$b;)Landroidx/room/z;

    move-result-object p1

    return-object p1
.end method

.method public b(Lu/g/a/c$b;)Landroidx/room/z;
    .locals 2

    .line 1
    new-instance v0, Landroidx/room/z;

    iget-object v1, p0, Landroidx/room/a0;->a:Lu/g/a/c$c;

    invoke-interface {v1, p1}, Lu/g/a/c$c;->a(Lu/g/a/c$b;)Lu/g/a/c;

    move-result-object p1

    iget-object v1, p0, Landroidx/room/a0;->b:Landroidx/room/y;

    invoke-direct {v0, p1, v1}, Landroidx/room/z;-><init>(Lu/g/a/c;Landroidx/room/y;)V

    return-object v0
.end method
