.class public final Lkotlin/collections/e;
.super Lkotlin/collections/c;
.source "ArrayDeque.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlin/collections/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lkotlin/collections/c<",
        "TE;>;"
    }
.end annotation


# static fields
.field public static final a:Lkotlin/collections/e$a;

.field private static final b:[Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lkotlin/collections/e$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lkotlin/collections/e$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lkotlin/collections/e;->a:Lkotlin/collections/e$a;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    .line 1
    sput-object v0, Lkotlin/collections/e;->b:[Ljava/lang/Object;

    return-void
.end method
