.class public final Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a$a;
.super Lkotlin/t/j/a/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.managers.local.muteonphonecall.helpers.PhoneMutingUseCase$execute$$inlined$filter$1$2"
    f = "PhoneMutingUseCase.kt"
    l = {
        0xe0
    }
    m = "emit"
.end annotation


# instance fields
.field synthetic a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a;


# direct methods
.method public constructor <init>(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a;Lkotlin/t/d;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a$a;->c:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a$a;->a:Ljava/lang/Object;

    iget p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a$a;->b:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a$a;->b:I

    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a$a;->c:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a$a;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
