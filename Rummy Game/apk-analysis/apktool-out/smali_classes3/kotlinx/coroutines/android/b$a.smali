.class public final Lkotlinx/coroutines/android/b$a;
.super Ljava/lang/Object;
.source "Runnable.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/android/b;->g(JLkotlinx/coroutines/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/n;

.field final synthetic b:Lkotlinx/coroutines/android/b;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/n;Lkotlinx/coroutines/android/b;)V
    .locals 0

    iput-object p1, p0, Lkotlinx/coroutines/android/b$a;->a:Lkotlinx/coroutines/n;

    iput-object p2, p0, Lkotlinx/coroutines/android/b$a;->b:Lkotlinx/coroutines/android/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/android/b$a;->a:Lkotlinx/coroutines/n;

    iget-object v1, p0, Lkotlinx/coroutines/android/b$a;->b:Lkotlinx/coroutines/android/b;

    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    invoke-interface {v0, v1, v2}, Lkotlinx/coroutines/n;->n(Lkotlinx/coroutines/i0;Ljava/lang/Object;)V

    return-void
.end method
