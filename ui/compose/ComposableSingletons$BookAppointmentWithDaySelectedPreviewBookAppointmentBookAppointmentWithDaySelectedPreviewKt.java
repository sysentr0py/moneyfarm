package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreviewKt {
    public static final ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreviewKt INSTANCE = new ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1945250345 = ComposableLambdaKt.composableLambdaInstance(1945250345, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1945250345$lambda$0;
            lambda_1945250345$lambda$0 = ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreviewKt.lambda_1945250345$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1945250345$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1945250345$app_playStoreRelease() {
        return lambda$1945250345;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1945250345$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@745L39:BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1945250345, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreviewKt.lambda$1945250345.<anonymous> (BookAppointmentWithDaySelectedPreviewBookAppointmentBookAppointmentWithDaySelectedPreview.kt:15)");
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
