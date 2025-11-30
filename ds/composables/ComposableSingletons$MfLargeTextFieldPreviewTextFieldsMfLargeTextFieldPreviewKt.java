package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MfLargeTextFieldPreviewTextFieldsMfLargeTextFieldPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfLargeTextFieldPreviewTextFieldsMfLargeTextFieldPreviewKt {
    public static final ComposableSingletons$MfLargeTextFieldPreviewTextFieldsMfLargeTextFieldPreviewKt INSTANCE = new ComposableSingletons$MfLargeTextFieldPreviewTextFieldsMfLargeTextFieldPreviewKt();

    /* renamed from: lambda$-1062408220, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f247lambda$1062408220 = ComposableLambdaKt.composableLambdaInstance(-1062408220, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfLargeTextFieldPreviewTextFieldsMfLargeTextFieldPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1062408220$lambda$0;
            lambda__1062408220$lambda$0 = ComposableSingletons$MfLargeTextFieldPreviewTextFieldsMfLargeTextFieldPreviewKt.lambda__1062408220$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1062408220$lambda$0;
        }
    });

    /* renamed from: getLambda$-1062408220$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11682getLambda$1062408220$designSystem_playStoreRelease() {
        return f247lambda$1062408220;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1062408220$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@664L25:MfLargeTextFieldPreviewTextFieldsMfLargeTextFieldPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1062408220, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfLargeTextFieldPreviewTextFieldsMfLargeTextFieldPreviewKt.lambda$-1062408220.<anonymous> (MfLargeTextFieldPreviewTextFieldsMfLargeTextFieldPreview.kt:14)");
            }
            TextFieldKt.MfLargeTextFieldPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
