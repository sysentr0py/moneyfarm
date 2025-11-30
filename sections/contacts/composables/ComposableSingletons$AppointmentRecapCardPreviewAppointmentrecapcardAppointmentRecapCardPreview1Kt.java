package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview1Kt {
    public static final ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview1Kt INSTANCE = new ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$946632772 = ComposableLambdaKt.composableLambdaInstance(946632772, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_946632772$lambda$0;
            lambda_946632772$lambda$0 = ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview1Kt.lambda_946632772$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_946632772$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$946632772$app_playStoreRelease() {
        return lambda$946632772;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_946632772$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@747L29:AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview1.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(946632772, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview1Kt.lambda$946632772.<anonymous> (AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview1.kt:14)");
            }
            AppointmentRecapCardKt.AppointmentRecapCardPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
