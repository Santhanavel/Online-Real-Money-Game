.class public abstract Lcom/google/android/datatransport/runtime/z/j/q0;
.super Ljava/lang/Object;
.source "PersistedEvent.java"


# annotations
.annotation build Lcom/google/auto/value/AutoValue;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(JLcom/google/android/datatransport/runtime/p;Lcom/google/android/datatransport/runtime/j;)Lcom/google/android/datatransport/runtime/z/j/q0;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/z/j/h0;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/google/android/datatransport/runtime/z/j/h0;-><init>(JLcom/google/android/datatransport/runtime/p;Lcom/google/android/datatransport/runtime/j;)V

    return-object v0
.end method


# virtual methods
.method public abstract b()Lcom/google/android/datatransport/runtime/j;
.end method

.method public abstract c()J
.end method

.method public abstract d()Lcom/google/android/datatransport/runtime/p;
.end method
