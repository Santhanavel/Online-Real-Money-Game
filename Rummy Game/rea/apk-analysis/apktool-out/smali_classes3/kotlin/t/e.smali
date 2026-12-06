.class public interface abstract Lkotlin/t/e;
.super Ljava/lang/Object;
.source "ContinuationInterceptor.kt"

# interfaces
.implements Lkotlin/t/g$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlin/t/e$b;,
        Lkotlin/t/e$a;
    }
.end annotation


# static fields
.field public static final O:Lkotlin/t/e$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lkotlin/t/e$b;->a:Lkotlin/t/e$b;

    sput-object v0, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    return-void
.end method


# virtual methods
.method public abstract c(Lkotlin/t/d;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "*>;)V"
        }
    .end annotation
.end method

.method public abstract f(Lkotlin/t/d;)Lkotlin/t/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/t/d<",
            "-TT;>;)",
            "Lkotlin/t/d<",
            "TT;>;"
        }
    .end annotation
.end method
