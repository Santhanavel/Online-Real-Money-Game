.class Lcom/clevertap/android/sdk/inbox/CTInboxActivity$b;
.super Ljava/lang/Object;
.source "CTInboxActivity.java"

# interfaces
.implements Lcom/google/android/material/tabs/TabLayout$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inbox/CTInboxActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/inbox/CTInboxActivity;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inbox/CTInboxActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/CTInboxActivity$b;->a:Lcom/clevertap/android/sdk/inbox/CTInboxActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/google/android/material/tabs/TabLayout$g;)V
    .locals 0

    return-void
.end method

.method public b(Lcom/google/android/material/tabs/TabLayout$g;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/CTInboxActivity$b;->a:Lcom/clevertap/android/sdk/inbox/CTInboxActivity;

    iget-object v0, v0, Lcom/clevertap/android/sdk/inbox/CTInboxActivity;->a:Lcom/clevertap/android/sdk/inbox/l;

    .line 2
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$g;->f()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/inbox/l;->t(I)Landroidx/fragment/app/Fragment;

    move-result-object p1

    check-cast p1, Lcom/clevertap/android/sdk/inbox/h;

    .line 3
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/h;->j()Lcom/clevertap/android/sdk/customviews/a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/h;->j()Lcom/clevertap/android/sdk/customviews/a;

    move-result-object p1

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/customviews/a;->f()V

    :cond_0
    return-void
.end method

.method public c(Lcom/google/android/material/tabs/TabLayout$g;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/CTInboxActivity$b;->a:Lcom/clevertap/android/sdk/inbox/CTInboxActivity;

    iget-object v0, v0, Lcom/clevertap/android/sdk/inbox/CTInboxActivity;->a:Lcom/clevertap/android/sdk/inbox/l;

    .line 2
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$g;->f()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/inbox/l;->t(I)Landroidx/fragment/app/Fragment;

    move-result-object p1

    check-cast p1, Lcom/clevertap/android/sdk/inbox/h;

    .line 3
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/h;->j()Lcom/clevertap/android/sdk/customviews/a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/inbox/h;->j()Lcom/clevertap/android/sdk/customviews/a;

    move-result-object p1

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/customviews/a;->e()V

    :cond_0
    return-void
.end method
