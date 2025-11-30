package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview1Kt {
    public static final ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview1Kt INSTANCE = new ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$2043383076 = ComposableLambdaKt.composableLambdaInstance(2043383076, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2043383076$lambda$0;
            lambda_2043383076$lambda$0 = ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview1Kt.lambda_2043383076$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2043383076$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2043383076$app_playStoreRelease() {
        return lambda$2043383076;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2043383076$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@698L22:PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview1.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2043383076, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview1Kt.lambda$2043383076.<anonymous> (PhoneSelectedPreviewPhoneAppointmentPhoneSelectedPreview1.kt:14)");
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
