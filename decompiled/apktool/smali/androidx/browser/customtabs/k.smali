.class final Landroidx/browser/customtabs/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/browser/customtabs/j;


# instance fields
.field private final a:Lb/c;


# direct methods
.method private constructor <init>(Lb/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/browser/customtabs/k;->a:Lb/c;

    return-void
.end method

.method static a(Landroid/os/IBinder;)Landroidx/browser/customtabs/k;
    .locals 1

    invoke-static {p0}, Lb/c$a;->N(Landroid/os/IBinder;)Lb/c;

    move-result-object p0

    new-instance v0, Landroidx/browser/customtabs/k;

    invoke-direct {v0, p0}, Landroidx/browser/customtabs/k;-><init>(Lb/c;)V

    return-object v0
.end method
