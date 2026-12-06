.class public final synthetic Lapp/notifee/core/x;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lapp/notifee/core/interfaces/MethodCallResult;


# instance fields
.field public final synthetic a:Landroidx/concurrent/futures/b$a;

.field public final synthetic b:Lc2$b/a/a/a/a/a/l$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/concurrent/futures/b$a;Lc2$b/a/a/a/a/a/l$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/x;->a:Landroidx/concurrent/futures/b$a;

    iput-object p2, p0, Lapp/notifee/core/x;->b:Lc2$b/a/a/a/a/a/l$a;

    return-void
.end method


# virtual methods
.method public final onComplete(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lapp/notifee/core/x;->a:Landroidx/concurrent/futures/b$a;

    iget-object v1, p0, Lapp/notifee/core/x;->b:Lc2$b/a/a/a/a/a/l$a;

    check-cast p2, Landroid/os/Bundle;

    invoke-static {v0, v1, p1, p2}, Lapp/notifee/core/BlockStateBroadcastReceiver;->c(Landroidx/concurrent/futures/b$a;Lc2$b/a/a/a/a/a/l$a;Ljava/lang/Exception;Landroid/os/Bundle;)V

    return-void
.end method
