.class Landroidx/room/y$a;
.super Ljava/lang/Object;
.source "AutoCloser.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/room/y;


# direct methods
.method constructor <init>(Landroidx/room/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/room/y$a;->a:Landroidx/room/y;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/room/y$a;->a:Landroidx/room/y;

    iget-object v1, v0, Landroidx/room/y;->f:Ljava/util/concurrent/Executor;

    iget-object v0, v0, Landroidx/room/y;->l:Ljava/lang/Runnable;

    invoke-interface {v1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
