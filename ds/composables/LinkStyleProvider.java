package com.moneyfarm.ds.composables;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import kotlin.Metadata;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: LinkSimple.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/ds/composables/LinkStyleProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lcom/moneyfarm/ds/composables/LinkSimpleStyle;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LinkStyleProvider implements PreviewParameterProvider<LinkSimpleStyle> {
    public static final int $stable = 8;
    private final Sequence<LinkSimpleStyle> values = SequencesKt.sequenceOf((Object[]) new LinkSimpleStyle[]{LinkSimpleStyle.Normal.INSTANCE, LinkSimpleStyle.NormalNegative.INSTANCE, LinkSimpleStyle.Small.INSTANCE, LinkSimpleStyle.SmallNegative.INSTANCE, LinkSimpleStyle.SmallOnFeedbackLight.INSTANCE, LinkSimpleStyle.SmallOnFeedbackRegular.INSTANCE, LinkSimpleStyle.SmallOnFeedbackLightest.INSTANCE, LinkSimpleStyle.SmallOnFeedbackStrong.INSTANCE});

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<LinkSimpleStyle> getValues() {
        return this.values;
    }
}
