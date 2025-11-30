package com.moneyfarm.sections.portfolioanalytics.composables;

import androidx.compose.material.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.InvestmentTypeKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioInsightFilterSheetContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PortfolioInsightFilterSheetContentKt {
    public static final ComposableSingletons$PortfolioInsightFilterSheetContentKt INSTANCE = new ComposableSingletons$PortfolioInsightFilterSheetContentKt();

    /* renamed from: lambda$-750696620, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f755lambda$750696620 = ComposableLambdaKt.composableLambdaInstance(-750696620, false, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioInsightFilterSheetContentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__750696620$lambda$0;
            lambda__750696620$lambda$0 = ComposableSingletons$PortfolioInsightFilterSheetContentKt.lambda__750696620$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__750696620$lambda$0;
        }
    });

    /* renamed from: lambda$-2040828142, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f754lambda$2040828142 = ComposableLambdaKt.composableLambdaInstance(-2040828142, false, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioInsightFilterSheetContentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2040828142$lambda$9;
            lambda__2040828142$lambda$9 = ComposableSingletons$PortfolioInsightFilterSheetContentKt.lambda__2040828142$lambda$9((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2040828142$lambda$9;
        }
    });

    /* renamed from: getLambda$-2040828142$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20404getLambda$2040828142$app_playStoreRelease() {
        return f754lambda$2040828142;
    }

    /* renamed from: getLambda$-750696620$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20405getLambda$750696620$app_playStoreRelease() {
        return f755lambda$750696620;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__750696620$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@2903L48,71@3050L6,68@2863L243:PortfolioInsightFilterSheetContent.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-750696620, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioInsightFilterSheetContentKt.lambda$-750696620.<anonymous> (PortfolioInsightFilterSheetContent.kt:68)");
            }
            IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_navigation_close, composer, 0), (String) null, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2040828142$lambda$9(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C139@5411L2,140@5447L2,141@5480L2,142@5508L2,130@4990L530:PortfolioInsightFilterSheetContent.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2040828142, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioInsightFilterSheetContentKt.lambda$-2040828142.<anonymous> (PortfolioInsightFilterSheetContent.kt:130)");
            }
            List listOf = CollectionsKt.listOf((Object[]) new AccountEntity.PortfolioPreview[]{new AccountEntity.PortfolioPreview(InvestmentTypeKt.GIA_KEY, "GIA"), new AccountEntity.PortfolioPreview("xo", "XO")});
            Set of = SetsKt.setOf(InvestmentTypeKt.GIA_KEY);
            ComposerKt.sourceInformationMarkerStart(composer, 1564223604, "CC(remember):PortfolioInsightFilterSheetContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioInsightFilterSheetContentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__2040828142$lambda$9$lambda$2$lambda$1;
                        lambda__2040828142$lambda$9$lambda$2$lambda$1 = ComposableSingletons$PortfolioInsightFilterSheetContentKt.lambda__2040828142$lambda$9$lambda$2$lambda$1((Set) obj);
                        return lambda__2040828142$lambda$9$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1564224756, "CC(remember):PortfolioInsightFilterSheetContent.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioInsightFilterSheetContentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__2040828142$lambda$9$lambda$4$lambda$3;
                        lambda__2040828142$lambda$9$lambda$4$lambda$3 = ComposableSingletons$PortfolioInsightFilterSheetContentKt.lambda__2040828142$lambda$9$lambda$4$lambda$3((String) obj);
                        return lambda__2040828142$lambda$9$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1564225812, "CC(remember):PortfolioInsightFilterSheetContent.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioInsightFilterSheetContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0 function0 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1564226708, "CC(remember):PortfolioInsightFilterSheetContent.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.ComposableSingletons$PortfolioInsightFilterSheetContentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PortfolioInsightFilterSheetContentKt.PortfolioInsightFilterSheetContent("Filter", "Apply", "Reset", listOf, of, function1, function12, function0, (Function0) rememberedValue4, composer, 115040694);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2040828142$lambda$9$lambda$2$lambda$1(Set it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2040828142$lambda$9$lambda$4$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
