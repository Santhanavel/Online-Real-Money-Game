.class Lcom/clevertap/android/sdk/m$a;
.super Ljava/lang/Object;
.source "CleverTapFactory.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/m;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Lcom/clevertap/android/sdk/t;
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
.field final synthetic a:Lcom/clevertap/android/sdk/t;

.field final synthetic b:Lcom/clevertap/android/sdk/r;

.field final synthetic c:Lcom/clevertap/android/sdk/n;

.field final synthetic d:Landroid/content/Context;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/t;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/n;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/m$a;->a:Lcom/clevertap/android/sdk/t;

    iput-object p2, p0, Lcom/clevertap/android/sdk/m$a;->b:Lcom/clevertap/android/sdk/r;

    iput-object p3, p0, Lcom/clevertap/android/sdk/m$a;->c:Lcom/clevertap/android/sdk/n;

    iput-object p4, p0, Lcom/clevertap/android/sdk/m$a;->d:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m$a;->a:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/clevertap/android/sdk/m$a;->a:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/clevertap/android/sdk/m$a;->b:Lcom/clevertap/android/sdk/r;

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/m$a;->a:Lcom/clevertap/android/sdk/t;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/clevertap/android/sdk/m$a;->c:Lcom/clevertap/android/sdk/n;

    .line 4
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":async_deviceID"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Initializing InAppFC with device Id = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/clevertap/android/sdk/m$a;->a:Lcom/clevertap/android/sdk/t;

    .line 5
    invoke-virtual {v3}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 6
    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/clevertap/android/sdk/m$a;->b:Lcom/clevertap/android/sdk/r;

    new-instance v1, Lcom/clevertap/android/sdk/x;

    iget-object v2, p0, Lcom/clevertap/android/sdk/m$a;->d:Landroid/content/Context;

    iget-object v3, p0, Lcom/clevertap/android/sdk/m$a;->c:Lcom/clevertap/android/sdk/n;

    iget-object v4, p0, Lcom/clevertap/android/sdk/m$a;->a:Lcom/clevertap/android/sdk/t;

    .line 8
    invoke-virtual {v4}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v4

    invoke-virtual {v4}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v2, v3, v4}, Lcom/clevertap/android/sdk/x;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/r;->p(Lcom/clevertap/android/sdk/x;)V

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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/m$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
