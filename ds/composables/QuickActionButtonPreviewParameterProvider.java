package com.moneyfarm.ds.composables;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.QuickActionButtonStyle;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: QuickActionButton.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00050\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R&\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ds/composables/QuickActionButtonPreviewParameterProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/composables/QuickActionButtonStyle;", "", "Lcom/moneyfarm/ds/composables/QuickActionButtonPreviewParams;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class QuickActionButtonPreviewParameterProvider implements PreviewParameterProvider<Pair<? extends QuickActionButtonStyle, ? extends Boolean>> {
    public static final int $stable = 8;
    private final Sequence<Pair<QuickActionButtonStyle, Boolean>> values = SequencesKt.sequenceOf((Object[]) new Pair[]{TuplesKt.to(QuickActionButtonStyle.Primary.INSTANCE, true), TuplesKt.to(QuickActionButtonStyle.Primary.INSTANCE, false), TuplesKt.to(QuickActionButtonStyle.Secondary.INSTANCE, true), TuplesKt.to(QuickActionButtonStyle.Secondary.INSTANCE, false)});

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<Pair<? extends QuickActionButtonStyle, ? extends Boolean>> getValues() {
        return this.values;
    }
}
