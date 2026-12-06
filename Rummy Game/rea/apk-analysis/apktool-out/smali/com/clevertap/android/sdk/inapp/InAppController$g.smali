.class Lcom/clevertap/android/sdk/inapp/InAppController$g;
.super Ljava/lang/Object;
.source "InAppController.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inapp/InAppController;->p(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Lcom/clevertap/android/sdk/inapp/u;

.field final synthetic c:Lcom/clevertap/android/sdk/n;

.field final synthetic d:Lcom/clevertap/android/sdk/inapp/InAppController;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/InAppController$g;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/clevertap/android/sdk/inapp/InAppController$g;->b:Lcom/clevertap/android/sdk/inapp/u;

    iput-object p3, p0, Lcom/clevertap/android/sdk/inapp/InAppController$g;->c:Lcom/clevertap/android/sdk/n;

    iput-object p4, p0, Lcom/clevertap/android/sdk/inapp/InAppController$g;->d:Lcom/clevertap/android/sdk/inapp/InAppController;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/InAppController$g;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/InAppController$g;->b:Lcom/clevertap/android/sdk/inapp/u;

    iget-object v2, p0, Lcom/clevertap/android/sdk/inapp/InAppController$g;->c:Lcom/clevertap/android/sdk/n;

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/InAppController$g;->d:Lcom/clevertap/android/sdk/inapp/InAppController;

    invoke-static {v0, v1, v2, v3}, Lcom/clevertap/android/sdk/inapp/InAppController;->l(Landroid/content/Context;Lcom/clevertap/android/sdk/inapp/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/inapp/InAppController;)V

    return-void
.end method
