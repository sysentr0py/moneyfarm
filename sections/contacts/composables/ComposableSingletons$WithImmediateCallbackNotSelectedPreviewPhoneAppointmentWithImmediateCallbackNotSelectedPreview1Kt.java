package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview1Kt {
    public static final ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview1Kt INSTANCE = new ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1906981412 = ComposableLambdaKt.composableLambdaInstance(1906981412, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1906981412$lambda$0;
            lambda_1906981412$lambda$0 = ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview1Kt.lambda_1906981412$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1906981412$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1906981412$app_playStoreRelease() {
        return lambda$1906981412;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1906981412$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@797L41:WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview1.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1906981412, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview1Kt.lambda$1906981412.<anonymous> (WithImmediateCallbackNotSelectedPreviewPhoneAppointmentWithImmediateCallbackNotSelectedPreview1.kt:15)");
            }
            PhoneAppointmentKt.WithImmediateCallbackNotSelectedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
