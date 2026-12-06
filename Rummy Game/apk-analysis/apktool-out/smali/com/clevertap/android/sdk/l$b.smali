.class Lcom/clevertap/android/sdk/l$b;
.super Ljava/lang/Object;
.source "CallbackManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/l;->m(Ljava/util/ArrayList;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/util/ArrayList;

.field final synthetic b:Lcom/clevertap/android/sdk/l;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/l;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/l$b;->b:Lcom/clevertap/android/sdk/l;

    iput-object p2, p0, Lcom/clevertap/android/sdk/l$b;->a:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l$b;->b:Lcom/clevertap/android/sdk/l;

    invoke-static {v0}, Lcom/clevertap/android/sdk/l;->z(Lcom/clevertap/android/sdk/l;)Ljava/lang/ref/WeakReference;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/clevertap/android/sdk/l$b;->b:Lcom/clevertap/android/sdk/l;

    .line 2
    invoke-static {v0}, Lcom/clevertap/android/sdk/l;->z(Lcom/clevertap/android/sdk/l;)Ljava/lang/ref/WeakReference;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/l$b;->b:Lcom/clevertap/android/sdk/l;

    invoke-static {v0}, Lcom/clevertap/android/sdk/l;->z(Lcom/clevertap/android/sdk/l;)Ljava/lang/ref/WeakReference;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/displayunits/b;

    iget-object v1, p0, Lcom/clevertap/android/sdk/l$b;->a:Ljava/util/ArrayList;

    invoke-interface {v0, v1}, Lcom/clevertap/android/sdk/displayunits/b;->onDisplayUnitsLoaded(Ljava/util/ArrayList;)V

    :cond_0
    return-void
.end method
