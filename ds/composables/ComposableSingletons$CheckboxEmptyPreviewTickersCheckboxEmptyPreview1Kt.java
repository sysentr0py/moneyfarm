package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CheckboxEmptyPreviewTickersCheckboxEmptyPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreview1Kt {
    public static final ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreview1Kt INSTANCE = new ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreview1Kt();

    /* renamed from: lambda$-1254012508, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f159lambda$1254012508 = ComposableLambdaKt.composableLambdaInstance(-1254012508, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1254012508$lambda$0;
            lambda__1254012508$lambda$0 = ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreview1Kt.lambda__1254012508$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1254012508$lambda$0;
        }
    });

    /* renamed from: getLambda$-1254012508$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11524getLambda$1254012508$designSystem_playStoreRelease() {
        return f159lambda$1254012508;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1254012508$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@641L22:CheckboxEmptyPreviewTickersCheckboxEmptyPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1254012508, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CheckboxEmptyPreviewTickersCheckboxEmptyPreview1Kt.lambda$-1254012508.<anonymous> (CheckboxEmptyPreviewTickersCheckboxEmptyPreview1.kt:14)");
            }
            TickersKt.CheckboxEmptyPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
