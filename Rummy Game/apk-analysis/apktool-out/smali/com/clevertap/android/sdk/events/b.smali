.class public Lcom/clevertap/android/sdk/events/b;
.super Ljava/lang/Object;
.source "EventDetail.java"


# instance fields
.field private final a:I

.field private final b:I

.field private final c:I

.field private final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(IIILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/clevertap/android/sdk/events/b;->a:I

    .line 3
    iput p2, p0, Lcom/clevertap/android/sdk/events/b;->b:I

    .line 4
    iput p3, p0, Lcom/clevertap/android/sdk/events/b;->c:I

    .line 5
    iput-object p4, p0, Lcom/clevertap/android/sdk/events/b;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/events/b;->a:I

    return v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/events/b;->b:I

    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/events/b;->c:I

    return v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/b;->d:Ljava/lang/String;

    return-object v0
.end method
