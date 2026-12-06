.class Lp1/b/b/a/c$a;
.super Ljava/lang/Object;
.source "DiskCacheConfig.java"

# interfaces
.implements Lp1/b/d/c/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp1/b/b/a/c;-><init>(Lp1/b/b/a/c$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lp1/b/d/c/n<",
        "Ljava/io/File;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lp1/b/b/a/c;


# direct methods
.method constructor <init>(Lp1/b/b/a/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/b/b/a/c$a;->a:Lp1/b/b/a/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/b/b/a/c$a;->a:Lp1/b/b/a/c;

    invoke-static {v0}, Lp1/b/b/a/c;->a(Lp1/b/b/a/c;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lp1/b/b/a/c$a;->a:Lp1/b/b/a/c;

    invoke-static {v0}, Lp1/b/b/a/c;->a(Lp1/b/b/a/c;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lp1/b/b/a/c$a;->a()Ljava/io/File;

    move-result-object v0

    return-object v0
.end method
