.class public final synthetic Lapp/notifee/core/p;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lapp/notifee/core/interfaces/MethodCallResult;


# instance fields
.field public final synthetic a:Landroidx/concurrent/futures/b$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/concurrent/futures/b$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/p;->a:Landroidx/concurrent/futures/b$a;

    return-void
.end method


# virtual methods
.method public final onComplete(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lapp/notifee/core/p;->a:Landroidx/concurrent/futures/b$a;

    check-cast p2, Ljava/lang/Void;

    invoke-static {v0, p1, p2}, Lapp/notifee/core/BlockStateBroadcastReceiver;->b(Landroidx/concurrent/futures/b$a;Ljava/lang/Exception;Ljava/lang/Void;)V

    return-void
.end method
