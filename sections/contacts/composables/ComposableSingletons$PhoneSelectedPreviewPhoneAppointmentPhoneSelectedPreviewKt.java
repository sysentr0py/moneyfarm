package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreviewKt {
    public static final ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreviewKt INSTANCE = new ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$665610390 = ComposableLambdaKt.composableLambdaInstance(665610390, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_665610390$lambda$0;
            lambda_665610390$lambda$0 = ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreviewKt.lambda_665610390$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_665610390$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$665610390$app_playStoreRelease() {
        return lambda$665610390;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_665610390$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@697L22:PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(665610390, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreviewKt.lambda$665610390.<anonymous> (PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview.kt:14)");
            }
            PhoneAppointmentKt.PhoneSelectedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
