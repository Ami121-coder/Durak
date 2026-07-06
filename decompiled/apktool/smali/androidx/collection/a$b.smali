.class final Landroidx/collection/a$b;
.super Landroidx/collection/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/collection/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "b"
.end annotation


# instance fields
.field final synthetic e:Landroidx/collection/a;


# direct methods
.method constructor <init>(Landroidx/collection/a;)V
    .locals 0

    iput-object p1, p0, Landroidx/collection/a$b;->e:Landroidx/collection/a;

    iget p1, p1, Landroidx/collection/h;->d:I

    invoke-direct {p0, p1}, Landroidx/collection/e;-><init>(I)V

    return-void
.end method


# virtual methods
.method protected a(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroidx/collection/a$b;->e:Landroidx/collection/a;

    invoke-virtual {v0, p1}, Landroidx/collection/h;->i(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method protected b(I)V
    .locals 1

    iget-object v0, p0, Landroidx/collection/a$b;->e:Landroidx/collection/a;

    invoke-virtual {v0, p1}, Landroidx/collection/h;->l(I)Ljava/lang/Object;

    return-void
.end method
