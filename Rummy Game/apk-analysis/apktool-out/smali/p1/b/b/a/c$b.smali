.class public Lp1/b/b/a/c$b;
.super Ljava/lang/Object;
.source "DiskCacheConfig.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp1/b/b/a/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:Ljava/lang/String;

.field private c:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private d:J

.field private e:J

.field private f:J

.field private g:Lp1/b/b/a/h;

.field private h:Lcom/facebook/cache/common/CacheErrorLogger;

.field private i:Lcom/facebook/cache/common/CacheEventListener;

.field private j:Lp1/b/d/a/b;

.field private k:Z

.field private final l:Landroid/content/Context;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 3
    iput v0, p0, Lp1/b/b/a/c$b;->a:I

    const-string v0, "image_cache"

    .line 4
    iput-object v0, p0, Lp1/b/b/a/c$b;->b:Ljava/lang/String;

    const-wide/32 v0, 0x2800000

    .line 5
    iput-wide v0, p0, Lp1/b/b/a/c$b;->d:J

    const-wide/32 v0, 0xa00000

    .line 6
    iput-wide v0, p0, Lp1/b/b/a/c$b;->e:J

    const-wide/32 v0, 0x200000

    .line 7
    iput-wide v0, p0, Lp1/b/b/a/c$b;->f:J

    .line 8
    new-instance v0, Lp1/b/b/a/b;

    invoke-direct {v0}, Lp1/b/b/a/b;-><init>()V

    iput-object v0, p0, Lp1/b/b/a/c$b;->g:Lp1/b/b/a/h;

    .line 9
    iput-object p1, p0, Lp1/b/b/a/c$b;->l:Landroid/content/Context;

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;Lp1/b/b/a/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lp1/b/b/a/c$b;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method static synthetic a(Lp1/b/b/a/c$b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/b/b/a/c$b;->l:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic b(Lp1/b/b/a/c$b;)Lp1/b/d/c/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/b/b/a/c$b;->c:Lp1/b/d/c/n;

    return-object p0
.end method

.method static synthetic c(Lp1/b/b/a/c$b;)Lcom/facebook/cache/common/CacheEventListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/b/b/a/c$b;->i:Lcom/facebook/cache/common/CacheEventListener;

    return-object p0
.end method

.method static synthetic d(Lp1/b/b/a/c$b;Lp1/b/d/c/n;)Lp1/b/d/c/n;
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/b/b/a/c$b;->c:Lp1/b/d/c/n;

    return-object p1
.end method

.method static synthetic e(Lp1/b/b/a/c$b;)Lp1/b/d/a/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/b/b/a/c$b;->j:Lp1/b/d/a/b;

    return-object p0
.end method

.method static synthetic f(Lp1/b/b/a/c$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lp1/b/b/a/c$b;->k:Z

    return p0
.end method

.method static synthetic g(Lp1/b/b/a/c$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lp1/b/b/a/c$b;->a:I

    return p0
.end method

.method static synthetic h(Lp1/b/b/a/c$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/b/b/a/c$b;->b:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic i(Lp1/b/b/a/c$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lp1/b/b/a/c$b;->d:J

    return-wide v0
.end method

.method static synthetic j(Lp1/b/b/a/c$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lp1/b/b/a/c$b;->e:J

    return-wide v0
.end method

.method static synthetic k(Lp1/b/b/a/c$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lp1/b/b/a/c$b;->f:J

    return-wide v0
.end method

.method static synthetic l(Lp1/b/b/a/c$b;)Lp1/b/b/a/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/b/b/a/c$b;->g:Lp1/b/b/a/h;

    return-object p0
.end method

.method static synthetic m(Lp1/b/b/a/c$b;)Lcom/facebook/cache/common/CacheErrorLogger;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/b/b/a/c$b;->h:Lcom/facebook/cache/common/CacheErrorLogger;

    return-object p0
.end method


# virtual methods
.method public n()Lp1/b/b/a/c;
    .locals 1

    .line 1
    new-instance v0, Lp1/b/b/a/c;

    invoke-direct {v0, p0}, Lp1/b/b/a/c;-><init>(Lp1/b/b/a/c$b;)V

    return-object v0
.end method
