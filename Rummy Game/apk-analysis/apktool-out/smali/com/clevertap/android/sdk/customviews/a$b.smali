.class Lcom/clevertap/android/sdk/customviews/a$b;
.super Ljava/lang/Object;
.source "MediaPlayerRecyclerView.java"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/customviews/a;->d(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/customviews/a;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/customviews/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/customviews/a$b;->a:Lcom/clevertap/android/sdk/customviews/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/customviews/a$b;->a:Lcom/clevertap/android/sdk/customviews/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/customviews/a;->a(Lcom/clevertap/android/sdk/customviews/a;)Lcom/clevertap/android/sdk/inbox/e;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/clevertap/android/sdk/customviews/a$b;->a:Lcom/clevertap/android/sdk/customviews/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/customviews/a;->a(Lcom/clevertap/android/sdk/customviews/a;)Lcom/clevertap/android/sdk/inbox/e;

    move-result-object v0

    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView$d0;->a:Landroid/view/View;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/clevertap/android/sdk/customviews/a$b;->a:Lcom/clevertap/android/sdk/customviews/a;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/customviews/a;->j()V

    :cond_0
    return-void
.end method

.method public b(Landroid/view/View;)V
    .locals 0

    return-void
.end method
