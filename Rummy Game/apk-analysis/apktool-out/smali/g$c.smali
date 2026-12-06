.class Lg$c;
.super Lj1;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg;->p(Landroid/content/Context;[Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj1<",
        "Landroid/os/Bundle;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic b:[Ljava/lang/String;

.field final synthetic c:Landroid/os/Bundle;


# direct methods
.method constructor <init>(Lg;[Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    iput-object p2, p0, Lg$c;->b:[Ljava/lang/String;

    iput-object p3, p0, Lg$c;->c:Landroid/os/Bundle;

    invoke-direct {p0}, Lj1;-><init>()V

    return-void
.end method


# virtual methods
.method protected bridge synthetic b(Landroid/content/Context;La2;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;,
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lg$c;->c(Landroid/content/Context;La2;)Landroid/os/Bundle;

    move-result-object p1

    return-object p1
.end method

.method protected c(Landroid/content/Context;La2;)Landroid/os/Bundle;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;,
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lg$c;->b:[Ljava/lang/String;

    iget-object v1, p0, Lg$c;->c:Landroid/os/Bundle;

    invoke-static {p1, v0, p2, v1}, Lg;->q(Landroid/content/Context;[Ljava/lang/String;La2;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p1

    return-object p1
.end method
