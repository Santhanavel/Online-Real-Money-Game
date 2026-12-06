.class Lcom/clevertap/android/sdk/k0/a$b;
.super Ljava/lang/Object;
.source "CTFeatureFlagsController.java"

# interfaces
.implements Lcom/clevertap/android/sdk/task/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/k0/a;->m()V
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
.field final synthetic a:Lcom/clevertap/android/sdk/k0/a;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/k0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/k0/a$b;->a:Lcom/clevertap/android/sdk/k0/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/k0/a$b;->a:Lcom/clevertap/android/sdk/k0/a;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, v0, Lcom/clevertap/android/sdk/k0/a;->c:Z

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/k0/a$b;->a(Ljava/lang/Boolean;)V

    return-void
.end method
