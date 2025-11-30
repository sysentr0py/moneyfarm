package com.moneyfarm.ds.composables;

import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.InfoBarMode;
import com.moneyfarm.ds.composables.InfoBarStyle;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* compiled from: InfoBar.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006R&\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/ds/composables/InfoBarProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/composables/InfoBarStyle;", "Lcom/moneyfarm/ds/composables/InfoBarMode;", "<init>", "()V", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InfoBarProvider implements PreviewParameterProvider<Pair<? extends InfoBarStyle, ? extends InfoBarMode>> {
    public static final int $stable = 8;
    private final Sequence<Pair<InfoBarStyle, InfoBarMode>> values = SequencesKt.sequenceOf((Object[]) new Pair[]{TuplesKt.to(InfoBarStyle.Default.INSTANCE, InfoBarMode.Default.INSTANCE), TuplesKt.to(InfoBarStyle.FeaturePrimary.INSTANCE, InfoBarMode.Default.INSTANCE), TuplesKt.to(InfoBarStyle.FeatureSecondary.INSTANCE, InfoBarMode.Default.INSTANCE), TuplesKt.to(InfoBarStyle.Default.INSTANCE, new InfoBarMode.Icon(HugeIcons.INSTANCE.getIcon("badminton"))), TuplesKt.to(InfoBarStyle.FeaturePrimary.INSTANCE, new InfoBarMode.Icon(HugeIcons.INSTANCE.getIcon("badminton"))), TuplesKt.to(InfoBarStyle.FeatureSecondary.INSTANCE, new InfoBarMode.Icon(HugeIcons.INSTANCE.getIcon("badminton"))), TuplesKt.to(InfoBarStyle.Default.INSTANCE, new InfoBarMode.Clickable(HugeIcons.INSTANCE.getIcon("badminton"), new Function0() { // from class: com.moneyfarm.ds.composables.InfoBarProvider$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit unit;
            unit = Unit.INSTANCE;
            return unit;
        }
    })), TuplesKt.to(InfoBarStyle.FeaturePrimary.INSTANCE, new InfoBarMode.Clickable(HugeIcons.INSTANCE.getIcon("badminton"), new Function0() { // from class: com.moneyfarm.ds.composables.InfoBarProvider$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit unit;
            unit = Unit.INSTANCE;
            return unit;
        }
    })), TuplesKt.to(InfoBarStyle.FeatureSecondary.INSTANCE, new InfoBarMode.Clickable(HugeIcons.INSTANCE.getIcon("badminton"), new Function0() { // from class: com.moneyfarm.ds.composables.InfoBarProvider$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit unit;
            unit = Unit.INSTANCE;
            return unit;
        }
    }))});

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public Sequence<Pair<? extends InfoBarStyle, ? extends InfoBarMode>> getValues() {
        return this.values;
    }
}
