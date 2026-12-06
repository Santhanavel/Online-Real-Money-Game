.class public final Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;
.super Ljava/lang/Object;
.source "MuteOnPhoneCallManager.kt"

# interfaces
.implements Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/b;->d(Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

.field final synthetic b:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Llive/hms/video/sdk/managers/local/muteonphonecall/b;Lkotlin/u/c/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/b;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    iput-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;->b:Lkotlin/u/c/l;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Boolean;
    .locals 2

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :goto_0
    return-object v1
.end method

.method public b(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;->b:Lkotlin/u/c/l;

    .line 2
    invoke-virtual {v0}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    xor-int/lit8 v3, p1, 0x1

    .line 3
    invoke-virtual {v2, v3}, Llive/hms/video/media/tracks/c;->u(Z)V

    if-eqz p1, :cond_2

    .line 4
    sget-object p1, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_UNMUTED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    goto :goto_0

    :cond_2
    sget-object p1, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_MUTED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    .line 5
    :goto_0
    new-instance v3, Llive/hms/video/sdk/models/x$h;

    invoke-direct {v3, p1, v2, v0}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-static {v3}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-interface {v1, p1}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    return-void
.end method

.method public c(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;->b:Lkotlin/u/c/l;

    .line 2
    invoke-virtual {v0}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    xor-int/lit8 v3, p1, 0x1

    .line 3
    invoke-virtual {v2, v3}, Llive/hms/video/media/tracks/e;->y(Z)V

    if-eqz p1, :cond_2

    .line 4
    sget-object p1, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_UNMUTED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    goto :goto_0

    :cond_2
    sget-object p1, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_MUTED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    .line 5
    :goto_0
    new-instance v3, Llive/hms/video/sdk/models/x$h;

    invoke-direct {v3, p1, v2, v0}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-static {v3}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-interface {v1, p1}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    return-void
.end method

.method public d()Ljava/lang/Boolean;
    .locals 2

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :goto_0
    return-object v1
.end method
