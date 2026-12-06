.class public Lcom/google/firebase/dynamiclinks/internal/b;
.super Lcom/google/android/gms/common/internal/safeparcel/a;
.source "DynamicLinkData.java"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/firebase/dynamiclinks/internal/b;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:I

.field private d:J

.field private e:Landroid/os/Bundle;

.field private f:Landroid/net/Uri;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/firebase/dynamiclinks/internal/c;

    invoke-direct {v0}, Lcom/google/firebase/dynamiclinks/internal/c;-><init>()V

    sput-object v0, Lcom/google/firebase/dynamiclinks/internal/b;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IJLandroid/os/Bundle;Landroid/net/Uri;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/common/internal/safeparcel/a;-><init>()V

    const-wide/16 v0, 0x0

    .line 2
    iput-wide v0, p0, Lcom/google/firebase/dynamiclinks/internal/b;->d:J

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/google/firebase/dynamiclinks/internal/b;->e:Landroid/os/Bundle;

    .line 4
    iput-object p1, p0, Lcom/google/firebase/dynamiclinks/internal/b;->a:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/google/firebase/dynamiclinks/internal/b;->b:Ljava/lang/String;

    .line 6
    iput p3, p0, Lcom/google/firebase/dynamiclinks/internal/b;->c:I

    .line 7
    iput-wide p4, p0, Lcom/google/firebase/dynamiclinks/internal/b;->d:J

    .line 8
    iput-object p6, p0, Lcom/google/firebase/dynamiclinks/internal/b;->e:Landroid/os/Bundle;

    .line 9
    iput-object p7, p0, Lcom/google/firebase/dynamiclinks/internal/b;->f:Landroid/net/Uri;

    return-void
.end method


# virtual methods
.method public G()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/firebase/dynamiclinks/internal/b;->d:J

    return-wide v0
.end method

.method public H()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/dynamiclinks/internal/b;->b:Ljava/lang/String;

    return-object v0
.end method

.method public L()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/dynamiclinks/internal/b;->a:Ljava/lang/String;

    return-object v0
.end method

.method public T()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/dynamiclinks/internal/b;->e:Landroid/os/Bundle;

    if-nez v0, :cond_0

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    :cond_0
    return-object v0
.end method

.method public a0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/firebase/dynamiclinks/internal/b;->c:I

    return v0
.end method

.method public i0()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/dynamiclinks/internal/b;->f:Landroid/net/Uri;

    return-object v0
.end method

.method public j0(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/google/firebase/dynamiclinks/internal/b;->d:J

    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/google/firebase/dynamiclinks/internal/c;->c(Lcom/google/firebase/dynamiclinks/internal/b;Landroid/os/Parcel;I)V

    return-void
.end method
