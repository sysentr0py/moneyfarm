package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.android.showkase.models.ShowkaseBrowserComponent;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview", "", "Lcom/airbnb/android/showkase/models/ShowkaseBrowserComponent;", "getTradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview", "()Ljava/util/List;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreviewKt {
    private static final List<ShowkaseBrowserComponent> TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.asSequence(new TradingBreakdownSliceTextStylePreviewParamProvider().getValues().iterator()), new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreviewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ShowkaseBrowserComponent TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1;
            TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1 = TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreviewKt.TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1(((Integer) obj).intValue(), (TradingBreakdownSliceTextStyle) obj2);
            return TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1;
        }
    }));

    public static final List<ShowkaseBrowserComponent> getTradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview() {
        return TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShowkaseBrowserComponent TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1(int i, final TradingBreakdownSliceTextStyle previewParam) {
        Intrinsics.checkNotNullParameter(previewParam, "previewParam");
        return new ShowkaseBrowserComponent("com.moneyfarm.ds.composables_TradingBreakdownSliceSinglePreview_null_TradingBreakdownSlice_TradingBreakdownSliceSinglePreview_0_null_" + i, "TradingBreakdownSlice", "TradingBreakdownSliceSinglePreview", "", ComposableLambdaKt.composableLambdaInstance(1888051839, true, new Function2() { // from class: com.moneyfarm.ds.composables.TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreviewKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1$lambda$0;
                TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1$lambda$0 = TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreviewKt.TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1$lambda$0(TradingBreakdownSliceTextStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                return TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1$lambda$0;
            }
        }), null, false, null, null, null, null, 1952, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview$lambda$1$lambda$0(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C22@1061L80:TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1888051839, i, -1, "com.moneyfarm.ds.composables.TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview.<anonymous>.<anonymous> (TradingBreakdownSliceSinglePreviewTradingBreakdownSliceTradingBreakdownSliceSinglePreview.kt:22)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSliceSinglePreview(tradingBreakdownSliceTextStyle, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
