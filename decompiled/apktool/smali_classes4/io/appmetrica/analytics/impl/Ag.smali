.class public final Lio/appmetrica/analytics/impl/Ag;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Pl;
.implements Lio/appmetrica/analytics/impl/Ha;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/R4;

.field public final c:Lio/appmetrica/analytics/impl/S4;

.field public final d:Lio/appmetrica/analytics/impl/zm;

.field public final e:Lio/appmetrica/analytics/impl/Qa;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/q4;Lio/appmetrica/analytics/impl/Z4;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lio/appmetrica/analytics/impl/R4;",
            "Lio/appmetrica/analytics/impl/q4;",
            "Lio/appmetrica/analytics/impl/Z4;",
            ")V"
        }
    .end annotation

    new-instance v5, Lio/appmetrica/analytics/impl/S4;

    invoke-direct {v5}, Lio/appmetrica/analytics/impl/S4;-><init>()V

    invoke-static {}, Lio/appmetrica/analytics/impl/Gl;->a()Lio/appmetrica/analytics/impl/Gl;

    move-result-object v6

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v6}, Lio/appmetrica/analytics/impl/Ag;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/q4;Lio/appmetrica/analytics/impl/Z4;Lio/appmetrica/analytics/impl/S4;Lio/appmetrica/analytics/impl/Gl;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/q4;Lio/appmetrica/analytics/impl/Z4;Lio/appmetrica/analytics/impl/S4;Lio/appmetrica/analytics/impl/Gl;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lio/appmetrica/analytics/impl/R4;",
            "Lio/appmetrica/analytics/impl/q4;",
            "Lio/appmetrica/analytics/impl/Z4;",
            "Lio/appmetrica/analytics/impl/S4;",
            "Lio/appmetrica/analytics/impl/Gl;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ag;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Ag;->b:Lio/appmetrica/analytics/impl/R4;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/Ag;->c:Lio/appmetrica/analytics/impl/S4;

    iget-object p5, p3, Lio/appmetrica/analytics/impl/q4;->a:Lio/appmetrica/analytics/impl/Yl;

    invoke-virtual {p6, p1, p2, p5}, Lio/appmetrica/analytics/impl/Gl;->a(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/Yl;)Lio/appmetrica/analytics/impl/zm;

    move-result-object p5

    iput-object p5, p0, Lio/appmetrica/analytics/impl/Ag;->d:Lio/appmetrica/analytics/impl/zm;

    iget-object p3, p3, Lio/appmetrica/analytics/impl/q4;->b:Lio/appmetrica/analytics/impl/p4;

    invoke-interface {p4, p1, p2, p3, p5}, Lio/appmetrica/analytics/impl/Z4;->a(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/p4;Lio/appmetrica/analytics/impl/zm;)Lio/appmetrica/analytics/impl/Qa;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ag;->e:Lio/appmetrica/analytics/impl/Qa;

    invoke-virtual {p6, p2, p0}, Lio/appmetrica/analytics/impl/Gl;->a(Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/Pl;)V

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/R4;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ag;->b:Lio/appmetrica/analytics/impl/R4;

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/Il;Lio/appmetrica/analytics/impl/em;)V
    .locals 0

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Ag;->e:Lio/appmetrica/analytics/impl/Qa;

    check-cast p1, Lio/appmetrica/analytics/impl/Y4;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/q4;)V
    .locals 2

    .prologue
    iget v0, p1, Lio/appmetrica/analytics/impl/Q5;->d:I

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->c:Ljava/util/EnumSet;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/cb;->a(I)Lio/appmetrica/analytics/impl/cb;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object p2, p2, Lio/appmetrica/analytics/impl/q4;->b:Lio/appmetrica/analytics/impl/p4;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ag;->e:Lio/appmetrica/analytics/impl/Qa;

    invoke-interface {v0, p2}, Lio/appmetrica/analytics/impl/Qa;->a(Lio/appmetrica/analytics/impl/p4;)V

    :cond_0
    iget-object p2, p0, Lio/appmetrica/analytics/impl/Ag;->e:Lio/appmetrica/analytics/impl/Qa;

    check-cast p2, Lio/appmetrica/analytics/impl/Y4;

    invoke-virtual {p2, p1}, Lio/appmetrica/analytics/impl/Y4;->a(Lio/appmetrica/analytics/impl/Q5;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/em;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ag;->e:Lio/appmetrica/analytics/impl/Qa;

    check-cast v0, Lio/appmetrica/analytics/impl/Y4;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Y4;->a(Lio/appmetrica/analytics/impl/em;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/g4;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ag;->c:Lio/appmetrica/analytics/impl/S4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/S4;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/impl/q4;)V
    .locals 2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ag;->d:Lio/appmetrica/analytics/impl/zm;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/q4;->a:Lio/appmetrica/analytics/impl/Yl;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/Yl;)V

    iget-object p1, p1, Lio/appmetrica/analytics/impl/q4;->b:Lio/appmetrica/analytics/impl/p4;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ag;->e:Lio/appmetrica/analytics/impl/Qa;

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/Qa;->a(Lio/appmetrica/analytics/impl/p4;)V

    return-void
.end method

.method public final b()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ag;->a:Landroid/content/Context;

    return-object v0
.end method

.method public final b(Lio/appmetrica/analytics/impl/g4;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ag;->c:Lio/appmetrica/analytics/impl/S4;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/S4;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method
