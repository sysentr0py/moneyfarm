package com.moneyfarm.ds.composables;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.sequences.Sequence;

/* compiled from: TradingBreakdownSlice.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/ds/composables/TradingBreakdownSliceTextStylePreviewParamProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingBreakdownSliceTextStylePreviewParamProvider implements PreviewParameterProvider<TradingBreakdownSliceTextStyle> {
    public static final int $stable = 8;
    private final Sequence<TradingBreakdownSliceTextStyle> values;

    public TradingBreakdownSliceTextStylePreviewParamProvider() {
        List createListBuilder = CollectionsKt.createListBuilder();
        for (TradingBreakdownSliceTextStyle.Color color : TradingBreakdownSliceTextStyle.Color.getEntries()) {
            createListBuilder.add(new TradingBreakdownSliceTextStyle(false, color));
            createListBuilder.add(new TradingBreakdownSliceTextStyle(true, color));
        }
        this.values = CollectionsKt.asSequence(CollectionsKt.build(createListBuilder));
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<TradingBreakdownSliceTextStyle> getValues() {
        return this.values;
    }
}
