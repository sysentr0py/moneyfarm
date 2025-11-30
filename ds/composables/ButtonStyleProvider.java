package com.moneyfarm.ds.composables;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: ButtonSimple.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006R&\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/ds/composables/ButtonStyleProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/composables/ButtonSimpleStyle;", "Lcom/moneyfarm/ds/composables/ButtonSimpleSize;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ButtonStyleProvider implements PreviewParameterProvider<Pair<? extends ButtonSimpleStyle, ? extends ButtonSimpleSize>> {
    public static final int $stable = 8;
    private final Sequence<Pair<ButtonSimpleStyle, ButtonSimpleSize>> values = SequencesKt.sequenceOf((Object[]) new Pair[]{TuplesKt.to(ButtonSimpleStyle.Primary.INSTANCE, ButtonSimpleSize.Default.INSTANCE), TuplesKt.to(ButtonSimpleStyle.Secondary.INSTANCE, ButtonSimpleSize.Default.INSTANCE), TuplesKt.to(ButtonSimpleStyle.Link.INSTANCE, ButtonSimpleSize.Default.INSTANCE), TuplesKt.to(ButtonSimpleStyle.LinkNegative.INSTANCE, ButtonSimpleSize.Default.INSTANCE), TuplesKt.to(ButtonSimpleStyle.Primary.INSTANCE, ButtonSimpleSize.Small.INSTANCE), TuplesKt.to(ButtonSimpleStyle.Secondary.INSTANCE, ButtonSimpleSize.Small.INSTANCE), TuplesKt.to(ButtonSimpleStyle.Link.INSTANCE, ButtonSimpleSize.Small.INSTANCE), TuplesKt.to(ButtonSimpleStyle.LinkNegative.INSTANCE, ButtonSimpleSize.Small.INSTANCE)});

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<Pair<? extends ButtonSimpleStyle, ? extends ButtonSimpleSize>> getValues() {
        return this.values;
    }
}
