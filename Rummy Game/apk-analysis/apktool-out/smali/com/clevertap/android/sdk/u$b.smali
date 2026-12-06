.class Lcom/clevertap/android/sdk/u$b;
.super Ljava/lang/Object;
.source "DeviceInfo.java"

# interfaces
.implements Lcom/clevertap/android/sdk/task/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/u;->W(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/clevertap/android/sdk/task/g<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/u;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/u$b;->a:Lcom/clevertap/android/sdk/u;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Void;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/clevertap/android/sdk/u$b;->a:Lcom/clevertap/android/sdk/u;

    invoke-static {p1}, Lcom/clevertap/android/sdk/u;->e(Lcom/clevertap/android/sdk/u;)Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/clevertap/android/sdk/u$b;->a:Lcom/clevertap/android/sdk/u;

    invoke-static {v1}, Lcom/clevertap/android/sdk/u;->d(Lcom/clevertap/android/sdk/u;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ":async_deviceID"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "DeviceID initialized successfully!"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/u$b;->a:Lcom/clevertap/android/sdk/u;

    invoke-static {p1}, Lcom/clevertap/android/sdk/u;->b(Lcom/clevertap/android/sdk/u;)Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/u$b;->a:Lcom/clevertap/android/sdk/u;

    invoke-static {v0}, Lcom/clevertap/android/sdk/u;->d(Lcom/clevertap/android/sdk/u;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->s0(Landroid/content/Context;Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/CleverTapAPI;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/u$b;->a:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->x(Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/u$b;->a(Ljava/lang/Void;)V

    return-void
.end method
