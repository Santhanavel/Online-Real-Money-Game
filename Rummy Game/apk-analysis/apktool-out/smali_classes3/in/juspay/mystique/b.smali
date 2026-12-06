.class public Lin/juspay/mystique/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static b:Lin/juspay/mystique/b;


# instance fields
.field private a:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x32

    .line 2
    invoke-virtual {p0, v0}, Lin/juspay/mystique/b;->a(I)V

    return-void
.end method

.method public static a()Lin/juspay/mystique/b;
    .locals 1

    .line 2
    sget-object v0, Lin/juspay/mystique/b;->b:Lin/juspay/mystique/b;

    if-nez v0, :cond_0

    .line 3
    new-instance v0, Lin/juspay/mystique/b;

    invoke-direct {v0}, Lin/juspay/mystique/b;-><init>()V

    sput-object v0, Lin/juspay/mystique/b;->b:Lin/juspay/mystique/b;

    .line 4
    :cond_0
    sget-object v0, Lin/juspay/mystique/b;->b:Lin/juspay/mystique/b;

    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 1

    .line 6
    iget-object v0, p0, Lin/juspay/mystique/b;->a:Landroid/util/LruCache;

    invoke-virtual {v0, p1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/Bitmap;

    return-object p1
.end method

.method public a(I)V
    .locals 1

    .line 1
    new-instance v0, Landroid/util/LruCache;

    invoke-direct {v0, p1}, Landroid/util/LruCache;-><init>(I)V

    iput-object v0, p0, Lin/juspay/mystique/b;->a:Landroid/util/LruCache;

    return-void
.end method

.method public a(Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 5
    iget-object v0, p0, Lin/juspay/mystique/b;->a:Landroid/util/LruCache;

    invoke-virtual {v0, p1, p2}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
