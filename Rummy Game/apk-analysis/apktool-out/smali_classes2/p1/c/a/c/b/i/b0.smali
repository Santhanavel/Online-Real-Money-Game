.class final Lp1/c/a/c/b/i/b0;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-location@@18.0.0"

# interfaces
.implements Lp1/c/a/c/b/i/y;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lp1/c/a/c/b/i/y<",
        "Lp1/c/a/c/b/i/h;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lp1/c/a/c/b/i/c0;


# direct methods
.method constructor <init>(Lp1/c/a/c/b/i/c0;)V
    .locals 0

    iput-object p1, p0, Lp1/c/a/c/b/i/b0;->a:Lp1/c/a/c/b/i/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lp1/c/a/c/b/i/h;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/DeadObjectException;
        }
    .end annotation

    iget-object v0, p0, Lp1/c/a/c/b/i/b0;->a:Lp1/c/a/c/b/i/c0;

    .line 1
    invoke-virtual {v0}, Lcom/google/android/gms/common/internal/c;->H()Landroid/os/IInterface;

    move-result-object v0

    check-cast v0, Lp1/c/a/c/b/i/h;

    return-object v0
.end method
