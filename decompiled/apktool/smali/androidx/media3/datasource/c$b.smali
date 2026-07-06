.class public final Landroidx/media3/datasource/c$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/datasource/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/datasource/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Lb1/i;

.field private b:Lb1/n;

.field private c:Lcom/google/common/base/Predicate;

.field private d:Ljava/lang/String;

.field private e:I

.field private f:I

.field private g:Z

.field private h:Z

.field private i:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lb1/i;

    invoke-direct {v0}, Lb1/i;-><init>()V

    iput-object v0, p0, Landroidx/media3/datasource/c$b;->a:Lb1/i;

    const/16 v0, 0x1f40

    iput v0, p0, Landroidx/media3/datasource/c$b;->e:I

    iput v0, p0, Landroidx/media3/datasource/c$b;->f:I

    return-void
.end method


# virtual methods
.method public a()Landroidx/media3/datasource/c;
    .locals 11

    .prologue
    new-instance v10, Landroidx/media3/datasource/c;

    iget-object v1, p0, Landroidx/media3/datasource/c$b;->d:Ljava/lang/String;

    iget v2, p0, Landroidx/media3/datasource/c$b;->e:I

    iget v3, p0, Landroidx/media3/datasource/c$b;->f:I

    iget-boolean v4, p0, Landroidx/media3/datasource/c$b;->g:Z

    iget-boolean v5, p0, Landroidx/media3/datasource/c$b;->h:Z

    iget-object v6, p0, Landroidx/media3/datasource/c$b;->a:Lb1/i;

    iget-object v7, p0, Landroidx/media3/datasource/c$b;->c:Lcom/google/common/base/Predicate;

    iget-boolean v8, p0, Landroidx/media3/datasource/c$b;->i:Z

    const/4 v9, 0x0

    move-object v0, v10

    invoke-direct/range {v0 .. v9}, Landroidx/media3/datasource/c;-><init>(Ljava/lang/String;IIZZLb1/i;Lcom/google/common/base/Predicate;ZLandroidx/media3/datasource/c$a;)V

    iget-object v0, p0, Landroidx/media3/datasource/c$b;->b:Lb1/n;

    if-eqz v0, :cond_0

    invoke-virtual {v10, v0}, Lb1/a;->addTransferListener(Lb1/n;)V

    :cond_0
    return-object v10
.end method

.method public b(Ljava/lang/String;)Landroidx/media3/datasource/c$b;
    .locals 0

    iput-object p1, p0, Landroidx/media3/datasource/c$b;->d:Ljava/lang/String;

    return-object p0
.end method

.method public bridge synthetic createDataSource()Landroidx/media3/datasource/a;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/datasource/c$b;->a()Landroidx/media3/datasource/c;

    move-result-object v0

    return-object v0
.end method
