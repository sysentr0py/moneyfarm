package com.moneyfarm.sections.addfunds.recurringPlan;

import android.content.Context;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.compose.SingletonAsyncImageKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.HugeIconsExtensionsKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.FeatureItem;
import com.moneyfarm.ds.composables.FeatureListItemKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.ds.utils.CoilAsyncImagePreviewKt;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUiState;
import com.moneyfarm.ui.models.ImageModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* compiled from: RecurringPlanScreenEmptyBanner.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"RecurringPlanEmptyBanner", "", "state", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$EmptyStateBanner;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUiState$EmptyStateBanner;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RecurringPlanEmptyBannerPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringPlanScreenEmptyBannerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanEmptyBanner$lambda$3(RecurringPlanUiState.EmptyStateBanner emptyStateBanner, Modifier modifier, int i, int i2, Composer composer, int i3) {
        RecurringPlanEmptyBanner(emptyStateBanner, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanEmptyBannerPreview$lambda$11(int i, Composer composer, int i2) {
        RecurringPlanEmptyBannerPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RecurringPlanEmptyBanner(final RecurringPlanUiState.EmptyStateBanner state, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-1545342147);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanEmptyBanner)N(state,modifier)34@1516L7,35@1528L1366:RecurringPlanScreenEmptyBanner.kt#14zc68");
        if ((i & 6) == 0) {
            i3 = i | (startRestartGroup.changedInstance(state) ? 4 : 2);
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
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1545342147, i3, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanEmptyBanner (RecurringPlanScreenEmptyBanner.kt:33)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Context context = (Context) consume;
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(companion, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1676306152, "C45@1858L21,40@1620L1153,69@2782L106:RecurringPlanScreenEmptyBanner.kt#14zc68");
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Modifier verticalScroll$default = ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, centerHorizontally, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, verticalScroll$default);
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
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -114781000, "C47@1905L281,56@2332L10,57@2386L6,53@2199L226,62@2577L10,63@2634L6,59@2438L239:RecurringPlanScreenEmptyBanner.kt#14zc68");
                Modifier modifier3 = companion;
                SingletonAsyncImageKt.m9925AsyncImage10Xjiaw(ImageModel.INSTANCE.m21345cdnImage3PEb7I8(context, MfSSmithersKey.INSTANCE.m16884getRecurringPlanEmptyCardImagePathJxLJQgU()), null, SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(160)), null, null, null, ContentScale.INSTANCE.getFillHeight(), 0.0f, null, 0, false, startRestartGroup, 1573296, 0, 1976);
                TextKt.m2626Text4IGK_g(state.getTitle(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH4(), startRestartGroup, 48, 0, 65528);
                TextKt.m2626Text4IGK_g(state.getDescription(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 48, 0, 65528);
                startRestartGroup.startReplaceGroup(-3677813);
                ComposerKt.sourceInformation(startRestartGroup, "*66@2731L18");
                Iterator<T> it = state.getElements().iterator();
                while (it.hasNext()) {
                    FeatureListItemKt.FeatureItemRow((FeatureItem) it.next(), null, startRestartGroup, 0, 2);
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(state.getCtaLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, false, false, state.getOnCtaClick(), startRestartGroup, 48, 252);
                composer2 = startRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyBannerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RecurringPlanEmptyBanner$lambda$3;
                        RecurringPlanEmptyBanner$lambda$3 = RecurringPlanScreenEmptyBannerKt.RecurringPlanEmptyBanner$lambda$3(RecurringPlanUiState.EmptyStateBanner.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return RecurringPlanEmptyBanner$lambda$3;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void RecurringPlanEmptyBannerPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(929959410);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringPlanEmptyBannerPreview)83@3503L2,85@3531L189,85@3516L204:RecurringPlanScreenEmptyBanner.kt#14zc68");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(929959410, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanEmptyBannerPreview (RecurringPlanScreenEmptyBanner.kt:75)");
            }
            ArrayList arrayList = new ArrayList(10);
            for (int i2 = 0; i2 < 10; i2++) {
                arrayList.add(new FeatureItem(HugeIconsExtensionsKt.fromCharacter(HugeIcons.INSTANCE, CharsKt.digitToChar(i2)), DSExtensionsKt.LOREM_IPSUM_SHORT, "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed nam in lacus id sed.Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed nam in lacus id sed.", null, 8, null));
            }
            ArrayList arrayList2 = arrayList;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 337814804, "CC(remember):RecurringPlanScreenEmptyBanner.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyBannerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final RecurringPlanUiState.EmptyStateBanner emptyStateBanner = new RecurringPlanUiState.EmptyStateBanner("Setup Regular investment plan", "A regular investment plan lets you automate investing in a range of individual assets. You choose a fixed amount for a regular monthly investment.", arrayList2, "Add first investment", (Function0) rememberedValue);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(910097518, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyBannerKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanEmptyBannerPreview$lambda$10;
                    RecurringPlanEmptyBannerPreview$lambda$10 = RecurringPlanScreenEmptyBannerKt.RecurringPlanEmptyBannerPreview$lambda$10(RecurringPlanUiState.EmptyStateBanner.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanEmptyBannerPreview$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyBannerKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanEmptyBannerPreview$lambda$11;
                    RecurringPlanEmptyBannerPreview$lambda$11 = RecurringPlanScreenEmptyBannerKt.RecurringPlanEmptyBannerPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanEmptyBannerPreview$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanEmptyBannerPreview$lambda$10(final RecurringPlanUiState.EmptyStateBanner emptyStateBanner, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C86@3557L157,86@3541L173:RecurringPlanScreenEmptyBanner.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(910097518, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanEmptyBannerPreview.<anonymous> (RecurringPlanScreenEmptyBanner.kt:86)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(453337934, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyBannerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanEmptyBannerPreview$lambda$10$lambda$9;
                    RecurringPlanEmptyBannerPreview$lambda$10$lambda$9 = RecurringPlanScreenEmptyBannerKt.RecurringPlanEmptyBannerPreview$lambda$10$lambda$9(RecurringPlanUiState.EmptyStateBanner.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanEmptyBannerPreview$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanEmptyBannerPreview$lambda$10$lambda$9(final RecurringPlanUiState.EmptyStateBanner emptyStateBanner, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C87@3593L111,87@3571L133:RecurringPlanScreenEmptyBanner.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(453337934, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanEmptyBannerPreview.<anonymous>.<anonymous> (RecurringPlanScreenEmptyBanner.kt:87)");
            }
            CoilAsyncImagePreviewKt.CoilAsyncImagePreview(0, false, ComposableLambdaKt.rememberComposableLambda(-722626277, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyBannerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8;
                    RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8 = RecurringPlanScreenEmptyBannerKt.RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8(RecurringPlanUiState.EmptyStateBanner.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8(final RecurringPlanUiState.EmptyStateBanner emptyStateBanner, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C88@3619L71,88@3611L79:RecurringPlanScreenEmptyBanner.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-722626277, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanEmptyBannerPreview.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreenEmptyBanner.kt:88)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(87224415, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanScreenEmptyBannerKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8$lambda$7;
                    RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8$lambda$7 = RecurringPlanScreenEmptyBannerKt.RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8$lambda$7(RecurringPlanUiState.EmptyStateBanner.this, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringPlanEmptyBannerPreview$lambda$10$lambda$9$lambda$8$lambda$7(RecurringPlanUiState.EmptyStateBanner emptyStateBanner, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@3641L31:RecurringPlanScreenEmptyBanner.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(87224415, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanEmptyBannerPreview.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecurringPlanScreenEmptyBanner.kt:89)");
            }
            RecurringPlanEmptyBanner(emptyStateBanner, null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
