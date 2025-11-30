package com.moneyfarm.ds.composables;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertStyle;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: Alert.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ds/composables/StyleProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/composables/AlertStyle;", "Lcom/moneyfarm/ds/composables/AlertCta;", "<init>", "()V", "linkCta", "Lcom/moneyfarm/ds/composables/AlertCta$Link;", "linkBottomCta", "Lcom/moneyfarm/ds/composables/AlertCta$LinkBottom;", "fullCta", "Lcom/moneyfarm/ds/composables/AlertCta$FullCard;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class StyleProvider implements PreviewParameterProvider<Pair<? extends AlertStyle, ? extends AlertCta>> {
    public static final int $stable = 8;
    private final AlertCta.FullCard fullCta;
    private final AlertCta.LinkBottom linkBottomCta;
    private final AlertCta.Link linkCta;
    private final Sequence<Pair<AlertStyle, AlertCta>> values;

    public StyleProvider() {
        AlertCta.Link link = new AlertCta.Link("Label", null, new Function0() { // from class: com.moneyfarm.ds.composables.StyleProvider$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 2, null);
        this.linkCta = link;
        AlertCta.LinkBottom linkBottom = new AlertCta.LinkBottom("Label", null, new Function0() { // from class: com.moneyfarm.ds.composables.StyleProvider$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 2, null);
        this.linkBottomCta = linkBottom;
        AlertCta.FullCard fullCard = new AlertCta.FullCard(null, new Function0() { // from class: com.moneyfarm.ds.composables.StyleProvider$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }, 1, null);
        this.fullCta = fullCard;
        this.values = SequencesKt.sequenceOf((Object[]) new Pair[]{TuplesKt.to(AlertStyle.Info.INSTANCE, null), TuplesKt.to(AlertStyle.Error.INSTANCE, null), TuplesKt.to(AlertStyle.Positive.INSTANCE, null), TuplesKt.to(AlertStyle.Warning.INSTANCE, null), TuplesKt.to(AlertStyle.Loader.INSTANCE, null), TuplesKt.to(new AlertStyle.Tip(null, 1, null), null), TuplesKt.to(new AlertStyle.Tip(HugeIcons.INSTANCE.getIcon("wind-power")), null), TuplesKt.to(AlertStyle.Info.INSTANCE, fullCard), TuplesKt.to(AlertStyle.Error.INSTANCE, fullCard), TuplesKt.to(AlertStyle.Positive.INSTANCE, fullCard), TuplesKt.to(AlertStyle.Warning.INSTANCE, fullCard), TuplesKt.to(AlertStyle.Loader.INSTANCE, fullCard), TuplesKt.to(new AlertStyle.Tip(null, 1, null), fullCard), TuplesKt.to(new AlertStyle.Tip(HugeIcons.INSTANCE.getIcon("wind-power")), fullCard), TuplesKt.to(AlertStyle.Info.INSTANCE, link), TuplesKt.to(AlertStyle.Error.INSTANCE, link), TuplesKt.to(AlertStyle.Positive.INSTANCE, link), TuplesKt.to(AlertStyle.Warning.INSTANCE, link), TuplesKt.to(AlertStyle.Loader.INSTANCE, link), TuplesKt.to(new AlertStyle.Tip(null, 1, null), link), TuplesKt.to(new AlertStyle.Tip(HugeIcons.INSTANCE.getIcon("wind-power")), link), TuplesKt.to(AlertStyle.Info.INSTANCE, linkBottom), TuplesKt.to(AlertStyle.Error.INSTANCE, linkBottom), TuplesKt.to(AlertStyle.Positive.INSTANCE, linkBottom), TuplesKt.to(AlertStyle.Warning.INSTANCE, linkBottom), TuplesKt.to(AlertStyle.Loader.INSTANCE, linkBottom), TuplesKt.to(new AlertStyle.Tip(null, 1, null), linkBottom), TuplesKt.to(new AlertStyle.Tip(HugeIcons.INSTANCE.getIcon("wind-power")), linkBottom)});
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<Pair<? extends AlertStyle, ? extends AlertCta>> getValues() {
        return this.values;
    }
}
