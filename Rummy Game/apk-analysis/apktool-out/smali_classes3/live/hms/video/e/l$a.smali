.class final Llive/hms/video/e/l$a;
.super Lkotlin/u/d/m;
.source "NetworkObserverUseCase.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/l;-><init>(Lkotlinx/coroutines/flow/x;Llive/hms/video/e/p;Lkotlin/u/c/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Llive/hms/video/a/g/j/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Llive/hms/video/e/l$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/e/l$a;

    invoke-direct {v0}, Llive/hms/video/e/l$a;-><init>()V

    sput-object v0, Llive/hms/video/e/l$a;->a:Llive/hms/video/e/l$a;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/a/g/j/c;
    .locals 1

    .line 1
    new-instance v0, Llive/hms/video/a/g/j/c;

    invoke-direct {v0}, Llive/hms/video/a/g/j/c;-><init>()V

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/e/l$a;->a()Llive/hms/video/a/g/j/c;

    move-result-object v0

    return-object v0
.end method
