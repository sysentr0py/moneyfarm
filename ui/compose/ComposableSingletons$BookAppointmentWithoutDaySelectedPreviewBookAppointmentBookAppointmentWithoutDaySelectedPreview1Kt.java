package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: BookAppointmentWithoutDaySelectedPreviewBookAppointmentBookAppointmentWithoutDaySelectedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$BookAppointmentWithoutDaySelectedPreviewBookAppointmentBookAppointmentWithoutDaySelectedPreview1Kt {
    public static final ComposableSingletons$BookAppointmentWithoutDaySelectedPreviewBookAppointmentBookAppointmentWithoutDaySelectedPreview1Kt INSTANCE = new ComposableSingletons$BookAppointmentWithoutDaySelectedPreviewBookAppointmentBookAppointmentWithoutDaySelectedPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1168371347 = ComposableLambdaKt.composableLambdaInstance(1168371347, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$BookAppointmentWithoutDaySelectedPreviewBookAppointmentBookAppointmentWithoutDaySelectedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1168371347$lambda$0;
            lambda_1168371347$lambda$0 = ComposableSingletons$BookAppointmentWithoutDaySelectedPreviewBookAppointmentBookAppointmentWithoutDaySelectedPreview1Kt.lambda_1168371347$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1168371347$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1168371347$app_playStoreRelease() {
        return lambda$1168371347;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1168371347$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@761L42:BookAppointmentWithoutDaySelectedPreviewBookAppointmentBookAppointmentWithoutDaySelectedPreview1.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1168371347, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$BookAppointmentWithoutDaySelectedPreviewBookAppointmentBookAppointmentWithoutDaySelectedPreview1Kt.lambda$1168371347.<anonymous> (BookAppointmentWithoutDaySelectedPreviewBookAppointmentBookAppointmentWithoutDaySelectedPreview1.kt:15)");
            }
            BookAppointmentKt.BookAppointmentWithoutDaySelectedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
