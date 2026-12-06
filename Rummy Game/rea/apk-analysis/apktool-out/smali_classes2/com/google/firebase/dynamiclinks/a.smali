.class public final Lcom/google/firebase/dynamiclinks/a;
.super Ljava/lang/Object;
.source "DynamicLink.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/dynamiclinks/a$g;,
        Lcom/google/firebase/dynamiclinks/a$h;,
        Lcom/google/firebase/dynamiclinks/a$f;,
        Lcom/google/firebase/dynamiclinks/a$d;,
        Lcom/google/firebase/dynamiclinks/a$e;,
        Lcom/google/firebase/dynamiclinks/a$b;,
        Lcom/google/firebase/dynamiclinks/a$c;
    }
.end annotation


# instance fields
.field private final a:Landroid/os/Bundle;


# direct methods
.method constructor <init>(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/firebase/dynamiclinks/a;->a:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public a()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/dynamiclinks/a;->a:Landroid/os/Bundle;

    invoke-static {v0}, Lcom/google/firebase/dynamiclinks/internal/g;->f(Landroid/os/Bundle;)Landroid/net/Uri;

    move-result-object v0

    return-object v0
.end method
