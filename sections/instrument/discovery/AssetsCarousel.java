package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PageSize;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: AssetsCarousel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0011J[\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\n0\u0017H\u0087\u0002¢\u0006\u0002\u0010\u001cR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/AssetsCarousel;", "", "<init>", "()V", "DummyInstruments", "", "Lcom/moneyfarm/sections/instrument/discovery/XOAssetItemUIModel;", "getDummyInstruments", "()Ljava/util/List;", "ErrorPlaceholder", "", "viewMode", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;", "reloadSection", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "invoke", "assets", "shimmer", "", "onInstrumentClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "id", "(Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$SingleCollection$ViewMode;Ljava/util/List;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AssetsCarousel {
    public static final int $stable = 0;
    public static final AssetsCarousel INSTANCE = new AssetsCarousel();

    /* compiled from: AssetsCarousel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.values().length];
            try {
                iArr[XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Large.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.Small.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorPlaceholder$lambda$2(AssetsCarousel assetsCarousel, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        assetsCarousel.ErrorPlaceholder(viewMode, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10(AssetsCarousel assetsCarousel, XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode, List list, Modifier modifier, boolean z, Function1 function1, int i, int i2, Composer composer, int i3) {
        assetsCarousel.invoke(viewMode, list, modifier, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private AssetsCarousel() {
    }

    public final List<XOAssetItemUIModel> getDummyInstruments() {
        XOAssetItemUIModel xOAssetItemUIModel = new XOAssetItemUIModel("id", false, "logo", R.drawable.ic_placeholder_etf, "Placeholder asset, please wait", "Description", "£0.00", 0.0d);
        ArrayList arrayList = new ArrayList(6);
        for (int i = 0; i < 6; i++) {
            arrayList.add(xOAssetItemUIModel);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ErrorPlaceholder(final XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode, final Function0<Unit> reloadSection, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        float m8848constructorimpl;
        Intrinsics.checkNotNullParameter(viewMode, "viewMode");
        Intrinsics.checkNotNullParameter(reloadSection, "reloadSection");
        Composer startRestartGroup = composer.startRestartGroup(-902832380);
        ComposerKt.sourceInformation(startRestartGroup, "C(ErrorPlaceholder)N(viewMode,reloadSection,modifier)46@1879L1013:AssetsCarousel.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(viewMode.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(reloadSection) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-902832380, i3, -1, "com.moneyfarm.sections.instrument.discovery.AssetsCarousel.ErrorPlaceholder (AssetsCarousel.kt:46)");
                }
                int i5 = WhenMappings.$EnumSwitchMapping$0[viewMode.ordinal()];
                if (i5 == 1) {
                    m8848constructorimpl = Dp.m8848constructorimpl(225);
                } else {
                    if (i5 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m8848constructorimpl = Dp.m8848constructorimpl(96);
                }
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m1259height3ABfNKs(companion, m8848constructorimpl), 0.0f, 1, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.Vertical m1082spacedByD5KLDUw = Arrangement.INSTANCE.m1082spacedByD5KLDUw(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Alignment.INSTANCE.getCenterVertically());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1082spacedByD5KLDUw, centerHorizontally, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -950372028, "C62@2552L7,65@2693L6,63@2568L162,67@2739L147:AssetsCarousel.kt#6i9sck");
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SmithersContext smithersContext = (SmithersContext) consume;
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13537getDiscoverExecutionOnlyHomeSectionErrorLabelJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 0, 0, 131066);
                startRestartGroup = startRestartGroup;
                Modifier modifier4 = companion;
                LinkSimpleKt.m12065LinkSimple64BRcE(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13536getDiscoverExecutionOnlyHomeSectionErrorCtaJxLJQgU(), new MfSParam[0]), null, 0, null, null, null, null, false, reloadSection, startRestartGroup, (i3 << 21) & 234881024, 254);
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
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.AssetsCarousel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ErrorPlaceholder$lambda$2;
                        ErrorPlaceholder$lambda$2 = AssetsCarousel.ErrorPlaceholder$lambda$2(AssetsCarousel.this, viewMode, reloadSection, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ErrorPlaceholder$lambda$2;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void invoke(final XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode, final List<XOAssetItemUIModel> assets, Modifier modifier, boolean z, final Function1<? super String, Unit> onInstrumentClick, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        final Modifier modifier3;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(viewMode, "viewMode");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(onInstrumentClick, "onInstrumentClick");
        Composer startRestartGroup = composer.startRestartGroup(248488536);
        ComposerKt.sourceInformation(startRestartGroup, "C(invoke)N(viewMode,assets,modifier,shimmer,onInstrumentClick)85@3494L1527,85@3431L1590:AssetsCarousel.kt#6i9sck");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(viewMode.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(assets) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(onInstrumentClick) ? 16384 : 8192;
                }
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z3 = z2;
                } else {
                    if (i5 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    final boolean z4 = i4 != 0 ? false : z2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(248488536, i3, -1, "com.moneyfarm.sections.instrument.discovery.AssetsCarousel.invoke (AssetsCarousel.kt:85)");
                    }
                    final Modifier modifier4 = modifier2;
                    CompositionLocalKt.CompositionLocalProvider(OverscrollKt.getLocalOverscrollFactory().provides(null), ComposableLambdaKt.rememberComposableLambda(191608216, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.AssetsCarousel$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit invoke$lambda$9;
                            invoke$lambda$9 = AssetsCarousel.invoke$lambda$9(XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode.this, assets, modifier4, z4, onInstrumentClick, (Composer) obj, ((Integer) obj2).intValue());
                            return invoke$lambda$9;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z4;
                    modifier3 = modifier4;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.AssetsCarousel$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit invoke$lambda$10;
                            invoke$lambda$10 = AssetsCarousel.invoke$lambda$10(AssetsCarousel.this, viewMode, assets, modifier3, z3, onInstrumentClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return invoke$lambda$10;
                        }
                    });
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & 24576) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 24576) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9(XODiscoveryHomeUIModel.SectionUIModel.SingleCollection.ViewMode viewMode, final List list, Modifier modifier, final boolean z, final Function1 function1, Composer composer, int i) {
        final int i2;
        ComposerKt.sourceInformation(composer, "C90@3770L76,90@3751L95,105@4375L640,94@3856L1159:AssetsCarousel.kt#6i9sck");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(191608216, i, -1, "com.moneyfarm.sections.instrument.discovery.AssetsCarousel.invoke.<anonymous> (AssetsCarousel.kt:86)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[viewMode.ordinal()];
            if (i3 == 1) {
                i2 = 3;
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i2 = 1;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -548089244, "CC(remember):AssetsCarousel.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(list) | composer.changed(i2);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.AssetsCarousel$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int invoke$lambda$9$lambda$4$lambda$3;
                        invoke$lambda$9$lambda$4$lambda$3 = AssetsCarousel.invoke$lambda$9$lambda$4$lambda$3(list, i2);
                        return Integer.valueOf(invoke$lambda$9$lambda$4$lambda$3);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PagerKt.m1525HorizontalPager8jOkeI(PagerStateKt.rememberPagerState(0, 0.0f, (Function0) rememberedValue, composer, 0, 3), modifier, PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), list.size() > i2 ? CustomPageSize.INSTANCE : PageSize.Fill.INSTANCE, 0, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Alignment.INSTANCE.getTop(), null, !z, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1160507831, true, new Function4() { // from class: com.moneyfarm.sections.instrument.discovery.AssetsCarousel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit invoke$lambda$9$lambda$8;
                    invoke$lambda$9$lambda$8 = AssetsCarousel.invoke$lambda$9$lambda$8(i2, list, z, function1, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return invoke$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 1572864, 24576, 16016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$9$lambda$4$lambda$3(List list, int i) {
        return (int) Math.ceil(list.size() / i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(int i, List list, boolean z, final Function1 function1, PagerScope HorizontalPager, int i2, Composer composer, int i3) {
        boolean z2;
        boolean z3;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation(composer2, "CN(it)106@4389L616:AssetsCarousel.kt#6i9sck");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1160507831, i3, -1, "com.moneyfarm.sections.instrument.discovery.AssetsCarousel.invoke.<anonymous>.<anonymous> (AssetsCarousel.kt:106)");
        }
        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Modifier.Companion companion = Modifier.INSTANCE;
        boolean z4 = false;
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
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
        ComposerKt.sourceInformationMarkerStart(composer2, -1679590911, "C:AssetsCarousel.kt#6i9sck");
        int i4 = i2 * i;
        int coerceAtMost = RangesKt.coerceAtMost((i2 + 1) * i, list.size()) - 1;
        composer2.startReplaceGroup(-2132385684);
        ComposerKt.sourceInformation(composer2, "*119@4932L41,112@4686L287");
        if (i4 <= coerceAtMost) {
            int i5 = i4;
            while (true) {
                final XOAssetItemUIModel xOAssetItemUIModel = (XOAssetItemUIModel) list.get(i5);
                XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
                boolean z5 = i5 == i4 ? true : z4;
                int i6 = i5;
                if (i5 == coerceAtMost) {
                    z2 = z5;
                    z3 = true;
                } else {
                    z2 = z5;
                    z3 = z4;
                }
                ComposerKt.sourceInformationMarkerStart(composer2, -2132374294, "CC(remember):AssetsCarousel.kt#9igjgp");
                boolean changed = composer2.changed(function1) | composer2.changed(xOAssetItemUIModel);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.AssetsCarousel$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                            invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = AssetsCarousel.invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1.this, xOAssetItemUIModel);
                            return invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                xOPageCommonUI.AssetItem(z2, z3, null, xOAssetItemUIModel, z, true, rememberedValue, composer2, 12779904, 0);
                if (i6 == coerceAtMost) {
                    break;
                }
                i5 = i6 + 1;
                composer2 = composer;
                z4 = false;
            }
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1 function1, XOAssetItemUIModel xOAssetItemUIModel) {
        function1.invoke(xOAssetItemUIModel.getInstrumentId());
        return Unit.INSTANCE;
    }
}
