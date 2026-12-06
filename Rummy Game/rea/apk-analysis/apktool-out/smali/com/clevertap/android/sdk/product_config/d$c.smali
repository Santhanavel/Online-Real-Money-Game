.class Lcom/clevertap/android/sdk/product_config/d$c;
.super Ljava/lang/Object;
.source "ProductConfigSettings.java"

# interfaces
.implements Lcom/clevertap/android/sdk/task/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/product_config/d;->y()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/clevertap/android/sdk/task/g<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/product_config/d;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/product_config/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/product_config/d$c;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/clevertap/android/sdk/product_config/d$c;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {p1}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object p1

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/product_config/d$c;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/product_config/e;->a(Lcom/clevertap/android/sdk/n;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Product Config settings: writing Success "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/clevertap/android/sdk/product_config/d$c;->a:Lcom/clevertap/android/sdk/product_config/d;

    .line 3
    invoke-static {v2}, Lcom/clevertap/android/sdk/product_config/d;->b(Lcom/clevertap/android/sdk/product_config/d;)Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 4
    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/product_config/d$c;->a:Lcom/clevertap/android/sdk/product_config/d;

    invoke-static {p1}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object p1

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/product_config/d$c;->a:Lcom/clevertap/android/sdk/product_config/d;

    .line 6
    invoke-static {v0}, Lcom/clevertap/android/sdk/product_config/d;->a(Lcom/clevertap/android/sdk/product_config/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/product_config/e;->a(Lcom/clevertap/android/sdk/n;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Product Config settings: writing Failed"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/product_config/d$c;->a(Ljava/lang/Boolean;)V

    return-void
.end method
