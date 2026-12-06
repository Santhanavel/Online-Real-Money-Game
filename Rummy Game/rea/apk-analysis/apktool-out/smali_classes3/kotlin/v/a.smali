.class public final Lkotlin/v/a;
.super Ljava/lang/Object;
.source "Delegates.kt"


# static fields
.field public static final a:Lkotlin/v/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lkotlin/v/a;

    invoke-direct {v0}, Lkotlin/v/a;-><init>()V

    sput-object v0, Lkotlin/v/a;->a:Lkotlin/v/a;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lkotlin/v/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lkotlin/v/c<",
            "Ljava/lang/Object;",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/v/b;

    invoke-direct {v0}, Lkotlin/v/b;-><init>()V

    return-object v0
.end method
