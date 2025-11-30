package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview1Kt {
    public static final ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview1Kt INSTANCE = new ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$2023506643 = ComposableLambdaKt.composableLambdaInstance(2023506643, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2023506643$lambda$0;
            lambda_2023506643$lambda$0 = ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview1Kt.lambda_2023506643$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2023506643$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2023506643$app_playStoreRelease() {
        return lambda$2023506643;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2023506643$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@746L39:BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview1.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2023506643, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview1Kt.lambda$2023506643.<anonymous> (BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview1.kt:15)");
            }
            BookAppointmentKt.BookAppointmentWithDaySelectedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
