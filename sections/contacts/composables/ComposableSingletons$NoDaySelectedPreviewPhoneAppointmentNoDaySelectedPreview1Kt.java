package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview1Kt {
    public static final ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview1Kt INSTANCE = new ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$397438052 = ComposableLambdaKt.composableLambdaInstance(397438052, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_397438052$lambda$0;
            lambda_397438052$lambda$0 = ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview1Kt.lambda_397438052$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_397438052$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$397438052$app_playStoreRelease() {
        return lambda$397438052;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_397438052$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@698L22:NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview1.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(397438052, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview1Kt.lambda$397438052.<anonymous> (NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview1.kt:14)");
            }
            PhoneAppointmentKt.NoDaySelectedPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
