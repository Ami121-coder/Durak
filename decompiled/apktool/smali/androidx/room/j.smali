.class Landroidx/room/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj3/c$c;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/io/File;

.field private final c:Lj3/c$c;


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/io/File;Lj3/c$c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/room/j;->a:Ljava/lang/String;

    iput-object p2, p0, Landroidx/room/j;->b:Ljava/io/File;

    iput-object p3, p0, Landroidx/room/j;->c:Lj3/c$c;

    return-void
.end method


# virtual methods
.method public a(Lj3/c$b;)Lj3/c;
    .locals 7

    new-instance v6, Landroidx/room/i;

    iget-object v1, p1, Lj3/c$b;->a:Landroid/content/Context;

    iget-object v2, p0, Landroidx/room/j;->a:Ljava/lang/String;

    iget-object v3, p0, Landroidx/room/j;->b:Ljava/io/File;

    iget-object v0, p1, Lj3/c$b;->c:Lj3/c$a;

    iget v4, v0, Lj3/c$a;->a:I

    iget-object v0, p0, Landroidx/room/j;->c:Lj3/c$c;

    invoke-interface {v0, p1}, Lj3/c$c;->a(Lj3/c$b;)Lj3/c;

    move-result-object v5

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Landroidx/room/i;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;ILj3/c;)V

    return-object v6
.end method
