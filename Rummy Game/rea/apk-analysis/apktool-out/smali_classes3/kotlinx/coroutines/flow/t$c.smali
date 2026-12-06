.class final Lkotlinx/coroutines/flow/t$c;
.super Lkotlin/u/d/m;
.source "Zip.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/flow/t;->c()Lkotlin/u/c/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# static fields
.field public static final a:Lkotlinx/coroutines/flow/t$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lkotlinx/coroutines/flow/t$c;

    invoke-direct {v0}, Lkotlinx/coroutines/flow/t$c;-><init>()V

    sput-object v0, Lkotlinx/coroutines/flow/t$c;->a:Lkotlinx/coroutines/flow/t$c;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Void;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/flow/t$c;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
