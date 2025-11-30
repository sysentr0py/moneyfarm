package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Countdown.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CountdownKt$CountdownGroup$1$1 implements MeasurePolicy {
    final /* synthetic */ int $autoWrapColumnCount;
    final /* synthetic */ Arrangement.Horizontal $horizontalArrangement;
    final /* synthetic */ Alignment.Vertical $itemVerticalAlignment;
    final /* synthetic */ Arrangement.Vertical $verticalArrangement;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CountdownKt$CountdownGroup$1$1(int i, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, Alignment.Vertical vertical2) {
        this.$autoWrapColumnCount = i;
        this.$verticalArrangement = vertical;
        this.$horizontalArrangement = horizontal;
        this.$itemVerticalAlignment = vertical2;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo427measure3p2s80s(MeasureScope Layout, List<? extends Measurable> measurables, long j) {
        List chunked;
        Integer num;
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        List<? extends Measurable> list = measurables;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Measurable) it.next()).mo7522measureBRTryo0(Constraints.m8791copyZbe2FdA$default(j, 0, Integer.MAX_VALUE, 0, 0, 12, null)));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        Iterator it2 = arrayList3.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i += ((Placeable) it2.next()).getWidth();
        }
        if (i <= Constraints.m8801getMaxWidthimpl(j)) {
            chunked = CollectionsKt.listOf(arrayList2);
        } else {
            chunked = CollectionsKt.chunked(arrayList3, this.$autoWrapColumnCount);
        }
        final List list2 = chunked;
        List<List> list3 = list2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it3 = list3.iterator();
        while (true) {
            num = null;
            if (!it3.hasNext()) {
                break;
            }
            Iterator it4 = ((List) it3.next()).iterator();
            if (it4.hasNext()) {
                num = Integer.valueOf(((Placeable) it4.next()).getHeight());
                while (it4.hasNext()) {
                    Integer valueOf = Integer.valueOf(((Placeable) it4.next()).getHeight());
                    if (num.compareTo(valueOf) < 0) {
                        num = valueOf;
                    }
                }
            }
            Integer num2 = num;
            arrayList4.add(Integer.valueOf(num2 != null ? num2.intValue() : 0));
        }
        final ArrayList arrayList5 = arrayList4;
        int sumOfInt = CollectionsKt.sumOfInt(arrayList5);
        Arrangement.Horizontal horizontal = this.$horizontalArrangement;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (List list4 : list3) {
            int[] iArr = new int[list4.size()];
            List list5 = list4;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            Iterator it5 = list5.iterator();
            while (it5.hasNext()) {
                arrayList7.add(Integer.valueOf(((Placeable) it5.next()).getWidth()));
            }
            horizontal.arrange(Layout, Constraints.m8801getMaxWidthimpl(j), CollectionsKt.toIntArray(arrayList7), Layout.getLayoutDirection(), iArr);
            arrayList6.add(new Pair(iArr, Integer.valueOf(!list4.isEmpty() ? ArraysKt.last(iArr) + ((Placeable) CollectionsKt.last(list4)).getWidth() : 0)));
        }
        final ArrayList arrayList8 = arrayList6;
        Iterator it6 = arrayList8.iterator();
        if (it6.hasNext()) {
            Integer valueOf2 = Integer.valueOf(((Number) ((Pair) it6.next()).getSecond()).intValue());
            loop6: while (true) {
                num = valueOf2;
                while (it6.hasNext()) {
                    valueOf2 = Integer.valueOf(((Number) ((Pair) it6.next()).getSecond()).intValue());
                    if (num.compareTo(valueOf2) < 0) {
                        break;
                    }
                }
            }
        }
        Integer num3 = num;
        int intValue = num3 != null ? num3.intValue() : 0;
        final int[] iArr2 = new int[list2.size()];
        if (list2.size() > 1) {
            this.$verticalArrangement.arrange(Layout, RangesKt.coerceAtLeast(Constraints.m8800getMaxHeightimpl(j), sumOfInt), CollectionsKt.toIntArray(arrayList5), iArr2);
        } else if (!list2.isEmpty()) {
            iArr2[0] = 0;
        }
        int last = list2.isEmpty() ? 0 : ArraysKt.last(iArr2) + ((Number) CollectionsKt.last((List) arrayList5)).intValue();
        int coerceAtMost = RangesKt.coerceAtMost(intValue, Constraints.m8801getMaxWidthimpl(j));
        final Alignment.Vertical vertical = this.$itemVerticalAlignment;
        return MeasureScope.layout$default(Layout, coerceAtMost, last, null, new Function1() { // from class: com.moneyfarm.ds.composables.CountdownKt$CountdownGroup$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit measure_3p2s80s$lambda$11;
                measure_3p2s80s$lambda$11 = CountdownKt$CountdownGroup$1$1.measure_3p2s80s$lambda$11(list2, arrayList5, iArr2, arrayList8, vertical, (Placeable.PlacementScope) obj);
                return measure_3p2s80s$lambda$11;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$11(List list, List list2, int[] iArr, List list3, Alignment.Vertical vertical, Placeable.PlacementScope placementScope) {
        int i;
        int height;
        Placeable.PlacementScope layout = placementScope;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int intValue = ((Number) list2.get(i2)).intValue();
            int i4 = iArr[i2];
            int[] iArr2 = (int[]) ((Pair) list3.get(i2)).getFirst();
            int i5 = 0;
            for (Object obj2 : (List) obj) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Placeable placeable = (Placeable) obj2;
                int i7 = iArr2[i5];
                if (!Intrinsics.areEqual(vertical, Alignment.INSTANCE.getTop())) {
                    if (Intrinsics.areEqual(vertical, Alignment.INSTANCE.getCenterVertically())) {
                        height = (intValue - placeable.getHeight()) / 2;
                    } else if (Intrinsics.areEqual(vertical, Alignment.INSTANCE.getBottom())) {
                        height = intValue - placeable.getHeight();
                    }
                    i = height + i4;
                    Placeable.PlacementScope.placeRelative$default(layout, placeable, i7, i, 0.0f, 4, null);
                    layout = placementScope;
                    i5 = i6;
                }
                i = i4;
                Placeable.PlacementScope.placeRelative$default(layout, placeable, i7, i, 0.0f, 4, null);
                layout = placementScope;
                i5 = i6;
            }
            layout = placementScope;
            i2 = i3;
        }
        return Unit.INSTANCE;
    }
}
