package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MfTextFieldPreviewTextFieldsMfTextFieldPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreview1Kt {
    public static final ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreview1Kt INSTANCE = new ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreview1Kt();

    /* renamed from: lambda$-537521382, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f257lambda$537521382 = ComposableLambdaKt.composableLambdaInstance(-537521382, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__537521382$lambda$0;
            lambda__537521382$lambda$0 = ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreview1Kt.lambda__537521382$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__537521382$lambda$0;
        }
    });

    /* renamed from: getLambda$-537521382$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11703getLambda$537521382$designSystem_playStoreRelease() {
        return f257lambda$537521382;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__537521382$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@640L20:MfTextFieldPreviewTextFieldsMfTextFieldPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-537521382, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfTextFieldPreviewTextFieldsMfTextFieldPreview1Kt.lambda$-537521382.<anonymous> (MfTextFieldPreviewTextFieldsMfTextFieldPreview1.kt:14)");
            }
            TextFieldKt.MfTextFieldPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
