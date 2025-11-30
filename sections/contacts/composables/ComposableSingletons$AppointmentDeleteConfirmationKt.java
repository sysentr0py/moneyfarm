package com.moneyfarm.sections.contacts.composables;

import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AppointmentDeleteConfirmation.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$AppointmentDeleteConfirmationKt {
    public static final ComposableSingletons$AppointmentDeleteConfirmationKt INSTANCE = new ComposableSingletons$AppointmentDeleteConfirmationKt();
    private static Function2<Composer, Integer, Unit> lambda$894065804 = ComposableLambdaKt.composableLambdaInstance(894065804, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$AppointmentDeleteConfirmationKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_894065804$lambda$0;
            lambda_894065804$lambda$0 = ComposableSingletons$AppointmentDeleteConfirmationKt.lambda_894065804$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_894065804$lambda$0;
        }
    });

    /* renamed from: lambda$-81587640, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f498lambda$81587640 = ComposableLambdaKt.composableLambdaInstance(-81587640, false, new Function2() { // from class: com.moneyfarm.sections.contacts.composables.ComposableSingletons$AppointmentDeleteConfirmationKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__81587640$lambda$1;
            lambda__81587640$lambda$1 = ComposableSingletons$AppointmentDeleteConfirmationKt.lambda__81587640$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__81587640$lambda$1;
        }
    });

    /* renamed from: getLambda$-81587640$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18496getLambda$81587640$app_playStoreRelease() {
        return f498lambda$81587640;
    }

    public final Function2<Composer, Integer, Unit> getLambda$894065804$app_playStoreRelease() {
        return lambda$894065804;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__81587640$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@2705L70:AppointmentDeleteConfirmation.kt#6orrra");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-81587640, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$AppointmentDeleteConfirmationKt.lambda$-81587640.<anonymous> (AppointmentDeleteConfirmation.kt:81)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$894065804, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_894065804$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C82@2727L38:AppointmentDeleteConfirmation.kt#6orrra");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(894065804, i, -1, "com.moneyfarm.sections.contacts.composables.ComposableSingletons$AppointmentDeleteConfirmationKt.lambda$894065804.<anonymous> (AppointmentDeleteConfirmation.kt:82)");
            }
            AppointmentDeleteConfirmationKt.AppointmentDeleteConfirmationContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
