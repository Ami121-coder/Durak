.class final Ly0/m$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly0/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field private b:Lv0/o$b;

.field private c:Z

.field private d:Z


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly0/m$c;->a:Ljava/lang/Object;

    new-instance p1, Lv0/o$b;

    invoke-direct {p1}, Lv0/o$b;-><init>()V

    iput-object p1, p0, Ly0/m$c;->b:Lv0/o$b;

    return-void
.end method


# virtual methods
.method public a(ILy0/m$a;)V
    .locals 1

    .prologue
    iget-boolean v0, p0, Ly0/m$c;->d:Z

    if-nez v0, :cond_1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Ly0/m$c;->b:Lv0/o$b;

    invoke-virtual {v0, p1}, Lv0/o$b;->a(I)Lv0/o$b;

    :cond_0
    const/4 p1, 0x1

    iput-boolean p1, p0, Ly0/m$c;->c:Z

    iget-object p1, p0, Ly0/m$c;->a:Ljava/lang/Object;

    invoke-interface {p2, p1}, Ly0/m$a;->invoke(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public b(Ly0/m$b;)V
    .locals 2

    .prologue
    iget-boolean v0, p0, Ly0/m$c;->d:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Ly0/m$c;->c:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ly0/m$c;->b:Lv0/o$b;

    invoke-virtual {v0}, Lv0/o$b;->e()Lv0/o;

    move-result-object v0

    new-instance v1, Lv0/o$b;

    invoke-direct {v1}, Lv0/o$b;-><init>()V

    iput-object v1, p0, Ly0/m$c;->b:Lv0/o$b;

    const/4 v1, 0x0

    iput-boolean v1, p0, Ly0/m$c;->c:Z

    iget-object v1, p0, Ly0/m$c;->a:Ljava/lang/Object;

    invoke-interface {p1, v1, v0}, Ly0/m$b;->a(Ljava/lang/Object;Lv0/o;)V

    :cond_0
    return-void
.end method

.method public c(Ly0/m$b;)V
    .locals 2

    .prologue
    const/4 v0, 0x1

    iput-boolean v0, p0, Ly0/m$c;->d:Z

    iget-boolean v0, p0, Ly0/m$c;->c:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Ly0/m$c;->c:Z

    iget-object v0, p0, Ly0/m$c;->a:Ljava/lang/Object;

    iget-object v1, p0, Ly0/m$c;->b:Lv0/o$b;

    invoke-virtual {v1}, Lv0/o$b;->e()Lv0/o;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Ly0/m$b;->a(Ljava/lang/Object;Lv0/o;)V

    :cond_0
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .prologue
    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-class v1, Ly0/m$c;

    if-eq v1, v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Ly0/m$c;->a:Ljava/lang/Object;

    check-cast p1, Ly0/m$c;

    iget-object p1, p1, Ly0/m$c;->a:Ljava/lang/Object;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Ly0/m$c;->a:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
