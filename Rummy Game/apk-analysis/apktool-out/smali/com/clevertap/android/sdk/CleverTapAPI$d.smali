.class Lcom/clevertap/android/sdk/CleverTapAPI$d;
.super Ljava/lang/Object;
.source "CleverTapAPI.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/CleverTapAPI;->t1(Z)V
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
.field final synthetic a:Z

.field final synthetic b:Lcom/clevertap/android/sdk/CleverTapAPI;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/CleverTapAPI;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    iput-boolean p2, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->a:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2
    iget-boolean v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->a:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "ct_optout"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-boolean v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->a:Z

    if-eqz v1, :cond_0

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-virtual {v1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->V0(Ljava/util/Map;)V

    .line 5
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->d(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->h()Lcom/clevertap/android/sdk/s;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/s;->O(Z)V

    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v1}, Lcom/clevertap/android/sdk/CleverTapAPI;->d(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/t;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/t;->h()Lcom/clevertap/android/sdk/s;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/s;->O(Z)V

    .line 7
    iget-object v1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-virtual {v1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->V0(Ljava/util/Map;)V

    .line 8
    :goto_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->d(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->X()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->c(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    .line 10
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Unable to persist user OptOut state, storage key is null"

    invoke-virtual {v0, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 11
    :cond_1
    iget-object v2, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->f(Lcom/clevertap/android/sdk/CleverTapAPI;)Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v3}, Lcom/clevertap/android/sdk/CleverTapAPI;->g(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/n;

    move-result-object v3

    invoke-static {v3, v0}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-boolean v3, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->a:Z

    invoke-static {v2, v0, v3}, Lcom/clevertap/android/sdk/g0;->n(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 12
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->c(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->b:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/CleverTapAPI;->G()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Set current user OptOut state to: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v4, p0, Lcom/clevertap/android/sdk/CleverTapAPI$d;->a:Z

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI$d;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
