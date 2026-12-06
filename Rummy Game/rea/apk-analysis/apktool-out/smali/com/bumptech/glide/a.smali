.class final Lcom/bumptech/glide/a;
.super Ljava/lang/Object;
.source "GeneratedRequestManagerFactory.java"

# interfaces
.implements Lcom/bumptech/glide/l/p$b;


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/bumptech/glide/c;Lcom/bumptech/glide/l/l;Lcom/bumptech/glide/l/q;Landroid/content/Context;)Lcom/bumptech/glide/h;
    .locals 1

    .line 1
    new-instance v0, Lcom/dylanvann/fastimage/GlideRequests;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/dylanvann/fastimage/GlideRequests;-><init>(Lcom/bumptech/glide/c;Lcom/bumptech/glide/l/l;Lcom/bumptech/glide/l/q;Landroid/content/Context;)V

    return-object v0
.end method
