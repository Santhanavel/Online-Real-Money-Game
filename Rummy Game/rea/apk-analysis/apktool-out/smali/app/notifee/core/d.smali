.class public final synthetic Lapp/notifee/core/d;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lc2$b/a/a/a/a/a/l$a;


# instance fields
.field public final synthetic a:Landroidx/concurrent/futures/b$a;

.field public final synthetic b:I

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/concurrent/futures/b$a;IZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/d;->a:Landroidx/concurrent/futures/b$a;

    iput p2, p0, Lapp/notifee/core/d;->b:I

    iput-boolean p3, p0, Lapp/notifee/core/d;->c:Z

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, Lapp/notifee/core/d;->a:Landroidx/concurrent/futures/b$a;

    iget v1, p0, Lapp/notifee/core/d;->b:I

    iget-boolean v2, p0, Lapp/notifee/core/d;->c:Z

    check-cast p1, Landroid/os/Bundle;

    invoke-static {v0, v1, v2, p1}, Lapp/notifee/core/BlockStateBroadcastReceiver;->a(Landroidx/concurrent/futures/b$a;IZLandroid/os/Bundle;)V

    return-void
.end method
