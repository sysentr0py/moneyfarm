package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview1Kt {
    public static final ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview1Kt INSTANCE = new ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview1Kt();

    /* renamed from: lambda$-963524314, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f319lambda$963524314 = ComposableLambdaKt.composableLambdaInstance(-963524314, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__963524314$lambda$0;
            lambda__963524314$lambda$0 = ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview1Kt.lambda__963524314$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__963524314$lambda$0;
        }
    });

    /* renamed from: getLambda$-963524314$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11811getLambda$963524314$designSystem_playStoreRelease() {
        return f319lambda$963524314;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__963524314$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@742L38:SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-963524314, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview1Kt.lambda$-963524314.<anonymous> (SelectableCardWithRadioFilledPreviewSelectableCardSelectableCardWithRadioFilledPreview1.kt:14)");
            }
            SelectableCardKt.SelectableCardWithRadioFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
