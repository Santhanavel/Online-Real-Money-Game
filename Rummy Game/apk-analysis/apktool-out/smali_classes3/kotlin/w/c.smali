.class public abstract Lkotlin/w/c;
.super Ljava/lang/Object;
.source "Random.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlin/w/c$a;
    }
.end annotation


# static fields
.field public static final a:Lkotlin/w/c$a;

.field private static final b:Lkotlin/w/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lkotlin/w/c$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lkotlin/w/c$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lkotlin/w/c;->a:Lkotlin/w/c$a;

    .line 1
    sget-object v0, Lkotlin/internal/b;->a:Lkotlin/internal/a;

    invoke-virtual {v0}, Lkotlin/internal/a;->b()Lkotlin/w/c;

    move-result-object v0

    sput-object v0, Lkotlin/w/c;->b:Lkotlin/w/c;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic a()Lkotlin/w/c;
    .locals 1

    .line 1
    sget-object v0, Lkotlin/w/c;->b:Lkotlin/w/c;

    return-object v0
.end method


# virtual methods
.method public abstract b()I
.end method

.method public abstract c(I)I
.end method
