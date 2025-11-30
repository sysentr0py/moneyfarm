package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadioKt {
    public static final ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadioKt INSTANCE = new ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadioKt();

    /* renamed from: lambda$-934450844, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f283lambda$934450844 = ComposableLambdaKt.composableLambdaInstance(-934450844, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadioKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__934450844$lambda$0;
            lambda__934450844$lambda$0 = ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadioKt.lambda__934450844$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__934450844$lambda$0;
        }
    });

    /* renamed from: getLambda$-934450844$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11743getLambda$934450844$designSystem_playStoreRelease() {
        return f283lambda$934450844;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__934450844$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@721L35:PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-934450844, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadioKt.lambda$-934450844.<anonymous> (PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio.kt:14)");
            }
            ListContentItemKt.PreviewListContentItemSingleRadio(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
