package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.view.View;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.sections.dashboard.shared.models.InfoSmallCardRow;
import com.moneyfarm.ui.InfoSmallCard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderInfoSmallCard.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ViewHolderInfoSmallCardKt {
    public static final ComposableSingletons$ViewHolderInfoSmallCardKt INSTANCE = new ComposableSingletons$ViewHolderInfoSmallCardKt();
    private static Function2<Composer, Integer, Unit> lambda$1857387131 = ComposableLambdaKt.composableLambdaInstance(1857387131, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1857387131$lambda$4;
            lambda_1857387131$lambda$4 = ComposableSingletons$ViewHolderInfoSmallCardKt.lambda_1857387131$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1857387131$lambda$4;
        }
    });

    /* renamed from: lambda$-1543954625, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f509lambda$1543954625 = ComposableLambdaKt.composableLambdaInstance(-1543954625, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1543954625$lambda$5;
            lambda__1543954625$lambda$5 = ComposableSingletons$ViewHolderInfoSmallCardKt.lambda__1543954625$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1543954625$lambda$5;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1869759219 = ComposableLambdaKt.composableLambdaInstance(1869759219, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1869759219$lambda$10;
            lambda_1869759219$lambda$10 = ComposableSingletons$ViewHolderInfoSmallCardKt.lambda_1869759219$lambda$10((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1869759219$lambda$10;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$404768951 = ComposableLambdaKt.composableLambdaInstance(404768951, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_404768951$lambda$11;
            lambda_404768951$lambda$11 = ComposableSingletons$ViewHolderInfoSmallCardKt.lambda_404768951$lambda$11((Composer) obj, ((Integer) obj2).intValue());
            return lambda_404768951$lambda$11;
        }
    });

    /* renamed from: getLambda$-1543954625$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18608getLambda$1543954625$app_playStoreRelease() {
        return f509lambda$1543954625;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1857387131$app_playStoreRelease() {
        return lambda$1857387131;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1869759219$app_playStoreRelease() {
        return lambda$1869759219;
    }

    public final Function2<Composer, Integer, Unit> getLambda$404768951$app_playStoreRelease() {
        return lambda$404768951;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1543954625$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C85@3050L749:ViewHolderInfoSmallCard.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1543954625, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt.lambda$-1543954625.<anonymous> (ViewHolderInfoSmallCard.kt:85)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1857387131, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1857387131$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@3665L2,98@3733L2,86@3072L717:ViewHolderInfoSmallCard.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1857387131, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt.lambda$1857387131.<anonymous> (ViewHolderInfoSmallCard.kt:86)");
            }
            InfoSmallCard.Style style = InfoSmallCard.Style.Surface;
            Integer valueOf = Integer.valueOf(R.drawable.ic_consultant);
            ProductUtils.InfoSmallCardUiData.Cta.Style style2 = ProductUtils.InfoSmallCardUiData.Cta.Style.Button;
            ComposerKt.sourceInformationMarkerStart(composer, -1757342819, "CC(remember):ViewHolderInfoSmallCard.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1857387131$lambda$4$lambda$1$lambda$0;
                        lambda_1857387131$lambda$4$lambda$1$lambda$0 = ComposableSingletons$ViewHolderInfoSmallCardKt.lambda_1857387131$lambda$4$lambda$1$lambda$0((View) obj);
                        return lambda_1857387131$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ProductUtils.InfoSmallCardUiData.Cta cta = new ProductUtils.InfoSmallCardUiData.Cta(style2, "ButtonText", (Function1) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -1757340643, "CC(remember):ViewHolderInfoSmallCard.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1857387131$lambda$4$lambda$3$lambda$2;
                        lambda_1857387131$lambda$4$lambda$3$lambda$2 = ComposableSingletons$ViewHolderInfoSmallCardKt.lambda_1857387131$lambda$4$lambda$3$lambda$2((View) obj);
                        return lambda_1857387131$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ViewHolderInfoSmallCardKt.SmallCardRow(new InfoSmallCardRow(new ProductUtils.InfoSmallCardUiData(style, DSExtensionsKt.LOREM_IPSUM_SHORT, DSExtensionsKt.LOREM_IPSUM_LONG, valueOf, cta, (Function1) rememberedValue2)), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1857387131$lambda$4$lambda$1$lambda$0(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1857387131$lambda$4$lambda$3$lambda$2(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_404768951$lambda$11(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C110@3904L745:ViewHolderInfoSmallCard.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(404768951, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt.lambda$404768951.<anonymous> (ViewHolderInfoSmallCard.kt:110)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1869759219, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1869759219$lambda$10(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C121@4515L2,123@4583L2,111@3926L713:ViewHolderInfoSmallCard.kt#52jspe");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1869759219, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt.lambda$1869759219.<anonymous> (ViewHolderInfoSmallCard.kt:111)");
            }
            InfoSmallCard.Style style = InfoSmallCard.Style.Surface;
            Integer valueOf = Integer.valueOf(R.drawable.ic_consultant);
            ProductUtils.InfoSmallCardUiData.Cta.Style style2 = ProductUtils.InfoSmallCardUiData.Cta.Style.Link;
            ComposerKt.sourceInformationMarkerStart(composer, 1542299029, "CC(remember):ViewHolderInfoSmallCard.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1869759219$lambda$10$lambda$7$lambda$6;
                        lambda_1869759219$lambda$10$lambda$7$lambda$6 = ComposableSingletons$ViewHolderInfoSmallCardKt.lambda_1869759219$lambda$10$lambda$7$lambda$6((View) obj);
                        return lambda_1869759219$lambda$10$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ProductUtils.InfoSmallCardUiData.Cta cta = new ProductUtils.InfoSmallCardUiData.Cta(style2, "LinkText", (Function1) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 1542301205, "CC(remember):ViewHolderInfoSmallCard.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$ViewHolderInfoSmallCardKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1869759219$lambda$10$lambda$9$lambda$8;
                        lambda_1869759219$lambda$10$lambda$9$lambda$8 = ComposableSingletons$ViewHolderInfoSmallCardKt.lambda_1869759219$lambda$10$lambda$9$lambda$8((View) obj);
                        return lambda_1869759219$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ViewHolderInfoSmallCardKt.SmallCardRow(new InfoSmallCardRow(new ProductUtils.InfoSmallCardUiData(style, DSExtensionsKt.LOREM_IPSUM_SHORT, DSExtensionsKt.LOREM_IPSUM_LONG, valueOf, cta, (Function1) rememberedValue2)), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1869759219$lambda$10$lambda$7$lambda$6(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1869759219$lambda$10$lambda$9$lambda$8(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
