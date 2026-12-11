package c.s.d;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a implements q.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0043a f1376d;
    public c.h.k.c<b> a = new c.h.k.c<>(30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f1374b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f1375c = new ArrayList<>();
    public int g = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1377e = false;
    public final q f = new q(this);

    /* JADX INFO: renamed from: c.s.d.a$a, reason: collision with other inner class name */
    public interface InterfaceC0043a {
    }

    public static class b {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f1379c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1380d;

        public b(int i, int i2, int i3, Object obj) {
            this.a = i;
            this.f1378b = i2;
            this.f1380d = i3;
            this.f1379c = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.a;
            if (i != bVar.a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f1380d - this.f1378b) == 1 && this.f1380d == bVar.f1378b && this.f1378b == bVar.f1380d) {
                return true;
            }
            if (this.f1380d != bVar.f1380d || this.f1378b != bVar.f1378b) {
                return false;
            }
            Object obj2 = this.f1379c;
            Object obj3 = bVar.f1379c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.a * 31) + this.f1378b) * 31) + this.f1380d;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.a;
            if (i == 1) {
                str = "add";
            } else if (i == 2) {
                str = "rm";
            } else if (i != 4) {
                str = i != 8 ? "??" : "mv";
            } else {
                str = "up";
            }
            sb.append(str);
            sb.append(",s:");
            sb.append(this.f1378b);
            sb.append("c:");
            sb.append(this.f1380d);
            sb.append(",p:");
            sb.append(this.f1379c);
            sb.append("]");
            return sb.toString();
        }
    }

    public a(InterfaceC0043a interfaceC0043a) {
        this.f1376d = interfaceC0043a;
    }

    public int a(int i, int i2) {
        int size = this.f1375c.size();
        while (i2 < size) {
            b bVar = this.f1375c.get(i2);
            int i3 = bVar.a;
            if (i3 == 8) {
                int i4 = bVar.f1378b;
                if (i4 == i) {
                    i = bVar.f1380d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (bVar.f1380d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = bVar.f1378b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = bVar.f1380d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += bVar.f1380d;
                }
            }
            i2++;
        }
        return i;
    }

    public b a(int i, int i2, int i3, Object obj) {
        b bVarA = this.a.a();
        if (bVarA == null) {
            return new b(i, i2, i3, obj);
        }
        bVarA.a = i;
        bVarA.f1378b = i2;
        bVarA.f1380d = i3;
        bVarA.f1379c = obj;
        return bVarA;
    }

    public void a() {
        int size = this.f1375c.size();
        for (int i = 0; i < size; i++) {
            ((RecyclerView.f) this.f1376d).a(this.f1375c.get(i));
        }
        a(this.f1375c);
        this.g = 0;
    }

    public final void a(b bVar) {
        int i;
        int i2 = bVar.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iB = b(bVar.f1378b, i2);
        int i3 = bVar.f1378b;
        int i4 = bVar.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.f1380d; i6++) {
            int iB2 = b((i * i6) + bVar.f1378b, bVar.a);
            int i7 = bVar.a;
            if (i7 == 2 ? iB2 == iB : i7 == 4 && iB2 == iB + 1) {
                i5++;
            } else {
                b bVarA = a(bVar.a, iB, i5, bVar.f1379c);
                a(bVarA, i3);
                if (!this.f1377e) {
                    bVarA.f1379c = null;
                    this.a.a(bVarA);
                }
                if (bVar.a == 4) {
                    i3 += i5;
                }
                iB = iB2;
                i5 = 1;
            }
        }
        Object obj = bVar.f1379c;
        if (!this.f1377e) {
            bVar.f1379c = null;
            this.a.a(bVar);
        }
        if (i5 > 0) {
            b bVarA2 = a(bVar.a, iB, i5, obj);
            a(bVarA2, i3);
            if (this.f1377e) {
                return;
            }
            bVarA2.f1379c = null;
            this.a.a(bVarA2);
        }
    }

    public void a(b bVar, int i) {
        ((RecyclerView.f) this.f1376d).a(bVar);
        int i2 = bVar.a;
        if (i2 != 2) {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            RecyclerView.f fVar = (RecyclerView.f) this.f1376d;
            RecyclerView.this.viewRangeUpdate(i, bVar.f1380d, bVar.f1379c);
            RecyclerView.this.mItemsChanged = true;
            return;
        }
        InterfaceC0043a interfaceC0043a = this.f1376d;
        int i3 = bVar.f1380d;
        RecyclerView.f fVar2 = (RecyclerView.f) interfaceC0043a;
        RecyclerView.this.offsetPositionRecordsForRemove(i, i3, true);
        RecyclerView recyclerView = RecyclerView.this;
        recyclerView.mItemsAddedOrRemoved = true;
        recyclerView.mState.f346c += i3;
    }

    public void a(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            c(list.get(i));
        }
        list.clear();
    }

    public final boolean a(int i) {
        int size = this.f1375c.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f1375c.get(i2);
            int i3 = bVar.a;
            if (i3 == 8) {
                if (a(bVar.f1380d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = bVar.f1378b;
                int i5 = bVar.f1380d + i4;
                while (i4 < i5) {
                    if (a(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00ab  */
    public final int b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        for (int size = this.f1375c.size() - 1; size >= 0; size--) {
            b bVar = this.f1375c.get(size);
            int i7 = bVar.a;
            if (i7 == 8) {
                int i8 = bVar.f1378b;
                int i9 = bVar.f1380d;
                if (i8 >= i9) {
                    i9 = i8;
                    i8 = i9;
                }
                if (i < i8 || i > i9) {
                    int i10 = bVar.f1378b;
                    if (i < i10) {
                        if (i2 == 1) {
                            bVar.f1378b = i10 + 1;
                            i4 = bVar.f1380d + 1;
                        } else if (i2 == 2) {
                            bVar.f1378b = i10 - 1;
                            i4 = bVar.f1380d - 1;
                        }
                        bVar.f1380d = i4;
                    }
                } else {
                    int i11 = bVar.f1378b;
                    if (i8 == i11) {
                        if (i2 == 1) {
                            i6 = bVar.f1380d + 1;
                        } else {
                            if (i2 == 2) {
                                i6 = bVar.f1380d - 1;
                            }
                            i++;
                        }
                        bVar.f1380d = i6;
                        i++;
                    } else {
                        if (i2 == 1) {
                            i5 = i11 + 1;
                        } else {
                            if (i2 == 2) {
                                i5 = i11 - 1;
                            }
                            i--;
                        }
                        bVar.f1378b = i5;
                        i--;
                    }
                }
            } else {
                int i12 = bVar.f1378b;
                if (i12 > i) {
                    if (i2 == 1) {
                        i3 = i12 + 1;
                    } else if (i2 == 2) {
                        i3 = i12 - 1;
                    }
                    bVar.f1378b = i3;
                } else if (i7 == 1) {
                    i -= bVar.f1380d;
                } else if (i7 == 2) {
                    i += bVar.f1380d;
                }
            }
        }
        for (int size2 = this.f1375c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f1375c.get(size2);
            if (bVar2.a == 8) {
                int i13 = bVar2.f1380d;
                if (i13 == bVar2.f1378b || i13 < 0) {
                    this.f1375c.remove(size2);
                    if (!this.f1377e) {
                        bVar2.f1379c = null;
                        this.a.a(bVar2);
                    }
                }
            } else if (bVar2.f1380d <= 0) {
                this.f1375c.remove(size2);
                if (!this.f1377e) {
                    bVar2.f1379c = null;
                    this.a.a(bVar2);
                }
            }
        }
        return i;
    }

    public void b() {
        a();
        int size = this.f1374b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f1374b.get(i);
            int i2 = bVar.a;
            if (i2 == 1) {
                ((RecyclerView.f) this.f1376d).a(bVar);
                RecyclerView.f fVar = (RecyclerView.f) this.f1376d;
                RecyclerView.this.offsetPositionRecordsForInsert(bVar.f1378b, bVar.f1380d);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            } else if (i2 == 2) {
                ((RecyclerView.f) this.f1376d).a(bVar);
                InterfaceC0043a interfaceC0043a = this.f1376d;
                int i3 = bVar.f1378b;
                int i4 = bVar.f1380d;
                RecyclerView.f fVar2 = (RecyclerView.f) interfaceC0043a;
                RecyclerView.this.offsetPositionRecordsForRemove(i3, i4, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mItemsAddedOrRemoved = true;
                recyclerView.mState.f346c += i4;
            } else if (i2 == 4) {
                ((RecyclerView.f) this.f1376d).a(bVar);
                ((RecyclerView.f) this.f1376d).a(bVar.f1378b, bVar.f1380d, bVar.f1379c);
            } else if (i2 == 8) {
                ((RecyclerView.f) this.f1376d).a(bVar);
                RecyclerView.f fVar3 = (RecyclerView.f) this.f1376d;
                RecyclerView.this.offsetPositionRecordsForMove(bVar.f1378b, bVar.f1380d);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            }
        }
        a(this.f1374b);
        this.g = 0;
    }

    public final void b(b bVar) {
        this.f1375c.add(bVar);
        int i = bVar.a;
        if (i == 1) {
            RecyclerView.f fVar = (RecyclerView.f) this.f1376d;
            RecyclerView.this.offsetPositionRecordsForInsert(bVar.f1378b, bVar.f1380d);
            RecyclerView.this.mItemsAddedOrRemoved = true;
            return;
        }
        if (i == 2) {
            RecyclerView.f fVar2 = (RecyclerView.f) this.f1376d;
            RecyclerView.this.offsetPositionRecordsForRemove(bVar.f1378b, bVar.f1380d, false);
            RecyclerView.this.mItemsAddedOrRemoved = true;
            return;
        }
        if (i == 4) {
            ((RecyclerView.f) this.f1376d).a(bVar.f1378b, bVar.f1380d, bVar.f1379c);
        } else {
            if (i != 8) {
                throw new IllegalArgumentException("Unknown update op type for " + bVar);
            }
            RecyclerView.f fVar3 = (RecyclerView.f) this.f1376d;
            RecyclerView.this.offsetPositionRecordsForMove(bVar.f1378b, bVar.f1380d);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }
    }

    public void c(b bVar) {
        if (this.f1377e) {
            return;
        }
        bVar.f1379c = null;
        this.a.a(bVar);
    }

    public boolean c() {
        return this.f1374b.size() > 0;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0180  */
    /* JADX WARN: Code duplicated, block: B:103:0x018b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0196 A[PHI: r6
      0x0196: PHI (r6v29 int) = (r6v23 int), (r6v33 int) binds: [B:105:0x0194, B:92:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:109:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:198:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:81:0x0143  */
    /* JADX WARN: Code duplicated, block: B:82:0x0145  */
    /* JADX WARN: Code duplicated, block: B:84:0x014b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0156  */
    /* JADX WARN: Code duplicated, block: B:90:0x0161  */
    /* JADX WARN: Code duplicated, block: B:94:0x016d  */
    /* JADX WARN: Code duplicated, block: B:95:0x016f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0175  */
    public void d() {
        boolean z;
        byte b2;
        b bVarA;
        int i;
        int i2;
        int i3;
        b bVarA2;
        a aVar;
        boolean z2;
        boolean z3;
        boolean z4;
        b bVarA3;
        a aVar2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        q qVar = this.f;
        ArrayList<b> arrayList = this.f1374b;
        if (qVar == null) {
            throw null;
        }
        while (true) {
            int size = arrayList.size() - 1;
            boolean z5 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (arrayList.get(size).a == 8) {
                    if (z5) {
                        break;
                    }
                } else {
                    z5 = true;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i11 = size + 1;
            b bVar = arrayList.get(size);
            b bVar2 = arrayList.get(i11);
            int i12 = bVar2.a;
            if (i12 == 1) {
                int i13 = bVar.f1380d < bVar2.f1378b ? -1 : 0;
                if (bVar.f1378b < bVar2.f1378b) {
                    i13++;
                }
                int i14 = bVar2.f1378b;
                int i15 = bVar.f1378b;
                if (i14 <= i15) {
                    bVar.f1378b = i15 + bVar2.f1380d;
                }
                int i16 = bVar2.f1378b;
                int i17 = bVar.f1380d;
                if (i16 <= i17) {
                    bVar.f1380d = i17 + bVar2.f1380d;
                }
                bVar2.f1378b += i13;
                arrayList.set(size, bVar2);
                arrayList.set(i11, bVar);
            } else if (i12 == 2) {
                int i18 = bVar.f1378b;
                int i19 = bVar.f1380d;
                int i20 = bVar2.f1378b;
                if (i18 < i19) {
                    if (i20 == i18 && bVar2.f1380d == i19 - i18) {
                        z4 = false;
                        z3 = z4;
                        z2 = true;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                } else if (i20 == i19 + 1 && bVar2.f1380d == i18 - i19) {
                    z4 = true;
                    z3 = z4;
                    z2 = true;
                } else {
                    z2 = false;
                    z3 = true;
                }
                int i21 = bVar.f1380d;
                int i22 = bVar2.f1378b;
                if (i21 < i22) {
                    bVar2.f1378b = i22 - 1;
                } else {
                    int i23 = bVar2.f1380d;
                    if (i21 < i22 + i23) {
                        bVar2.f1380d = i23 - 1;
                        bVar.a = 2;
                        bVar.f1380d = 1;
                        if (bVar2.f1380d == 0) {
                            arrayList.remove(i11);
                            a aVar3 = (a) qVar.a;
                            if (!aVar3.f1377e) {
                                bVar2.f1379c = null;
                                aVar3.a.a(bVar2);
                            }
                        }
                    }
                }
                int i24 = bVar.f1378b;
                int i25 = bVar2.f1378b;
                if (i24 <= i25) {
                    bVar2.f1378b = i25 + 1;
                } else {
                    int i26 = i25 + bVar2.f1380d;
                    if (i24 < i26) {
                        bVarA3 = ((a) qVar.a).a(2, i24 + 1, i26 - i24, null);
                        bVar2.f1380d = bVar.f1378b - bVar2.f1378b;
                    }
                    if (z2) {
                        arrayList.set(size, bVar2);
                        arrayList.remove(i11);
                        aVar2 = (a) qVar.a;
                        if (!aVar2.f1377e) {
                            bVar.f1379c = null;
                            aVar2.a.a(bVar);
                        }
                    } else {
                        if (z3) {
                            if (bVarA3 != null) {
                                i9 = bVar.f1378b;
                                if (i9 > bVarA3.f1378b) {
                                    bVar.f1378b = i9 - bVarA3.f1380d;
                                }
                                i10 = bVar.f1380d;
                                if (i10 > bVarA3.f1378b) {
                                    bVar.f1380d = i10 - bVarA3.f1380d;
                                }
                            }
                            i8 = bVar.f1378b;
                            if (i8 > bVar2.f1378b) {
                                bVar.f1378b = i8 - bVar2.f1380d;
                            }
                            i5 = bVar.f1380d;
                            if (i5 > bVar2.f1378b) {
                                bVar.f1380d = i5 - bVar2.f1380d;
                            }
                        } else {
                            if (bVarA3 != null) {
                                i6 = bVar.f1378b;
                                if (i6 >= bVarA3.f1378b) {
                                    bVar.f1378b = i6 - bVarA3.f1380d;
                                }
                                i7 = bVar.f1380d;
                                if (i7 >= bVarA3.f1378b) {
                                    bVar.f1380d = i7 - bVarA3.f1380d;
                                }
                            }
                            i4 = bVar.f1378b;
                            if (i4 >= bVar2.f1378b) {
                                bVar.f1378b = i4 - bVar2.f1380d;
                            }
                            i5 = bVar.f1380d;
                            if (i5 >= bVar2.f1378b) {
                                bVar.f1380d = i5 - bVar2.f1380d;
                            }
                        }
                        arrayList.set(size, bVar2);
                        if (bVar.f1378b != bVar.f1380d) {
                            arrayList.set(i11, bVar);
                        } else {
                            arrayList.remove(i11);
                        }
                        if (bVarA3 != null) {
                            arrayList.add(size, bVarA3);
                        }
                    }
                }
                bVarA3 = null;
                if (z2) {
                    arrayList.set(size, bVar2);
                    arrayList.remove(i11);
                    aVar2 = (a) qVar.a;
                    if (!aVar2.f1377e) {
                        bVar.f1379c = null;
                        aVar2.a.a(bVar);
                    }
                } else {
                    if (z3) {
                        if (bVarA3 != null) {
                            i9 = bVar.f1378b;
                            if (i9 > bVarA3.f1378b) {
                                bVar.f1378b = i9 - bVarA3.f1380d;
                            }
                            i10 = bVar.f1380d;
                            if (i10 > bVarA3.f1378b) {
                                bVar.f1380d = i10 - bVarA3.f1380d;
                            }
                        }
                        i8 = bVar.f1378b;
                        if (i8 > bVar2.f1378b) {
                            bVar.f1378b = i8 - bVar2.f1380d;
                        }
                        i5 = bVar.f1380d;
                        if (i5 > bVar2.f1378b) {
                            bVar.f1380d = i5 - bVar2.f1380d;
                        }
                    } else {
                        if (bVarA3 != null) {
                            i6 = bVar.f1378b;
                            if (i6 >= bVarA3.f1378b) {
                                bVar.f1378b = i6 - bVarA3.f1380d;
                            }
                            i7 = bVar.f1380d;
                            if (i7 >= bVarA3.f1378b) {
                                bVar.f1380d = i7 - bVarA3.f1380d;
                            }
                        }
                        i4 = bVar.f1378b;
                        if (i4 >= bVar2.f1378b) {
                            bVar.f1378b = i4 - bVar2.f1380d;
                        }
                        i5 = bVar.f1380d;
                        if (i5 >= bVar2.f1378b) {
                            bVar.f1380d = i5 - bVar2.f1380d;
                        }
                    }
                    arrayList.set(size, bVar2);
                    if (bVar.f1378b != bVar.f1380d) {
                        arrayList.set(i11, bVar);
                    } else {
                        arrayList.remove(i11);
                    }
                    if (bVarA3 != null) {
                        arrayList.add(size, bVarA3);
                    }
                }
            } else if (i12 == 4) {
                int i27 = bVar.f1380d;
                int i28 = bVar2.f1378b;
                if (i27 < i28) {
                    bVar2.f1378b = i28 - 1;
                } else {
                    int i29 = bVar2.f1380d;
                    if (i27 < i28 + i29) {
                        bVar2.f1380d = i29 - 1;
                        bVarA = ((a) qVar.a).a(4, bVar.f1378b, 1, bVar2.f1379c);
                    }
                    i = bVar.f1378b;
                    i2 = bVar2.f1378b;
                    if (i <= i2) {
                        bVar2.f1378b = i2 + 1;
                    } else {
                        i3 = i2 + bVar2.f1380d;
                        if (i < i3) {
                            int i30 = i3 - i;
                            bVarA2 = ((a) qVar.a).a(4, i + 1, i30, bVar2.f1379c);
                            bVar2.f1380d -= i30;
                        }
                        arrayList.set(i11, bVar);
                        if (bVar2.f1380d > 0) {
                            arrayList.set(size, bVar2);
                        } else {
                            arrayList.remove(size);
                            aVar = (a) qVar.a;
                            if (!aVar.f1377e) {
                                bVar2.f1379c = null;
                                aVar.a.a(bVar2);
                            }
                        }
                        if (bVarA != null) {
                            arrayList.add(size, bVarA);
                        }
                        if (bVarA2 != null) {
                            arrayList.add(size, bVarA2);
                        }
                    }
                    bVarA2 = null;
                    arrayList.set(i11, bVar);
                    if (bVar2.f1380d > 0) {
                        arrayList.set(size, bVar2);
                    } else {
                        arrayList.remove(size);
                        aVar = (a) qVar.a;
                        if (!aVar.f1377e) {
                            bVar2.f1379c = null;
                            aVar.a.a(bVar2);
                        }
                    }
                    if (bVarA != null) {
                        arrayList.add(size, bVarA);
                    }
                    if (bVarA2 != null) {
                        arrayList.add(size, bVarA2);
                    }
                }
                bVarA = null;
                i = bVar.f1378b;
                i2 = bVar2.f1378b;
                if (i <= i2) {
                    bVar2.f1378b = i2 + 1;
                } else {
                    i3 = i2 + bVar2.f1380d;
                    if (i < i3) {
                        int i31 = i3 - i;
                        bVarA2 = ((a) qVar.a).a(4, i + 1, i31, bVar2.f1379c);
                        bVar2.f1380d -= i31;
                    }
                    arrayList.set(i11, bVar);
                    if (bVar2.f1380d > 0) {
                        arrayList.set(size, bVar2);
                    } else {
                        arrayList.remove(size);
                        aVar = (a) qVar.a;
                        if (!aVar.f1377e) {
                            bVar2.f1379c = null;
                            aVar.a.a(bVar2);
                        }
                    }
                    if (bVarA != null) {
                        arrayList.add(size, bVarA);
                    }
                    if (bVarA2 != null) {
                        arrayList.add(size, bVarA2);
                    }
                }
                bVarA2 = null;
                arrayList.set(i11, bVar);
                if (bVar2.f1380d > 0) {
                    arrayList.set(size, bVar2);
                } else {
                    arrayList.remove(size);
                    aVar = (a) qVar.a;
                    if (!aVar.f1377e) {
                        bVar2.f1379c = null;
                        aVar.a.a(bVar2);
                    }
                }
                if (bVarA != null) {
                    arrayList.add(size, bVarA);
                }
                if (bVarA2 != null) {
                    arrayList.add(size, bVarA2);
                }
            }
        }
        int size2 = this.f1374b.size();
        for (int i32 = 0; i32 < size2; i32++) {
            b bVarA4 = this.f1374b.get(i32);
            int i33 = bVarA4.a;
            if (i33 == 1) {
                b(bVarA4);
            } else if (i33 == 2) {
                int i34 = bVarA4.f1378b;
                int i35 = bVarA4.f1380d + i34;
                int i36 = i34;
                int i37 = 0;
                byte b3 = -1;
                while (i36 < i35) {
                    if (((RecyclerView.f) this.f1376d).a(i36) != null || a(i36)) {
                        if (b3 == 0) {
                            a(a(2, i34, i37, null));
                            z = true;
                        } else {
                            z = false;
                        }
                        b2 = 1;
                    } else {
                        if (b3 == 1) {
                            b(a(2, i34, i37, null));
                            z = true;
                        } else {
                            z = false;
                        }
                        b2 = 0;
                    }
                    if (z) {
                        i36 -= i37;
                        i35 -= i37;
                        i37 = 1;
                    } else {
                        i37++;
                    }
                    i36++;
                    b3 = b2;
                }
                if (i37 != bVarA4.f1380d) {
                    if (!this.f1377e) {
                        bVarA4.f1379c = null;
                        this.a.a(bVarA4);
                    }
                    bVarA4 = a(2, i34, i37, null);
                }
                if (b3 == 0) {
                    a(bVarA4);
                } else {
                    b(bVarA4);
                }
            } else if (i33 == 4) {
                int i38 = bVarA4.f1378b;
                int i39 = bVarA4.f1380d + i38;
                int i40 = i38;
                int i41 = 0;
                byte b4 = -1;
                while (i38 < i39) {
                    if (((RecyclerView.f) this.f1376d).a(i38) != null || a(i38)) {
                        if (b4 == 0) {
                            a(a(4, i40, i41, bVarA4.f1379c));
                            i40 = i38;
                            i41 = 0;
                        }
                        b4 = 1;
                    } else {
                        if (b4 == 1) {
                            b(a(4, i40, i41, bVarA4.f1379c));
                            i40 = i38;
                            i41 = 0;
                        }
                        b4 = 0;
                    }
                    i41++;
                    i38++;
                }
                if (i41 != bVarA4.f1380d) {
                    Object obj = bVarA4.f1379c;
                    if (!this.f1377e) {
                        bVarA4.f1379c = null;
                        this.a.a(bVarA4);
                    }
                    bVarA4 = a(4, i40, i41, obj);
                }
                if (b4 == 0) {
                    a(bVarA4);
                } else {
                    b(bVarA4);
                }
            } else if (i33 == 8) {
                b(bVarA4);
            }
        }
        this.f1374b.clear();
    }
}
