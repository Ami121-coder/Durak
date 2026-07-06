.class final Lk0/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk0/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 0

    check-cast p1, Landroidx/collection/i;

    invoke-virtual {p0, p1, p2}, Lk0/a$b;->c(Landroidx/collection/i;I)Le0/w;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Landroidx/collection/i;

    invoke-virtual {p0, p1}, Lk0/a$b;->d(Landroidx/collection/i;)I

    move-result p1

    return p1
.end method

.method public c(Landroidx/collection/i;I)Le0/w;
    .locals 0

    invoke-virtual {p1, p2}, Landroidx/collection/i;->l(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Le0/w;

    return-object p1
.end method

.method public d(Landroidx/collection/i;)I
    .locals 0

    invoke-virtual {p1}, Landroidx/collection/i;->k()I

    move-result p1

    return p1
.end method
