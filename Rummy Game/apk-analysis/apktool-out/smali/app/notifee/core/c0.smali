.class public final synthetic Lapp/notifee/core/c0;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# instance fields
.field public final synthetic a:Landroid/os/Bundle;

.field public final synthetic b:Lapp/notifee/core/model/NotificationModel;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lc2$b/a/a/a/a/a/r;


# direct methods
.method public synthetic constructor <init>(Landroid/os/Bundle;Lapp/notifee/core/model/NotificationModel;Ljava/lang/String;Lc2$b/a/a/a/a/a/r;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/c0;->a:Landroid/os/Bundle;

    iput-object p2, p0, Lapp/notifee/core/c0;->b:Lapp/notifee/core/model/NotificationModel;

    iput-object p3, p0, Lapp/notifee/core/c0;->c:Ljava/lang/String;

    iput-object p4, p0, Lapp/notifee/core/c0;->d:Lc2$b/a/a/a/a/a/r;

    return-void
.end method


# virtual methods
.method public final onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 4

    iget-object v0, p0, Lapp/notifee/core/c0;->a:Landroid/os/Bundle;

    iget-object v1, p0, Lapp/notifee/core/c0;->b:Lapp/notifee/core/model/NotificationModel;

    iget-object v2, p0, Lapp/notifee/core/c0;->c:Ljava/lang/String;

    iget-object v3, p0, Lapp/notifee/core/c0;->d:Lc2$b/a/a/a/a/a/r;

    invoke-static {v0, v1, v2, v3, p1}, Lapp/notifee/core/c1;->f(Landroid/os/Bundle;Lapp/notifee/core/model/NotificationModel;Ljava/lang/String;Lc2$b/a/a/a/a/a/r;Lcom/google/android/gms/tasks/Task;)V

    return-void
.end method
