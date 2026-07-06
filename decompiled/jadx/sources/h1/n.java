package h1;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class n {
    private final List a;

    /* renamed from: b, reason: collision with root package name */
    private final List f9387b;

    /* renamed from: c, reason: collision with root package name */
    private final List f9388c;

    private n(List list, List list2, List list3) {
        this.a = list;
        this.f9387b = list2;
        this.f9388c = list3;
    }

    public static n b(String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        c(str, arrayList, arrayList2, arrayList3);
        return new n(arrayList, arrayList2, arrayList3);
    }

    private static void c(String str, List list, List list2, List list3) {
        String str2;
        boolean z4;
        list.add("");
        int i4 = 0;
        while (i4 < str.length()) {
            int indexOf = str.indexOf("$", i4);
            if (indexOf == -1) {
                list.set(list2.size(), ((String) list.get(list2.size())) + str.substring(i4));
                i4 = str.length();
            } else if (indexOf != i4) {
                list.set(list2.size(), ((String) list.get(list2.size())) + str.substring(i4, indexOf));
                i4 = indexOf;
            } else if (str.startsWith("$$", i4)) {
                list.set(list2.size(), ((String) list.get(list2.size())) + "$");
                i4 += 2;
            } else {
                list3.add("");
                int i5 = i4 + 1;
                int indexOf2 = str.indexOf("$", i5);
                String substring = str.substring(i5, indexOf2);
                if (substring.equals("RepresentationID")) {
                    list2.add(1);
                } else {
                    int indexOf3 = substring.indexOf("%0");
                    if (indexOf3 != -1) {
                        str2 = substring.substring(indexOf3);
                        if (!str2.endsWith("d") && !str2.endsWith("x") && !str2.endsWith("X")) {
                            str2 = str2 + "d";
                        }
                        substring = substring.substring(0, indexOf3);
                    } else {
                        str2 = "%01d";
                    }
                    substring.hashCode();
                    switch (substring.hashCode()) {
                        case -1950496919:
                            if (substring.equals("Number")) {
                                z4 = false;
                                break;
                            }
                            break;
                        case 2606829:
                            if (substring.equals("Time")) {
                                z4 = true;
                                break;
                            }
                            break;
                        case 38199441:
                            if (substring.equals("Bandwidth")) {
                                z4 = 2;
                                break;
                            }
                            break;
                    }
                    z4 = -1;
                    switch (z4) {
                        case false:
                            list2.add(2);
                            break;
                        case true:
                            list2.add(4);
                            break;
                        case true:
                            list2.add(3);
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: " + str);
                    }
                    list3.set(list2.size() - 1, str2);
                }
                list.add("");
                i4 = indexOf2 + 1;
            }
        }
    }

    public String a(String str, long j2, int i4, long j4) {
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < this.f9387b.size(); i5++) {
            sb.append((String) this.a.get(i5));
            if (((Integer) this.f9387b.get(i5)).intValue() == 1) {
                sb.append(str);
            } else if (((Integer) this.f9387b.get(i5)).intValue() == 2) {
                sb.append(String.format(Locale.US, (String) this.f9388c.get(i5), Long.valueOf(j2)));
            } else if (((Integer) this.f9387b.get(i5)).intValue() == 3) {
                sb.append(String.format(Locale.US, (String) this.f9388c.get(i5), Integer.valueOf(i4)));
            } else if (((Integer) this.f9387b.get(i5)).intValue() == 4) {
                sb.append(String.format(Locale.US, (String) this.f9388c.get(i5), Long.valueOf(j4)));
            }
        }
        sb.append((String) this.a.get(this.f9387b.size()));
        return sb.toString();
    }
}
