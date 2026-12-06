.class public abstract Lp1/c/a/c/b/j/g;
.super Lp1/c/a/c/b/j/b;

# interfaces
.implements Lp1/c/a/c/b/j/f;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.safetynet.internal.ISafetyNetCallbacks"

    invoke-direct {p0, v0}, Lp1/c/a/c/b/j/b;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected final j(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    const/4 p3, 0x1

    if-eq p1, p3, :cond_8

    const/4 p4, 0x2

    const/4 v0, 0x0

    if-eq p1, p4, :cond_7

    const/4 p4, 0x3

    if-eq p1, p4, :cond_6

    const/4 p4, 0x4

    if-eq p1, p4, :cond_5

    const/4 p4, 0x6

    if-eq p1, p4, :cond_4

    const/16 p4, 0x8

    if-eq p1, p4, :cond_3

    const/16 p4, 0xf

    if-eq p1, p4, :cond_2

    const/16 p4, 0xa

    if-eq p1, p4, :cond_1

    const/16 p4, 0xb

    if-eq p1, p4, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    invoke-interface {p0, p1}, Lp1/c/a/c/b/j/f;->g1(Lcom/google/android/gms/common/api/Status;)V

    goto/16 :goto_0

    :cond_1
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    invoke-static {p2}, Lp1/c/a/c/b/j/c;->c(Landroid/os/Parcel;)Z

    move-result p2

    invoke-interface {p0, p1, p2}, Lp1/c/a/c/b/j/f;->s1(Lcom/google/android/gms/common/api/Status;Z)V

    throw v0

    :cond_2
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    sget-object p3, Lp1/c/a/c/c/m;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p3}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lp1/c/a/c/c/m;

    invoke-interface {p0, p1, p2}, Lp1/c/a/c/b/j/f;->t1(Lcom/google/android/gms/common/api/Status;Lp1/c/a/c/c/m;)V

    throw v0

    :cond_3
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    sget-object p3, Lp1/c/a/c/c/i;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p3}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lp1/c/a/c/c/i;

    invoke-interface {p0, p1, p2}, Lp1/c/a/c/b/j/f;->p1(Lcom/google/android/gms/common/api/Status;Lp1/c/a/c/c/i;)V

    throw v0

    :cond_4
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    sget-object p3, Lp1/c/a/c/c/k;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p3}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lp1/c/a/c/c/k;

    invoke-interface {p0, p1, p2}, Lp1/c/a/c/b/j/f;->H0(Lcom/google/android/gms/common/api/Status;Lp1/c/a/c/c/k;)V

    throw v0

    :cond_5
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    invoke-static {p2}, Lp1/c/a/c/b/j/c;->c(Landroid/os/Parcel;)Z

    move-result p2

    invoke-interface {p0, p1, p2}, Lp1/c/a/c/b/j/f;->E1(Lcom/google/android/gms/common/api/Status;Z)V

    throw v0

    :cond_6
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    sget-object p3, Lp1/c/a/c/c/b;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p3}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lp1/c/a/c/c/b;

    invoke-interface {p0, p1, p2}, Lp1/c/a/c/b/j/f;->j0(Lcom/google/android/gms/common/api/Status;Lp1/c/a/c/c/b;)V

    throw v0

    :cond_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p0, p1}, Lp1/c/a/c/b/j/f;->a(Ljava/lang/String;)V

    throw v0

    :cond_8
    sget-object p1, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/api/Status;

    sget-object p4, Lp1/c/a/c/c/f;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p4}, Lp1/c/a/c/b/j/c;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p2

    check-cast p2, Lp1/c/a/c/c/f;

    invoke-interface {p0, p1, p2}, Lp1/c/a/c/b/j/f;->B(Lcom/google/android/gms/common/api/Status;Lp1/c/a/c/c/f;)V

    :goto_0
    return p3
.end method
