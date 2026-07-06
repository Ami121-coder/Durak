.class Lc0/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc0/a;->c(Landroid/graphics/Typeface;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Lc0/h$c;

.field final synthetic c:Landroid/graphics/Typeface;

.field final synthetic d:Lc0/a;


# direct methods
.method constructor <init>(Lc0/a;Lc0/h$c;Landroid/graphics/Typeface;)V
    .locals 0

    iput-object p1, p0, Lc0/a$a;->d:Lc0/a;

    iput-object p2, p0, Lc0/a$a;->b:Lc0/h$c;

    iput-object p3, p0, Lc0/a$a;->c:Landroid/graphics/Typeface;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc0/a$a;->b:Lc0/h$c;

    iget-object v1, p0, Lc0/a$a;->c:Landroid/graphics/Typeface;

    invoke-virtual {v0, v1}, Lc0/h$c;->b(Landroid/graphics/Typeface;)V

    return-void
.end method
