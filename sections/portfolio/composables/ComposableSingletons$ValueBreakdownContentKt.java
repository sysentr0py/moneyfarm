package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.common.ValueBreakdownData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ValueBreakdownContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ValueBreakdownContentKt {
    public static final ComposableSingletons$ValueBreakdownContentKt INSTANCE = new ComposableSingletons$ValueBreakdownContentKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$129624075 = ComposableLambdaKt.composableLambdaInstance(129624075, false, new Function3() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_129624075$lambda$4;
            lambda_129624075$lambda$4 = ComposableSingletons$ValueBreakdownContentKt.lambda_129624075$lambda$4((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_129624075$lambda$4;
        }
    });

    /* renamed from: lambda$-1362493070, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f748lambda$1362493070 = ComposableLambdaKt.composableLambdaInstance(-1362493070, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1362493070$lambda$5;
            lambda__1362493070$lambda$5 = ComposableSingletons$ValueBreakdownContentKt.lambda__1362493070$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1362493070$lambda$5;
        }
    });

    /* renamed from: lambda$-1941330862, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f749lambda$1941330862 = ComposableLambdaKt.composableLambdaInstance(-1941330862, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1941330862$lambda$6;
            lambda__1941330862$lambda$6 = ComposableSingletons$ValueBreakdownContentKt.lambda__1941330862$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1941330862$lambda$6;
        }
    });

    /* renamed from: getLambda$-1362493070$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20299getLambda$1362493070$app_playStoreRelease() {
        return f748lambda$1362493070;
    }

    /* renamed from: getLambda$-1941330862$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20300getLambda$1941330862$app_playStoreRelease() {
        return f749lambda$1941330862;
    }

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$129624075$app_playStoreRelease() {
        return lambda$129624075;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1941330862$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C467@17766L1631:ValueBreakdownContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1941330862, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentKt.lambda$-1941330862.<anonymous> (ValueBreakdownContent.kt:467)");
            }
            SmithersContextKt.SmithersContext(null, f748lambda$1362493070, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1362493070$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C468@17796L1591:ValueBreakdownContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1362493070, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentKt.lambda$-1362493070.<anonymous> (ValueBreakdownContent.kt:468)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, lambda$129624075, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_129624075$lambda$4(ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C483@19114L2,489@19353L2,469@17833L1540:ValueBreakdownContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(129624075, i, -1, "com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentKt.lambda$129624075.<anonymous> (ValueBreakdownContent.kt:469)");
            }
            ValueBreakdownData.Item.LinkWithCustomUi.CustomValue[] customValueArr = new ValueBreakdownData.Item.LinkWithCustomUi.CustomValue[2];
            customValueArr[0] = new ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.Markdown("Costs are a necessary and constant part of investing, so we work hard to keep them low.\nOur portfolios are built using cost-efficient ETFs, and for Liquidity+, we use institutional money market funds that offer high quality at lower costs.\n\nBecause investment fees are ongoing, even small differences can add up over time and reduce your overall returns. That’s why we’re committed to keeping our fees transparent and competitive — so more of your money stays invested and working for you. By cutting unnecessary costs, we aim to help you grow your wealth over the long term.");
            String m12838getActivityCardInviteFriendImagePathJxLJQgU = MfSSmithersKey.INSTANCE.m12838getActivityCardInviteFriendImagePathJxLJQgU();
            ComposerKt.sourceInformationMarkerStart(composer, 14726061, "CC(remember):ValueBreakdownContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            customValueArr[1] = new ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.InviteFriend("Invite and save", "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed nam in lacus id sed. Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed nam in lacus id sed.", "Learn more", m12838getActivityCardInviteFriendImagePathJxLJQgU, (Function0) rememberedValue, null);
            List listOf = CollectionsKt.listOf((Object[]) customValueArr);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("book-open-01");
            ComposerKt.sourceInformationMarkerStart(composer, 14733709, "CC(remember):ValueBreakdownContent.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolio.composables.ComposableSingletons$ValueBreakdownContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ValueBreakdownContentKt.ValueBreakdownBottomSheet("Value breakdown", listOf, icon, null, (Function0) rememberedValue2, composer, (HugeIcons.$stable << 6) | 24582, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
