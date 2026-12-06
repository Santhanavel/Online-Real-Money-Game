.class public final Ly0;
.super Landroidx/fragment/app/Fragment;
.source "SourceFile"

# interfaces
.implements Lu0;


# instance fields
.field private a:Lr0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    new-instance v0, Lr0;

    invoke-direct {v0, p0}, Lr0;-><init>(Lu0;)V

    iput-object v0, p0, Ly0;->a:Lr0;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    return-object v0
.end method

.method public a(Landroid/os/Bundle;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getFragmentManager()Landroidx/fragment/app/m;

    move-result-object v0

    const-string v1, "wrappedFragment"

    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/m;->q0(Landroid/os/Bundle;Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object p1

    return-object p1
.end method

.method public a()Lt0;
    .locals 1

    iget-object v0, p0, Ly0;->a:Lr0;

    return-object v0
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    iget-object v0, p0, Ly0;->a:Lr0;

    invoke-virtual {v0, p1}, Lr0;->e(Landroid/os/Bundle;)V

    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Ly0;->a:Lr0;

    invoke-virtual {v0, p1}, Lr0;->g(Landroid/os/Bundle;)V

    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    return-void
.end method
