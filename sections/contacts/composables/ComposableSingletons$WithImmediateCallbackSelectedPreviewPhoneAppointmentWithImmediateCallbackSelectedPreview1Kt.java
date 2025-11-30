package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview1Kt {
    public static final ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview1Kt INSTANCE = new ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1078777252 = ComposableLambdaKt.composableLambdaInstance(1078777252, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1078777252$lambda$0;
            lambda_1078777252$lambda$0 = ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview1Kt.lambda_1078777252$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1078777252$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1078777252$app_playStoreRelease() {
        return lambda$1078777252;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1078777252$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@782L38:WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview1.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1078777252, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview1Kt.lambda$1078777252.<anonymous> (WithImmediateCallbackSelectedPreviewPhoneAppointmentWithImmediateCallbackSelectedPreview1.kt:15)");
            }
            PhoneAppointmentKt.WithImmediateCallbackSelectedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
