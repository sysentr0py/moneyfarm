package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio1Kt {
    public static final ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio1Kt INSTANCE = new ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio1Kt();

    /* renamed from: lambda$-36402686, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f282lambda$36402686 = ComposableLambdaKt.composableLambdaInstance(-36402686, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__36402686$lambda$0;
            lambda__36402686$lambda$0 = ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio1Kt.lambda__36402686$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__36402686$lambda$0;
        }
    });

    /* renamed from: getLambda$-36402686$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11741getLambda$36402686$designSystem_playStoreRelease() {
        return f282lambda$36402686;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__36402686$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@722L35:PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-36402686, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio1Kt.lambda$-36402686.<anonymous> (PreviewListContentItemSingleRadioDefaultGroupPreviewListContentItemSingleRadio1.kt:14)");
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
