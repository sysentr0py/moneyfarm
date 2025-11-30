package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview1Kt {
    public static final ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview1Kt INSTANCE = new ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$205852132 = ComposableLambdaKt.composableLambdaInstance(205852132, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_205852132$lambda$0;
            lambda_205852132$lambda$0 = ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview1Kt.lambda_205852132$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_205852132$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$205852132$app_playStoreRelease() {
        return lambda$205852132;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_205852132$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@720L25:PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview1.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(205852132, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview1Kt.lambda$205852132.<anonymous> (PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview1.kt:14)");
            }
            AppointmentSummaryKt.PhoneAppointmentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
