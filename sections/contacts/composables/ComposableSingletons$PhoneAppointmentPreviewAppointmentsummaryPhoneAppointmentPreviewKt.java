package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreviewKt {
    public static final ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreviewKt INSTANCE = new ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreviewKt();

    /* renamed from: lambda$-1331410942, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f501lambda$1331410942 = ComposableLambdaKt.composableLambdaInstance(-1331410942, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1331410942$lambda$0;
            lambda__1331410942$lambda$0 = ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreviewKt.lambda__1331410942$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1331410942$lambda$0;
        }
    });

    /* renamed from: getLambda$-1331410942$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18502getLambda$1331410942$app_playStoreRelease() {
        return f501lambda$1331410942;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1331410942$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@719L25:PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1331410942, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreviewKt.lambda$-1331410942.<anonymous> (PhoneAppointmentPreviewAppointmentsummaryPhoneAppointmentPreview.kt:14)");
            }
            AppointmentSummaryKt.PhoneAppointmentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
