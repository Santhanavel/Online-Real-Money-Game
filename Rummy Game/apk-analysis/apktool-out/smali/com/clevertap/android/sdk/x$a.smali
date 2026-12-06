.class Lcom/clevertap/android/sdk/x$a;
.super Ljava/lang/Object;
.source "InAppFCManager.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/x;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)V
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
.field final synthetic a:Lcom/clevertap/android/sdk/x;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/x$a;->a:Lcom/clevertap/android/sdk/x;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/x$a;->a:Lcom/clevertap/android/sdk/x;

    invoke-static {v0}, Lcom/clevertap/android/sdk/x;->a(Lcom/clevertap/android/sdk/x;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/x;->b(Lcom/clevertap/android/sdk/x;Ljava/lang/String;)V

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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/x$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
