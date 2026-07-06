.class Landroidx/collection/b$a;
.super Landroidx/collection/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/collection/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "a"
.end annotation


# instance fields
.field final synthetic e:Landroidx/collection/b;


# direct methods
.method constructor <init>(Landroidx/collection/b;)V
    .locals 0

    iput-object p1, p0, Landroidx/collection/b$a;->e:Landroidx/collection/b;

    iget p1, p1, Landroidx/collection/b;->d:I

    invoke-direct {p0, p1}, Landroidx/collection/e;-><init>(I)V

    return-void
.end method


# virtual methods
.method protected a(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroidx/collection/b$a;->e:Landroidx/collection/b;

    invoke-virtual {v0, p1}, Landroidx/collection/b;->i(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method protected b(I)V
    .locals 1

    iget-object v0, p0, Landroidx/collection/b$a;->e:Landroidx/collection/b;

    invoke-virtual {v0, p1}, Landroidx/collection/b;->h(I)Ljava/lang/Object;

    return-void
.end method
