.class public final synthetic Lapp/notifee/core/database/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lapp/notifee/core/database/i;


# direct methods
.method public synthetic constructor <init>(Lapp/notifee/core/database/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/database/a;->a:Lapp/notifee/core/database/i;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lapp/notifee/core/database/a;->a:Lapp/notifee/core/database/i;

    invoke-static {v0}, Lapp/notifee/core/database/i;->r(Lapp/notifee/core/database/i;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
