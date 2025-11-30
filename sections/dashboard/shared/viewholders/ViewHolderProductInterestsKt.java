package com.moneyfarm.sections.dashboard.shared.viewholders;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.MiniCardActionKt;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.dashboard.shared.models.ProductInterestsRow;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderProductInterests.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"ProductInterestsRow", "", "productInterests", "Lcom/moneyfarm/sections/dashboard/shared/models/ProductInterestsRow;", "(Lcom/moneyfarm/sections/dashboard/shared/models/ProductInterestsRow;Landroidx/compose/runtime/Composer;I)V", "ProductInterestsPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderProductInterestsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductInterestsPreview$lambda$4(int i, Composer composer, int i2) {
        ProductInterestsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductInterestsRow$lambda$3(ProductInterestsRow productInterestsRow, int i, Composer composer, int i2) {
        ProductInterestsRow(productInterestsRow, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ProductInterestsRow(final ProductInterestsRow productInterests, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(productInterests, "productInterests");
        Composer startRestartGroup = composer.startRestartGroup(144355785);
        ComposerKt.sourceInformation(startRestartGroup, "C(ProductInterestsRow)N(productInterests)37@1536L357,37@1400L493:ViewHolderProductInterests.kt#52jspe");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(productInterests) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(144355785, i2, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ProductInterestsRow (ViewHolderProductInterests.kt:36)");
            }
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            PaddingValues m1216PaddingValuesYgX7TsA$default = PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVertical = m1080spacedBy0680j_4;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1286963214, "CC(remember):ViewHolderProductInterests.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(productInterests);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderProductInterestsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ProductInterestsRow$lambda$2$lambda$1;
                        ProductInterestsRow$lambda$2$lambda$1 = ViewHolderProductInterestsKt.ProductInterestsRow$lambda$2$lambda$1(ProductInterestsRow.this, (LazyListScope) obj);
                        return ProductInterestsRow$lambda$2$lambda$1;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyDslKt.LazyRow(null, null, m1216PaddingValuesYgX7TsA$default, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, 491);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderProductInterestsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ProductInterestsRow$lambda$3;
                    ProductInterestsRow$lambda$3 = ViewHolderProductInterestsKt.ProductInterestsRow$lambda$3(ProductInterestsRow.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ProductInterestsRow$lambda$3;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductInterestsRow$lambda$2$lambda$1(ProductInterestsRow productInterestsRow, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final List<ProductInterestsRow.ProductInterest> interests = productInterestsRow.getInterests();
        final ViewHolderProductInterestsKt$ProductInterestsRow$lambda$2$lambda$1$$inlined$items$default$1 viewHolderProductInterestsKt$ProductInterestsRow$lambda$2$lambda$1$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderProductInterestsKt$ProductInterestsRow$lambda$2$lambda$1$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ProductInterestsRow.ProductInterest productInterest) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ProductInterestsRow.ProductInterest) obj);
            }
        };
        LazyRow.items(interests.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderProductInterestsKt$ProductInterestsRow$lambda$2$lambda$1$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(interests.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderProductInterestsKt$ProductInterestsRow$lambda$2$lambda$1$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                ProductInterestsRow.ProductInterest productInterest = (ProductInterestsRow.ProductInterest) interests.get(i);
                composer.startReplaceGroup(-1871832555);
                ComposerKt.sourceInformation(composer, "CN(it)*39@1594L283:ViewHolderProductInterests.kt#52jspe");
                MiniCardActionKt.MiniCardAction(null, productInterest.getValue(), productInterest.getIllustration(), CollectionsKt.listOf(new Tag(productInterest.getBadgeStyle(), productInterest.getBadgeLabel(), null, 4, null)), false, null, productInterest.getOnCardClick(), composer, (Tag.$stable << 9) | 24576, 33);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    public static final void ProductInterestsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-2107592249);
        ComposerKt.sourceInformation(startRestartGroup, "C(ProductInterestsPreview)53@1963L1020:ViewHolderProductInterests.kt#52jspe");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2107592249, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ProductInterestsPreview (ViewHolderProductInterests.kt:52)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ViewHolderProductInterestsKt.INSTANCE.getLambda$1916087619$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderProductInterestsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ProductInterestsPreview$lambda$4;
                    ProductInterestsPreview$lambda$4 = ViewHolderProductInterestsKt.ProductInterestsPreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ProductInterestsPreview$lambda$4;
                }
            });
        }
    }
}
