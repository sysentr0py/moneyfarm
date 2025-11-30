package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreviewKt {
    public static final ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreviewKt INSTANCE = new ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$491549908 = ComposableLambdaKt.composableLambdaInstance(491549908, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_491549908$lambda$0;
            lambda_491549908$lambda$0 = ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreviewKt.lambda_491549908$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_491549908$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$491549908$app_playStoreRelease() {
        return lambda$491549908;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_491549908$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@746L29:AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(491549908, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreviewKt.lambda$491549908.<anonymous> (AppointmentRecapCardPreviewAppointmentrecapcardAppointmentRecapCardPreview.kt:14)");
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
