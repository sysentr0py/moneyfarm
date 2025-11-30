package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview1Kt {
    public static final ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview1Kt INSTANCE = new ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1240223780 = ComposableLambdaKt.composableLambdaInstance(1240223780, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1240223780$lambda$0;
            lambda_1240223780$lambda$0 = ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview1Kt.lambda_1240223780$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1240223780$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1240223780$app_playStoreRelease() {
        return lambda$1240223780;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1240223780$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@683L19:NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview1.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1240223780, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview1Kt.lambda$1240223780.<anonymous> (NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview1.kt:14)");
            }
            PhoneAppointmentKt.NoPrevWeekPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
