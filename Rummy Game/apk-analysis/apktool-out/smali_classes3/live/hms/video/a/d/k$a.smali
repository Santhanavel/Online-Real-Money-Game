.class final synthetic Llive/hms/video/a/d/k$a;
.super Lkotlin/u/d/j;
.source "SubscribeVideoTrackDegrader.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/k;-><init>(Llive/hms/video/e/p;Lkotlin/u/c/l;Llive/hms/video/sdk/managers/local/muteonphonecall/a;Llive/hms/video/a/d/j;Llive/hms/video/a/d/p;ILkotlin/u/d/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1000
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/j;",
        "Lkotlin/u/c/a<",
        "Ljava/util/Collection<",
        "+",
        "Llive/hms/video/media/tracks/g;",
        ">;>;"
    }
.end annotation


# direct methods
.method constructor <init>(Llive/hms/video/sdk/managers/local/muteonphonecall/a;)V
    .locals 7

    const-class v3, Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    const/4 v1, 0x0

    const-string v4, "getAllActiveVideoTracks"

    const-string v5, "getAllActiveVideoTracks()Ljava/util/Collection;"

    const/4 v6, 0x0

    move-object v0, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v6}, Lkotlin/u/d/j;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/a/d/k$a;->m()Ljava/util/Collection;

    move-result-object v0

    return-object v0
.end method

.method public final m()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Llive/hms/video/media/tracks/g;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lkotlin/u/d/c;->b:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    invoke-virtual {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/a;->a()Ljava/util/Collection;

    move-result-object v0

    return-object v0
.end method
