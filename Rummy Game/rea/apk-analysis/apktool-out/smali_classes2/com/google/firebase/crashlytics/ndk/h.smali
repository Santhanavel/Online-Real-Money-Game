.class Lcom/google/firebase/crashlytics/ndk/h;
.super Ljava/lang/Object;
.source "SessionFilesProvider.java"

# interfaces
.implements Lcom/google/firebase/crashlytics/h/g;


# instance fields
.field private final a:Lcom/google/firebase/crashlytics/ndk/g;


# direct methods
.method constructor <init>(Lcom/google/firebase/crashlytics/ndk/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/firebase/crashlytics/ndk/h;->a:Lcom/google/firebase/crashlytics/ndk/g;

    return-void
.end method


# virtual methods
.method public a()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/ndk/h;->a:Lcom/google/firebase/crashlytics/ndk/g;

    iget-object v0, v0, Lcom/google/firebase/crashlytics/ndk/g;->d:Ljava/io/File;

    return-object v0
.end method

.method public b()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/ndk/h;->a:Lcom/google/firebase/crashlytics/ndk/g;

    iget-object v0, v0, Lcom/google/firebase/crashlytics/ndk/g;->f:Ljava/io/File;

    return-object v0
.end method

.method public c()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/ndk/h;->a:Lcom/google/firebase/crashlytics/ndk/g;

    iget-object v0, v0, Lcom/google/firebase/crashlytics/ndk/g;->e:Ljava/io/File;

    return-object v0
.end method

.method public d()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/ndk/h;->a:Lcom/google/firebase/crashlytics/ndk/g;

    iget-object v0, v0, Lcom/google/firebase/crashlytics/ndk/g;->a:Ljava/io/File;

    return-object v0
.end method

.method public e()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/ndk/h;->a:Lcom/google/firebase/crashlytics/ndk/g;

    iget-object v0, v0, Lcom/google/firebase/crashlytics/ndk/g;->c:Ljava/io/File;

    return-object v0
.end method

.method public f()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/ndk/h;->a:Lcom/google/firebase/crashlytics/ndk/g;

    iget-object v0, v0, Lcom/google/firebase/crashlytics/ndk/g;->b:Ljava/io/File;

    return-object v0
.end method
