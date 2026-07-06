.class final Lq2/c$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq2/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field private static final c:Ljava/util/Comparator;


# instance fields
.field public final a:Lx0/a;

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq2/b;

    invoke-direct {v0}, Lq2/b;-><init>()V

    sput-object v0, Lq2/c$a;->c:Ljava/util/Comparator;

    return-void
.end method

.method public constructor <init>(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;FIIFIFZII)V
    .locals 1

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lx0/a$b;

    invoke-direct {v0}, Lx0/a$b;-><init>()V

    invoke-virtual {v0, p1}, Lx0/a$b;->o(Ljava/lang/CharSequence;)Lx0/a$b;

    move-result-object p1

    invoke-virtual {p1, p2}, Lx0/a$b;->p(Landroid/text/Layout$Alignment;)Lx0/a$b;

    move-result-object p1

    invoke-virtual {p1, p3, p4}, Lx0/a$b;->h(FI)Lx0/a$b;

    move-result-object p1

    invoke-virtual {p1, p5}, Lx0/a$b;->i(I)Lx0/a$b;

    move-result-object p1

    invoke-virtual {p1, p6}, Lx0/a$b;->k(F)Lx0/a$b;

    move-result-object p1

    invoke-virtual {p1, p7}, Lx0/a$b;->l(I)Lx0/a$b;

    move-result-object p1

    invoke-virtual {p1, p8}, Lx0/a$b;->n(F)Lx0/a$b;

    move-result-object p1

    if-eqz p9, :cond_0

    invoke-virtual {p1, p10}, Lx0/a$b;->s(I)Lx0/a$b;

    :cond_0
    invoke-virtual {p1}, Lx0/a$b;->a()Lx0/a;

    move-result-object p1

    iput-object p1, p0, Lq2/c$a;->a:Lx0/a;

    iput p11, p0, Lq2/c$a;->b:I

    return-void
.end method

.method public static synthetic a(Lq2/c$a;Lq2/c$a;)I
    .locals 0

    invoke-static {p0, p1}, Lq2/c$a;->c(Lq2/c$a;Lq2/c$a;)I

    move-result p0

    return p0
.end method

.method static synthetic b()Ljava/util/Comparator;
    .locals 1

    sget-object v0, Lq2/c$a;->c:Ljava/util/Comparator;

    return-object v0
.end method

.method private static synthetic c(Lq2/c$a;Lq2/c$a;)I
    .locals 0

    iget p1, p1, Lq2/c$a;->b:I

    iget p0, p0, Lq2/c$a;->b:I

    invoke-static {p1, p0}, Ljava/lang/Integer;->compare(II)I

    move-result p0

    return p0
.end method
