package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.composables.charts.IbbotsonChartKt;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.PotentialOfPACState;
import com.moneyfarm.sections.instrument.trading.potentialOfPAC.models.PotentialOfPACSection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: PotentialOfPacScreen.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PreviewStateProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PotentialOfPACState;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PreviewStateProvider implements PreviewParameterProvider<PotentialOfPACState> {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<PotentialOfPACState> getValues() {
        return SequencesKt.sequenceOf((Object[]) new PotentialOfPACState[]{PotentialOfPACState.Error.INSTANCE, PotentialOfPACState.Idle.INSTANCE, new PotentialOfPACState.Data(CollectionsKt.listOf((Object[]) new PotentialOfPACSection[]{new PotentialOfPACSection.Header("Apple Inc.", "Technology", "US0378331005", "https://example.com/apple_logo.png", R.drawable.ic_placeholder_stock, "US0378331005"), new PotentialOfPACSection.Chart(IbbotsonChartKt.getMockedExpectedPerformanceData(), 2045)}), new PacSliderData(RangesKt.rangeTo(100.0f, 3000.0f), 1500.0f, 25), false, 4, null)});
    }
}
