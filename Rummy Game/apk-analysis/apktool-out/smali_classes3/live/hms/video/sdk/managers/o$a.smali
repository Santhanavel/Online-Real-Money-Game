.class final Llive/hms/video/sdk/managers/o$a;
.super Lkotlin/u/d/m;
.source "ReconnectPeerListManager.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/o;->b(Llive/hms/video/sdk/models/k$p;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/l<",
        "Llive/hms/video/sdk/models/n;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/sdk/models/k$p;


# direct methods
.method constructor <init>(Llive/hms/video/sdk/models/k$p;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/sdk/managers/o$a;->a:Llive/hms/video/sdk/models/k$p;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/sdk/models/n;)Z
    .locals 2

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/o$a;->a:Llive/hms/video/sdk/models/k$p;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/k$p;->c()Ljava/util/HashMap;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    xor-int/2addr v1, p1

    :goto_0
    return v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Llive/hms/video/sdk/models/n;

    invoke-virtual {p0, p1}, Llive/hms/video/sdk/managers/o$a;->a(Llive/hms/video/sdk/models/n;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
