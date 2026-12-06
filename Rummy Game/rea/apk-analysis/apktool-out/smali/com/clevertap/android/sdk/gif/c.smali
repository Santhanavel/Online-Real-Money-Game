.class Lcom/clevertap/android/sdk/gif/c;
.super Ljava/lang/Object;
.source "GifHeader.java"


# instance fields
.field a:I

.field b:I

.field c:Lcom/clevertap/android/sdk/gif/b;

.field d:I

.field e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/clevertap/android/sdk/gif/b;",
            ">;"
        }
    .end annotation
.end field

.field f:[I

.field g:Z

.field h:I

.field i:I

.field j:I

.field k:I

.field l:I

.field m:I


# direct methods
.method constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/clevertap/android/sdk/gif/c;->d:I

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/clevertap/android/sdk/gif/c;->e:Ljava/util/List;

    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/clevertap/android/sdk/gif/c;->f:[I

    .line 5
    iput v0, p0, Lcom/clevertap/android/sdk/gif/c;->j:I

    .line 6
    iput v0, p0, Lcom/clevertap/android/sdk/gif/c;->l:I

    return-void
.end method
