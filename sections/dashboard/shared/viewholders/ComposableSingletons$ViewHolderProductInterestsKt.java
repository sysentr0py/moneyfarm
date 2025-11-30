package com.moneyfarm.sections.dashboard.shared.viewholders;

import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.sections.dashboard.shared.models.ProductInterestsRow;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: ViewHolderProductInterests.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ViewHolderProductInterestsKt {
    public static final ComposableSingletons$ViewHolderProductInterestsKt INSTANCE = new ComposableSingletons$ViewHolderProductInterestsKt();

    /* renamed from: lambda$-807601273, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f510lambda$807601273 = ComposableLambdaKt.composableLambdaInstance(-807601273, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderProductInterestsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__807601273$lambda$4;
            lambda__807601273$lambda$4 = ComposableSingletons$ViewHolderProductInterestsKt.lambda__807601273$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__807601273$lambda$4;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1916087619 = ComposableLambdaKt.composableLambdaInstance(1916087619, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderProductInterestsKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1916087619$lambda$5;
            lambda_1916087619$lambda$5 = ComposableSingletons$ViewHolderProductInterestsKt.lambda_1916087619$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1916087619$lambda$5;
        }
    });

    /* renamed from: getLambda$-807601273$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18611getLambda$807601273$app_playStoreRelease() {
        return f510lambda$807601273;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1916087619$app_playStoreRelease() {
        return lambda$1916087619;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1916087619$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C54@1988L989:ViewHolderProductInterests.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1916087619, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderProductInterestsKt.lambda$1916087619.<anonymous> (ViewHolderProductInterests.kt:54)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f510lambda$807601273, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__807601273$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2489L2,70@2885L2,55@2010L957:ViewHolderProductInterests.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-807601273, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderProductInterestsKt.lambda$-807601273.<anonymous> (ViewHolderProductInterests.kt:55)");
            }
            ProductInterestsRow.ProductInterest[] productInterestArr = new ProductInterestsRow.ProductInterest[2];
            int i2 = R.drawable.interest_illustration_share_investing;
            MfTag.Style style = MfTag.Style.Tip;
            ComposerKt.sourceInformationMarkerStart(composer, 1284273001, "CC(remember):ViewHolderProductInterests.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderProductInterestsKt$$ExternalSyntheticLambda2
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
            productInterestArr[0] = new ProductInterestsRow.ProductInterest(i2, "Some Label", style, "Some Interest", (Function0) rememberedValue);
            int i3 = R.drawable.interest_illustration_thematic_investing;
            MfTag.Style style2 = MfTag.Style.Info;
            ComposerKt.sourceInformationMarkerStart(composer, 1284285673, "CC(remember):ViewHolderProductInterests.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderProductInterestsKt$$ExternalSyntheticLambda3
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
            productInterestArr[1] = new ProductInterestsRow.ProductInterest(i3, "Some Label", style2, "Some Interest", (Function0) rememberedValue2);
            ViewHolderProductInterestsKt.ProductInterestsRow(new ProductInterestsRow(CollectionsKt.listOf((Object[]) productInterestArr)), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
