package com.moneyfarm.sections.quickactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: LazyDsl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$$inlined$items$default$2 implements Function1<Integer, Object> {
    final /* synthetic */ Object[] $items;
    final /* synthetic */ Function1 $key;

    public MoreQuickActionsSheetFragmentKt$MoreQuickActionsSheetContent$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$$inlined$items$default$2(Function1 function1, Object[] objArr) {
        this.$key = function1;
        this.$items = objArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Object invoke(int i) {
        return this.$key.invoke(this.$items[i]);
    }
}
