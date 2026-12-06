.class Lcom/clevertap/android/sdk/k0/a$d;
.super Ljava/lang/Object;
.source "CTFeatureFlagsController.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/k0/a;->o()V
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
.field final synthetic a:Lcom/clevertap/android/sdk/k0/a;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/k0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/k0/a$d;->a:Lcom/clevertap/android/sdk/k0/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a$d;->a:Lcom/clevertap/android/sdk/k0/a;

    iget-object v0, v0, Lcom/clevertap/android/sdk/k0/a;->e:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->d()Lcom/clevertap/android/sdk/g;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a$d;->a:Lcom/clevertap/android/sdk/k0/a;

    iget-object v0, v0, Lcom/clevertap/android/sdk/k0/a;->e:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/d;->d()Lcom/clevertap/android/sdk/g;

    move-result-object v0

    invoke-interface {v0}, Lcom/clevertap/android/sdk/g;->featureFlagsUpdated()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/k0/a$d;->a:Lcom/clevertap/android/sdk/k0/a;

    invoke-static {v1}, Lcom/clevertap/android/sdk/k0/a;->b(Lcom/clevertap/android/sdk/k0/a;)Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/k0/a$d;->a:Lcom/clevertap/android/sdk/k0/a;

    invoke-static {v2}, Lcom/clevertap/android/sdk/k0/a;->a(Lcom/clevertap/android/sdk/k0/a;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    :goto_0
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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/k0/a$d;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
