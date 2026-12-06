.class Lcom/clevertap/android/sdk/inbox/d$a$a;
.super Ljava/lang/Object;
.source "CTIconMessageViewHolder.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inbox/d$a;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/inbox/h;

.field final synthetic b:Lcom/clevertap/android/sdk/inbox/d$a;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inbox/d$a;Lcom/clevertap/android/sdk/inbox/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/d$a$a;->b:Lcom/clevertap/android/sdk/inbox/d$a;

    iput-object p2, p0, Lcom/clevertap/android/sdk/inbox/d$a$a;->a:Lcom/clevertap/android/sdk/inbox/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/d$a$a;->b:Lcom/clevertap/android/sdk/inbox/d$a;

    iget-object v0, v0, Lcom/clevertap/android/sdk/inbox/d$a;->b:Lcom/clevertap/android/sdk/inbox/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inbox/d;->Z(Lcom/clevertap/android/sdk/inbox/d;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ImageView;->getVisibility()I

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/d$a$a;->a:Lcom/clevertap/android/sdk/inbox/h;

    const/4 v1, 0x0

    iget-object v2, p0, Lcom/clevertap/android/sdk/inbox/d$a$a;->b:Lcom/clevertap/android/sdk/inbox/d$a;

    iget v2, v2, Lcom/clevertap/android/sdk/inbox/d$a;->a:I

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/inbox/h;->f(Landroid/os/Bundle;I)V

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/d$a$a;->b:Lcom/clevertap/android/sdk/inbox/d$a;

    iget-object v0, v0, Lcom/clevertap/android/sdk/inbox/d$a;->b:Lcom/clevertap/android/sdk/inbox/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inbox/d;->Z(Lcom/clevertap/android/sdk/inbox/d;)Landroid/widget/ImageView;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    return-void
.end method
