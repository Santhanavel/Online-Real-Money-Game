.class public Lcom/google/firebase/dynamiclinks/c;
.super Ljava/lang/Object;
.source "PendingDynamicLinkData.java"


# instance fields
.field private final a:Lcom/google/firebase/dynamiclinks/internal/d;

.field private final b:Lcom/google/firebase/dynamiclinks/internal/b;


# direct methods
.method public constructor <init>(Lcom/google/firebase/dynamiclinks/internal/b;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/google/firebase/dynamiclinks/c;->b:Lcom/google/firebase/dynamiclinks/internal/b;

    .line 3
    iput-object p1, p0, Lcom/google/firebase/dynamiclinks/c;->a:Lcom/google/firebase/dynamiclinks/internal/d;

    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/google/firebase/dynamiclinks/internal/b;->G()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_1

    .line 5
    invoke-static {}, Lcom/google/android/gms/common/util/i;->d()Lcom/google/android/gms/common/util/f;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/android/gms/common/util/f;->a()J

    move-result-wide v0

    .line 6
    invoke-virtual {p1, v0, v1}, Lcom/google/firebase/dynamiclinks/internal/b;->j0(J)V

    .line 7
    :cond_1
    iput-object p1, p0, Lcom/google/firebase/dynamiclinks/c;->b:Lcom/google/firebase/dynamiclinks/internal/b;

    .line 8
    new-instance v0, Lcom/google/firebase/dynamiclinks/internal/d;

    invoke-direct {v0, p1}, Lcom/google/firebase/dynamiclinks/internal/d;-><init>(Lcom/google/firebase/dynamiclinks/internal/b;)V

    iput-object v0, p0, Lcom/google/firebase/dynamiclinks/c;->a:Lcom/google/firebase/dynamiclinks/internal/d;

    return-void
.end method


# virtual methods
.method public a()Landroid/net/Uri;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/dynamiclinks/c;->b:Lcom/google/firebase/dynamiclinks/internal/b;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/google/firebase/dynamiclinks/internal/b;->H()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    return-object v0

    :cond_1
    return-object v1
.end method

.method public b()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/dynamiclinks/c;->b:Lcom/google/firebase/dynamiclinks/internal/b;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    invoke-virtual {v0}, Lcom/google/firebase/dynamiclinks/internal/b;->a0()I

    move-result v0

    return v0
.end method

.method public c()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/dynamiclinks/c;->a:Lcom/google/firebase/dynamiclinks/internal/d;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    return-object v0

    .line 3
    :cond_0
    invoke-virtual {v0}, Lcom/google/firebase/dynamiclinks/internal/d;->a()Landroid/os/Bundle;

    move-result-object v0

    return-object v0
.end method
