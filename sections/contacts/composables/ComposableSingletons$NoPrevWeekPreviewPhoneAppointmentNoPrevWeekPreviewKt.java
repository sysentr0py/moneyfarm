package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreviewKt {
    public static final ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreviewKt INSTANCE = new ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreviewKt();

    /* renamed from: lambda$-1616658858, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f500lambda$1616658858 = ComposableLambdaKt.composableLambdaInstance(-1616658858, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1616658858$lambda$0;
            lambda__1616658858$lambda$0 = ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreviewKt.lambda__1616658858$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1616658858$lambda$0;
        }
    });

    /* renamed from: getLambda$-1616658858$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18500getLambda$1616658858$app_playStoreRelease() {
        return f500lambda$1616658858;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1616658858$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@682L19:NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1616658858, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreviewKt.lambda$-1616658858.<anonymous> (NoPrevWeekPreviewPhoneAppointmentNoPrevWeekPreview.kt:14)");
            }
            PhoneAppointmentKt.NoPrevWeekPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
