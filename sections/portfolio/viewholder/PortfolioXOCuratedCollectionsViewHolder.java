package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.CuratedCollectionsCarousel;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioXOCuratedCollectionsViewHolderModel;
import com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioXOCuratedCollectionsViewHolder.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017Bj\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012Q\u0010\u0004\u001aM\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0005j\u0002`\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RY\u0010\u0004\u001aM\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0005j\u0002`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioXOCuratedCollectionsViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "onLaunchDiscoverClick", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "portfolioId", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "product", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections$Item;", "collection", "", "Lcom/moneyfarm/sections/portfolio/viewholder/LaunchDiscoverCallback;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroidx/compose/ui/platform/ComposeView;Lkotlin/jvm/functions/Function3;Landroid/view/ViewGroup;)V", "setItem", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioXOCuratedCollectionsViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioXOCuratedCollectionsViewHolder extends AbsPortfolioViewHolder {
    private final ComposeView composeView;
    private final Function3<String, XOProductEntity, XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item, Unit> onLaunchDiscoverClick;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioXOCuratedCollectionsViewHolder(ComposeView composeView, Function3<? super String, ? super XOProductEntity, ? super XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item, Unit> onLaunchDiscoverClick, ViewGroup parent) {
        super(composeView, parent);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(onLaunchDiscoverClick, "onLaunchDiscoverClick");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.composeView = composeView;
        this.onLaunchDiscoverClick = onLaunchDiscoverClick;
    }

    /* compiled from: PortfolioXOCuratedCollectionsViewHolder.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072Q\u0010\b\u001aM\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\tj\u0002`\u0013JF\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162#\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00120\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioXOCuratedCollectionsViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioXOCuratedCollectionsViewHolder;", "parent", "Landroid/view/ViewGroup;", "onLaunchDiscoverClick", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "portfolioId", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "product", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections$Item;", "collection", "", "Lcom/moneyfarm/sections/portfolio/viewholder/LaunchDiscoverCallback;", "Content", "data", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections;", "Lkotlin/Function1;", "collectionId", "modifier", "Landroidx/compose/ui/Modifier;", "Content-wPCO7IM", "(Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content_wPCO7IM$lambda$0(Companion companion, XOUIStateModel xOUIStateModel, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
            companion.m20392ContentwPCO7IM(xOUIStateModel, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content_wPCO7IM$lambda$4(Companion companion, XOUIStateModel xOUIStateModel, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
            companion.m20392ContentwPCO7IM(xOUIStateModel, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            return Unit.INSTANCE;
        }

        private Companion() {
        }

        public final PortfolioXOCuratedCollectionsViewHolder get(ViewGroup parent, Function3<? super String, ? super XOProductEntity, ? super XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item, Unit> onLaunchDiscoverClick) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(onLaunchDiscoverClick, "onLaunchDiscoverClick");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new PortfolioXOCuratedCollectionsViewHolder(new ComposeView(context, null, 0, 6, null), onLaunchDiscoverClick, parent);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x02d3  */
        /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x02c6  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0071  */
        /* renamed from: Content-wPCO7IM, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m20392ContentwPCO7IM(final XOUIStateModel<? extends List<? extends XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item>> data, final Function1<? super XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item, Unit> onLaunchDiscoverClick, Modifier modifier, Composer composer, final int i, final int i2) {
            int i3;
            Modifier modifier2;
            Composer composer2;
            final Modifier modifier3;
            ScopeUpdateScope endRestartGroup;
            Function2<? super Composer, ? super Integer, Unit> function2;
            int i4;
            final Modifier modifier4;
            List<XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item> list;
            boolean z;
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onLaunchDiscoverClick, "onLaunchDiscoverClick");
            Composer startRestartGroup = composer.startRestartGroup(-1584484522);
            ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(data:com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections,onLaunchDiscoverClick,modifier)58@2660L1036:PortfolioXOCuratedCollectionsViewHolder.kt#fk5z8u");
            if ((i & 6) == 0) {
                i3 = ((i & 8) == 0 ? startRestartGroup.changed(data) : startRestartGroup.changedInstance(data) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
            if ((i & 48) == 0) {
                i3 |= startRestartGroup.changedInstance(onLaunchDiscoverClick) ? 32 : 16;
            }
            int i5 = i2 & 4;
            if (i5 != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
                if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                } else {
                    if (i5 != 0) {
                        i4 = 2;
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        i4 = 2;
                        modifier4 = modifier2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1584484522, i3, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder.Companion.Content (PortfolioXOCuratedCollectionsViewHolder.kt:42)");
                    }
                    if (!Intrinsics.areEqual(data, XOUIStateModel.Error.INSTANCE)) {
                        Modifier modifier5 = modifier4;
                        if (Intrinsics.areEqual(data, XOUIStateModel.Loading.INSTANCE)) {
                            list = CuratedCollectionsCarousel.INSTANCE.getShimmerEntries();
                            z = true;
                        } else {
                            if (!(data instanceof XOUIStateModel.Success)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            list = (List) ((XOUIStateModel.Success) data).getResult();
                            z = false;
                        }
                        List<XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item> list2 = list;
                        Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier5);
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
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -460405088, "C62@2838L7,68@3121L6,69@3195L10,64@2863L366,71@3246L193,79@3651L31,76@3456L226:PortfolioXOCuratedCollectionsViewHolder.kt#fk5z8u");
                        ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object consume = startRestartGroup.consume(localSmithers);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        SmithersContext smithersContext = (SmithersContext) consume;
                        TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15635getPortfolioDiscoveryCollectionsCuratedDescriptionJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, i4, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, 0, 0, 65528);
                        CuratedCollectionsCarousel curatedCollectionsCarousel = CuratedCollectionsCarousel.INSTANCE;
                        int i6 = i3 & b.p;
                        curatedCollectionsCarousel.invoke$app_playStoreRelease(list2, onLaunchDiscoverClick, null, z, startRestartGroup, i6 | 24576, 4);
                        String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15634getPortfolioDiscoveryCollectionsCuratedCtaJxLJQgU(), new MfSParam[0]);
                        Modifier align = columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 123721471, "CC(remember):PortfolioXOCuratedCollectionsViewHolder.kt#9igjgp");
                        boolean z2 = i6 == 32;
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder$Companion$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit Content_wPCO7IM$lambda$3$lambda$2$lambda$1;
                                    Content_wPCO7IM$lambda$3$lambda$2$lambda$1 = PortfolioXOCuratedCollectionsViewHolder.Companion.Content_wPCO7IM$lambda$3$lambda$2$lambda$1(Function1.this);
                                    return Content_wPCO7IM$lambda$3$lambda$2$lambda$1;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, align, 0, null, null, null, null, false, (Function0) rememberedValue, startRestartGroup, 0, 252);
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
                        modifier3 = modifier5;
                    } else {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                            function2 = new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder$Companion$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit Content_wPCO7IM$lambda$0;
                                    Content_wPCO7IM$lambda$0 = PortfolioXOCuratedCollectionsViewHolder.Companion.Content_wPCO7IM$lambda$0(PortfolioXOCuratedCollectionsViewHolder.Companion.this, data, onLaunchDiscoverClick, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    return Content_wPCO7IM$lambda$0;
                                }
                            };
                            endRestartGroup.updateScope(function2);
                            return;
                        }
                        return;
                    }
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                    function2 = new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder$Companion$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Content_wPCO7IM$lambda$4;
                            Content_wPCO7IM$lambda$4 = PortfolioXOCuratedCollectionsViewHolder.Companion.Content_wPCO7IM$lambda$4(PortfolioXOCuratedCollectionsViewHolder.Companion.this, data, onLaunchDiscoverClick, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return Content_wPCO7IM$lambda$4;
                        }
                    };
                    endRestartGroup.updateScope(function2);
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Content_wPCO7IM$lambda$3$lambda$2$lambda$1(Function1 function1) {
            function1.invoke(null);
            return Unit.INSTANCE;
        }
    }

    public final void setItem(final PortfolioXOCuratedCollectionsViewHolderModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.setItem((AbsPortfolioViewHolderModel) item);
        final XOUIStateModel<? extends List<? extends XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item>> m20354getCollectionsUIModelPJ4ZhE = item.m20354getCollectionsUIModelPJ4ZhE();
        if (m20354getCollectionsUIModelPJ4ZhE != null) {
            this.composeView.setContent(ComposableLambdaKt.composableLambdaInstance(482471590, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$5$lambda$4;
                    item$lambda$5$lambda$4 = PortfolioXOCuratedCollectionsViewHolder.setItem$lambda$5$lambda$4(XOUIStateModel.this, item, this, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$5$lambda$4;
                }
            }));
        } else {
            this.composeView.disposeComposition();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$5$lambda$4(final XOUIStateModel xOUIStateModel, final PortfolioXOCuratedCollectionsViewHolderModel portfolioXOCuratedCollectionsViewHolderModel, final PortfolioXOCuratedCollectionsViewHolder portfolioXOCuratedCollectionsViewHolder, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@3920L477,89@3905L492:PortfolioXOCuratedCollectionsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(482471590, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder.setItem.<anonymous>.<anonymous> (PortfolioXOCuratedCollectionsViewHolder.kt:89)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1200542806, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$5$lambda$4$lambda$3;
                    item$lambda$5$lambda$4$lambda$3 = PortfolioXOCuratedCollectionsViewHolder.setItem$lambda$5$lambda$4$lambda$3(XOUIStateModel.this, portfolioXOCuratedCollectionsViewHolderModel, portfolioXOCuratedCollectionsViewHolder, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$5$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$5$lambda$4$lambda$3(final XOUIStateModel xOUIStateModel, final PortfolioXOCuratedCollectionsViewHolderModel portfolioXOCuratedCollectionsViewHolderModel, final PortfolioXOCuratedCollectionsViewHolder portfolioXOCuratedCollectionsViewHolder, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@3958L421,90@3942L437:PortfolioXOCuratedCollectionsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1200542806, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder.setItem.<anonymous>.<anonymous>.<anonymous> (PortfolioXOCuratedCollectionsViewHolder.kt:90)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1508540214, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$5$lambda$4$lambda$3$lambda$2;
                    item$lambda$5$lambda$4$lambda$3$lambda$2 = PortfolioXOCuratedCollectionsViewHolder.setItem$lambda$5$lambda$4$lambda$3$lambda$2(XOUIStateModel.this, portfolioXOCuratedCollectionsViewHolderModel, portfolioXOCuratedCollectionsViewHolder, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$5$lambda$4$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$5$lambda$4$lambda$3$lambda$2(XOUIStateModel xOUIStateModel, final PortfolioXOCuratedCollectionsViewHolderModel portfolioXOCuratedCollectionsViewHolderModel, final PortfolioXOCuratedCollectionsViewHolder portfolioXOCuratedCollectionsViewHolder, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@4084L247,91@3984L373:PortfolioXOCuratedCollectionsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1508540214, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder.setItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioXOCuratedCollectionsViewHolder.kt:91)");
            }
            Companion companion = INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1991804673, "CC(remember):PortfolioXOCuratedCollectionsViewHolder.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(portfolioXOCuratedCollectionsViewHolderModel) | composer.changedInstance(portfolioXOCuratedCollectionsViewHolder);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioXOCuratedCollectionsViewHolder$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit item$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                        item$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0 = PortfolioXOCuratedCollectionsViewHolder.setItem$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(PortfolioXOCuratedCollectionsViewHolderModel.this, portfolioXOCuratedCollectionsViewHolder, (XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item) obj);
                        return item$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.m20392ContentwPCO7IM(xOUIStateModel, (Function1) rememberedValue, null, composer, 3072, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(PortfolioXOCuratedCollectionsViewHolderModel portfolioXOCuratedCollectionsViewHolderModel, PortfolioXOCuratedCollectionsViewHolder portfolioXOCuratedCollectionsViewHolder, XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item item) {
        if (portfolioXOCuratedCollectionsViewHolderModel.getPortfolioId() != null && portfolioXOCuratedCollectionsViewHolderModel.getProduct() != null) {
            portfolioXOCuratedCollectionsViewHolder.onLaunchDiscoverClick.invoke(portfolioXOCuratedCollectionsViewHolderModel.getPortfolioId(), portfolioXOCuratedCollectionsViewHolderModel.getProduct(), item);
        }
        return Unit.INSTANCE;
    }
}
