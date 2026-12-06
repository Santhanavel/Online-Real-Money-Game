.class final Llive/hms/video/sdk/managers/local/muteonphonecall/b$b;
.super Lkotlin/u/d/m;
.source "MuteOnPhoneCallManager.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/b;->d(Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/l<",
        "Llive/hms/video/sdk/models/enums/HMSRoomUpdate;",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/u/c/l;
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
.method constructor <init>(Lkotlin/u/c/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$b;->a:Lkotlin/u/c/l;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V
    .locals 2

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$b;->a:Lkotlin/u/c/l;

    new-instance v1, Llive/hms/video/sdk/models/x$g;

    invoke-direct {v1, p1}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-static {v1}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-virtual {p0, p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/b$b;->a(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
