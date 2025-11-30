package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.payment.TransferInType;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOReview;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TOReviewScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOReviewScreenKt {
    public static final ComposableSingletons$TOReviewScreenKt INSTANCE = new ComposableSingletons$TOReviewScreenKt();

    /* renamed from: lambda$-225871885, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f721lambda$225871885 = ComposableLambdaKt.composableLambdaInstance(-225871885, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOReviewScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__225871885$lambda$2;
            lambda__225871885$lambda$2 = ComposableSingletons$TOReviewScreenKt.lambda__225871885$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__225871885$lambda$2;
        }
    });

    /* renamed from: getLambda$-225871885$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20157getLambda$225871885$app_playStoreRelease() {
        return f721lambda$225871885;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__225871885$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C319@13498L2,291@12138L1372:TOReviewScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-225871885, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOReviewScreenKt.lambda$-225871885.<anonymous> (TOReviewScreen.kt:291)");
            }
            MockMviViewModel mockMviViewModel = new MockMviViewModel(new TOReview.State(CollectionsKt.listOf(new TransferEntity("someId", "A8492DH", new BigDecimal("50000"), new BigDecimal("200000"), 423545234523L, null, "André's Prime Pensions, André's Prime Pensions, André's Prime Pensions", null, null, TransferEntity.Status.AwaitingForm, null, TransferInType.SIPP, new TransferEntity.Address("", "", ""), false, null, null, null, 65536, null)), true, false, false));
            ComposerKt.sourceInformationMarkerStart(composer, 1980494453, "CC(remember):TOReviewScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOReviewScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__225871885$lambda$2$lambda$1$lambda$0;
                        lambda__225871885$lambda$2$lambda$1$lambda$0 = ComposableSingletons$TOReviewScreenKt.lambda__225871885$lambda$2$lambda$1$lambda$0((TransferOnlyRoute) obj);
                        return lambda__225871885$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TOReviewScreenKt.TransferOnlyReview(mockMviViewModel, (Function1) rememberedValue, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__225871885$lambda$2$lambda$1$lambda$0(TransferOnlyRoute it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
