.class public Lb1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln;


# static fields
.field private static final a:Ljava/lang/String; = "b1"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)V
    .locals 1

    sget-object p1, Lb1;->a:Ljava/lang/String;

    const-string v0, "onCancel"

    invoke-static {p1, v0}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, Lb1;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public c(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 1

    sget-object p1, Lb1;->a:Ljava/lang/String;

    const-string v0, "onError"

    invoke-static {p1, v0}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 1

    sget-object p1, Lb1;->a:Ljava/lang/String;

    const-string v0, "onSuccess"

    invoke-static {p1, v0}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroid/os/Bundle;

    invoke-virtual {p0, p1}, Lb1;->d(Landroid/os/Bundle;)V

    return-void
.end method
