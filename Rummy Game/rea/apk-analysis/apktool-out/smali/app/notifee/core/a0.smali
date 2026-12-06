.class public final synthetic Lapp/notifee/core/a0;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Landroidx/concurrent/futures/b$c;


# instance fields
.field public final synthetic a:Lapp/notifee/core/Worker;


# direct methods
.method public synthetic constructor <init>(Lapp/notifee/core/Worker;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/a0;->a:Lapp/notifee/core/Worker;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/b$a;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lapp/notifee/core/a0;->a:Lapp/notifee/core/Worker;

    invoke-static {v0, p1}, Lapp/notifee/core/Worker;->c(Lapp/notifee/core/Worker;Landroidx/concurrent/futures/b$a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
