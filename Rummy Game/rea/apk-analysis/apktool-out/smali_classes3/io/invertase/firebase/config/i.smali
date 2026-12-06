.class public final synthetic Lio/invertase/firebase/config/i;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Landroid/os/Bundle;

.field public final synthetic b:Lcom/google/firebase/h;


# direct methods
.method public synthetic constructor <init>(Landroid/os/Bundle;Lcom/google/firebase/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/invertase/firebase/config/i;->a:Landroid/os/Bundle;

    iput-object p2, p0, Lio/invertase/firebase/config/i;->b:Lcom/google/firebase/h;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lio/invertase/firebase/config/i;->a:Landroid/os/Bundle;

    iget-object v1, p0, Lio/invertase/firebase/config/i;->b:Lcom/google/firebase/h;

    invoke-static {v0, v1}, Lio/invertase/firebase/config/UniversalFirebaseConfigModule;->b(Landroid/os/Bundle;Lcom/google/firebase/h;)Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
