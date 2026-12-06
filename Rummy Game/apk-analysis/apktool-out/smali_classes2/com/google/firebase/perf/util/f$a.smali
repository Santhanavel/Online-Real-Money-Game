.class Lcom/google/firebase/perf/util/f$a;
.super Ljava/lang/Object;
.source "Timer.java"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/perf/util/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Lcom/google/firebase/perf/util/f;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/os/Parcel;)Lcom/google/firebase/perf/util/f;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/firebase/perf/util/f;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/google/firebase/perf/util/f;-><init>(Landroid/os/Parcel;Lcom/google/firebase/perf/util/f$a;)V

    return-object v0
.end method

.method public b(I)[Lcom/google/firebase/perf/util/f;
    .locals 0

    .line 1
    new-array p1, p1, [Lcom/google/firebase/perf/util/f;

    return-object p1
.end method

.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/firebase/perf/util/f$a;->a(Landroid/os/Parcel;)Lcom/google/firebase/perf/util/f;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/firebase/perf/util/f$a;->b(I)[Lcom/google/firebase/perf/util/f;

    move-result-object p1

    return-object p1
.end method
