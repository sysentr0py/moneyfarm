package com.moneyfarm.sections.portfolio.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.compose.SingletonAsyncImageKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.PaddingUtilsKt;
import com.moneyfarm.ds.composables.ListItemKt;
import com.moneyfarm.ds.composables.PrivateModeKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioHoldingsViewHolderModel;
import com.moneyfarm.ui.compose.SimpleCardWithHeaderKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: PortfolioHoldingsViewHolder.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ/\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010\u0013J%\u0010\u0014\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 ²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioHoldingsViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel;", "MultiCurrencyHoldingContainer", "headerTitle", "", "state", "Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer$MultiCurrency;", "showLessTitle", "showAllTitle", "(Ljava/lang/String;Lcom/moneyfarm/sections/portfolio/models/PortfolioHoldingsViewHolderModel$HoldingContainer$MultiCurrency;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "HoldingList", "list", "", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioListItem;", "expanded", "", "(Ljava/util/List;ZLandroidx/compose/runtime/Composer;II)V", "HoldingItem", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioListItem;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Companion", "app_playStoreRelease", "selectedSegment", ""}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioHoldingsViewHolder extends AbsPortfolioViewHolder {
    public static final int DEFAULT_MIN_ITEM = 5;
    private final ViewGroup parent;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ PortfolioHoldingsViewHolder(Context context, ViewGroup viewGroup, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HoldingItem$lambda$35(PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, PortfolioListItem portfolioListItem, Modifier modifier, int i, int i2, Composer composer, int i3) {
        portfolioHoldingsViewHolder.HoldingItem(portfolioListItem, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HoldingList$lambda$29(PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, List list, boolean z, int i, int i2, Composer composer, int i3) {
        portfolioHoldingsViewHolder.HoldingList(list, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiCurrencyHoldingContainer$lambda$26(PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, String str, PortfolioHoldingsViewHolderModel.HoldingContainer.MultiCurrency multiCurrency, String str2, String str3, int i, Composer composer, int i2) {
        portfolioHoldingsViewHolder.MultiCurrencyHoldingContainer(str, multiCurrency, str2, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private PortfolioHoldingsViewHolder(Context context, ViewGroup viewGroup) {
        super(new ComposeView(context, null, 0, 6, null), viewGroup);
        this.parent = viewGroup;
    }

    /* compiled from: PortfolioHoldingsViewHolder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioHoldingsViewHolder$Companion;", "", "<init>", "()V", "DEFAULT_MIN_ITEM", "", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioHoldingsViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioHoldingsViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new PortfolioHoldingsViewHolder(context, parent, null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.foundation.layout.PaddingValues] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, androidx.compose.foundation.layout.PaddingValues] */
    public final void setItem(final PortfolioHoldingsViewHolderModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
        if (item.getHoldingContainer() instanceof PortfolioHoldingsViewHolderModel.HoldingContainer.Placeholder) {
            super.setItem((AbsPortfolioViewHolderModel) item);
        } else {
            super.handleState(item.getState());
            super.hideDecorator();
            objectRef.element = PaddingUtilsKt.plus((PaddingValues) objectRef.element, PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null));
        }
        View content = getContent();
        Intrinsics.checkNotNull(content, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
        ((ComposeView) content).setContent(ComposableLambdaKt.composableLambdaInstance(2029121529, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit item$lambda$14$lambda$13;
                item$lambda$14$lambda$13 = PortfolioHoldingsViewHolder.setItem$lambda$14$lambda$13(Ref.ObjectRef.this, item, this, (Composer) obj, ((Integer) obj2).intValue());
                return item$lambda$14$lambda$13;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$14$lambda$13(final Ref.ObjectRef objectRef, final PortfolioHoldingsViewHolderModel portfolioHoldingsViewHolderModel, final PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C68@2891L3113,68@2876L3128:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2029121529, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.setItem.<anonymous>.<anonymous> (PortfolioHoldingsViewHolder.kt:68)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-605323147, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$14$lambda$13$lambda$12;
                    item$lambda$14$lambda$13$lambda$12 = PortfolioHoldingsViewHolder.setItem$lambda$14$lambda$13$lambda$12(Ref.ObjectRef.this, portfolioHoldingsViewHolderModel, portfolioHoldingsViewHolder, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$14$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$14$lambda$13$lambda$12(final Ref.ObjectRef objectRef, final PortfolioHoldingsViewHolderModel portfolioHoldingsViewHolderModel, final PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@2929L3057,69@2913L3073:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-605323147, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.setItem.<anonymous>.<anonymous>.<anonymous> (PortfolioHoldingsViewHolder.kt:69)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-384469163, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit item$lambda$14$lambda$13$lambda$12$lambda$11;
                    item$lambda$14$lambda$13$lambda$12$lambda$11 = PortfolioHoldingsViewHolder.setItem$lambda$14$lambda$13$lambda$12$lambda$11(Ref.ObjectRef.this, portfolioHoldingsViewHolderModel, portfolioHoldingsViewHolder, (Composer) obj, ((Integer) obj2).intValue());
                    return item$lambda$14$lambda$13$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$14$lambda$13$lambda$12$lambda$11(Ref.ObjectRef objectRef, final PortfolioHoldingsViewHolderModel portfolioHoldingsViewHolderModel, final PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C70@2955L3009:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-384469163, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.setItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioHoldingsViewHolder.kt:70)");
            }
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, (PaddingValues) objectRef.element);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, padding);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1329735603, "C:PortfolioHoldingsViewHolder.kt#fk5z8u");
            PortfolioHoldingsViewHolderModel.HoldingContainer holdingContainer = portfolioHoldingsViewHolderModel.getHoldingContainer();
            if (holdingContainer instanceof PortfolioHoldingsViewHolderModel.HoldingContainer.MultiCurrency) {
                composer2.startReplaceGroup(1329790627);
                ComposerKt.sourceInformation(composer2, "75@3250L340");
                portfolioHoldingsViewHolder.MultiCurrencyHoldingContainer(portfolioHoldingsViewHolderModel.getHeaderTitle(), (PortfolioHoldingsViewHolderModel.HoldingContainer.MultiCurrency) portfolioHoldingsViewHolderModel.getHoldingContainer(), portfolioHoldingsViewHolderModel.getShowLessTitle(), portfolioHoldingsViewHolderModel.getShowAllTitle(), composer, 0);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else if (holdingContainer instanceof PortfolioHoldingsViewHolderModel.HoldingContainer.Placeholder) {
                composer2.startReplaceGroup(1330241925);
                ComposerKt.sourceInformation(composer2, "83@3742L669,83@3730L682");
                ComposerKt.sourceInformationMarkerStart(composer2, -788371448, "CC(remember):PortfolioHoldingsViewHolder.kt#9igjgp");
                boolean changedInstance = composer2.changedInstance(portfolioHoldingsViewHolderModel) | composer2.changedInstance(portfolioHoldingsViewHolder);
                Object rememberedValue = composer2.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            View item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1;
                            item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1 = PortfolioHoldingsViewHolder.setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1(PortfolioHoldingsViewHolderModel.this, portfolioHoldingsViewHolder, (Context) obj);
                            return item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                AndroidView_androidKt.AndroidView((Function1) rememberedValue, null, null, composer2, 0, 6);
                composer2.endReplaceGroup();
            } else {
                if (!(holdingContainer instanceof PortfolioHoldingsViewHolderModel.HoldingContainer.SingleCurrency)) {
                    composer2.startReplaceGroup(-788389296);
                    composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer2.startReplaceGroup(1331112746);
                ComposerKt.sourceInformation(composer2, "");
                if (((PortfolioHoldingsViewHolderModel.HoldingContainer.SingleCurrency) portfolioHoldingsViewHolderModel.getHoldingContainer()).getHoldings().size() > 5) {
                    composer2.startReplaceGroup(1331194927);
                    ComposerKt.sourceInformation(composer2, "97@4707L34,102@5129L124,106@5342L141,98@4782L701");
                    ComposerKt.sourceInformationMarkerStart(composer2, -788341203, "CC(remember):PortfolioHoldingsViewHolder.kt#9igjgp");
                    Object rememberedValue2 = composer2.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composer2.updateRememberedValue(rememberedValue2);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    String headerTitle = portfolioHoldingsViewHolderModel.getHeaderTitle();
                    String showLessTitle = setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$4(mutableState) ? portfolioHoldingsViewHolderModel.getShowLessTitle() : portfolioHoldingsViewHolderModel.getShowAllTitle();
                    ComposerKt.sourceInformationMarkerStart(composer2, -788327609, "CC(remember):PortfolioHoldingsViewHolder.kt#9igjgp");
                    Object rememberedValue3 = composer2.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                                item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6 = PortfolioHoldingsViewHolder.setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(MutableState.this);
                                return item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SimpleCardWithHeaderKt.SimpleCardSectionWithLink(null, headerTitle, new LinkSimpleModel(showLessTitle, false, false, null, null, (Function0) rememberedValue3, 30, null), null, ComposableLambdaKt.rememberComposableLambda(1852576218, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8;
                            item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8 = PortfolioHoldingsViewHolder.setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(PortfolioHoldingsViewHolder.this, portfolioHoldingsViewHolderModel, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            return item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8;
                        }
                    }, composer2, 54), composer, 24576, 9);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(1332049628);
                    ComposerKt.sourceInformation(composer2, "112@5705L131,110@5569L267");
                    SimpleCardWithHeaderKt.SimpleCardSection(null, portfolioHoldingsViewHolderModel.getHeaderTitle(), ComposableLambdaKt.rememberComposableLambda(580864869, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9;
                            item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9 = PortfolioHoldingsViewHolder.setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(PortfolioHoldingsViewHolder.this, portfolioHoldingsViewHolderModel, (Composer) obj, ((Integer) obj2).intValue());
                            return item$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9;
                        }
                    }, composer2, 54), composer2, 384, 1);
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1(final PortfolioHoldingsViewHolderModel portfolioHoldingsViewHolderModel, PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PortfolioViewHolderUtils.INSTANCE.createPlaceholderView(((PortfolioHoldingsViewHolderModel.HoldingContainer.Placeholder) portfolioHoldingsViewHolderModel.getHoldingContainer()).getPlaceholderTitle(), ((PortfolioHoldingsViewHolderModel.HoldingContainer.Placeholder) portfolioHoldingsViewHolderModel.getHoldingContainer()).getPlaceholderCtaTitle(), portfolioHoldingsViewHolder.parent, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioHoldingsViewHolder.setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1$lambda$0(PortfolioHoldingsViewHolderModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$2$lambda$1$lambda$0(PortfolioHoldingsViewHolderModel portfolioHoldingsViewHolderModel, View view) {
        Function0<Unit> placeholderClickListener = ((PortfolioHoldingsViewHolderModel.HoldingContainer.Placeholder) portfolioHoldingsViewHolderModel.getHoldingContainer()).getPlaceholderClickListener();
        if (placeholderClickListener != null) {
            placeholderClickListener.invoke();
        }
    }

    private static final boolean setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$7$lambda$6(MutableState mutableState) {
        setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$5(mutableState, !setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$4(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, PortfolioHoldingsViewHolderModel portfolioHoldingsViewHolderModel, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C107@5388L53:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1852576218, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.setItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioHoldingsViewHolder.kt:107)");
            }
            portfolioHoldingsViewHolder.HoldingList(((PortfolioHoldingsViewHolderModel.HoldingContainer.SingleCurrency) portfolioHoldingsViewHolderModel.getHoldingContainer()).getHoldings(), setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$4(mutableState), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setItem$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, PortfolioHoldingsViewHolderModel portfolioHoldingsViewHolderModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C113@5751L43:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(580864869, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.setItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioHoldingsViewHolder.kt:113)");
            }
            portfolioHoldingsViewHolder.HoldingList(((PortfolioHoldingsViewHolderModel.HoldingContainer.SingleCurrency) portfolioHoldingsViewHolderModel.getHoldingContainer()).getHoldings(), false, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final void MultiCurrencyHoldingContainer(final String str, final PortfolioHoldingsViewHolderModel.HoldingContainer.MultiCurrency state, final String showLessTitle, final String showAllTitle, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(showLessTitle, "showLessTitle");
        Intrinsics.checkNotNullParameter(showAllTitle, "showAllTitle");
        Composer startRestartGroup = composer.startRestartGroup(772526695);
        ComposerKt.sourceInformation(startRestartGroup, "C(MultiCurrencyHoldingContainer)N(headerTitle,state,showLessTitle,showAllTitle)127@6262L33,128@6320L34,137@6704L60,141@6812L52,145@6910L207,129@6363L754:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(state) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(showLessTitle) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(showAllTitle) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(this) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(772526695, i2, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.MultiCurrencyHoldingContainer (PortfolioHoldingsViewHolder.kt:126)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -631181176, "CC(remember):PortfolioHoldingsViewHolder.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -631179319, "CC(remember):PortfolioHoldingsViewHolder.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            List<String> segments = state.getSegments();
            Variant.Secondary secondary = Variant.Secondary.INSTANCE;
            int MultiCurrencyHoldingContainer$lambda$16 = MultiCurrencyHoldingContainer$lambda$16(mutableIntState);
            String str2 = MultiCurrencyHoldingContainer$lambda$19(mutableState) ? showLessTitle : showAllTitle;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -631167005, "CC(remember):PortfolioHoldingsViewHolder.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit MultiCurrencyHoldingContainer$lambda$22$lambda$21;
                        MultiCurrencyHoldingContainer$lambda$22$lambda$21 = PortfolioHoldingsViewHolder.MultiCurrencyHoldingContainer$lambda$22$lambda$21(MutableState.this);
                        return MultiCurrencyHoldingContainer$lambda$22$lambda$21;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LinkSimpleModel linkSimpleModel = new LinkSimpleModel(str2, false, false, null, null, (Function0) rememberedValue3, 30, null);
            float m8848constructorimpl = Dp.m8848constructorimpl(128);
            Variant.Secondary secondary2 = secondary;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -631163557, "CC(remember):PortfolioHoldingsViewHolder.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit MultiCurrencyHoldingContainer$lambda$24$lambda$23;
                        MultiCurrencyHoldingContainer$lambda$24$lambda$23 = PortfolioHoldingsViewHolder.MultiCurrencyHoldingContainer$lambda$24$lambda$23(MutableIntState.this, ((Integer) obj).intValue());
                        return MultiCurrencyHoldingContainer$lambda$24$lambda$23;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            SimpleCardWithHeaderKt.m21343SimpleSectionCardSegmentedV95POc(null, str, secondary2, segments, MultiCurrencyHoldingContainer$lambda$16, linkSimpleModel, m8848constructorimpl, (Function1) rememberedValue4, ComposableLambdaKt.rememberComposableLambda(-777992501, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MultiCurrencyHoldingContainer$lambda$25;
                    MultiCurrencyHoldingContainer$lambda$25 = PortfolioHoldingsViewHolder.MultiCurrencyHoldingContainer$lambda$25(PortfolioHoldingsViewHolder.this, state, mutableIntState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    return MultiCurrencyHoldingContainer$lambda$25;
                }
            }, startRestartGroup, 54), composer2, ((i2 << 3) & b.p) | 114819072 | (Variant.Secondary.$stable << 6), 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MultiCurrencyHoldingContainer$lambda$26;
                    MultiCurrencyHoldingContainer$lambda$26 = PortfolioHoldingsViewHolder.MultiCurrencyHoldingContainer$lambda$26(PortfolioHoldingsViewHolder.this, str, state, showLessTitle, showAllTitle, i, (Composer) obj, ((Integer) obj2).intValue());
                    return MultiCurrencyHoldingContainer$lambda$26;
                }
            });
        }
    }

    private static final int MultiCurrencyHoldingContainer$lambda$16(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final boolean MultiCurrencyHoldingContainer$lambda$19(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MultiCurrencyHoldingContainer$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiCurrencyHoldingContainer$lambda$22$lambda$21(MutableState mutableState) {
        MultiCurrencyHoldingContainer$lambda$20(mutableState, !MultiCurrencyHoldingContainer$lambda$19(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiCurrencyHoldingContainer$lambda$24$lambda$23(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiCurrencyHoldingContainer$lambda$25(PortfolioHoldingsViewHolder portfolioHoldingsViewHolder, PortfolioHoldingsViewHolderModel.HoldingContainer.MultiCurrency multiCurrency, MutableIntState mutableIntState, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-777992501, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.MultiCurrencyHoldingContainer.<anonymous> (PortfolioHoldingsViewHolder.kt:146)");
            }
            if (MultiCurrencyHoldingContainer$lambda$16(mutableIntState) == 0) {
                composer.startReplaceGroup(-1531026068);
                ComposerKt.sourceInformation(composer, "147@6968L43");
                portfolioHoldingsViewHolder.HoldingList(multiCurrency.getPortfolioBased(), MultiCurrencyHoldingContainer$lambda$19(mutableState), composer, 0, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1530945685);
                ComposerKt.sourceInformation(composer, "149@7049L44");
                portfolioHoldingsViewHolder.HoldingList(multiCurrency.getInstrumentBased(), MultiCurrencyHoldingContainer$lambda$19(mutableState), composer, 0, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final void HoldingList(final List<PortfolioListItem> list, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(list, "list");
        Composer startRestartGroup = composer.startRestartGroup(-2124466923);
        ComposerKt.sourceInformation(startRestartGroup, "C(HoldingList)N(list,expanded)156@7228L250:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                z = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2124466923, i3, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.HoldingList (PortfolioHoldingsViewHolder.kt:155)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 114742743, "C:PortfolioHoldingsViewHolder.kt#fk5z8u");
            startRestartGroup.startReplaceGroup(1389177521);
            ComposerKt.sourceInformation(startRestartGroup, "*160@7428L22");
            Iterator it = CollectionsKt.take(list, z ? list.size() : 5).iterator();
            while (it.hasNext()) {
                HoldingItem((PortfolioListItem) it.next(), null, startRestartGroup, i3 & 896, 2);
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final boolean z2 = z;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HoldingList$lambda$29;
                    HoldingList$lambda$29 = PortfolioHoldingsViewHolder.HoldingList$lambda$29(PortfolioHoldingsViewHolder.this, list, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return HoldingList$lambda$29;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void HoldingItem(final PortfolioListItem item, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer startRestartGroup = composer.startRestartGroup(-821930886);
        ComposerKt.sourceInformation(startRestartGroup, "C(HoldingItem)N(item,modifier)169@7685L48,175@7833L330,184@8185L180,172@7761L51,190@8393L253,167@7588L1108:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if ((i & 6) == 0) {
            i3 = i | (startRestartGroup.changed(item) ? 4 : 2);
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
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-821930886, i3, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.HoldingItem (PortfolioHoldingsViewHolder.kt:166)");
                }
                Modifier modifier5 = modifier4;
                ListItemKt.ListItem(ComposableLambdaKt.rememberComposableLambda(1570658904, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit HoldingItem$lambda$30;
                        HoldingItem$lambda$30 = PortfolioHoldingsViewHolder.HoldingItem$lambda$30(PortfolioListItem.this, (Composer) obj, ((Integer) obj2).intValue());
                        return HoldingItem$lambda$30;
                    }
                }, startRestartGroup, 54), ClickableKt.m687clickableoSLSa3U$default(modifier4, false, null, null, null, item.getOnClick(), 15, null), ComposableLambdaKt.rememberComposableLambda(-1521096399, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit HoldingItem$lambda$31;
                        HoldingItem$lambda$31 = PortfolioHoldingsViewHolder.HoldingItem$lambda$31(PortfolioListItem.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return HoldingItem$lambda$31;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2059615963, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit HoldingItem$lambda$32;
                        HoldingItem$lambda$32 = PortfolioHoldingsViewHolder.HoldingItem$lambda$32(PortfolioListItem.this, (Composer) obj, ((Integer) obj2).intValue());
                        return HoldingItem$lambda$32;
                    }
                }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(2146515333, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit HoldingItem$lambda$33;
                        HoldingItem$lambda$33 = PortfolioHoldingsViewHolder.HoldingItem$lambda$33(PortfolioListItem.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return HoldingItem$lambda$33;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1746394274, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit HoldingItem$lambda$34;
                        HoldingItem$lambda$34 = PortfolioHoldingsViewHolder.HoldingItem$lambda$34(PortfolioListItem.this, (Composer) obj, ((Integer) obj2).intValue());
                        return HoldingItem$lambda$34;
                    }
                }, startRestartGroup, 54), item.getShowChevron(), startRestartGroup, 1772934, 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit HoldingItem$lambda$35;
                        HoldingItem$lambda$35 = PortfolioHoldingsViewHolder.HoldingItem$lambda$35(PortfolioHoldingsViewHolder.this, item, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return HoldingItem$lambda$35;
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
    public static final Unit HoldingItem$lambda$30(PortfolioListItem portfolioListItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C170@7703L16:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1570658904, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.HoldingItem.<anonymous> (PortfolioHoldingsViewHolder.kt:170)");
            }
            TextKt.m2626Text4IGK_g(portfolioListItem.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HoldingItem$lambda$33(PortfolioListItem portfolioListItem, RowScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C173@7779L19:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2146515333, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.HoldingItem.<anonymous> (PortfolioHoldingsViewHolder.kt:173)");
            }
            TextKt.m2626Text4IGK_g(portfolioListItem.getSubtitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HoldingItem$lambda$31(PortfolioListItem portfolioListItem, BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C176@7876L40,177@7933L216:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1521096399, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.HoldingItem.<anonymous> (PortfolioHoldingsViewHolder.kt:176)");
            }
            Painter painterResource = PainterResources_androidKt.painterResource(portfolioListItem.getIconPlaceholderRes(), composer, 0);
            SingletonAsyncImageKt.m9926AsyncImagex1rPTaM(portfolioListItem.getIconUrl(), null, null, null, painterResource, painterResource, null, null, null, null, null, 0.0f, null, 0, false, composer, 48, 0, 32716);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HoldingItem$lambda$32(PortfolioListItem portfolioListItem, Composer composer, int i) {
        Modifier.Companion companion;
        ComposerKt.sourceInformation(composer, "C185@8203L148:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2059615963, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.HoldingItem.<anonymous> (PortfolioHoldingsViewHolder.kt:185)");
            }
            String value = portfolioListItem.getValue();
            if (portfolioListItem.getSensitiveValue()) {
                composer.startReplaceGroup(-688979128);
                ComposerKt.sourceInformation(composer, "187@8306L13");
                companion = PrivateModeKt.m12114privateModehXAe_Q4(Modifier.INSTANCE, null, composer, 6, 1);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-688978525);
                composer.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            TextKt.m2626Text4IGK_g(value, companion, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HoldingItem$lambda$34(PortfolioListItem portfolioListItem, Composer composer, int i) {
        Modifier.Companion companion;
        ComposerKt.sourceInformation(composer, "C193@8483L36,191@8411L221:PortfolioHoldingsViewHolder.kt#fk5z8u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1746394274, i, -1, "com.moneyfarm.sections.portfolio.viewholder.PortfolioHoldingsViewHolder.HoldingItem.<anonymous> (PortfolioHoldingsViewHolder.kt:191)");
            }
            String valueFooter = portfolioListItem.getValueFooter();
            long colorResource = ColorResources_androidKt.colorResource(portfolioListItem.getValueFooterColor(), composer, 0);
            if (portfolioListItem.getSensitiveFooter()) {
                composer.startReplaceGroup(1047321643);
                ComposerKt.sourceInformation(composer, "194@8587L13");
                companion = PrivateModeKt.m12114privateModehXAe_Q4(Modifier.INSTANCE, null, composer, 6, 1);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1047322246);
                composer.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            TextKt.m2626Text4IGK_g(valueFooter, companion, colorResource, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
