package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxFilledPreviewTickersCheckboxFilledPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxFilledPreviewTickersCheckboxFilledPreview1Kt {
    public static final ComposableSingletons$CheckboxFilledPreviewTickersCheckboxFilledPreview1Kt INSTANCE = new ComposableSingletons$CheckboxFilledPreviewTickersCheckboxFilledPreview1Kt();

    /* renamed from: lambda$-626554844, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f160lambda$626554844 = ComposableLambdaKt.composableLambdaInstance(-626554844, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxFilledPreviewTickersCheckboxFilledPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__626554844$lambda$0;
            lambda__626554844$lambda$0 = ComposableSingletons$CheckboxFilledPreviewTickersCheckboxFilledPreview1Kt.lambda__626554844$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__626554844$lambda$0;
        }
    });

    /* renamed from: getLambda$-626554844$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11525getLambda$626554844$designSystem_playStoreRelease() {
        return f160lambda$626554844;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__626554844$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@646L23:CheckboxFilledPreviewTickersCheckboxFilledPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-626554844, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxFilledPreviewTickersCheckboxFilledPreview1Kt.lambda$-626554844.<anonymous> (CheckboxFilledPreviewTickersCheckboxFilledPreview1.kt:14)");
            }
            TickersKt.CheckboxFilledPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
