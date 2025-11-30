package com.moneyfarm.sections.recurringOrder;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderDetailsCancelPromptSheet.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt {
    public static final ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt INSTANCE = new ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$666000893 = ComposableLambdaKt.composableLambdaInstance(666000893, false, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_666000893$lambda$0;
            lambda_666000893$lambda$0 = ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt.lambda_666000893$lambda$0((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_666000893$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$439787702 = ComposableLambdaKt.composableLambdaInstance(439787702, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_439787702$lambda$1;
            lambda_439787702$lambda$1 = ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt.lambda_439787702$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_439787702$lambda$1;
        }
    });

    /* renamed from: lambda$-73547306, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f802lambda$73547306 = ComposableLambdaKt.composableLambdaInstance(-73547306, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__73547306$lambda$2;
            lambda__73547306$lambda$2 = ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt.lambda__73547306$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__73547306$lambda$2;
        }
    });

    /* renamed from: getLambda$-73547306$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20788getLambda$73547306$app_playStoreRelease() {
        return f802lambda$73547306;
    }

    public final Function2<Composer, Integer, Unit> getLambda$439787702$app_playStoreRelease() {
        return lambda$439787702;
    }

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$666000893$app_playStoreRelease() {
        return lambda$666000893;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__73547306$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2272L233:RecurringOrderDetailsCancelPromptSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-73547306, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt.lambda$-73547306.<anonymous> (RecurringOrderDetailsCancelPromptSheet.kt:53)");
            }
            SmithersContextKt.SmithersContext(null, lambda$439787702, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_439787702$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C54@2298L201:RecurringOrderDetailsCancelPromptSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(439787702, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt.lambda$439787702.<anonymous> (RecurringOrderDetailsCancelPromptSheet.kt:54)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, lambda$666000893, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_666000893$lambda$0(ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C56@2387L23,55@2331L158:RecurringOrderDetailsCancelPromptSheet.kt#hafpbo");
        if ((i & 6) == 0) {
            i |= composer.changed(BottomSheetContent) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(666000893, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt.lambda$666000893.<anonymous> (RecurringOrderDetailsCancelPromptSheet.kt:55)");
            }
            RecurringOrderDetailsCancelPromptSheetKt.m20809RecurringOrderDetailsCancelPromptSheet3mdZQSU(BottomSheetContent, NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0), RecurringOrderDetailsRoute.CancelPrompt.m20817constructorimpl("1213"), composer, (i & 14) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
