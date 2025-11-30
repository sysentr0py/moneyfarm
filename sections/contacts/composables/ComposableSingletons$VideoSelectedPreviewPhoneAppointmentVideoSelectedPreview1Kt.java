package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: VideoSelectedPreviewPhoneAppointmentVideoSelectedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$VideoSelectedPreviewPhoneAppointmentVideoSelectedPreview1Kt {
    public static final ComposableSingletons$VideoSelectedPreviewPhoneAppointmentVideoSelectedPreview1Kt INSTANCE = new ComposableSingletons$VideoSelectedPreviewPhoneAppointmentVideoSelectedPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$30966884 = ComposableLambdaKt.composableLambdaInstance(30966884, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$VideoSelectedPreviewPhoneAppointmentVideoSelectedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_30966884$lambda$0;
            lambda_30966884$lambda$0 = ComposableSingletons$VideoSelectedPreviewPhoneAppointmentVideoSelectedPreview1Kt.lambda_30966884$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_30966884$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$30966884$app_playStoreRelease() {
        return lambda$30966884;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_30966884$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@698L22:VideoSelectedPreviewPhoneAppointmentVideoSelectedPreview1.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(30966884, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$VideoSelectedPreviewPhoneAppointmentVideoSelectedPreview1Kt.lambda$30966884.<anonymous> (VideoSelectedPreviewPhoneAppointmentVideoSelectedPreview1.kt:14)");
            }
            PhoneAppointmentKt.VideoSelectedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
