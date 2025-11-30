package com.moneyfarm.sections.packages.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PageSize;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.FAQListKt;
import com.moneyfarm.ds.composables.FaqListStyle;
import com.moneyfarm.ds.composables.FeatureItem;
import com.moneyfarm.ds.composables.FeatureListItemKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.sections.contacts.consultant.ConsultantCard;
import com.moneyfarm.sections.contacts.consultant.ConsultantCardKt;
import com.moneyfarm.sections.packages.models.PackagesContentUiState;
import com.moneyfarm.sections.packages.models.PackagesPackageUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PackagesContent.kt */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\u001az\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u000526\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u0010\u001a?\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001b\u001a\u001f\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00162\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u001d\u001az\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00162\b\b\u0002\u0010\u0004\u001a\u00020\u000526\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010\u001f\u001a\b\u0010 \u001a\u00020\u0003H\u0007\u001a\r\u0010!\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\"¨\u0006#²\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002"}, d2 = {"PackagesContent", "", "state", "Lcom/moneyfarm/sections/packages/models/PackagesContentUiState;", "modifier", "Landroidx/compose/ui/Modifier;", "onShowInfoBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "onReadMore", "Lkotlin/Function1;", "url", "(Lcom/moneyfarm/sections/packages/models/PackagesContentUiState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "HorizontalPagerWithIndicators", "pagerState", "Landroidx/compose/foundation/pager/PagerState;", "data", "", "Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState;", "pageWidthRatio", "", "selectedPage", "", "(Landroidx/compose/foundation/pager/PagerState;Ljava/util/List;Landroidx/compose/ui/Modifier;FILandroidx/compose/runtime/Composer;II)V", "Benefits", "(Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Faqs", "(Lcom/moneyfarm/sections/packages/models/PackagesPackageUiState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "packagesContentUiState", "PackagesContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "width", "Landroidx/compose/ui/unit/Dp;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PackagesContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Benefits$lambda$23(PackagesPackageUiState packagesPackageUiState, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Benefits(packagesPackageUiState, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Faqs$lambda$30(PackagesPackageUiState packagesPackageUiState, Modifier modifier, Function2 function2, Function1 function1, int i, int i2, Composer composer, int i3) {
        Faqs(packagesPackageUiState, modifier, function2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalPagerWithIndicators$lambda$17(PagerState pagerState, List list, Modifier modifier, float f, int i, int i2, int i3, Composer composer, int i4) {
        HorizontalPagerWithIndicators(pagerState, list, modifier, f, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesContent$lambda$3(PackagesContentUiState packagesContentUiState, Modifier modifier, Function2 function2, Function1 function1, int i, int i2, Composer composer, int i3) {
        PackagesContent(packagesContentUiState, modifier, function2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesContentPreview$lambda$32(int i, Composer composer, int i2) {
        PackagesContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PackagesContent(final PackagesContentUiState state, Modifier modifier, final Function2<? super String, ? super String, Unit> onShowInfoBottomSheet, final Function1<? super String, Unit> onReadMore, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onShowInfoBottomSheet, "onShowInfoBottomSheet");
        Intrinsics.checkNotNullParameter(onReadMore, "onReadMore");
        Composer startRestartGroup = composer.startRestartGroup(-681798841);
        ComposerKt.sourceInformation(startRestartGroup, "C(PackagesContent)N(state,modifier,onShowInfoBottomSheet,onReadMore)67@3326L23,67@3258L92,68@3393L7,72@3470L21,70@3406L2596:PackagesContent.kt#zajh0g");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(onShowInfoBottomSheet) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onReadMore) ? 2048 : 1024;
            }
            i4 = i3;
            if (startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-681798841, i4, -1, "com.moneyfarm.sections.packages.composables.PackagesContent (PackagesContent.kt:66)");
                }
                int selectedPackage = state.getSelectedPackage();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1921320862, "CC(remember):PackagesContent.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(state);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int PackagesContent$lambda$1$lambda$0;
                            PackagesContent$lambda$1$lambda$0 = PackagesContentKt.PackagesContent$lambda$1$lambda$0(PackagesContentUiState.this);
                            return Integer.valueOf(PackagesContent$lambda$1$lambda$0);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                PagerState rememberPagerState = PagerStateKt.rememberPagerState(selectedPackage, 0.0f, (Function0) rememberedValue, startRestartGroup, 0, 2);
                ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localInspectionMode);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                boolean booleanValue = ((Boolean) consume).booleanValue();
                Modifier modifier5 = modifier4;
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(ScrollKt.verticalScroll$default(modifier4, ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1223paddingVpY3zN4$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 640868397, "C81@3805L10,82@3855L6,75@3559L331,85@3900L278,94@4188L250,128@5654L342:PackagesContent.kt#zajh0g");
                TextKt.m2626Text4IGK_g(state.getTitle(), PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH3(), startRestartGroup, 0, 0, 65528);
                HorizontalPagerWithIndicators(rememberPagerState, state.getPackages(), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), 0.0f, state.getSelectedPackage(), startRestartGroup, 0, 8);
                startRestartGroup = startRestartGroup;
                Benefits(state.getPackages().get(rememberPagerState.getCurrentPage()), PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), startRestartGroup, 0, 0);
                if (booleanValue) {
                    startRestartGroup.startReplaceGroup(641720028);
                    ComposerKt.sourceInformation(startRestartGroup, "103@4479L893");
                    PackageType packageType = state.getPackages().get(rememberPagerState.getCurrentPage()).getPackageType();
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null);
                    String uuid = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
                    ConsultantCardKt.ConsultantCard(packageType, m1225paddingqDBjuR0$default, new MockMviViewModel(new ConsultantCard.State.ConsultantAssigned(new ConsultantEntity(uuid, "Andrea", "Rocchetti", "Investment advisor", "+44 428092 48302", "some@email.nu", "bookingUrl"))), null, startRestartGroup, 3072, 0);
                    startRestartGroup.endReplaceGroup();
                } else {
                    startRestartGroup.startReplaceGroup(642615153);
                    ComposerKt.sourceInformation(startRestartGroup, "122@5402L232");
                    ConsultantCardKt.ConsultantCard(state.getPackages().get(rememberPagerState.getCurrentPage()).getPackageType(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null), null, null, startRestartGroup, 0, 12);
                    startRestartGroup.endReplaceGroup();
                }
                Faqs(state.getPackages().get(rememberPagerState.getCurrentPage()), PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null), onShowInfoBottomSheet, onReadMore, startRestartGroup, i4 & 8064, 0);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PackagesContent$lambda$3;
                        PackagesContent$lambda$3 = PackagesContentKt.PackagesContent$lambda$3(PackagesContentUiState.this, modifier3, onShowInfoBottomSheet, onReadMore, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return PackagesContent$lambda$3;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i4 = i3;
        if (startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PackagesContent$lambda$1$lambda$0(PackagesContentUiState packagesContentUiState) {
        return packagesContentUiState.getPackages().size();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void HorizontalPagerWithIndicators(final PagerState pagerState, final List<PackagesPackageUiState> list, Modifier modifier, float f, final int i, Composer composer, final int i2, final int i3) {
        Modifier.Companion companion;
        int i4;
        float f2;
        final Modifier modifier2;
        final float f3;
        ScopeUpdateScope endRestartGroup;
        final boolean z;
        PackagesContentKt$HorizontalPagerWithIndicators$3$1 packagesContentKt$HorizontalPagerWithIndicators$3$1;
        long m12398getLight0d7_KjU;
        Composer startRestartGroup = composer.startRestartGroup(-2028179069);
        ComposerKt.sourceInformation(startRestartGroup, "C(HorizontalPagerWithIndicators)N(pagerState,data,modifier,pageWidthRatio,selectedPage)142@6239L7,143@6264L33,146@6411L99,145@6354L1842,196@8282L137,196@8260L159:PackagesContent.kt#zajh0g");
        int i5 = (i2 & 6) == 0 ? (startRestartGroup.changed(pagerState) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i5 |= startRestartGroup.changedInstance(list) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i5 |= 384;
        } else if ((i2 & 384) == 0) {
            companion = modifier;
            i5 |= startRestartGroup.changed(companion) ? 256 : 128;
            i4 = i3 & 8;
            if (i4 == 0) {
                i5 |= 3072;
            } else if ((i2 & 3072) == 0) {
                f2 = f;
                i5 |= startRestartGroup.changed(f2) ? 2048 : 1024;
                if ((i2 & 24576) == 0) {
                    i5 |= startRestartGroup.changed(i) ? 16384 : 8192;
                }
                if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier2 = companion;
                    f3 = f2;
                } else {
                    if (i6 != 0) {
                        companion = Modifier.INSTANCE;
                    }
                    float f4 = i4 != 0 ? 0.75f : f2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2028179069, i5, -1, "com.moneyfarm.sections.packages.composables.HorizontalPagerWithIndicators (PackagesContent.kt:141)");
                    }
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final Density density = (Density) consume;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 835075364, "CC(remember):PackagesContent.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m8846boximpl(Dp.m8848constructorimpl(0)), null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    List<PackagesPackageUiState> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            if (!((PackagesPackageUiState) it.next()).getTags().isEmpty()) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 835080134, "CC(remember):PackagesContent.kt#9igjgp");
                    boolean changed = startRestartGroup.changed(density);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit HorizontalPagerWithIndicators$lambda$10$lambda$9;
                                HorizontalPagerWithIndicators$lambda$10$lambda$9 = PackagesContentKt.HorizontalPagerWithIndicators$lambda$10$lambda$9(Density.this, mutableState, (LayoutCoordinates) obj);
                                return HorizontalPagerWithIndicators$lambda$10$lambda$9;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) rememberedValue2);
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, onGloballyPositioned);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier3 = companion;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 361166865, "C157@6907L485,151@6597L795,172@7424L766:PackagesContent.kt#zajh0g");
                    int i7 = i5 & 14;
                    int i8 = i5;
                    PagerKt.m1525HorizontalPager8jOkeI(pagerState, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), PaddingKt.m1216PaddingValuesYgX7TsA$default(Dp.m8848constructorimpl(Dp.m8848constructorimpl(HorizontalPagerWithIndicators$lambda$5(mutableState) * (1.0f - f4)) * 0.5f), 0.0f, 2, null), new PageSize.Fixed(Dp.m8848constructorimpl(HorizontalPagerWithIndicators$lambda$5(mutableState) * f4), null), 0, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), null, null, false, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(12580346, true, new Function4() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            Unit HorizontalPagerWithIndicators$lambda$15$lambda$12;
                            HorizontalPagerWithIndicators$lambda$15$lambda$12 = PackagesContentKt.HorizontalPagerWithIndicators$lambda$15$lambda$12(list, z, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            return HorizontalPagerWithIndicators$lambda$15$lambda$12;
                        }
                    }, startRestartGroup, 54), startRestartGroup, i7 | 48, 24576, 16336);
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal m1081spacedByD5KLDUw = Arrangement.INSTANCE.m1081spacedByD5KLDUw(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), Alignment.INSTANCE.getCenterHorizontally());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1081spacedByD5KLDUw, Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor2);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1291573066, "C:PackagesContent.kt#zajh0g");
                    startRestartGroup.startReplaceGroup(1981326297);
                    ComposerKt.sourceInformation(startRestartGroup, "*185@7982L184");
                    int pageCount = pagerState.getPageCount();
                    for (int i9 = 0; i9 < pageCount; i9++) {
                        if (pagerState.getCurrentPage() == i9) {
                            startRestartGroup.startReplaceGroup(1221011833);
                            ComposerKt.sourceInformation(startRestartGroup, "181@7814L6");
                            m12398getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getToken().getSecondary().m12399getRegular0d7_KjU();
                            startRestartGroup.endReplaceGroup();
                        } else {
                            startRestartGroup.startReplaceGroup(1221108987);
                            ComposerKt.sourceInformation(startRestartGroup, "183@7912L6");
                            m12398getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getToken().getSecondary().m12398getLight0d7_KjU();
                            startRestartGroup.endReplaceGroup();
                        }
                        BoxKt.Box(SizeKt.m1273size3ABfNKs(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), m12398getLight0d7_KjU, null, 2, null), Dp.m8848constructorimpl(8)), startRestartGroup, 0);
                    }
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Dp m8846boximpl = Dp.m8846boximpl(HorizontalPagerWithIndicators$lambda$5(mutableState));
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 835140044, "CC(remember):PackagesContent.kt#9igjgp");
                    boolean z2 = (i7 == 4) | ((i8 & 57344) == 16384);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (z2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        packagesContentKt$HorizontalPagerWithIndicators$3$1 = new PackagesContentKt$HorizontalPagerWithIndicators$3$1(pagerState, i, mutableState, null);
                        startRestartGroup.updateRememberedValue(packagesContentKt$HorizontalPagerWithIndicators$3$1);
                    } else {
                        packagesContentKt$HorizontalPagerWithIndicators$3$1 = rememberedValue3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    EffectsKt.LaunchedEffect(m8846boximpl, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) packagesContentKt$HorizontalPagerWithIndicators$3$1, startRestartGroup, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f3 = f4;
                    modifier2 = modifier3;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit HorizontalPagerWithIndicators$lambda$17;
                            HorizontalPagerWithIndicators$lambda$17 = PackagesContentKt.HorizontalPagerWithIndicators$lambda$17(PagerState.this, list, modifier2, f3, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return HorizontalPagerWithIndicators$lambda$17;
                        }
                    });
                    return;
                }
                return;
            }
            f2 = f;
            if ((i2 & 24576) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        companion = modifier;
        i4 = i3 & 8;
        if (i4 == 0) {
        }
        f2 = f;
        if ((i2 & 24576) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float HorizontalPagerWithIndicators$lambda$5(MutableState<Dp> mutableState) {
        return mutableState.getValue().m8862unboximpl();
    }

    private static final void HorizontalPagerWithIndicators$lambda$6(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m8846boximpl(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalPagerWithIndicators$lambda$10$lambda$9(Density density, MutableState mutableState, LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        HorizontalPagerWithIndicators$lambda$6(mutableState, density.mo805toDpu2uoSUM((int) (coordinates.mo7530getSizeYbymL2g() >> 32)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalPagerWithIndicators$lambda$15$lambda$12(List list, boolean z, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation(composer, "CN(index)*159@6966L402:PackagesContent.kt#zajh0g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(12580346, i2, -1, "com.moneyfarm.sections.packages.composables.HorizontalPagerWithIndicators.<anonymous>.<anonymous> (PackagesContent.kt:158)");
        }
        PackagesPackageUiState packagesPackageUiState = (PackagesPackageUiState) list.get(i);
        ActionCardKt.ActionCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(z ? SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(b.n)) : Modifier.INSTANCE), null, new ActionCardImage.Left(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(packagesPackageUiState.getIconRes())), false, 2, null), new ActionCardTitle.Medium(packagesPackageUiState.getTitle(), false, 2, null), packagesPackageUiState.getSubtitle(), packagesPackageUiState.getTags(), null, null, null, composer, 0, 450);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Benefits(final PackagesPackageUiState packagesPackageUiState, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(257665225);
        ComposerKt.sourceInformation(startRestartGroup, "C(Benefits)N(data,modifier)205@8523L1241:PackagesContent.kt#zajh0g");
        if ((i & 6) == 0) {
            i3 = i | (startRestartGroup.changedInstance(packagesPackageUiState) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(257665225, i3, -1, "com.moneyfarm.sections.packages.composables.Benefits (PackagesContent.kt:204)");
                }
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -809421077, "C212@8773L10,213@8823L6,209@8645L213,219@8978L780,216@8868L890:PackagesContent.kt#zajh0g");
                Modifier modifier3 = companion;
                TextKt.m2626Text4IGK_g(packagesPackageUiState.getBenefitsTitle(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, 48, 0, 65528);
                startRestartGroup = startRestartGroup;
                CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-844878287, true, new Function2() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Benefits$lambda$22$lambda$21;
                        Benefits$lambda$22$lambda$21 = PackagesContentKt.Benefits$lambda$22$lambda$21(PackagesPackageUiState.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Benefits$lambda$22$lambda$21;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3126, 4);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Benefits$lambda$23;
                        Benefits$lambda$23 = PackagesContentKt.Benefits$lambda$23(PackagesPackageUiState.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Benefits$lambda$23;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Benefits$lambda$22$lambda$21(PackagesPackageUiState packagesPackageUiState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C220@8992L756:PackagesContent.kt#zajh0g");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-844878287, i, -1, "com.moneyfarm.sections.packages.composables.Benefits.<anonymous>.<anonymous> (PackagesContent.kt:220)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1817490915, "C:PackagesContent.kt#zajh0g");
            composer.startReplaceGroup(1028460498);
            ComposerKt.sourceInformation(composer, "*227@9284L432");
            for (PackagesPackageUiState.Benefit benefit : packagesPackageUiState.getBenefits()) {
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Float valueOf = Float.valueOf(1.0f);
                valueOf.floatValue();
                boolean enabled = benefit.getEnabled();
                Boolean.valueOf(enabled).getClass();
                if (!enabled) {
                    valueOf = null;
                }
                FeatureListItemKt.FeatureItemRow(new FeatureItem(benefit.getIcon(), benefit.getTitle(), benefit.getSubtitle(), null, 8, null), AlphaKt.alpha(fillMaxWidth$default, valueOf != null ? valueOf.floatValue() : 0.5f), composer, 0, 0);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Faqs(final PackagesPackageUiState packagesPackageUiState, Modifier modifier, final Function2<? super String, ? super String, Unit> function2, final Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-1946791091);
        ComposerKt.sourceInformation(startRestartGroup, "C(Faqs)N(data,modifier,onShowInfoBottomSheet,onReadMore)245@9965L1273:PackagesContent.kt#zajh0g");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(packagesPackageUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(function1) ? 2048 : 1024;
            }
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1946791091, i3, -1, "com.moneyfarm.sections.packages.composables.Faqs (PackagesContent.kt:244)");
                }
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2123333063, "C252@10211L10,253@10261L6,249@10087L209,259@10416L816,256@10306L926:PackagesContent.kt#zajh0g");
                Modifier modifier4 = companion;
                TextKt.m2626Text4IGK_g(packagesPackageUiState.getFaqsTitle(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 48, 0, 65528);
                startRestartGroup = startRestartGroup;
                CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-1080620875, true, new Function2() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Faqs$lambda$29$lambda$28;
                        Faqs$lambda$29$lambda$28 = PackagesContentKt.Faqs$lambda$29$lambda$28(PackagesPackageUiState.this, function2, function1, (Composer) obj, ((Integer) obj2).intValue());
                        return Faqs$lambda$29$lambda$28;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3126, 4);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Faqs$lambda$30;
                        Faqs$lambda$30 = PackagesContentKt.Faqs$lambda$30(PackagesPackageUiState.this, modifier3, function2, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Faqs$lambda$30;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Faqs$lambda$29$lambda$28(PackagesPackageUiState packagesPackageUiState, final Function2 function2, final Function1 function1, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C260@10430L792:PackagesContent.kt#zajh0g");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1080620875, i, -1, "com.moneyfarm.sections.packages.composables.Faqs.<anonymous>.<anonymous> (PackagesContent.kt:260)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1651711349, "C:PackagesContent.kt#zajh0g");
            composer2.startReplaceGroup(-746017362);
            ComposerKt.sourceInformation(composer2, "*267@10803L18,268@10857L311,262@10552L638");
            int i2 = 0;
            for (Object obj : packagesPackageUiState.getFaqs()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final PackagesPackageUiState.Faq faq = (PackagesPackageUiState.Faq) obj;
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                int i4 = i2;
                String label = faq.getLabel();
                IconInterface icon = faq.getIcon();
                boolean z = i4 == 0;
                FaqListStyle body2WithPadding = FaqListStyle.INSTANCE.body2WithPadding(composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, 537156211, "CC(remember):PackagesContent.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(faq) | composer2.changed(function2) | composer2.changed(function1);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit Faqs$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24;
                            Faqs$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24 = PackagesContentKt.Faqs$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24(PackagesPackageUiState.Faq.this, function2, function1);
                            return Faqs$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FAQListKt.FAQListItem(label, z, (Function0) rememberedValue, fillMaxWidth$default2, icon, body2WithPadding, composer2, 3072, 0);
                composer2 = composer;
                i2 = i3;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Faqs$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24(PackagesPackageUiState.Faq faq, Function2 function2, Function1 function1) {
        if (faq instanceof PackagesPackageUiState.Faq.Question) {
            PackagesPackageUiState.Faq.Question question = (PackagesPackageUiState.Faq.Question) faq;
            function2.invoke(question.getLabel(), question.getAnswer());
        } else {
            if (!(faq instanceof PackagesPackageUiState.Faq.ReadMore)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(((PackagesPackageUiState.Faq.ReadMore) faq).getUrl());
        }
        return Unit.INSTANCE;
    }

    public static final PackagesContentUiState packagesContentUiState() {
        List listOf = CollectionsKt.listOf((Object[]) new PackagesPackageUiState.Faq[]{new PackagesPackageUiState.Faq.Question("Which investments contributed to the package calculation?", "Used only in info sheet"), new PackagesPackageUiState.Faq.Question("Does the package have any costs?", "Used only in info sheet"), new PackagesPackageUiState.Faq.ReadMore("All our FAQs", "https://www.google.com/")});
        return new PackagesContentUiState("Our Plans", CollectionsKt.listOf((Object[]) new PackagesPackageUiState[]{new PackagesPackageUiState("Core", "Invest from £500 to £10k", R.drawable.illustration_packages_core, "Benefits included in Core", CollectionsKt.listOf((Object[]) new PackagesPackageUiState.Benefit[]{new PackagesPackageUiState.Benefit("Automated advice & CS support", "Supporting text", HugeIcons.INSTANCE.getIcon("customer-support"), true), new PackagesPackageUiState.Benefit("Access to all products", "Supporting text", HugeIcons.INSTANCE.getIcon("check-list"), true), new PackagesPackageUiState.Benefit("Access to pool of consultants", "Supporting text", HugeIcons.INSTANCE.getIcon("square-lock-01"), false), new PackagesPackageUiState.Benefit("Priority in-person events", "Supporting text", HugeIcons.INSTANCE.getIcon("square-lock-01"), false)}), "Frequently asked questions", listOf, CollectionsKt.emptyList(), PackageType.Core), new PackagesPackageUiState("Premium", "Invest from £10k to £100k", R.drawable.illustration_packages_premium, "Benefits included in Premium", CollectionsKt.listOf((Object[]) new PackagesPackageUiState.Benefit[]{new PackagesPackageUiState.Benefit("Automated advice & CS support", "Supporting text", HugeIcons.INSTANCE.getIcon("customer-support"), true), new PackagesPackageUiState.Benefit("Access to all products", "Supporting text", HugeIcons.INSTANCE.getIcon("check-list"), true), new PackagesPackageUiState.Benefit("Access to pool of consultants", "Supporting text", HugeIcons.INSTANCE.getIcon("bubble-chat-user"), true), new PackagesPackageUiState.Benefit("Priority in-person events", "Supporting text", HugeIcons.INSTANCE.getIcon("square-lock-01"), false)}), "Frequently asked questions", listOf, CollectionsKt.listOf(new Tag(MfTag.Style.Positive, "Your tier", null, 4, null)), PackageType.Premium), new PackagesPackageUiState("Private", "Invest from £100k +", R.drawable.illustration_packages_private, "Benefits included in Private", CollectionsKt.listOf((Object[]) new PackagesPackageUiState.Benefit[]{new PackagesPackageUiState.Benefit("Automated advice & CS support", "Supporting text", HugeIcons.INSTANCE.getIcon("customer-support"), true), new PackagesPackageUiState.Benefit("Access to all products", "Supporting text", HugeIcons.INSTANCE.getIcon("check-list"), true), new PackagesPackageUiState.Benefit("Priority in-person events", "Supporting text", HugeIcons.INSTANCE.getIcon("user-multiple"), true), new PackagesPackageUiState.Benefit("Dedicated Advisor", "Supporting text", HugeIcons.INSTANCE.getIcon("bubble-chat-user"), true)}), "Frequently asked questions", listOf, CollectionsKt.emptyList(), PackageType.Private)}), 0);
    }

    public static final void PackagesContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1273592396);
        ComposerKt.sourceInformation(startRestartGroup, "C(PackagesContentPreview)419@17012L227:PackagesContent.kt#zajh0g");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1273592396, i, -1, "com.moneyfarm.sections.packages.composables.PackagesContentPreview (PackagesContent.kt:418)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$PackagesContentKt.INSTANCE.getLambda$677954889$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.packages.composables.PackagesContentKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PackagesContentPreview$lambda$32;
                    PackagesContentPreview$lambda$32 = PackagesContentKt.PackagesContentPreview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PackagesContentPreview$lambda$32;
                }
            });
        }
    }
}
