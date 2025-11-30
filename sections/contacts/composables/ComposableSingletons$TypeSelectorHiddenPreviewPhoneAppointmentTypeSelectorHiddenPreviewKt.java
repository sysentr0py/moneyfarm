package com.moneyfarm.sections.contacts.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreviewKt {
    public static final ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreviewKt INSTANCE = new ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1028086550 = ComposableLambdaKt.composableLambdaInstance(1028086550, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1028086550$lambda$0;
            lambda_1028086550$lambda$0 = ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreviewKt.lambda_1028086550$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1028086550$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1028086550$app_playStoreRelease() {
        return lambda$1028086550;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1028086550$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@722L27:TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview.kt#6orrra");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1028086550, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreviewKt.lambda$1028086550.<anonymous> (TypeSelectorHiddenPreviewPhoneAppointmentTypeSelectorHiddenPreview.kt:14)");
            }
            PhoneAppointmentKt.TypeSelectorHiddenPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
