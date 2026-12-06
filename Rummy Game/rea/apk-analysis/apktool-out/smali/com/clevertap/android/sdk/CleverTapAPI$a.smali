.class Lcom/clevertap/android/sdk/CleverTapAPI$a;
.super Ljava/lang/Object;
.source "CleverTapAPI.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/CleverTapAPI;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)V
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
.field final synthetic a:Lcom/clevertap/android/sdk/CleverTapAPI;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/CleverTapAPI;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/CleverTapAPI$a;->a:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$a;->a:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->d(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->p()Lcom/clevertap/android/sdk/f0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/f0;->g()V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$a;->a:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->d(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->b0()V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/CleverTapAPI$a;->a:Lcom/clevertap/android/sdk/CleverTapAPI;

    invoke-static {v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->d(Lcom/clevertap/android/sdk/CleverTapAPI;)Lcom/clevertap/android/sdk/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->a0()V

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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/CleverTapAPI$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
