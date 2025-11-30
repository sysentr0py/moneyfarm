package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreviewKt {
    public static final ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreviewKt INSTANCE = new ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1657787338 = ComposableLambdaKt.composableLambdaInstance(1657787338, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1657787338$lambda$0;
            lambda_1657787338$lambda$0 = ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreviewKt.lambda_1657787338$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1657787338$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1657787338$app_playStoreRelease() {
        return lambda$1657787338;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1657787338$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@697L22:NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1657787338, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreviewKt.lambda$1657787338.<anonymous> (NoDaySelectedPreviewPhoneAppointmentNoDaySelectedPreview.kt:14)");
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
