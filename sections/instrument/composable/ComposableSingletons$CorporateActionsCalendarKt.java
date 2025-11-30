package com.moneyfarm.sections.instrument.composable;

import android.icu.util.Calendar;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.ds.theme.Dimens;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionsCalendar.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionsCalendarKt {
    public static final ComposableSingletons$CorporateActionsCalendarKt INSTANCE = new ComposableSingletons$CorporateActionsCalendarKt();
    private static Function2<Composer, Integer, Unit> lambda$33820835 = ComposableLambdaKt.composableLambdaInstance(33820835, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_33820835$lambda$5;
            lambda_33820835$lambda$5 = ComposableSingletons$CorporateActionsCalendarKt.lambda_33820835$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_33820835$lambda$5;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$33820835$app_playStoreRelease() {
        return lambda$33820835;
    }

    private static final Date lambda_33820835$lambda$5$getDate(int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i);
        calendar.set(2, i2);
        calendar.set(5, i3);
        return calendar.getTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_33820835$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C179@8529L1755,179@8513L1771:CorporateActionsCalendar.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(33820835, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarKt.lambda$33820835.<anonymous> (CorporateActionsCalendar.kt:173)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-2048809533, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_33820835$lambda$5$lambda$4;
                    lambda_33820835$lambda$5$lambda$4 = ComposableSingletons$CorporateActionsCalendarKt.lambda_33820835$lambda$5$lambda$4((Composer) obj, ((Integer) obj2).intValue());
                    return lambda_33820835$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_33820835$lambda$5$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C180@8547L1731,180@8539L1739:CorporateActionsCalendar.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2048809533, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarKt.lambda$33820835.<anonymous>.<anonymous> (CorporateActionsCalendar.kt:180)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-201171961, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_33820835$lambda$5$lambda$4$lambda$3;
                    lambda_33820835$lambda$5$lambda$4$lambda$3 = ComposableSingletons$CorporateActionsCalendarKt.lambda_33820835$lambda$5$lambda$4$lambda$3((Composer) obj, ((Integer) obj2).intValue());
                    return lambda_33820835$lambda$5$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_33820835$lambda$5$lambda$4$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C210@10189L2,181@8561L1707:CorporateActionsCalendar.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-201171961, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarKt.lambda$33820835.<anonymous>.<anonymous>.<anonymous> (CorporateActionsCalendar.kt:181)");
            }
            Date lambda_33820835$lambda$5$getDate = lambda_33820835$lambda$5$getDate(2024, 10, 12);
            Intrinsics.checkNotNullExpressionValue(lambda_33820835$lambda$5$getDate, "lambda_33820835$lambda$5$getDate(...)");
            Date lambda_33820835$lambda$5$getDate2 = lambda_33820835$lambda$5$getDate(2024, 10, 14);
            Intrinsics.checkNotNullExpressionValue(lambda_33820835$lambda$5$getDate2, "lambda_33820835$lambda$5$getDate(...)");
            Date lambda_33820835$lambda$5$getDate3 = lambda_33820835$lambda$5$getDate(2024, 5, 1);
            Intrinsics.checkNotNullExpressionValue(lambda_33820835$lambda$5$getDate3, "lambda_33820835$lambda$5$getDate(...)");
            Date lambda_33820835$lambda$5$getDate4 = lambda_33820835$lambda$5$getDate(2024, 5, 15);
            Intrinsics.checkNotNullExpressionValue(lambda_33820835$lambda$5$getDate4, "lambda_33820835$lambda$5$getDate(...)");
            List listOf = CollectionsKt.listOf((Object[]) new CorporateActionEntity[]{CorporateActionsCalendarKt.mockCorporateActionEntity$default(new CorporateActionEntity.Event.Maturity(lambda_33820835$lambda$5$getDate, lambda_33820835$lambda$5$getDate2, CorporateActionEntity.Event.Maturity.Type.Final), "3fa85f64-5717-4562-b3fc-2c963f66afa6", null, CorporateActionEntity.Status.Upcoming, CorporateActionEntity.Type.Mandatory, null, null, null, 228, null), CorporateActionsCalendarKt.mockCorporateActionEntity$default(CorporateActionEntity.Event.Unknown.INSTANCE, "3fa85f64-5717-4562-b3fc-2c963f66afa6", null, CorporateActionEntity.Status.Upcoming, CorporateActionEntity.Type.Voluntary, null, null, null, 228, null), CorporateActionsCalendarKt.mockCorporateActionEntity$default(new CorporateActionEntity.Event.Maturity(lambda_33820835$lambda$5$getDate3, lambda_33820835$lambda$5$getDate4, CorporateActionEntity.Event.Maturity.Type.Partial), "3fa85f64-5717-4562-b3fc-2c963f66afa6", null, CorporateActionEntity.Status.Upcoming, CorporateActionEntity.Type.Mandatory, null, null, null, 228, null)});
            ComposerKt.sourceInformationMarkerStart(composer, -52673655, "CC(remember):CorporateActionsCalendar.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$CorporateActionsCalendarKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_33820835$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                        lambda_33820835$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1 = ComposableSingletons$CorporateActionsCalendarKt.lambda_33820835$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1((CorporateActionEntity) obj);
                        return lambda_33820835$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CorporateActionsCalendarKt.CorporateActionsCalendar(listOf, (Function1) rememberedValue, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_33820835$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(CorporateActionEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
