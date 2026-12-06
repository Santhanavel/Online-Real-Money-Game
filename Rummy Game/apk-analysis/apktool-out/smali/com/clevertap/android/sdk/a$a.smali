.class Lcom/clevertap/android/sdk/a$a;
.super Ljava/lang/Object;
.source "ActivityLifeCycleManager.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/a;->f(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/a;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/a$a;->a:Lcom/clevertap/android/sdk/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/a$a;->a:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->a(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/s;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->B()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/clevertap/android/sdk/a$a;->a:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->a(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/s;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->A()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/a$a;->a:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->b(Lcom/clevertap/android/sdk/a;)V

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/a$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
