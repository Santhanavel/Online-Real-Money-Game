.class Lcom/clevertap/android/sdk/o0/j$a;
.super Ljava/lang/Object;
.source "InAppResponse.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/o0/j;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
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
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Lcom/clevertap/android/sdk/o0/j;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/o0/j;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/o0/j$a;->b:Lcom/clevertap/android/sdk/o0/j;

    iput-object p2, p0, Lcom/clevertap/android/sdk/o0/j$a;->a:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/o0/j$a;->b:Lcom/clevertap/android/sdk/o0/j;

    invoke-static {v0}, Lcom/clevertap/android/sdk/o0/j;->b(Lcom/clevertap/android/sdk/o0/j;)Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->g()Lcom/clevertap/android/sdk/inapp/InAppController;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/o0/j$a;->a:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/inapp/InAppController;->x(Landroid/content/Context;)V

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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/o0/j$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
