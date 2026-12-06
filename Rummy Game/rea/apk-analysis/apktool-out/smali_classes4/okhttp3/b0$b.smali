.class public final Lokhttp3/b0$b;
.super Ljava/lang/Object;
.source "MultipartBody.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/b0$b$a;
    }
.end annotation


# static fields
.field public static final c:Lokhttp3/b0$b$a;


# instance fields
.field private final a:Lokhttp3/w;

.field private final b:Lokhttp3/e0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lokhttp3/b0$b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lokhttp3/b0$b$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lokhttp3/b0$b;->c:Lokhttp3/b0$b$a;

    return-void
.end method

.method private constructor <init>(Lokhttp3/w;Lokhttp3/e0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lokhttp3/b0$b;->a:Lokhttp3/w;

    iput-object p2, p0, Lokhttp3/b0$b;->b:Lokhttp3/e0;

    return-void
.end method

.method public synthetic constructor <init>(Lokhttp3/w;Lokhttp3/e0;Lkotlin/u/d/g;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lokhttp3/b0$b;-><init>(Lokhttp3/w;Lokhttp3/e0;)V

    return-void
.end method


# virtual methods
.method public final a()Lokhttp3/e0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/b0$b;->b:Lokhttp3/e0;

    return-object v0
.end method

.method public final b()Lokhttp3/w;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/b0$b;->a:Lokhttp3/w;

    return-object v0
.end method
