.class Lcom/clevertap/android/sdk/product_config/d$a;
.super Ljava/lang/Object;
.source "ProductConfigSettings.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/product_config/d;->d(Lcom/clevertap/android/sdk/p0/b;)V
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
.field final synthetic a:Lcom/clevertap/android/sdk/p0/b;

.field final synthetic b:Lcom/clevertap/android/sdk/product_config/d;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/product_config/d;Lcom/clevertap/android/sdk/p0/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/product_config/d$a;->b:Lcom/clevertap/android/sdk/product_config/d;

    iput-object p2, p0, Lcom/clevertap/android/sdk/product_config/d$a;->a:Lcom/clevertap/android/sdk/p0/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/product_config/d$a;->b:Lcom/clevertap/android/sdk/product_config/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/product_config/d;->f()Ljava/lang/String;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/product_config/d$a;->a:Lcom/clevertap/android/sdk/p0/b;

    invoke-virtual {v1, v0}, Lcom/clevertap/android/sdk/p0/b;->b(Ljava/lang/String;)V

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/product_config/d$a;->b:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {v1}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/product_config/d$a;->b:Lcom/clevertap/android/sdk/product_config/d;

    .line 5
    invoke-static {v2}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-static {v2}, Lcom/clevertap/android/sdk/product_config/e;->a(Lcom/clevertap/android/sdk/n;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Deleted settings file"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 6
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    .line 7
    iget-object v1, p0, Lcom/clevertap/android/sdk/product_config/d$a;->b:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {v1}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/product_config/d$a;->b:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {v2}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-static {v2}, Lcom/clevertap/android/sdk/product_config/e;->a(Lcom/clevertap/android/sdk/n;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Error while resetting settings"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Exception;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 9
    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    const/4 v0, 0x0

    .line 10
    monitor-exit p0

    return-object v0

    .line 11
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/product_config/d$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
