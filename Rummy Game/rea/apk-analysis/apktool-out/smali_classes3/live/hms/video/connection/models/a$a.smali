.class public final Llive/hms/video/connection/models/a$a;
.super Ljava/lang/Object;
.source "HMSConfiguration.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/connection/models/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Llive/hms/video/connection/models/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/signal/c/b;)Llive/hms/video/connection/models/a;
    .locals 10

    const-string v0, "config"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p1}, Llive/hms/video/signal/c/b;->b()Llive/hms/video/signal/c/f;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/signal/c/f;->a()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const-string v3, "HMSConfiguration"

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/signal/c/a;

    .line 3
    invoke-virtual {v2}, Llive/hms/video/signal/c/a;->b()Ljava/util/ArrayList;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    const-string v6, "server.urls[0]"

    invoke-static {v5, v6}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/String;

    const-string v7, "stun:"

    const/4 v8, 0x2

    const/4 v9, 0x0

    invoke-static {v5, v7, v4, v8, v9}, Lkotlin/text/g;->B(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 4
    sget-object v3, Llive/hms/video/c/f;->a:Llive/hms/video/c/f;

    invoke-virtual {v2}, Llive/hms/video/signal/c/a;->b()Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v3, v2}, Llive/hms/video/c/f;->a(Ljava/util/List;)Lorg/webrtc/PeerConnection$b;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {v2}, Llive/hms/video/signal/c/a;->b()Ljava/util/ArrayList;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5, v6}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/String;

    const-string v6, "turn:"

    invoke-static {v5, v6, v4, v8, v9}, Lkotlin/text/g;->B(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 6
    sget-object v3, Llive/hms/video/c/f;->a:Llive/hms/video/c/f;

    .line 7
    invoke-virtual {v2}, Llive/hms/video/signal/c/a;->b()Ljava/util/ArrayList;

    move-result-object v4

    .line 8
    invoke-virtual {v2}, Llive/hms/video/signal/c/a;->c()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 9
    invoke-virtual {v2}, Llive/hms/video/signal/c/a;->a()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v3, v4, v5, v2}, Llive/hms/video/c/f;->b(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/PeerConnection$b;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 11
    :cond_1
    sget-object v4, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v5, "Unknown server received: "

    invoke-static {v5, v2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v3, v2}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    const-string v1, "parsed ice-server: "

    .line 12
    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_3

    const/4 v4, 0x1

    :cond_3
    if-eqz v4, :cond_4

    .line 14
    new-instance p1, Llive/hms/video/connection/models/a;

    invoke-direct {p1, v0}, Llive/hms/video/connection/models/a;-><init>(Ljava/util/List;)V

    return-object p1

    :cond_4
    const-string v0, "Expected at least one ice-server in config="

    .line 15
    invoke-static {v0, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
