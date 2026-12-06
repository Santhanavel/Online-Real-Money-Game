.class public final synthetic Lapp/notifee/core/d0;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# instance fields
.field public final synthetic a:Lapp/notifee/core/c1;


# direct methods
.method public synthetic constructor <init>(Lapp/notifee/core/c1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lapp/notifee/core/d0;->a:Lapp/notifee/core/c1;

    return-void
.end method


# virtual methods
.method public final onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 1

    iget-object v0, p0, Lapp/notifee/core/d0;->a:Lapp/notifee/core/c1;

    invoke-static {v0, p1}, Lapp/notifee/core/c1;->l(Lapp/notifee/core/c1;Lcom/google/android/gms/tasks/Task;)V

    return-void
.end method
